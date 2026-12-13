package io.sentry.android.core.internal.util;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import io.sentry.NoOpLogger;
import io.sentry.android.core.BuildInfoProvider;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.e, reason: use source file name */
/* JADX INFO: compiled from: ContentProviderSecurityChecker.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ContentProviderSecurityChecker {

    /* JADX INFO: renamed from: a */
    public final BuildInfoProvider f14717a;

    public ContentProviderSecurityChecker() {
        this(new BuildInfoProvider(NoOpLogger.m15854e()));
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public void m16817a(ContentProvider contentProvider) {
        int iM16628d = this.f14717a.m16628d();
        if (iM16628d < 26 || iM16628d > 28) {
            return;
        }
        String callingPackage = contentProvider.getCallingPackage();
        String packageName = contentProvider.getContext().getPackageName();
        if (callingPackage == null || !callingPackage.equals(packageName)) {
            throw new SecurityException("Provider does not allow for granting of Uri permissions");
        }
    }

    public ContentProviderSecurityChecker(BuildInfoProvider buildInfoProvider) {
        this.f14717a = buildInfoProvider;
    }
}
