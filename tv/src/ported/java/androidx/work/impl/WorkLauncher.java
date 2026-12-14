package androidx.work.impl;

/** WorkLauncher.kt */
public interface WorkLauncher {
    default void startWork(androidx.work.impl.StartStopToken workSpecId) {
        kotlin.jvm.internal.p.f((Object) workSpecId, "workSpecId");
        this.startWork(workSpecId, (androidx.work.WorkerParameters$RuntimeExtras) null);
    }

    void startWork(androidx.work.impl.StartStopToken startStopToken, androidx.work.WorkerParameters$RuntimeExtras runtimeExtras);

    default void stopWork(androidx.work.impl.StartStopToken workSpecId) {
        kotlin.jvm.internal.p.f((Object) workSpecId, "workSpecId");
        this.stopWork(workSpecId, -512);
    }

    void stopWork(androidx.work.impl.StartStopToken startStopToken, int value);

    default void stopWorkWithReason(androidx.work.impl.StartStopToken workSpecId, int value) {
        kotlin.jvm.internal.p.f((Object) workSpecId, "workSpecId");
        this.stopWork(workSpecId, value);
    }
}
