package lowered.com.adguard.mobile.multikit.common.ui.behavior;

/** com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$c */
public final class SuperBottomSheetBehavior$c {
    /** Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior; */
    public Object c;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$c) self).c = arg1;
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$g) self).$init(arg1);
        return;
    }

    /** onSlide(Landroid/view/View;F)V */
    public static void onSlide(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bottomSheet";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$g) self).$parent$onSlide(arg1, Float.intBitsToFloat(bits2));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$c) self).c;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "preview";
                    api.kotlin.jvm.internal.p.x(arg1);
                    arg1 = o0;
                case 2:
                    i1 = 1;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits2)));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i1));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$c) self).c;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.b(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = "content";
                    api.kotlin.jvm.internal.p.x(arg1);
                    block = 5; continue;
                case 4:
                    o0 = arg1;
                case 5:
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits2)));
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(iA1));
                    return;
            }
        }
    }
}
