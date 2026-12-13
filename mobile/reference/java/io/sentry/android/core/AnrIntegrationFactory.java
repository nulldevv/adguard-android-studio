package io.sentry.android.core;

import android.content.Context;
import io.sentry.Integration;

/* JADX INFO: renamed from: io.sentry.android.core.H, reason: use source file name */
/* JADX INFO: compiled from: AnrIntegrationFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AnrIntegrationFactory {
    /* JADX INFO: renamed from: a */
    public static Integration m30725a(Context context, BuildInfoProvider buildInfoProvider) {
        return buildInfoProvider.m30808d() >= 30 ? new AnrV2Integration(context) : new AnrIntegration(context);
    }
}
