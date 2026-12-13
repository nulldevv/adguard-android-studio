package androidx.work.impl.background.systemalarm;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.b */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3270b implements Runnable {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ DelayMetCommandHandler f7727e;

    public /* synthetic */ RunnableC3270b(DelayMetCommandHandler delayMetCommandHandler) {
        this.f7727e = delayMetCommandHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7727e.startWork();
    }
}
