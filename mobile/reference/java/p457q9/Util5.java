package p457q9;

import java.io.PrintStream;

/* JADX INFO: renamed from: q9.l, reason: use source file name */
/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Util5 {

    /* JADX INFO: renamed from: a */
    public static b f39500a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f39501b = false;

    /* JADX INFO: renamed from: q9.l$b */
    /* JADX INFO: compiled from: Util.java */
    public static final class b extends SecurityManager {
        public b() {
        }

        @Override // java.lang.SecurityManager
        public Class<?>[] getClassContext() {
            return super.getClassContext();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Class<?> m37688a() {
        int i10;
        b bVarM37689b = m37689b();
        if (bVarM37689b == null) {
            return null;
        }
        Class<?>[] classContext = bVarM37689b.getClassContext();
        String name = Util5.class.getName();
        int i11 = 0;
        while (i11 < classContext.length && !name.equals(classContext[i11].getName())) {
            i11++;
        }
        if (i11 >= classContext.length || (i10 = i11 + 2) >= classContext.length) {
            throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
        }
        return classContext[i10];
    }

    /* JADX INFO: renamed from: b */
    public static b m37689b() {
        b bVar = f39500a;
        if (bVar != null) {
            return bVar;
        }
        if (f39501b) {
            return null;
        }
        b bVarM37692e = m37692e();
        f39500a = bVarM37692e;
        f39501b = true;
        return bVarM37692e;
    }

    /* JADX INFO: renamed from: c */
    public static final void m37690c(String str) {
        System.err.println("SLF4J: " + str);
    }

    /* JADX INFO: renamed from: d */
    public static final void m37691d(String str, Throwable th) {
        PrintStream printStream = System.err;
        printStream.println(str);
        printStream.println("Reported exception:");
        th.printStackTrace();
    }

    /* JADX INFO: renamed from: e */
    public static b m37692e() {
        try {
            return new b();
        } catch (SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m37693f(String str) {
        String strM37694g = m37694g(str);
        if (strM37694g == null) {
            return false;
        }
        return strM37694g.equalsIgnoreCase("true");
    }

    /* JADX INFO: renamed from: g */
    public static String m37694g(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null input");
        }
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
