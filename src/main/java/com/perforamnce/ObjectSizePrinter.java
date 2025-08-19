package com.perforamnce;

import org.openjdk.jol.info.ClassLayout;
import org.openjdk.jol.vm.VM;

import java.util.Arrays;
import java.util.Collections;

/**
 * To make sure an object is fit to CPU cache
 * Use JOL to check object size
 *
 * Object Integer take way more space than primitive int
 * github doc [https://github.com/openjdk/jol]
 * wrappers size in general = object header object + internal primitive field size  + memory gap
 */
public class ObjectSizePrinter {


    private ObjectSizePrinter() {

    }

    public static void printSize(boolean n) {
        System.out.println("Primitive print: " + n);
        System.out.println(ClassLayout.parseInstance(n).toPrintable());
    }

    public static void printSize(int n) {
        System.out.println("Primitive print: " + n);
        System.out.println(ClassLayout.parseInstance(n).toPrintable());
    }

    public static void printSize(double n) {
        System.out.println("Primitive print: " + n);
        System.out.println(ClassLayout.parseInstance(n).toPrintable());
    }

    public static void printSize(long n) {
        System.out.println("Primitive print: " + n);
        System.out.println(ClassLayout.parseInstance(n).toPrintable());
    }

    public static void printSize(Object obj) {
        System.out.println("Object print:" + obj);
        System.out.println(ClassLayout.parseInstance(obj).toPrintable());
    }


    public static void main(String[] args) {
        System.out.println(VM.current().details());

//        printSize(false);
//        printSize(Boolean.valueOf(false));
        System.out.println("Comparing primitive int and Object Integer");
        printSize(1);
        printSize(Integer.valueOf(1));
//        printSize(0.0);
//        printSize(0L);
//        printSize(Long.valueOf(0L);

        System.out.println("Comparing String with different content");
        printSize("");
        printSize("Extrmely long and not really Speel correctly string is probably or not probably use more? because char/byte are in []");

        System.out.println("How about primitive array and ArrayList Class?");
        printSize(new String[] {"", "Test", "Erick"});
        printSize(new String[1000]);
        printSize(Arrays.asList("Test", "Test2", "Erick"));

        System.out.println("Testing Custom created class");
        printSize(new TestObject("Test"));

    }
}
