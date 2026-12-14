package androidx.work.impl.utils;

/** StartWorkRunnable.kt */
public final class StartWorkRunnable implements Runnable {
    private final androidx.work.impl.Processor processor;
    private final androidx.work.WorkerParameters$RuntimeExtras runtimeExtras;
    private final androidx.work.impl.StartStopToken startStopToken;

    public StartWorkRunnable(androidx.work.impl.Processor processor, androidx.work.impl.StartStopToken startStopToken, androidx.work.WorkerParameters$RuntimeExtras runtimeExtras) {
        kotlin.jvm.internal.p.f((Object) processor, "processor");
        kotlin.jvm.internal.p.f((Object) startStopToken, "startStopToken");
        this.processor = processor;
        this.startStopToken = startStopToken;
        this.runtimeExtras = runtimeExtras;
    }

    public void run() {
        androidx.work.impl.Processor processor2 = this.processor;
        androidx.work.impl.StartStopToken startStopToken2 = this.startStopToken;
        androidx.work.WorkerParameters$RuntimeExtras runtimeExtras2 = this.runtimeExtras;
        processor2.startWork(startStopToken2, runtimeExtras2);
    }
}
