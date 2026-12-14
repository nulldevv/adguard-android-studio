package androidx.work.impl.foreground;

/** ForegroundProcessor.java */
public interface ForegroundProcessor {
    void startForeground(String text, androidx.work.ForegroundInfo foregroundInfo);
}
