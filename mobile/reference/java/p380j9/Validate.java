package p380j9;

/* JADX INFO: renamed from: j9.d, reason: use source file name */
/* JADX INFO: compiled from: Validate.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Validate {
    /* JADX INFO: renamed from: a */
    public static void m33211a(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m33212b(boolean z9) {
        if (z9) {
            throw new IllegalArgumentException("Must be false");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m33213c(boolean z9, String str) {
        if (z9) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m33214d(boolean z9) {
        if (!z9) {
            throw new IllegalArgumentException("Must be true");
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m33215e(boolean z9, String str) {
        if (!z9) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m33216f(Object[] objArr) {
        m33217g(objArr, "Array must not contain any null objects");
    }

    /* JADX INFO: renamed from: g */
    public static void m33217g(Object[] objArr, String str) {
        for (Object obj : objArr) {
            if (obj == null) {
                throw new IllegalArgumentException(str);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m33218h(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("String must not be empty");
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m33219i(String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m33220j(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Object must not be null");
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m33221k(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }
}
