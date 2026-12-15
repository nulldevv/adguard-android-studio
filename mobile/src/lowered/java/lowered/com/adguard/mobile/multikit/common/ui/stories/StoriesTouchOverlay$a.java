package lowered.com.adguard.mobile.multikit.common.ui.stories;

/** StoriesTouchOverlay.kt (com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay$a) */
public final class StoriesTouchOverlay$a {
    /** Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay; */
    public Object a;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay$a) self).a = arg1;
        ((api.android.view.GestureDetector$SimpleOnGestureListener) self).$init();
        return;
    }

    /** onLongPress(Landroid/view/MotionEvent;)V */
    public static void onLongPress(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "e";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay$a) self).a;
                    iA1 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay.b(o0, arg1);
                    if (iA1 != 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay$a) self).a;
                    i0 = 1;
                    api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay.c(arg1, i0);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay$a) self).a;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay.a(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.c5.StoryTapListener) arg1).a();
                case 3:
                    return;
            }
        }
    }
}
