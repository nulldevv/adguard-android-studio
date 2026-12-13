package p395o5;

/* JADX INFO: renamed from: o5.d, reason: use source file name */
/* JADX INFO: compiled from: FormatException.java */
/* JADX INFO: loaded from: classes2.dex */
public final class FormatException extends ReaderException {

    /* JADX INFO: renamed from: j */
    public static final FormatException f19131j;

    static {
        FormatException formatException = new FormatException();
        f19131j = formatException;
        formatException.setStackTrace(ReaderException.f19134i);
    }

    /* JADX INFO: renamed from: a */
    public static FormatException m22641a() {
        return ReaderException.f19133e ? new FormatException() : f19131j;
    }
}
