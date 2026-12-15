package lowered.com.adguard.mobile.multikit.common.ui.view;

/** AnimationView.kt (com.adguard.mobile.multikit.common.ui.view.AnimationView) */
public final class AnimationView {
    public boolean startInfinitelyOnCreate;
    public boolean startedInfinitely;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA3 = null;
        int i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    ((api.androidx.appcompat.widget.AppCompatImageView) self).$init(context, attrs, defStyleAttr);
                    o3 = api.l2.i.b;
                    oA3 = "AnimationView";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, oA3);
                    o6 = api.com.adguard.mobile.multikit.common.ui.view.AnimationView$a.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView$a) o6).$init(self);
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = context;
                    o2 = attrs;
                    api.B2.ResourceExtensions.c(o1, o2, o3, i4, i5, o6);
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) self).startInfinitelyOnCreate;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) self).d();
                case 2:
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = 0;
                    oA3 = null;
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)Z */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) arg1).startedInfinitely;
        return iA0;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Z)V */
    public static void b(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) arg1).startInfinitelyOnCreate = arg2;
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.ImageView) self).getDrawable();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = (o0 instanceof api.android.graphics.drawable.AnimatedVectorDrawable ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.drawable.AnimatedVectorDrawable.class);
                    o2 = api.com.adguard.mobile.multikit.common.ui.view.AnimationView$b.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView$b) o2).$init(o0, self);
                    ((api.android.graphics.drawable.AnimatedVectorDrawable) o1).registerAnimationCallback(o2);
                    ((api.android.graphics.drawable.AnimatedVectorDrawable) o1).start();
                    block = 6; continue;
                case 4:
                    i1 = (o0 instanceof api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.class);
                    o2 = api.com.adguard.mobile.multikit.common.ui.view.AnimationView$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView$c) o2).$init(o0);
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) o1).registerAnimationCallback(o2);
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) o1).start();
                case 6:
                    return;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) self).startedInfinitely;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    i0 = 1;
                case 5:
                    try {
                        ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) self).startedInfinitely = i0;
                        i0 = 0;
                        o0 = null;
                        ((api.android.view.View) self).setVisibility(i0);
                        ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) self).c();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) self).startedInfinitely;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.widget.ImageView) self).getDrawable();
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    i1 = (o0 instanceof api.android.graphics.drawable.AnimatedVectorDrawable ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.AnimatedVectorDrawable.class);
                    ((api.android.graphics.drawable.AnimatedVectorDrawable) o0).stop();
                    ((api.android.graphics.drawable.AnimatedVectorDrawable) o0).clearAnimationCallbacks();
                    block = 7; continue;
                case 5:
                    i1 = (o0 instanceof api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.class);
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) o0).stop();
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) o0).clearAnimationCallbacks();
                case 7:
                    i0 = 4;
                    ((api.android.view.View) self).setVisibility(i0);
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) self).startedInfinitely = i0;
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) self).startedInfinitely;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) self).e();
                case 2:
                    ((api.android.view.View) self).$parent$onDetachedFromWindow();
                    return;
            }
        }
    }
}
