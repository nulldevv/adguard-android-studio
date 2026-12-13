package io.sentry;

/* JADX INFO: renamed from: io.sentry.C0, reason: use source file name */
/* JADX INFO: compiled from: NoOpReplayController.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpReplayController implements ReplayController {

    /* JADX INFO: renamed from: e */
    public static final NoOpReplayController f14080e = new NoOpReplayController();

    /* JADX INFO: renamed from: b */
    public static NoOpReplayController m15883b() {
        return f14080e;
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: J */
    public ReplayBreadcrumbConverter mo15884J() {
        return NoOpReplayBreadcrumbConverter.m15862b();
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: a */
    public void mo15885a() {
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: c */
    public void mo15886c() {
    }

    @Override // io.sentry.ReplayController
    public void start() {
    }

    @Override // io.sentry.ReplayController
    public void stop() {
    }

    @Override // io.sentry.ReplayController
    /* JADX INFO: renamed from: i */
    public void mo15887i(Boolean bool) {
    }
}
