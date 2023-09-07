package com.perforamnce;

import org.openjdk.jol.info.ClassLayout;
import org.openjdk.jol.vm.VM;

/**
 * Object Integer take way more space than primitive int
 *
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

        printSize(false);
        printSize(Boolean.valueOf(false));
        printSize(1);
        printSize(Integer.valueOf(1));
        printSize(0.0);
        printSize(0L);
        printSize(Long.valueOf(0L);
        printSize("");
        printSize("Test");
        printSize(new String[] {"", "Test", "Erick"});
        printSize(new String[1000]);

        printSize(new TestObject("Test"));

    }
}
