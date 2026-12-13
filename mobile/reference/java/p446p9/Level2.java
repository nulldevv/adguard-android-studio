package p446p9;

/* JADX INFO: renamed from: p9.b, reason: use source file name */
/* JADX INFO: compiled from: Level.java */
/* JADX INFO: loaded from: classes3.dex */
public enum Level2 {
    ERROR(40, "ERROR"),
    WARN(30, "WARN"),
    INFO(20, "INFO"),
    DEBUG(10, "DEBUG"),
    TRACE(0, "TRACE");

    private int levelInt;
    private String levelStr;

    Level2(int i10, String str) {
        this.levelInt = i10;
        this.levelStr = str;
    }

    public int toInt() {
        return this.levelInt;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.levelStr;
    }
}
