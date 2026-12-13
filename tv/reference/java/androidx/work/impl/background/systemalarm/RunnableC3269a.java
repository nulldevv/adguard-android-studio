package androidx.work.impl.background.systemalarm;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.a */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3269a implements Runnable {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ DelayMetCommandHandler f7726e;

    public /* synthetic */ RunnableC3269a(DelayMetCommandHandler delayMetCommandHandler) {
        this.f7726e = delayMetCommandHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7726e.stopWork();
    }
}
