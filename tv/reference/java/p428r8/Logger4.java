package p428r8;

/* JADX INFO: renamed from: r8.c, reason: use source file name */
/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes3.dex */
public interface Logger4 {
    void debug(String str);

    void debug(String str, Object obj);

    void error(String str);

    void error(String str, Throwable th);

    String getName();

    void info(String str);

    void trace(String str);

    void warn(String str);
}
