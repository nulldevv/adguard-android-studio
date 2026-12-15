package io.sentry;

import io.sentry.vendor.gson.stream.b;

/** JsonObjectDeserializer.java */
public class m0$a {
    private m0$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[b.values().length];
        a = caseByOrdinal;

        try {
            caseByOrdinal[b.BEGIN_ARRAY.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            a[b.END_ARRAY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            a[b.BEGIN_OBJECT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            a[b.END_OBJECT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            a[b.NAME.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            a[b.STRING.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            a[b.NUMBER.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            a[b.BOOLEAN.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            a[b.NULL.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            a[b.END_DOCUMENT.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }
    }
}
