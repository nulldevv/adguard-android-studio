package io.sentry.android.ndk;

import io.sentry.protocol.SdkVersion;

/* JADX INFO: renamed from: io.sentry.android.ndk.h, reason: use source file name */
/* JADX INFO: compiled from: SentryNdkUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryNdkUtil {
    /* JADX INFO: renamed from: a */
    public static void m31179a(SdkVersion sdkVersion) {
        if (sdkVersion == null) {
            return;
        }
        sdkVersion.m32161c("maven:io.sentry:sentry-android-ndk", "7.18.0");
    }
}
