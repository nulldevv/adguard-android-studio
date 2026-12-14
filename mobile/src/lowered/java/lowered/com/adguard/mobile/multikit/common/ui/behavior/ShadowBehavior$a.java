package lowered.com.adguard.mobile.multikit.common.ui.behavior;

/** com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior$a */
public final class ShadowBehavior$a {
    /** Landroid/view/View; */
    public Object a;
    /** Lcom/adguard/mobile/multikit/common/ui/behavior/ShadowBehavior; */
    public Object b;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/behavior/ShadowBehavior;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "child";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior$a) self).b = arg1;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback) self).$init();
        ((api.com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior$a) self).a = arg2;
        return;
    }

    /** onSlide(Landroid/view/View;F)V */
    public static void onSlide(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0;
        o0 = "bottomSheet";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior$a) self).a;
        bits2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits2)));
        o0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior$a) self).b;
        i0 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior.a(o0));
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
        ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(bits2));
        return;
    }

    /** onStateChanged(Landroid/view/View;I)V */
    public static void onStateChanged(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = "bottomSheet";
        api.kotlin.jvm.internal.p.g(arg1, oA2);
        return;
    }
}
