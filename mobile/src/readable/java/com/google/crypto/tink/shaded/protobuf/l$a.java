package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.u0$b;

/** CodedOutputStreamWriter.java */
public class l$a {
    private l$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[u0$b.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[u0$b.BOOL.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[u0$b.FIXED32.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[u0$b.INT32.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            a[u0$b.SFIXED32.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            a[u0$b.SINT32.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            a[u0$b.UINT32.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            a[u0$b.FIXED64.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            a[u0$b.INT64.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            a[u0$b.SFIXED64.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            a[u0$b.SINT64.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            a[u0$b.UINT64.ordinal()] = 11;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            a[u0$b.STRING.ordinal()] = 12;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }
    }
}
