package com.google.crypto.tink.shaded.protobuf;

/** UnsafeUtil.java */
public final class s0$c extends com.google.crypto.tink.shaded.protobuf.s0$e {
    public s0$c(sun.misc.Unsafe unsafe) {
        super(unsafe);
    }

    public boolean c(Object object, long value) {
        boolean flag = com.google.crypto.tink.shaded.protobuf.s0.w;
        if (!flag) {
            return com.google.crypto.tink.shaded.protobuf.s0.h(object, value);
        }
        return com.google.crypto.tink.shaded.protobuf.s0.g(object, value);
    }

    public byte d(Object object, long value) {
        boolean flag = com.google.crypto.tink.shaded.protobuf.s0.w;
        if (!flag) {
            return com.google.crypto.tink.shaded.protobuf.s0.d(object, value);
        }
        return com.google.crypto.tink.shaded.protobuf.s0.c(object, value);
    }

    public double e(Object object, long value) {
        long value2 = this.h(object, value);
        return Double.longBitsToDouble(value2);
    }

    public float f(Object object, long value) {
        int value2 = this.g(object, value);
        return Float.intBitsToFloat(value2);
    }

    public void k(Object object, long value, boolean flag) {
        boolean flag2 = com.google.crypto.tink.shaded.protobuf.s0.w;
        if (!flag2) {
            com.google.crypto.tink.shaded.protobuf.s0.j(object, value, flag);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.s0.i(object, value, flag);
    }

    public void l(Object object, long value, byte value2) {
        boolean flag = com.google.crypto.tink.shaded.protobuf.s0.w;
        if (!flag) {
            com.google.crypto.tink.shaded.protobuf.s0.f(object, value, value2);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.s0.e(object, value, value2);
    }

    public void m(Object object, long value, double value2) {
        long value3 = Double.doubleToLongBits(value2);
        this.p(object, value, value3);
    }

    public void n(Object object, long value, float value2) {
        int value3 = Float.floatToIntBits(value2);
        this.o(object, value, value3);
    }

    public boolean s() {
        return false;
    }
}
