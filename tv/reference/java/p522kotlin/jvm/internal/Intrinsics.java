package p522kotlin.jvm.internal;

import java.util.Arrays;
import p376m6.UninitializedPropertyAccessException;

/* JADX INFO: renamed from: kotlin.jvm.internal.p, reason: use source file name */
/* JADX INFO: compiled from: Intrinsics.java */
/* JADX INFO: loaded from: classes2.dex */
public class Intrinsics {

    /* JADX INFO: renamed from: kotlin.jvm.internal.p$a */
    /* JADX INFO: compiled from: Intrinsics.java */
    public static class a {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m19854a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: b */
    public static void m19855b(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) m19866m(new IllegalStateException(str + " must not be null")));
    }

    /* JADX INFO: renamed from: c */
    public static void m19856c(Object obj) {
        if (obj == null) {
            m19869p();
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m19857d(Object obj, String str) {
        if (obj == null) {
            m19870q(str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m19858e(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) m19866m(new NullPointerException(str + " must not be null")));
    }

    /* JADX INFO: renamed from: f */
    public static void m19859f(Object obj, String str) {
        if (obj == null) {
            m19872s(str);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m19860g(Object obj, String str) {
        if (obj == null) {
            m19871r(str);
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m19861h(int i9, int i10) {
        if (i9 < i10) {
            return -1;
        }
        return i9 == i10 ? 0 : 1;
    }

    /* JADX INFO: renamed from: i */
    public static int m19862i(long j9, long j10) {
        if (j9 < j10) {
            return -1;
        }
        return j9 == j10 ? 0 : 1;
    }

    /* JADX INFO: renamed from: j */
    public static String m19863j(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = Intrinsics.class.getName();
        int i9 = 0;
        while (!stackTrace[i9].getClassName().equals(name)) {
            i9++;
        }
        while (stackTrace[i9].getClassName().equals(name)) {
            i9++;
        }
        StackTraceElement stackTraceElement = stackTrace[i9];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    /* JADX INFO: renamed from: k */
    public static void m19864k() {
        m19873t();
    }

    /* JADX INFO: renamed from: l */
    public static void m19865l(int i9, String str) {
        m19873t();
    }

    /* JADX INFO: renamed from: m */
    public static <T extends Throwable> T m19866m(T t9) {
        return (T) m19867n(t9, Intrinsics.class.getName());
    }

    /* JADX INFO: renamed from: n */
    public static <T extends Throwable> T m19867n(T t9, String str) {
        StackTraceElement[] stackTrace = t9.getStackTrace();
        int length = stackTrace.length;
        int i9 = -1;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(stackTrace[i10].getClassName())) {
                i9 = i10;
            }
        }
        t9.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i9 + 1, length));
        return t9;
    }

    /* JADX INFO: renamed from: o */
    public static String m19868o(String str, Object obj) {
        return str + obj;
    }

    /* JADX INFO: renamed from: p */
    public static void m19869p() {
        throw ((NullPointerException) m19866m(new NullPointerException()));
    }

    /* JADX INFO: renamed from: q */
    public static void m19870q(String str) {
        throw ((NullPointerException) m19866m(new NullPointerException(str)));
    }

    /* JADX INFO: renamed from: r */
    public static void m19871r(String str) {
        throw ((IllegalArgumentException) m19866m(new IllegalArgumentException(m19863j(str))));
    }

    /* JADX INFO: renamed from: s */
    public static void m19872s(String str) {
        throw ((NullPointerException) m19866m(new NullPointerException(m19863j(str))));
    }

    /* JADX INFO: renamed from: t */
    public static void m19873t() {
        m19874u("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* JADX INFO: renamed from: u */
    public static void m19874u(String str) {
        throw new UnsupportedOperationException(str);
    }

    /* JADX INFO: renamed from: v */
    public static void m19875v(String str) {
        throw ((UninitializedPropertyAccessException) m19866m(new UninitializedPropertyAccessException(str)));
    }

    /* JADX INFO: renamed from: w */
    public static void m19876w(String str) {
        m19875v("lateinit property " + str + " has not been initialized");
    }
}
