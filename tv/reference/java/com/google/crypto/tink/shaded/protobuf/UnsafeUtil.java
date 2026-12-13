package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s0, reason: use source file name */
/* JADX INFO: compiled from: UnsafeUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class UnsafeUtil {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f11921a = m13751D();

    /* JADX INFO: renamed from: b */
    public static final Class<?> f11922b = Android.m13205b();

    /* JADX INFO: renamed from: c */
    public static final boolean f11923c = m13782o(Long.TYPE);

    /* JADX INFO: renamed from: d */
    public static final boolean f11924d = m13782o(Integer.TYPE);

    /* JADX INFO: renamed from: e */
    public static final e f11925e = m13749B();

    /* JADX INFO: renamed from: f */
    public static final boolean f11926f = m13767T();

    /* JADX INFO: renamed from: g */
    public static final boolean f11927g = m13766S();

    /* JADX INFO: renamed from: h */
    public static final long f11928h;

    /* JADX INFO: renamed from: i */
    public static final long f11929i;

    /* JADX INFO: renamed from: j */
    public static final long f11930j;

    /* JADX INFO: renamed from: k */
    public static final long f11931k;

    /* JADX INFO: renamed from: l */
    public static final long f11932l;

    /* JADX INFO: renamed from: m */
    public static final long f11933m;

    /* JADX INFO: renamed from: n */
    public static final long f11934n;

    /* JADX INFO: renamed from: o */
    public static final long f11935o;

    /* JADX INFO: renamed from: p */
    public static final long f11936p;

    /* JADX INFO: renamed from: q */
    public static final long f11937q;

    /* JADX INFO: renamed from: r */
    public static final long f11938r;

    /* JADX INFO: renamed from: s */
    public static final long f11939s;

    /* JADX INFO: renamed from: t */
    public static final long f11940t;

    /* JADX INFO: renamed from: u */
    public static final long f11941u;

    /* JADX INFO: renamed from: v */
    public static final int f11942v;

    /* JADX INFO: renamed from: w */
    public static final boolean f11943w;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s0$a */
    /* JADX INFO: compiled from: UnsafeUtil.java */
    public class a implements PrivilegedExceptionAction<Unsafe> {
        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s0$b */
    /* JADX INFO: compiled from: UnsafeUtil.java */
    public static final class b extends e {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: c */
        public boolean mo13795c(Object obj, long j9) {
            return UnsafeUtil.f11943w ? UnsafeUtil.m13786s(obj, j9) : UnsafeUtil.m13787t(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: d */
        public byte mo13796d(Object obj, long j9) {
            return UnsafeUtil.f11943w ? UnsafeUtil.m13789v(obj, j9) : UnsafeUtil.m13790w(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: e */
        public double mo13797e(Object obj, long j9) {
            return Double.longBitsToDouble(m13808h(obj, j9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: f */
        public float mo13798f(Object obj, long j9) {
            return Float.intBitsToFloat(m13807g(obj, j9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: k */
        public void mo13799k(Object obj, long j9, boolean z9) {
            if (UnsafeUtil.f11943w) {
                UnsafeUtil.m13756I(obj, j9, z9);
            } else {
                UnsafeUtil.m13757J(obj, j9, z9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: l */
        public void mo13800l(Object obj, long j9, byte b9) {
            if (UnsafeUtil.f11943w) {
                UnsafeUtil.m13759L(obj, j9, b9);
            } else {
                UnsafeUtil.m13760M(obj, j9, b9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: m */
        public void mo13801m(Object obj, long j9, double d9) {
            m13812p(obj, j9, Double.doubleToLongBits(d9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: n */
        public void mo13802n(Object obj, long j9, float f9) {
            m13811o(obj, j9, Float.floatToIntBits(f9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: s */
        public boolean mo13803s() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s0$c */
    /* JADX INFO: compiled from: UnsafeUtil.java */
    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: c */
        public boolean mo13795c(Object obj, long j9) {
            return UnsafeUtil.f11943w ? UnsafeUtil.m13786s(obj, j9) : UnsafeUtil.m13787t(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: d */
        public byte mo13796d(Object obj, long j9) {
            return UnsafeUtil.f11943w ? UnsafeUtil.m13789v(obj, j9) : UnsafeUtil.m13790w(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: e */
        public double mo13797e(Object obj, long j9) {
            return Double.longBitsToDouble(m13808h(obj, j9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: f */
        public float mo13798f(Object obj, long j9) {
            return Float.intBitsToFloat(m13807g(obj, j9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: k */
        public void mo13799k(Object obj, long j9, boolean z9) {
            if (UnsafeUtil.f11943w) {
                UnsafeUtil.m13756I(obj, j9, z9);
            } else {
                UnsafeUtil.m13757J(obj, j9, z9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: l */
        public void mo13800l(Object obj, long j9, byte b9) {
            if (UnsafeUtil.f11943w) {
                UnsafeUtil.m13759L(obj, j9, b9);
            } else {
                UnsafeUtil.m13760M(obj, j9, b9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: m */
        public void mo13801m(Object obj, long j9, double d9) {
            m13812p(obj, j9, Double.doubleToLongBits(d9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: n */
        public void mo13802n(Object obj, long j9, float f9) {
            m13811o(obj, j9, Float.floatToIntBits(f9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: s */
        public boolean mo13803s() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s0$d */
    /* JADX INFO: compiled from: UnsafeUtil.java */
    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: c */
        public boolean mo13795c(Object obj, long j9) {
            return this.f11944a.getBoolean(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: d */
        public byte mo13796d(Object obj, long j9) {
            return this.f11944a.getByte(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: e */
        public double mo13797e(Object obj, long j9) {
            return this.f11944a.getDouble(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: f */
        public float mo13798f(Object obj, long j9) {
            return this.f11944a.getFloat(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: k */
        public void mo13799k(Object obj, long j9, boolean z9) {
            this.f11944a.putBoolean(obj, j9, z9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: l */
        public void mo13800l(Object obj, long j9, byte b9) {
            this.f11944a.putByte(obj, j9, b9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: m */
        public void mo13801m(Object obj, long j9, double d9) {
            this.f11944a.putDouble(obj, j9, d9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: n */
        public void mo13802n(Object obj, long j9, float f9) {
            this.f11944a.putFloat(obj, j9, f9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: r */
        public boolean mo13804r() {
            if (!super.mo13804r()) {
                return false;
            }
            try {
                Class<?> cls = this.f11944a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                UnsafeUtil.m13754G(th);
                return false;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: s */
        public boolean mo13803s() {
            if (!super.mo13803s()) {
                return false;
            }
            try {
                Class<?> cls = this.f11944a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th) {
                UnsafeUtil.m13754G(th);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s0$e */
    /* JADX INFO: compiled from: UnsafeUtil.java */
    public static abstract class e {

        /* JADX INFO: renamed from: a */
        public Unsafe f11944a;

        public e(Unsafe unsafe) {
            this.f11944a = unsafe;
        }

        /* JADX INFO: renamed from: a */
        public final int m13805a(Class<?> cls) {
            return this.f11944a.arrayBaseOffset(cls);
        }

        /* JADX INFO: renamed from: b */
        public final int m13806b(Class<?> cls) {
            return this.f11944a.arrayIndexScale(cls);
        }

        /* JADX INFO: renamed from: c */
        public abstract boolean mo13795c(Object obj, long j9);

        /* JADX INFO: renamed from: d */
        public abstract byte mo13796d(Object obj, long j9);

        /* JADX INFO: renamed from: e */
        public abstract double mo13797e(Object obj, long j9);

        /* JADX INFO: renamed from: f */
        public abstract float mo13798f(Object obj, long j9);

        /* JADX INFO: renamed from: g */
        public final int m13807g(Object obj, long j9) {
            return this.f11944a.getInt(obj, j9);
        }

        /* JADX INFO: renamed from: h */
        public final long m13808h(Object obj, long j9) {
            return this.f11944a.getLong(obj, j9);
        }

        /* JADX INFO: renamed from: i */
        public final Object m13809i(Object obj, long j9) {
            return this.f11944a.getObject(obj, j9);
        }

        /* JADX INFO: renamed from: j */
        public final long m13810j(Field field) {
            return this.f11944a.objectFieldOffset(field);
        }

        /* JADX INFO: renamed from: k */
        public abstract void mo13799k(Object obj, long j9, boolean z9);

        /* JADX INFO: renamed from: l */
        public abstract void mo13800l(Object obj, long j9, byte b9);

        /* JADX INFO: renamed from: m */
        public abstract void mo13801m(Object obj, long j9, double d9);

        /* JADX INFO: renamed from: n */
        public abstract void mo13802n(Object obj, long j9, float f9);

        /* JADX INFO: renamed from: o */
        public final void m13811o(Object obj, long j9, int i9) {
            this.f11944a.putInt(obj, j9, i9);
        }

        /* JADX INFO: renamed from: p */
        public final void m13812p(Object obj, long j9, long j10) {
            this.f11944a.putLong(obj, j9, j10);
        }

        /* JADX INFO: renamed from: q */
        public final void m13813q(Object obj, long j9, Object obj2) {
            this.f11944a.putObject(obj, j9, obj2);
        }

        /* JADX INFO: renamed from: r */
        public boolean mo13804r() {
            Unsafe unsafe = this.f11944a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                UnsafeUtil.m13754G(th);
                return false;
            }
        }

        /* JADX INFO: renamed from: s */
        public boolean mo13803s() {
            Unsafe unsafe = this.f11944a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return UnsafeUtil.m13781n() != null;
            } catch (Throwable th) {
                UnsafeUtil.m13754G(th);
                return false;
            }
        }
    }

    static {
        long jM13779l = m13779l(byte[].class);
        f11928h = jM13779l;
        f11929i = m13779l(boolean[].class);
        f11930j = m13780m(boolean[].class);
        f11931k = m13779l(int[].class);
        f11932l = m13780m(int[].class);
        f11933m = m13779l(long[].class);
        f11934n = m13780m(long[].class);
        f11935o = m13779l(float[].class);
        f11936p = m13780m(float[].class);
        f11937q = m13779l(double[].class);
        f11938r = m13780m(double[].class);
        f11939s = m13779l(Object[].class);
        f11940t = m13780m(Object[].class);
        f11941u = m13784q(m13781n());
        f11942v = (int) (jM13779l & 7);
        f11943w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: A */
    public static long m13748A(Object obj, long j9) {
        return f11925e.m13808h(obj, j9);
    }

    /* JADX INFO: renamed from: B */
    public static e m13749B() {
        Unsafe unsafe = f11921a;
        if (unsafe == null) {
            return null;
        }
        if (!Android.m13206c()) {
            return new d(unsafe);
        }
        if (f11923c) {
            return new c(unsafe);
        }
        if (f11924d) {
            return new b(unsafe);
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public static Object m13750C(Object obj, long j9) {
        return f11925e.m13809i(obj, j9);
    }

    /* JADX INFO: renamed from: D */
    public static Unsafe m13751D() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public static boolean m13752E() {
        return f11927g;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m13753F() {
        return f11926f;
    }

    /* JADX INFO: renamed from: G */
    public static void m13754G(Throwable th) {
        Logger.getLogger(UnsafeUtil.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: renamed from: H */
    public static void m13755H(Object obj, long j9, boolean z9) {
        f11925e.mo13799k(obj, j9, z9);
    }

    /* JADX INFO: renamed from: I */
    public static void m13756I(Object obj, long j9, boolean z9) {
        m13759L(obj, j9, z9 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: J */
    public static void m13757J(Object obj, long j9, boolean z9) {
        m13760M(obj, j9, z9 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: K */
    public static void m13758K(byte[] bArr, long j9, byte b9) {
        f11925e.mo13800l(bArr, f11928h + j9, b9);
    }

    /* JADX INFO: renamed from: L */
    public static void m13759L(Object obj, long j9, byte b9) {
        long j10 = (-4) & j9;
        int iM13793z = m13793z(obj, j10);
        int i9 = ((~((int) j9)) & 3) << 3;
        m13763P(obj, j10, ((255 & b9) << i9) | (iM13793z & (~(255 << i9))));
    }

    /* JADX INFO: renamed from: M */
    public static void m13760M(Object obj, long j9, byte b9) {
        long j10 = (-4) & j9;
        int i9 = (((int) j9) & 3) << 3;
        m13763P(obj, j10, ((255 & b9) << i9) | (m13793z(obj, j10) & (~(255 << i9))));
    }

    /* JADX INFO: renamed from: N */
    public static void m13761N(Object obj, long j9, double d9) {
        f11925e.mo13801m(obj, j9, d9);
    }

    /* JADX INFO: renamed from: O */
    public static void m13762O(Object obj, long j9, float f9) {
        f11925e.mo13802n(obj, j9, f9);
    }

    /* JADX INFO: renamed from: P */
    public static void m13763P(Object obj, long j9, int i9) {
        f11925e.m13811o(obj, j9, i9);
    }

    /* JADX INFO: renamed from: Q */
    public static void m13764Q(Object obj, long j9, long j10) {
        f11925e.m13812p(obj, j9, j10);
    }

    /* JADX INFO: renamed from: R */
    public static void m13765R(Object obj, long j9, Object obj2) {
        f11925e.m13813q(obj, j9, obj2);
    }

    /* JADX INFO: renamed from: S */
    public static boolean m13766S() {
        e eVar = f11925e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo13804r();
    }

    /* JADX INFO: renamed from: T */
    public static boolean m13767T() {
        e eVar = f11925e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo13803s();
    }

    /* JADX INFO: renamed from: k */
    public static <T> T m13778k(Class<T> cls) {
        try {
            return (T) f11921a.allocateInstance(cls);
        } catch (InstantiationException e9) {
            throw new IllegalStateException(e9);
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m13779l(Class<?> cls) {
        if (f11927g) {
            return f11925e.m13805a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public static int m13780m(Class<?> cls) {
        if (f11927g) {
            return f11925e.m13806b(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public static Field m13781n() {
        Field fieldM13783p;
        if (Android.m13206c() && (fieldM13783p = m13783p(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM13783p;
        }
        Field fieldM13783p2 = m13783p(Buffer.class, "address");
        if (fieldM13783p2 == null || fieldM13783p2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM13783p2;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m13782o(Class<?> cls) {
        if (!Android.m13206c()) {
            return false;
        }
        try {
            Class<?> cls2 = f11922b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public static Field m13783p(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public static long m13784q(Field field) {
        e eVar;
        if (field == null || (eVar = f11925e) == null) {
            return -1L;
        }
        return eVar.m13810j(field);
    }

    /* JADX INFO: renamed from: r */
    public static boolean m13785r(Object obj, long j9) {
        return f11925e.mo13795c(obj, j9);
    }

    /* JADX INFO: renamed from: s */
    public static boolean m13786s(Object obj, long j9) {
        return m13789v(obj, j9) != 0;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m13787t(Object obj, long j9) {
        return m13790w(obj, j9) != 0;
    }

    /* JADX INFO: renamed from: u */
    public static byte m13788u(byte[] bArr, long j9) {
        return f11925e.mo13796d(bArr, f11928h + j9);
    }

    /* JADX INFO: renamed from: v */
    public static byte m13789v(Object obj, long j9) {
        return (byte) ((m13793z(obj, (-4) & j9) >>> ((int) (((~j9) & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: w */
    public static byte m13790w(Object obj, long j9) {
        return (byte) ((m13793z(obj, (-4) & j9) >>> ((int) ((j9 & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: x */
    public static double m13791x(Object obj, long j9) {
        return f11925e.mo13797e(obj, j9);
    }

    /* JADX INFO: renamed from: y */
    public static float m13792y(Object obj, long j9) {
        return f11925e.mo13798f(obj, j9);
    }

    /* JADX INFO: renamed from: z */
    public static int m13793z(Object obj, long j9) {
        return f11925e.m13807g(obj, j9);
    }
}
