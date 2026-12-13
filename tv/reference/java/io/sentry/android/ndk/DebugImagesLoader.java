package io.sentry.android.ndk;

import io.sentry.SentryOptions;
import io.sentry.android.core.IDebugImagesLoader;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.android.ndk.a, reason: use source file name */
/* JADX INFO: compiled from: DebugImagesLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class DebugImagesLoader implements IDebugImagesLoader {

    /* JADX INFO: renamed from: c */
    public static final Object f14887c = new Object();

    /* JADX INFO: renamed from: a */
    public final SentryOptions f14888a;

    /* JADX INFO: renamed from: b */
    public final NativeModuleListLoader f14889b;

    public DebugImagesLoader(SentryAndroidOptions sentryAndroidOptions, NativeModuleListLoader nativeModuleListLoader) {
        this.f14888a = (SentryOptions) Objects.m18574c(sentryAndroidOptions, "The SentryAndroidOptions is required.");
        this.f14889b = (NativeModuleListLoader) Objects.m18574c(nativeModuleListLoader, "The NativeModuleListLoader is required.");
    }
}
