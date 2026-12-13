package io.sentry.android.ndk;

import io.sentry.SentryOptions;
import io.sentry.android.core.IDebugImagesLoader;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.android.ndk.a, reason: use source file name */
/* JADX INFO: compiled from: DebugImagesLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DebugImagesLoader implements IDebugImagesLoader {

    /* JADX INFO: renamed from: c */
    public static final Object f34739c = new Object();

    /* JADX INFO: renamed from: a */
    public final SentryOptions f34740a;

    /* JADX INFO: renamed from: b */
    public final NativeModuleListLoader f34741b;

    public DebugImagesLoader(SentryAndroidOptions sentryAndroidOptions, NativeModuleListLoader nativeModuleListLoader) {
        this.f34740a = (SentryOptions) Objects.m32754c(sentryAndroidOptions, "The SentryAndroidOptions is required.");
        this.f34741b = (NativeModuleListLoader) Objects.m32754c(nativeModuleListLoader, "The NativeModuleListLoader is required.");
    }
}
