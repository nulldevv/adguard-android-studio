package com.google.crypto.tink.shaded.protobuf;

/** Utf8.java */
public abstract class t0$b {
    public t0$b() {}

    public abstract String a(byte[] array, int value, int value2);

    public abstract int b(CharSequence charSequence, byte[] array, int value, int value2);

    public final boolean c(byte[] array, int value, int value2) {
        int value3 = this.d(0, array, value, value2);
        if (value3 != 0) {
            return false;
        }
        return true;
    }

    public abstract int d(int value, byte[] array, int value2, int value3);
}
