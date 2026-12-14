package androidx.core.app;

/** OnUserLeaveHintProvider.kt */
public interface OnUserLeaveHintProvider {
    void addOnUserLeaveHintListener(Runnable runnable);

    void removeOnUserLeaveHintListener(Runnable runnable);
}
