package io.sentry;

/* JADX INFO: renamed from: io.sentry.C0, reason: use source file name */
/* JADX INFO: compiled from: NoOpReplayController.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpReplayController implements ReplayController {

    /* JADX INFO: renamed from: e */
    public static final NoOpReplayController f33932e = new NoOpReplayController();

    /* JADX INFO: renamed from: b */
    public static NoOpReplayController m30063b() {
        return f33932e;
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: K */
    public ReplayBreadcrumbConverter mo30064K() {
        return NoOpReplayBreadcrumbConverter.m30042b();
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: a */
    public void mo30065a() {
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: c */
    public void mo30066c() {
    }

    @Override // io.sentry.ReplayController
    public void start() {
    }

    @Override // io.sentry.ReplayController
    public void stop() {
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: i */
    public void mo30067i(Boolean bool) {
    }
}
