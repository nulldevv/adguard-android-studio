package androidx.window.layout;

import android.app.Activity;
import androidx.annotation.RequiresApi;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.window.layout.ActivityCompatHelperApi24, reason: use source file name */
/* JADX INFO: compiled from: ActivityCompatHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(24)
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m19802d2 = {"Landroidx/window/layout/ActivityCompatHelperApi24;", "", "()V", "isInMultiWindowMode", "", "activity", "Landroid/app/Activity;", "window_release"}, m19803k = 1, m19804mv = {1, 6, 0}, m19806xi = 48)
public final class ActivityCompatHelper {
    public static final ActivityCompatHelper INSTANCE = new ActivityCompatHelper();

    private ActivityCompatHelper() {
    }

    public final boolean isInMultiWindowMode(Activity activity) {
        Intrinsics.m19859f(activity, "activity");
        return activity.isInMultiWindowMode();
    }
}
