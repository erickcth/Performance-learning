package com.perforamnce;

import java.util.Random;

public class Main {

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


        // check hashmap indexing, size hash to be power of 2
        Random random = new Random();
        for (int i = 0; i < 10000; i++) {
            hashmapIndexing(random.nextInt(Integer.MAX_VALUE), 16);
        }

    }

    private static int hashmapIndexing(int hash, int size) {
//        System.out.println(Integer.toBinaryString(hash));
//        System.out.println(Integer.toBinaryString(size - 1));
        int answer = hash & (size - 1);
        int remainder = hash % size;
        if (answer != remainder) {
            System.out.println("Calculating hash: " + hash + " size:" + size);
            System.out.println("Remainder and hash and operation is not equal");
        }
        System.out.println("hash: " + Integer.toBinaryString(hash)
                + " size:" + Integer.toBinaryString(size - 1)
                + " , answer: " + Integer.toBinaryString(answer));
        return answer;
    }

}
