package io.sentry.android.core.internal.util;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import io.sentry.NoOpLogger;
import io.sentry.android.core.BuildInfoProvider;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.e, reason: use source file name */
/* JADX INFO: compiled from: ContentProviderSecurityChecker.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ContentProviderSecurityChecker {

    /* JADX INFO: renamed from: a */
    public final BuildInfoProvider f34569a;

    public ContentProviderSecurityChecker() {
        this(new BuildInfoProvider(NoOpLogger.m30034e()));
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public void m30997a(ContentProvider contentProvider) {
        int iM30808d = this.f34569a.m30808d();
        if (iM30808d < 26 || iM30808d > 28) {
            return;
        }
        String callingPackage = contentProvider.getCallingPackage();
        String packageName = contentProvider.getContext().getPackageName();
        if (callingPackage == null || !callingPackage.equals(packageName)) {
            throw new SecurityException("Provider does not allow for granting of Uri permissions");
        }
    }

    public ContentProviderSecurityChecker(BuildInfoProvider buildInfoProvider) {
        this.f34569a = buildInfoProvider;
    }
}
