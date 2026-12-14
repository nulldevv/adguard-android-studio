package lowered.com.adguard.mobile.multikit.common.ui.behavior;

/** com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$g */
public final class SuperBottomSheetBehavior$g {
    /** Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior; */
    public Object b;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$g) self).b = arg1;
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).$init(arg1);
        return;
    }

    /** onSlide(Landroid/view/View;F)V */
    public static void onSlide(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bottomSheet";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$g) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.b(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "content";
                    api.kotlin.jvm.internal.p.x(arg1);
                    arg1 = o0;
                case 2:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$g) self).b;
                    o1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(o1);
                    o2 = "preview";
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.p.x(o2);
                    o1 = o0;
                case 4:
                    i1 = ((api.android.view.View) o1).getHeight();
                    i1 = -i1;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits2));
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i1));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$g) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(arg1);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    api.kotlin.jvm.internal.p.x(o2);
                    arg1 = o0;
                case 6:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$g) self).b;
                    o1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(o1);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    api.kotlin.jvm.internal.p.x(o2);
                    block = 9; continue;
                case 8:
                    o0 = o1;
                case 9:
                    i0 = ((api.android.view.View) o0).getHeight();
                    i0 = -i0;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits2));
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i0));
                    return;
            }
        }
    }
}
