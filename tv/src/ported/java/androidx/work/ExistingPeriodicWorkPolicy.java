package androidx.work;

/** ExistingPeriodicWorkPolicy.kt */
public enum ExistingPeriodicWorkPolicy {
    REPLACE,
    KEEP,
    UPDATE,
    CANCEL_AND_REENQUEUE;
}
