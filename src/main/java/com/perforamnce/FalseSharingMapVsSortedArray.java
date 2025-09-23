package com.perforamnce;

import org.openjdk.jmh.annotations.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * Problem: Central Limit Order Book (CLOB)
 * Inituitive HashMap seems to be best, and why in reality
 * Sorted Array is better.
 *
 * Reason:
 * 1. Order at top level, binary search bad
 * 2. Memory access pattern, CPU cache line Sorted Array backed by primitive array.
 *
 */
@BenchmarkMode(Mode.Throughput)
@OutputTimeUnit(TimeUnit.SECONDS)
@Warmup(iterations = 1, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@Fork(value = 1)
public class FalseSharingMapVsSortedArray {

//    private static int opsIteration = 10000;
//
//    @Benchmark
//    public static void testHashMapPerformance() throws InterruptedException {
//        final OrderBookHashMap s1 = new OrderBookHashMap();
//        final OrderBookHashMap s2 = new OrderBookHashMap();
//
//        final CountDownLatch latch = new CountDownLatch(2);
//
//        new Runnable(){
//            @Override
//            public void run() {
//                for (int i = 0; i < opsIteration; i++) {
//                    s1.n += i;
//                }
//                latch.countDown();
//            }
//        }.run();
//        new Runnable(){
//            @Override
//            public void run() {
//                for (int i = 0; i < opsIteration; i++) {
//                    s2.n += i;
//                }
//                latch.countDown();
//            }
//        }.run();
//        latch.await();
//    }
//
//    @Benchmark
//    public static void testSortedArrayListPerformance() throws InterruptedException {
//        final OrderBookSortedArrayList s1 = new OrderBookSortedArrayList();
//        final OrderBookSortedArrayList s2 = new OrderBookSortedArrayList();
//
//        final CountDownLatch latch = new CountDownLatch(2);
//
//        new Runnable(){
//            @Override
//            public void run() {
//                for (int i = 0; i < opsIteration; i++) {
//                    s1.n++;
//                }
//                latch.countDown();
//            }
//        }.run();;
//        new Runnable(){
//            @Override
//            public void run() {
//                for (int i = 0; i < opsIteration; i++) {
//                    s2.n++;
//                }
//                latch.countDown();
//            }
//        }.run();
//        latch.await();
//    }
//
//
//    static class OrderBookHashMap implements OrderBook {
//        HashMap<Double, PriceLevel> priceLevels = new HashMap<>();
//
//        public OrderBookHashMap() {
//        }
//
//    }
//
//    static class OrderBookSortedArrayList implements OrderBook {
//
//        private SortedArrayList[] priceLevels = new SortedArrayList[100]; // TODO assumption
//
//        public OrderBookSortedArrayList() {
//        }
//
//
//    }
//
//    static interface OrderBook {
//        public void add(PriceLevel priceLevel);
//
//        static interface PriceLevel {
//
//        }
//    }

}