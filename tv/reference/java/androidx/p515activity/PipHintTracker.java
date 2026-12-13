package androidx.p515activity;

import android.view.View;
import androidx.annotation.RequiresApi;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: androidx.activity.Api19Impl, reason: use source file name */
/* JADX INFO: compiled from: PipHintTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(19)
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m19802d2 = {"Landroidx/activity/Api19Impl;", "", "()V", "isAttachedToWindow", "", "view", "Landroid/view/View;", "activity-ktx_release"}, m19803k = 1, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class PipHintTracker {
    public static final PipHintTracker INSTANCE = new PipHintTracker();

    private PipHintTracker() {
    }

    public final boolean isAttachedToWindow(View view) {
        return view.isAttachedToWindow();
    }
}
