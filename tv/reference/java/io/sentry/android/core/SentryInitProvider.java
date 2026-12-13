package io.sentry.android.core;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import io.sentry.Sentry;
import io.sentry.SentryIntegrationPackageStorage;
import io.sentry.SentryLevel;

/* JADX INFO: loaded from: classes2.dex */
public final class SentryInitProvider extends EmptySecureContentProvider {
    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        if (SentryInitProvider.class.getName().equals(providerInfo.authority)) {
            throw new IllegalStateException("An applicationId is required to fulfill the manifest placeholder.");
        }
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        AndroidLogger2 androidLogger2 = new AndroidLogger2();
        Context context = getContext();
        if (context == null) {
            androidLogger2.mo15857c(SentryLevel.FATAL, "App. Context from ContentProvider is null", new Object[0]);
            return false;
        }
        if (!ManifestMetadataReader.m16863c(context, androidLogger2)) {
            return true;
        }
        SentryAndroid.m16929e(context, androidLogger2);
        SentryIntegrationPackageStorage.m17551c().m17552a("AutoInit");
        return true;
    }

    @Override // android.content.ContentProvider
    public void shutdown() {
        Sentry.m18157k();
    }
}
