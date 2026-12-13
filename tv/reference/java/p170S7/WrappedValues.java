package p170S7;

/* JADX INFO: renamed from: S7.h, reason: use source file name */
/* JADX INFO: compiled from: WrappedValues.java */
/* JADX INFO: loaded from: classes3.dex */
public class WrappedValues {

    /* JADX INFO: renamed from: a */
    public static final Object f5384a = new a();

    /* JADX INFO: renamed from: b */
    public static volatile boolean f5385b = false;

    /* JADX INFO: renamed from: S7.h$a */
    /* JADX INFO: compiled from: WrappedValues.java */
    public static class a {
        public String toString() {
            return "NULL_VALUE";
        }
    }

    /* JADX INFO: renamed from: S7.h$b */
    /* JADX INFO: compiled from: WrappedValues.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Throwable f5386a;

        public /* synthetic */ b(Throwable th, a aVar) {
            this(th);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m6200a(int i9) {
            String str = i9 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i9 != 1 ? 3 : 2];
            if (i9 != 1) {
                objArr[0] = "throwable";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
            }
            if (i9 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
            } else {
                objArr[1] = "getThrowable";
            }
            if (i9 != 1) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i9 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        /* JADX INFO: renamed from: b */
        public Throwable m6201b() {
            Throwable th = this.f5386a;
            if (th == null) {
                m6200a(1);
            }
            return th;
        }

        public String toString() {
            return this.f5386a.toString();
        }

        public b(Throwable th) {
            if (th == null) {
                m6200a(0);
            }
            this.f5386a = th;
        }
    }

    /* JADX INFO: renamed from: S7.h$c */
    /* JADX INFO: compiled from: WrappedValues.java */
    public static class c extends RuntimeException {
        public c(Throwable th) {
            super("Rethrow stored exception", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m6194a(int i9) {
        String str = (i9 == 1 || i9 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 1 || i9 == 2) ? 2 : 3];
        if (i9 == 1 || i9 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
        } else if (i9 != 3) {
            objArr[0] = "value";
        } else {
            objArr[0] = "throwable";
        }
        if (i9 == 1 || i9 == 2) {
            objArr[1] = "escapeNull";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
        }
        if (i9 != 1 && i9 != 2) {
            if (i9 == 3) {
                objArr[2] = "escapeThrowable";
            } else if (i9 != 4) {
                objArr[2] = "unescapeNull";
            } else {
                objArr[2] = "unescapeExceptionOrNull";
            }
        }
        String str2 = String.format(str, objArr);
        if (i9 != 1 && i9 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static <V> Object m6195b(V v9) {
        if (v9 == null && (v9 = (V) f5384a) == null) {
            m6194a(1);
        }
        return v9;
    }

    /* JADX INFO: renamed from: c */
    public static Object m6196c(Throwable th) {
        if (th == null) {
            m6194a(3);
        }
        return new b(th, null);
    }

    /* JADX INFO: renamed from: d */
    public static <V> V m6197d(Object obj) {
        if (obj == null) {
            m6194a(4);
        }
        return (V) m6198e(m6199f(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static <V> V m6198e(Object obj) {
        if (obj == 0) {
            m6194a(0);
        }
        if (obj == f5384a) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static <V> V m6199f(Object obj) {
        if (!(obj instanceof b)) {
            return obj;
        }
        Throwable thM6201b = ((b) obj).m6201b();
        if (f5385b && exceptionUtils.m6171a(thM6201b)) {
            throw new c(thM6201b);
        }
        throw exceptionUtils.m6172b(thM6201b);
    }
}
