package io.sentry.android.core.internal.util;

import android.content.Context;
import android.os.Process;
import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.l, reason: use source file name */
/* JADX INFO: compiled from: Permissions.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Permissions {
    /* JADX INFO: renamed from: a */
    public static boolean m16830a(Context context, String str) {
        Objects.m18574c(context, "The application context is required.");
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }
}
