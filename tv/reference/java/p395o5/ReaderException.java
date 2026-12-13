package p395o5;

/* JADX INFO: renamed from: o5.f, reason: use source file name */
/* JADX INFO: compiled from: ReaderException.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ReaderException extends Exception {

    /* JADX INFO: renamed from: e */
    public static boolean f19133e;

    /* JADX INFO: renamed from: i */
    public static final StackTraceElement[] f19134i;

    static {
        f19133e = System.getProperty("surefire.test.class.path") != null;
        f19134i = new StackTraceElement[0];
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
