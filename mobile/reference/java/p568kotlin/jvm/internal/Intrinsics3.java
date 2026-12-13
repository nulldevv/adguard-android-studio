package p568kotlin.jvm.internal;

import java.util.Arrays;
import p323e7.UninitializedPropertyAccessException;

/* JADX INFO: renamed from: kotlin.jvm.internal.p, reason: use source file name */
/* JADX INFO: compiled from: Intrinsics.java */
/* JADX INFO: loaded from: classes3.dex */
public class Intrinsics3 {

    /* JADX INFO: renamed from: kotlin.jvm.internal.p$a */
    /* JADX INFO: compiled from: Intrinsics.java */
    public static class a {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m34261a(Float f10, float f11) {
        return f10 != null && f10.floatValue() == f11;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m34262b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: c */
    public static void m34263c(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) m34274n(new IllegalStateException(str + " must not be null")));
    }

    /* JADX INFO: renamed from: d */
    public static void m34264d(Object obj) {
        if (obj == null) {
            m34277q();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m34265e(Object obj, String str) {
        if (obj == null) {
            m34278r(str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m34266f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) m34274n(new NullPointerException(str + " must not be null")));
    }

    /* JADX INFO: renamed from: g */
    public static void m34267g(Object obj, String str) {
        if (obj == null) {
            m34280t(str);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m34268h(Object obj, String str) {
        if (obj == null) {
            m34279s(str);
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m34269i(int i10, int i11) {
        if (i10 < i11) {
            return -1;
        }
        return i10 == i11 ? 0 : 1;
    }

    /* JADX INFO: renamed from: j */
    public static int m34270j(long j10, long j11) {
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }

    /* JADX INFO: renamed from: k */
    public static String m34271k(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = Intrinsics3.class.getName();
        int i10 = 0;
        while (!stackTrace[i10].getClassName().equals(name)) {
            i10++;
        }
        while (stackTrace[i10].getClassName().equals(name)) {
            i10++;
        }
        StackTraceElement stackTraceElement = stackTrace[i10];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    /* JADX INFO: renamed from: l */
    public static void m34272l() {
        m34281u();
    }

    /* JADX INFO: renamed from: m */
    public static void m34273m(int i10, String str) {
        m34281u();
    }

    /* JADX INFO: renamed from: n */
    public static <T extends Throwable> T m34274n(T t10) {
        return (T) m34275o(t10, Intrinsics3.class.getName());
    }

    /* JADX INFO: renamed from: o */
    public static <T extends Throwable> T m34275o(T t10, String str) {
        StackTraceElement[] stackTrace = t10.getStackTrace();
        int length = stackTrace.length;
        int i10 = -1;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(stackTrace[i11].getClassName())) {
                i10 = i11;
            }
        }
        t10.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i10 + 1, length));
        return t10;
    }

    /* JADX INFO: renamed from: p */
    public static String m34276p(String str, Object obj) {
        return str + obj;
    }

    /* JADX INFO: renamed from: q */
    public static void m34277q() {
        throw ((NullPointerException) m34274n(new NullPointerException()));
    }

    /* JADX INFO: renamed from: r */
    public static void m34278r(String str) {
        throw ((NullPointerException) m34274n(new NullPointerException(str)));
    }

    /* JADX INFO: renamed from: s */
    public static void m34279s(String str) {
        throw ((IllegalArgumentException) m34274n(new IllegalArgumentException(m34271k(str))));
    }

    /* JADX INFO: renamed from: t */
    public static void m34280t(String str) {
        throw ((NullPointerException) m34274n(new NullPointerException(m34271k(str))));
    }

    /* JADX INFO: renamed from: u */
    public static void m34281u() {
        m34282v("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* JADX INFO: renamed from: v */
    public static void m34282v(String str) {
        throw new UnsupportedOperationException(str);
    }

    /* JADX INFO: renamed from: w */
    public static void m34283w(String str) {
        throw ((UninitializedPropertyAccessException) m34274n(new UninitializedPropertyAccessException(str)));
    }

    /* JADX INFO: renamed from: x */
    public static void m34284x(String str) {
        m34283w("lateinit property " + str + " has not been initialized");
    }
}
