package androidx.p561activity;

import android.view.View;
import androidx.annotation.RequiresApi;
import p189S8.C2018g;
import p189S8.FlowCollector;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: androidx.activity.PipHintTrackerKt, reason: use source file name and from Kotlin metadata */
/* JADX INFO: compiled from: PipHintTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, m34209d2 = {"Landroid/app/Activity;", "Landroid/view/View;", "view", "Le7/E;", "trackPipAnimationHintView", "(Landroid/app/Activity;Landroid/view/View;Lj7/d;)Ljava/lang/Object;", "activity-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Activity {
    @RequiresApi(26)
    public static final Object trackPipAnimationHintView(final android.app.Activity activity, View view, Continuation<? super Unit> continuation) {
        Object objCollect = C2018g.m11038c(new PipHintTracker4(view, null)).collect(new FlowCollector() { // from class: androidx.activity.PipHintTrackerKt.trackPipAnimationHintView.2
            @Override // p189S8.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((android.graphics.Rect) obj, (Continuation<? super Unit>) continuation2);
            }

            public final Object emit(android.graphics.Rect rect, Continuation<? super Unit> continuation2) {
                PipHintTracker2.INSTANCE.setPipParamsSourceRectHint(activity, rect);
                return Unit.f31232a;
            }
        }, continuation);
        return objCollect == Intrinsics2.m33856d() ? objCollect : Unit.f31232a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.graphics.Rect trackPipAnimationHintView$positionInWindow(View view) {
        android.graphics.Rect rect = new android.graphics.Rect();
        view.getGlobalVisibleRect(rect);
        return rect;
    }
}
