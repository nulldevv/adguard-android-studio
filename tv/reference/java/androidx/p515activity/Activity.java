package androidx.p515activity;

import android.view.View;
import androidx.annotation.RequiresApi;
import p243a8.C2057g;
import p243a8.FlowCollector;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: androidx.activity.PipHintTrackerKt, reason: use source file name and from Kotlin metadata */
/* JADX INFO: compiled from: PipHintTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, m19802d2 = {"Landroid/app/Activity;", "Landroid/view/View;", "view", "Lm6/E;", "trackPipAnimationHintView", "(Landroid/app/Activity;Landroid/view/View;Lr6/d;)Ljava/lang/Object;", "activity-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Activity {
    @RequiresApi(26)
    public static final Object trackPipAnimationHintView(final android.app.Activity activity, View view, Continuation<? super Unit> continuation) {
        Object objCollect = C2057g.m8909c(new PipHintTracker4(view, null)).collect(new FlowCollector() { // from class: androidx.activity.PipHintTrackerKt.trackPipAnimationHintView.2
            @Override // p243a8.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((android.graphics.Rect) obj, (Continuation<? super Unit>) continuation2);
            }

            public final Object emit(android.graphics.Rect rect, Continuation<? super Unit> continuation2) {
                PipHintTracker2.INSTANCE.setPipParamsSourceRectHint(activity, rect);
                return Unit.f18551a;
            }
        }, continuation);
        return objCollect == Intrinsics3.m23916d() ? objCollect : Unit.f18551a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.graphics.Rect trackPipAnimationHintView$positionInWindow(View view) {
        android.graphics.Rect rect = new android.graphics.Rect();
        view.getGlobalVisibleRect(rect);
        return rect;
    }
}
