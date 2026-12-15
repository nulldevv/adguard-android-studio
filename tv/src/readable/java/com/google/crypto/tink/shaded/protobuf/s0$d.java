package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.s0;
import com.google.crypto.tink.shaded.protobuf.s0$e;
import sun.misc.Unsafe;

/** UnsafeUtil.java */
public final class s0$d extends s0$e {
    public s0$d(Unsafe unsafe) {
        super(unsafe);
    }

    public boolean c(Object object, long l3) {
        return this.a.getBoolean(object, l3);
    }

    public byte d(Object object, long l3) {
        return this.a.getByte(object, l3);
    }

    public double e(Object object, long l3) {
        return this.a.getDouble(object, l3);
    }

    public float f(Object object, long l3) {
        return this.a.getFloat(object, l3);
    }

    public void k(Object object, long l3, boolean bl) {
        this.a.putBoolean(object, l3, bl);
    }

    public void l(Object object, long l3, byte by) {
        this.a.putByte(object, l3, by);
    }

    public void m(Object object, long l3, double d4) {
        this.a.putDouble(object, l3, d4);
    }

    public void n(Object object, long l3, float f3) {
        this.a.putFloat(object, l3, f3);
    }

    public boolean r() {
        if (!super.r()) {
            return false;
        }
        try {
            Class<?> clazz = this.a.getClass();
            Class<Long> clazz2 = Long.TYPE;
            clazz.getMethod("getByte", Object.class, clazz2);
            clazz.getMethod("putByte", Object.class, clazz2, Byte.TYPE);
            clazz.getMethod("getBoolean", Object.class, clazz2);
            clazz.getMethod("putBoolean", Object.class, clazz2, Boolean.TYPE);
            clazz.getMethod("getFloat", Object.class, clazz2);
            clazz.getMethod("putFloat", Object.class, clazz2, Float.TYPE);
            clazz.getMethod("getDouble", Object.class, clazz2);
            clazz.getMethod("putDouble", Object.class, clazz2, Double.TYPE);
            return true;
        }
        catch (Throwable throwable) {
            s0.a(throwable);
            return false;
        }
    }

    public boolean s() {
        if (!super.s()) {
            return false;
        }
        try {
            Class<?> clazz = this.a.getClass();
            Class<Long> clazz2 = Long.TYPE;
            clazz.getMethod("getByte", clazz2);
            clazz.getMethod("putByte", clazz2, Byte.TYPE);
            clazz.getMethod("getInt", clazz2);
            clazz.getMethod("putInt", clazz2, Integer.TYPE);
            clazz.getMethod("getLong", clazz2);
            clazz.getMethod("putLong", clazz2, clazz2);
            clazz.getMethod("copyMemory", clazz2, clazz2, clazz2);
            clazz.getMethod("copyMemory", Object.class, clazz2, Object.class, clazz2, clazz2);
            return true;
        }
        catch (Throwable throwable) {
            s0.a(throwable);
            return false;
        }
    }
}
