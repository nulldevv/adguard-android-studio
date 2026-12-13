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
/* JADX INFO: loaded from: classes3.dex */
public final class UnsafeUtil {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f26308a = m25730D();

    /* JADX INFO: renamed from: b */
    public static final Class<?> f26309b = Android.m25184b();

    /* JADX INFO: renamed from: c */
    public static final boolean f26310c = m25761o(Long.TYPE);

    /* JADX INFO: renamed from: d */
    public static final boolean f26311d = m25761o(Integer.TYPE);

    /* JADX INFO: renamed from: e */
    public static final e f26312e = m25728B();

    /* JADX INFO: renamed from: f */
    public static final boolean f26313f = m25746T();

    /* JADX INFO: renamed from: g */
    public static final boolean f26314g = m25745S();

    /* JADX INFO: renamed from: h */
    public static final long f26315h;

    /* JADX INFO: renamed from: i */
    public static final long f26316i;

    /* JADX INFO: renamed from: j */
    public static final long f26317j;

    /* JADX INFO: renamed from: k */
    public static final long f26318k;

    /* JADX INFO: renamed from: l */
    public static final long f26319l;

    /* JADX INFO: renamed from: m */
    public static final long f26320m;

    /* JADX INFO: renamed from: n */
    public static final long f26321n;

    /* JADX INFO: renamed from: o */
    public static final long f26322o;

    /* JADX INFO: renamed from: p */
    public static final long f26323p;

    /* JADX INFO: renamed from: q */
    public static final long f26324q;

    /* JADX INFO: renamed from: r */
    public static final long f26325r;

    /* JADX INFO: renamed from: s */
    public static final long f26326s;

    /* JADX INFO: renamed from: t */
    public static final long f26327t;

    /* JADX INFO: renamed from: u */
    public static final long f26328u;

    /* JADX INFO: renamed from: v */
    public static final int f26329v;

    /* JADX INFO: renamed from: w */
    public static final boolean f26330w;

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
        public boolean mo25774c(Object obj, long j10) {
            return UnsafeUtil.f26330w ? UnsafeUtil.m25765s(obj, j10) : UnsafeUtil.m25766t(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: d */
        public byte mo25775d(Object obj, long j10) {
            return UnsafeUtil.f26330w ? UnsafeUtil.m25768v(obj, j10) : UnsafeUtil.m25769w(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: e */
        public double mo25776e(Object obj, long j10) {
            return Double.longBitsToDouble(m25787h(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: f */
        public float mo25777f(Object obj, long j10) {
            return Float.intBitsToFloat(m25786g(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: k */
        public void mo25778k(Object obj, long j10, boolean z9) {
            if (UnsafeUtil.f26330w) {
                UnsafeUtil.m25735I(obj, j10, z9);
            } else {
                UnsafeUtil.m25736J(obj, j10, z9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: l */
        public void mo25779l(Object obj, long j10, byte b10) {
            if (UnsafeUtil.f26330w) {
                UnsafeUtil.m25738L(obj, j10, b10);
            } else {
                UnsafeUtil.m25739M(obj, j10, b10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: m */
        public void mo25780m(Object obj, long j10, double d10) {
            m25791p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: n */
        public void mo25781n(Object obj, long j10, float f10) {
            m25790o(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: s */
        public boolean mo25782s() {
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
        public boolean mo25774c(Object obj, long j10) {
            return UnsafeUtil.f26330w ? UnsafeUtil.m25765s(obj, j10) : UnsafeUtil.m25766t(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: d */
        public byte mo25775d(Object obj, long j10) {
            return UnsafeUtil.f26330w ? UnsafeUtil.m25768v(obj, j10) : UnsafeUtil.m25769w(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: e */
        public double mo25776e(Object obj, long j10) {
            return Double.longBitsToDouble(m25787h(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: f */
        public float mo25777f(Object obj, long j10) {
            return Float.intBitsToFloat(m25786g(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: k */
        public void mo25778k(Object obj, long j10, boolean z9) {
            if (UnsafeUtil.f26330w) {
                UnsafeUtil.m25735I(obj, j10, z9);
            } else {
                UnsafeUtil.m25736J(obj, j10, z9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: l */
        public void mo25779l(Object obj, long j10, byte b10) {
            if (UnsafeUtil.f26330w) {
                UnsafeUtil.m25738L(obj, j10, b10);
            } else {
                UnsafeUtil.m25739M(obj, j10, b10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: m */
        public void mo25780m(Object obj, long j10, double d10) {
            m25791p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: n */
        public void mo25781n(Object obj, long j10, float f10) {
            m25790o(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: s */
        public boolean mo25782s() {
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
        public boolean mo25774c(Object obj, long j10) {
            return this.f26331a.getBoolean(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: d */
        public byte mo25775d(Object obj, long j10) {
            return this.f26331a.getByte(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: e */
        public double mo25776e(Object obj, long j10) {
            return this.f26331a.getDouble(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: f */
        public float mo25777f(Object obj, long j10) {
            return this.f26331a.getFloat(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: k */
        public void mo25778k(Object obj, long j10, boolean z9) {
            this.f26331a.putBoolean(obj, j10, z9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: l */
        public void mo25779l(Object obj, long j10, byte b10) {
            this.f26331a.putByte(obj, j10, b10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: m */
        public void mo25780m(Object obj, long j10, double d10) {
            this.f26331a.putDouble(obj, j10, d10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: n */
        public void mo25781n(Object obj, long j10, float f10) {
            this.f26331a.putFloat(obj, j10, f10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: r */
        public boolean mo25783r() {
            if (!super.mo25783r()) {
                return false;
            }
            try {
                Class<?> cls = this.f26331a.getClass();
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
                UnsafeUtil.m25733G(th);
                return false;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.UnsafeUtil.e
        /* JADX INFO: renamed from: s */
        public boolean mo25782s() {
            if (!super.mo25782s()) {
                return false;
            }
            try {
                Class<?> cls = this.f26331a.getClass();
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
                UnsafeUtil.m25733G(th);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.s0$e */
    /* JADX INFO: compiled from: UnsafeUtil.java */
    public static abstract class e {

        /* JADX INFO: renamed from: a */
        public Unsafe f26331a;

        public e(Unsafe unsafe) {
            this.f26331a = unsafe;
        }

        /* JADX INFO: renamed from: a */
        public final int m25784a(Class<?> cls) {
            return this.f26331a.arrayBaseOffset(cls);
        }

        /* JADX INFO: renamed from: b */
        public final int m25785b(Class<?> cls) {
            return this.f26331a.arrayIndexScale(cls);
        }

        /* JADX INFO: renamed from: c */
        public abstract boolean mo25774c(Object obj, long j10);

        /* JADX INFO: renamed from: d */
        public abstract byte mo25775d(Object obj, long j10);

        /* JADX INFO: renamed from: e */
        public abstract double mo25776e(Object obj, long j10);

        /* JADX INFO: renamed from: f */
        public abstract float mo25777f(Object obj, long j10);

        /* JADX INFO: renamed from: g */
        public final int m25786g(Object obj, long j10) {
            return this.f26331a.getInt(obj, j10);
        }

        /* JADX INFO: renamed from: h */
        public final long m25787h(Object obj, long j10) {
            return this.f26331a.getLong(obj, j10);
        }

        /* JADX INFO: renamed from: i */
        public final Object m25788i(Object obj, long j10) {
            return this.f26331a.getObject(obj, j10);
        }

        /* JADX INFO: renamed from: j */
        public final long m25789j(Field field) {
            return this.f26331a.objectFieldOffset(field);
        }

        /* JADX INFO: renamed from: k */
        public abstract void mo25778k(Object obj, long j10, boolean z9);

        /* JADX INFO: renamed from: l */
        public abstract void mo25779l(Object obj, long j10, byte b10);

        /* JADX INFO: renamed from: m */
        public abstract void mo25780m(Object obj, long j10, double d10);

        /* JADX INFO: renamed from: n */
        public abstract void mo25781n(Object obj, long j10, float f10);

        /* JADX INFO: renamed from: o */
        public final void m25790o(Object obj, long j10, int i10) {
            this.f26331a.putInt(obj, j10, i10);
        }

        /* JADX INFO: renamed from: p */
        public final void m25791p(Object obj, long j10, long j11) {
            this.f26331a.putLong(obj, j10, j11);
        }

        /* JADX INFO: renamed from: q */
        public final void m25792q(Object obj, long j10, Object obj2) {
            this.f26331a.putObject(obj, j10, obj2);
        }

        /* JADX INFO: renamed from: r */
        public boolean mo25783r() {
            Unsafe unsafe = this.f26331a;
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
                UnsafeUtil.m25733G(th);
                return false;
            }
        }

        /* JADX INFO: renamed from: s */
        public boolean mo25782s() {
            Unsafe unsafe = this.f26331a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return UnsafeUtil.m25760n() != null;
            } catch (Throwable th) {
                UnsafeUtil.m25733G(th);
                return false;
            }
        }
    }

    static {
        long jM25758l = m25758l(byte[].class);
        f26315h = jM25758l;
        f26316i = m25758l(boolean[].class);
        f26317j = m25759m(boolean[].class);
        f26318k = m25758l(int[].class);
        f26319l = m25759m(int[].class);
        f26320m = m25758l(long[].class);
        f26321n = m25759m(long[].class);
        f26322o = m25758l(float[].class);
        f26323p = m25759m(float[].class);
        f26324q = m25758l(double[].class);
        f26325r = m25759m(double[].class);
        f26326s = m25758l(Object[].class);
        f26327t = m25759m(Object[].class);
        f26328u = m25763q(m25760n());
        f26329v = (int) (jM25758l & 7);
        f26330w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: A */
    public static long m25727A(Object obj, long j10) {
        return f26312e.m25787h(obj, j10);
    }

    /* JADX INFO: renamed from: B */
    public static e m25728B() {
        Unsafe unsafe = f26308a;
        if (unsafe == null) {
            return null;
        }
        if (!Android.m25185c()) {
            return new d(unsafe);
        }
        if (f26310c) {
            return new c(unsafe);
        }
        if (f26311d) {
            return new b(unsafe);
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public static Object m25729C(Object obj, long j10) {
        return f26312e.m25788i(obj, j10);
    }

    /* JADX INFO: renamed from: D */
    public static Unsafe m25730D() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public static boolean m25731E() {
        return f26314g;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m25732F() {
        return f26313f;
    }

    /* JADX INFO: renamed from: G */
    public static void m25733G(Throwable th) {
        Logger.getLogger(UnsafeUtil.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: renamed from: H */
    public static void m25734H(Object obj, long j10, boolean z9) {
        f26312e.mo25778k(obj, j10, z9);
    }

    /* JADX INFO: renamed from: I */
    public static void m25735I(Object obj, long j10, boolean z9) {
        m25738L(obj, j10, z9 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: J */
    public static void m25736J(Object obj, long j10, boolean z9) {
        m25739M(obj, j10, z9 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: K */
    public static void m25737K(byte[] bArr, long j10, byte b10) {
        f26312e.mo25779l(bArr, f26315h + j10, b10);
    }

    /* JADX INFO: renamed from: L */
    public static void m25738L(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iM25772z = m25772z(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        m25742P(obj, j11, ((255 & b10) << i10) | (iM25772z & (~(255 << i10))));
    }

    /* JADX INFO: renamed from: M */
    public static void m25739M(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        m25742P(obj, j11, ((255 & b10) << i10) | (m25772z(obj, j11) & (~(255 << i10))));
    }

    /* JADX INFO: renamed from: N */
    public static void m25740N(Object obj, long j10, double d10) {
        f26312e.mo25780m(obj, j10, d10);
    }

    /* JADX INFO: renamed from: O */
    public static void m25741O(Object obj, long j10, float f10) {
        f26312e.mo25781n(obj, j10, f10);
    }

    /* JADX INFO: renamed from: P */
    public static void m25742P(Object obj, long j10, int i10) {
        f26312e.m25790o(obj, j10, i10);
    }

    /* JADX INFO: renamed from: Q */
    public static void m25743Q(Object obj, long j10, long j11) {
        f26312e.m25791p(obj, j10, j11);
    }

    /* JADX INFO: renamed from: R */
    public static void m25744R(Object obj, long j10, Object obj2) {
        f26312e.m25792q(obj, j10, obj2);
    }

    /* JADX INFO: renamed from: S */
    public static boolean m25745S() {
        e eVar = f26312e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo25783r();
    }

    /* JADX INFO: renamed from: T */
    public static boolean m25746T() {
        e eVar = f26312e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo25782s();
    }

    /* JADX INFO: renamed from: k */
    public static <T> T m25757k(Class<T> cls) {
        try {
            return (T) f26308a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m25758l(Class<?> cls) {
        if (f26314g) {
            return f26312e.m25784a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public static int m25759m(Class<?> cls) {
        if (f26314g) {
            return f26312e.m25785b(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public static Field m25760n() {
        Field fieldM25762p;
        if (Android.m25185c() && (fieldM25762p = m25762p(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM25762p;
        }
        Field fieldM25762p2 = m25762p(Buffer.class, "address");
        if (fieldM25762p2 == null || fieldM25762p2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM25762p2;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m25761o(Class<?> cls) {
        if (!Android.m25185c()) {
            return false;
        }
        try {
            Class<?> cls2 = f26309b;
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
    public static Field m25762p(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public static long m25763q(Field field) {
        e eVar;
        if (field == null || (eVar = f26312e) == null) {
            return -1L;
        }
        return eVar.m25789j(field);
    }

    /* JADX INFO: renamed from: r */
    public static boolean m25764r(Object obj, long j10) {
        return f26312e.mo25774c(obj, j10);
    }

    /* JADX INFO: renamed from: s */
    public static boolean m25765s(Object obj, long j10) {
        return m25768v(obj, j10) != 0;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m25766t(Object obj, long j10) {
        return m25769w(obj, j10) != 0;
    }

    /* JADX INFO: renamed from: u */
    public static byte m25767u(byte[] bArr, long j10) {
        return f26312e.mo25775d(bArr, f26315h + j10);
    }

    /* JADX INFO: renamed from: v */
    public static byte m25768v(Object obj, long j10) {
        return (byte) ((m25772z(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: w */
    public static byte m25769w(Object obj, long j10) {
        return (byte) ((m25772z(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: x */
    public static double m25770x(Object obj, long j10) {
        return f26312e.mo25776e(obj, j10);
    }

    /* JADX INFO: renamed from: y */
    public static float m25771y(Object obj, long j10) {
        return f26312e.mo25777f(obj, j10);
    }

    /* JADX INFO: renamed from: z */
    public static int m25772z(Object obj, long j10) {
        return f26312e.m25786g(obj, j10);
    }
}
