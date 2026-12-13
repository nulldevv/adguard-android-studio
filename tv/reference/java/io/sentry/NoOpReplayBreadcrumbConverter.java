package io.sentry;

import io.sentry.rrweb.RRWebEvent;

/* JADX INFO: renamed from: io.sentry.B0, reason: use source file name */
/* JADX INFO: compiled from: NoOpReplayBreadcrumbConverter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpReplayBreadcrumbConverter implements ReplayBreadcrumbConverter {

    /* JADX INFO: renamed from: a */
    public static final NoOpReplayBreadcrumbConverter f14068a = new NoOpReplayBreadcrumbConverter();

    /* JADX INFO: renamed from: b */
    public static NoOpReplayBreadcrumbConverter m15862b() {
        return f14068a;
    }

    @Override // io.sentry.ReplayBreadcrumbConverter
    /* JADX INFO: renamed from: a */
    public RRWebEvent mo15863a(Breadcrumb breadcrumb) {
        return null;
    }
}
