package io.sentry.android.replay.util;

import android.content.Context;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: io.sentry.android.replay.util.c, reason: use source file name */
/* JADX INFO: compiled from: Context.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m34209d2 = {"Landroid/content/Context;", "a", "(Landroid/content/Context;)Landroid/content/Context;", "sentry-android-replay_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Context4 {
    /* JADX INFO: renamed from: a */
    public static final Context m31416a(Context context) {
        Intrinsics3.m34267g(context, "<this>");
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }
}
