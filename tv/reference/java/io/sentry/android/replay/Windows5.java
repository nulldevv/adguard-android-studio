package io.sentry.android.replay;

import android.view.View;
import android.view.Window;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.y, reason: use source file name */
/* JADX INFO: compiled from: Windows.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m19802d2 = {"Landroid/view/View;", "Landroid/view/Window;", "a", "(Landroid/view/View;)Landroid/view/Window;", "phoneWindow", "sentry-android-replay_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Windows5 {
    /* JADX INFO: renamed from: a */
    public static final Window m17327a(View view) {
        Intrinsics.m19859f(view, "<this>");
        Windows4 windows4 = Windows4.f15256a;
        View rootView = view.getRootView();
        Intrinsics.m19858e(rootView, "rootView");
        return windows4.m17324d(rootView);
    }
}
