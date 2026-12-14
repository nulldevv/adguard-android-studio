package lowered.com.adguard.mobile.multikit.common.ui.behavior.dialog;

/** com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c */
public final class BottomDialogBehavior$c {
    /** Landroid/view/View; */
    public Object e;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(FLandroid/view/View;)V */
    public static void a(float arg1, Object arg2) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c.c(Float.intBitsToFloat(bits0), arg2);
        return;
    }

    /** c(FLandroid/view/View;)V */
    public static void c(float arg1, Object arg2) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA0 = null;
        int i0 = 0;
        o0 = "$dialogView";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        i0 = ((api.android.view.View) arg2).getTop();
        i0 = Float.floatToRawIntBits((float) i0);
        bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) - Float.intBitsToFloat(i0));
        bits0 = (int) Float.intBitsToFloat(bits0);
        ((api.android.view.View) arg2).offsetTopAndBottom(bits0);
        bits0 = 0;
        oA0 = null;
        ((api.android.view.View) arg2).setTranslationY(Float.intBitsToFloat(bits0));
        return;
    }

    /** b(Landroid/view/View;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c) self).e;
                    iA1 = ((api.android.view.View) arg1).getMeasuredHeight();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c) self).e;
                    o0 = ((api.android.view.View) o0).getParent();
                    i1 = (o0 instanceof api.android.view.View ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i0 = ((api.android.view.View) o0).getHeight();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c) self).e;
                    i1 = Float.floatToRawIntBits(((api.android.view.View) o1).getY());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(iA1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i1));
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c) self).e;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    ((api.android.view.View) o3).setTranslationY(Float.intBitsToFloat(i0));
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c) self).e;
                    o0 = ((api.android.view.View) o0).animate();
                    l3 = 200L;
                    o0 = ((api.android.view.ViewPropertyAnimator) o0).setStartDelay(l3);
                    l3 = 300L;
                    o0 = ((api.android.view.ViewPropertyAnimator) o0).setDuration(l3);
                    o0 = ((api.android.view.ViewPropertyAnimator) o0).translationY(Float.intBitsToFloat(i2));
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c) self).e;
                    o2 = api.t4.a.$allocate();
                    ((api.t4.a) o2).$init(Float.intBitsToFloat(iA1), o1);
                    arg1 = ((api.android.view.ViewPropertyAnimator) o0).withEndAction(o2);
                    ((api.android.view.ViewPropertyAnimator) arg1).start();
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
        ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c) self).b(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
