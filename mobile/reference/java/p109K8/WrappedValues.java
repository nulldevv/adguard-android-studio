package p109K8;

/* JADX INFO: renamed from: K8.h, reason: use source file name */
/* JADX INFO: compiled from: WrappedValues.java */
/* JADX INFO: loaded from: classes3.dex */
public class WrappedValues {

    /* JADX INFO: renamed from: a */
    public static final Object f6175a = new a();

    /* JADX INFO: renamed from: b */
    public static volatile boolean f6176b = false;

    /* JADX INFO: renamed from: K8.h$a */
    /* JADX INFO: compiled from: WrappedValues.java */
    public static class a {
        public String toString() {
            return "NULL_VALUE";
        }
    }

    /* JADX INFO: renamed from: K8.h$b */
    /* JADX INFO: compiled from: WrappedValues.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Throwable f6177a;

        public /* synthetic */ b(Throwable th, a aVar) {
            this(th);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m7274a(int i10) {
            String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 1 ? 3 : 2];
            if (i10 != 1) {
                objArr[0] = "throwable";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
            }
            if (i10 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
            } else {
                objArr[1] = "getThrowable";
            }
            if (i10 != 1) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        /* JADX INFO: renamed from: b */
        public Throwable m7275b() {
            Throwable th = this.f6177a;
            if (th == null) {
                m7274a(1);
            }
            return th;
        }

        public String toString() {
            return this.f6177a.toString();
        }

        public b(Throwable th) {
            if (th == null) {
                m7274a(0);
            }
            this.f6177a = th;
        }
    }

    /* JADX INFO: renamed from: K8.h$c */
    /* JADX INFO: compiled from: WrappedValues.java */
    public static class c extends RuntimeException {
        public c(Throwable th) {
            super("Rethrow stored exception", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7268a(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
        } else if (i10 != 3) {
            objArr[0] = "value";
        } else {
            objArr[0] = "throwable";
        }
        if (i10 == 1 || i10 == 2) {
            objArr[1] = "escapeNull";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
        }
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3) {
                objArr[2] = "escapeThrowable";
            } else if (i10 != 4) {
                objArr[2] = "unescapeNull";
            } else {
                objArr[2] = "unescapeExceptionOrNull";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static <V> Object m7269b(V v10) {
        if (v10 == null && (v10 = (V) f6175a) == null) {
            m7268a(1);
        }
        return v10;
    }

    /* JADX INFO: renamed from: c */
    public static Object m7270c(Throwable th) {
        if (th == null) {
            m7268a(3);
        }
        return new b(th, null);
    }

    /* JADX INFO: renamed from: d */
    public static <V> V m7271d(Object obj) {
        if (obj == null) {
            m7268a(4);
        }
        return (V) m7272e(m7273f(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static <V> V m7272e(Object obj) {
        if (obj == 0) {
            m7268a(0);
        }
        if (obj == f6175a) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static <V> V m7273f(Object obj) {
        if (!(obj instanceof b)) {
            return obj;
        }
        Throwable thM7275b = ((b) obj).m7275b();
        if (f6176b && exceptionUtils.m7245a(thM7275b)) {
            throw new c(thM7275b);
        }
        throw exceptionUtils.m7246b(thM7275b);
    }
}
