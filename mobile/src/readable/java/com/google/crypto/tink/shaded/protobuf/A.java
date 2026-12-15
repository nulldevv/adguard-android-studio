package com.google.crypto.tink.shaded.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/** Internal.java */
public final class A {
    private A() {}

    public static final Charset a = Charset.forName("US-ASCII");
    public static final Charset b = Charset.forName("UTF-8");
    public static final Charset c = Charset.forName("ISO-8859-1");
    public static final byte[] d;
    public static final ByteBuffer e;
    public static final i f;

    static {
        byte[] bytes = new byte[0];
        d = bytes;
        e = ByteBuffer.wrap(bytes);
        f = i.h(bytes);
    }

    public static Object a(Object value) {
        value.getClass();
        return value;
    }

    public static Object b(Object value, String text) {
        if (value != null) {
            return value;
        } else {
            throw new NullPointerException(text);
        }
    }

    public static int c(boolean flag) {
        short number;
        if (flag) {
            number = 1231;
        } else {
            number = 1237;
        }

        return number;
    }

    public static int d(byte[] bytes) {
        return e(bytes, 0, bytes.length);
    }

    public static int e(byte[] bytes, int number, int number2) {
        number2 = i(number2, bytes, number, number2);
        number = number2;
        if (number2 == 0) {
            number = 1;
        }

        return number;
    }

    public static int f(long number) {
        return (int)(number ^ number >>> 32);
    }

    public static boolean g(byte[] bytes) {
        return t0.m(bytes);
    }

    public static Object h(Object value, Object value2) {
        return ((S)value).b().f0((S)value2).p0();
    }

    public static int i(int number, byte[] bytes, int number2, int number3) {
        for (int index = number2; index < number2 + number3; index++) {
            number = number * 31 + bytes[index];
        }

        return number;
    }

    public static String j(byte[] bytes) {
        return new String(bytes, b);
    }
}
