package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.s0;
import java.lang.reflect.Field;
import sun.misc.Unsafe;

/** UnsafeUtil.java */
public abstract class s0$e {
    public Unsafe a;

    public s0$e(Unsafe unsafe) {
        this.a = unsafe;
    }

    public final int a(Class clazz) {
        return this.a.arrayBaseOffset(clazz);
    }

    public final int b(Class clazz) {
        return this.a.arrayIndexScale(clazz);
    }

    public abstract boolean c(Object value, long number);

    public abstract byte d(Object value, long number);

    public abstract double e(Object value, long number);

    public abstract float f(Object value, long number);

    public final int g(Object object, long l3) {
        return this.a.getInt(object, l3);
    }

    public final long h(Object object, long l3) {
        return this.a.getLong(object, l3);
    }

    public final Object i(Object object, long l3) {
        return this.a.getObject(object, l3);
    }

    public final long j(Field field) {
        return this.a.objectFieldOffset(field);
    }

    public abstract void k(Object value, long number, boolean flag);

    public abstract void l(Object value, long number, byte octet);

    public abstract void m(Object value, long number, double amount);

    public abstract void n(Object value, long number, float amount);

    public final void o(Object object, long l3, int n3) {
        this.a.putInt(object, l3, n3);
    }

    public final void p(Object object, long l3, long l4) {
        this.a.putLong(object, l3, l4);
    }

    public final void q(Object object, long l3, Object object2) {
        this.a.putObject(object, l3, object2);
    }

    public boolean r() {
        Object object = this.a;
        if (object == null) {
            return false;
        }
        try {
            object = object.getClass();
            ((Class)object).getMethod("objectFieldOffset", Field.class);
            ((Class)object).getMethod("arrayBaseOffset", Class.class);
            ((Class)object).getMethod("arrayIndexScale", Class.class);
            Class<Long> clazz = Long.TYPE;
            ((Class)object).getMethod("getInt", Object.class, clazz);
            ((Class)object).getMethod("putInt", Object.class, clazz, Integer.TYPE);
            ((Class)object).getMethod("getLong", Object.class, clazz);
            ((Class)object).getMethod("putLong", Object.class, clazz, clazz);
            ((Class)object).getMethod("getObject", Object.class, clazz);
            ((Class)object).getMethod("putObject", Object.class, clazz, Object.class);
            return true;
        }
        catch (Throwable throwable) {
            s0.a(throwable);
            return false;
        }
    }

    public boolean s() {
        Object object = this.a;
        if (object == null) {
            return false;
        }
        try {
            object = object.getClass();
            ((Class)object).getMethod("objectFieldOffset", Field.class);
            ((Class)object).getMethod("getLong", Object.class, Long.TYPE);
            object = s0.b();
            return object != null;
        }
        catch (Throwable throwable) {
            s0.a(throwable);
            return false;
        }
    }
}
