package p448t8;

import java.io.PrintStream;

/* JADX INFO: renamed from: t8.l, reason: use source file name */
/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Util5 {

    /* JADX INFO: renamed from: a */
    public static b f20928a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f20929b = false;

    /* JADX INFO: renamed from: t8.l$b */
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
    public static Class<?> m25084a() {
        int i9;
        b bVarM25085b = m25085b();
        if (bVarM25085b == null) {
            return null;
        }
        Class<?>[] classContext = bVarM25085b.getClassContext();
        String name = Util5.class.getName();
        int i10 = 0;
        while (i10 < classContext.length && !name.equals(classContext[i10].getName())) {
            i10++;
        }
        if (i10 >= classContext.length || (i9 = i10 + 2) >= classContext.length) {
            throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
        }
        return classContext[i9];
    }

    /* JADX INFO: renamed from: b */
    public static b m25085b() {
        b bVar = f20928a;
        if (bVar != null) {
            return bVar;
        }
        if (f20929b) {
            return null;
        }
        b bVarM25088e = m25088e();
        f20928a = bVarM25088e;
        f20929b = true;
        return bVarM25088e;
    }

    /* JADX INFO: renamed from: c */
    public static final void m25086c(String str) {
        System.err.println("SLF4J: " + str);
    }

    /* JADX INFO: renamed from: d */
    public static final void m25087d(String str, Throwable th) {
        PrintStream printStream = System.err;
        printStream.println(str);
        printStream.println("Reported exception:");
        th.printStackTrace();
    }

    /* JADX INFO: renamed from: e */
    public static b m25088e() {
        try {
            return new b();
        } catch (SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m25089f(String str) {
        String strM25090g = m25090g(str);
        if (strM25090g == null) {
            return false;
        }
        return strM25090g.equalsIgnoreCase("true");
    }

    /* JADX INFO: renamed from: g */
    public static String m25090g(String str) {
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
