package com.perforamnce;

public class BinaryOperation {

    public static void main(String[] args) {

//        int a = 16; // 00000000 00000000 00000000 00010000
//        int max = Integer.MAX_VALUE; // 01111111 11111111 11111111 11111111
//        int min = Integer.MIN_VALUE; // 11111111 11111111 11111111 11111111
//        int negativeOne = -1;       // 10000000 00000000 00000000 00000000

//        System.out.println(16);
//        System.out.println(a = 16 >> 1);
//        System.out.println(a = 16 >>> 1);
//        System.out.println(Integer.MAX_VALUE); // 01111111 11111111 11111111 11111111
//        System.out.println(Integer.MAX_VALUE << 1); // 11111111 11111111 11111111 11111110 = -2
//        System.out.println(Integer.MAX_VALUE << 1); // 11111111 11111111 11111111 11111110 = -2
//
//        System.out.println(Integer.MAX_VALUE >> 1);
//        System.out.println(Integer.MAX_VALUE >>> 1);
//        System.out.println(Integer.MIN_VALUE);
//        System.out.println(Integer.MIN_VALUE >> 1);
//        System.out.println(Integer.MIN_VALUE >>> 1);
//        System.out.println(-1);
//        System.out.println(-1 << 1);
//        System.out.println(-1 >> 1);
//        System.out.println(-1 >>> 1);
//        System.out.println(-1 >>> 31);

        int h;
        System.out.println((h = Integer.MAX_VALUE) ^ (h >>> 16));
        System.out.println((h = 2147450880) ^ (h >>> 16));
        System.out.println((h = 2147483647) ^ (h >>> 16));


        for (int i = 0; i < 1000; i++) {
            hashmapKey(i);
        }
        hashmapKey(Integer.MAX_VALUE);


    }

    /**
     * This h >>> 16 is the hash() in HashMap
     * @param value to be hash
     * @return hashcode of value
     */
    private static int hashmapKey(int value) {
//        System.out.println(Integer.toBinaryString(hash));
//        System.out.println(Integer.toBinaryString(size - 1));
        int hash = value ^ value >>> 16;
        System.out.println("value: " + value
                + " hash:" + hash
                + " , HashBinaryString: " + Integer.toBinaryString(hash));
        return hash;
    }

}
