package com.adguard.mobile.multikit.common.ui.stories;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay;
import kotlin.jvm.internal.p;

/** StoriesTouchOverlay.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"},
    d2 = {"com/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay$a", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "Lm6/E;", "onLongPress", "(Landroid/view/MotionEvent;)V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class StoriesTouchOverlay$a extends GestureDetector.SimpleOnGestureListener {
    public final StoriesTouchOverlay a;

    public StoriesTouchOverlay$a(StoriesTouchOverlay storiesTouchOverlay) {
        this.a = storiesTouchOverlay;
    }

    public void onLongPress(MotionEvent motionEvent) {
        p.f(motionEvent, "e");
        if (!StoriesTouchOverlay.b(this.a, motionEvent)) {
            StoriesTouchOverlay.c(this.a, true);
            StoriesTouchOverlay.a(this.a);
        }
    }
}
