package com.perforamnce;

import org.openjdk.jmh.annotations.*;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * One practice is to access local variable is faster than field variable. (even its final)
 * This seems to be a practice in agrona library.
 *
 * So we do this eg
 * private final int fieldValue = 10;
 *
 * int fieldValue = this.fieldValue;
 * while(counter < limit) {
 *     System.out.println(fieldValue); // Accessing fieldValue is faster than this.fieldValue
 *     counter++;
 * }
 *
 * Result: Not seems to bring any difference
 *
 * Benchmark                                                         Mode  Cnt      Score      Error  Units
 * VariableAccessTest.testFieldValueAccessArrayPerformance          thrpt    5  18425.719 ±  412.184  ops/s
 * VariableAccessTest.testFieldValueAccessCollectionPerformance     thrpt    5   2613.038 ±   52.347  ops/s
 * VariableAccessTest.testLocaliseValueAccessArrayPerformance       thrpt    5  18227.628 ±  236.079  ops/s
 * VariableAccessTest.testLocaliseValueAccessCollectionPerformance  thrpt    5   2392.146 ± 1608.683  ops/s
 *
 */

@BenchmarkMode(Mode.Throughput)
@OutputTimeUnit(TimeUnit.SECONDS)
@Warmup(iterations = 1, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@Fork(value = 1)
public class VariableAccessTest {

    public static final int opsIteration = 100000;
    static FieldValueAccessor fieldValueAccessor = new FieldValueAccessor();
    static LocaliseValueAccessor localiseValueAccessor = new LocaliseValueAccessor();

    @Benchmark
    public void testFieldValueAccessArrayPerformance() {

        // Do something to flush the cache
        doSomething();

        int[] arr = new int[opsIteration];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }

        fieldValueAccessor.countDivisible(arr);
    }

    @Benchmark
    public void testFieldValueAccessCollectionPerformance() {

        doSomething();

        List<Integer> arr = new LinkedList<>();
        for (int i = 0; i < opsIteration; i++) {
            arr.add(i);
        }

        fieldValueAccessor.countDivisible(arr);
    }

    @Benchmark
    public void testLocaliseValueAccessArrayPerformance() {

        doSomething();

        int[] arr = new int[opsIteration];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }

        localiseValueAccessor.countDivisible(arr);
    }

    @Benchmark
    public void testLocaliseValueAccessCollectionPerformance() {

        doSomething();

        List<Integer> arr = new LinkedList<>();
        for (int i = 0; i < opsIteration; i++) {
            arr.add(i);
        }

        localiseValueAccessor.countDivisible(arr);
    }

    private void doSomething() {

        String sb = "";
        for (int i = 0; i < 100; i++) {
            sb = sb + "SomeString" + i;
        }
    }


    static class FieldValueAccessor {

        private static final int fieldValue = 42;

        public FieldValueAccessor() {
        }

        public int countDivisible(int[] arr) {

            int count = 0;
            for (int value : arr) {
                if (value % fieldValue == 0) {
                    count++;
                }

            }
            return count;
        }

        public int countDivisible(List<Integer> arr) {

            // localise field value
            int count = 0;
            for (int value : arr) {
                if (value % fieldValue == 0) {
                    count++;
                }
            }
            return count;
        }

    }


    static class LocaliseValueAccessor {

        private static final int fieldValue = 42;

        public LocaliseValueAccessor() {
        }

        public int countDivisible(int[] arr) {

            // localise field value
            int fieldValue = this.fieldValue;
            int count = 0;
            for (int value : arr) {
                if (value % fieldValue == 0) {
                    count++;
                }
            }
            return count;
        }

        public int countDivisible(List<Integer> arr) {

            // localise field value
            int fieldValue = this.fieldValue;
            int count = 0;
            for (int value : arr) {
                if (value % fieldValue == 0) {
                    count++;
                }
            }
            return count;
        }

    }

}
