package androidx.work.impl.background.systemalarm;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.b */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3991b implements Runnable {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ DelayMetCommandHandler f13608e;

    public /* synthetic */ RunnableC3991b(DelayMetCommandHandler delayMetCommandHandler) {
        this.f13608e = delayMetCommandHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f13608e.startWork();
    }
}
