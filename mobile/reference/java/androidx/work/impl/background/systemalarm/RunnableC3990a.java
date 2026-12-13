package androidx.work.impl.background.systemalarm;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.a */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3990a implements Runnable {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ DelayMetCommandHandler f13607e;

    public /* synthetic */ RunnableC3990a(DelayMetCommandHandler delayMetCommandHandler) {
        this.f13607e = delayMetCommandHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f13607e.stopWork();
    }
}
