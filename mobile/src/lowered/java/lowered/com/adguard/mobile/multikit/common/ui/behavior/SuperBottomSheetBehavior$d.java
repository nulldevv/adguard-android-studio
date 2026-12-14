package lowered.com.adguard.mobile.multikit.common.ui.behavior;

/** com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d */
public final class SuperBottomSheetBehavior$d {
    /** Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior; */
    public Object b;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) self).b = arg1;
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).$init(arg1);
        return;
    }

    /** onSlide(Landroid/view/View;F)V */
    public static void onSlide(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bottomSheet";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) self).b;
                    iA1 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) arg1).l());
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(iA1));
                    i0 = 0;
                    o0 = null;
                    i1 = 4;
                    i2 = 0;
                    o2 = null;
                    o3 = "content";
                    o4 = "preview";
                    i5 = 0;
                    o5 = null;
                    if (iA1 <= 0) { block = 11; continue; }
                case 1:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(arg1);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    api.kotlin.jvm.internal.p.x(o4);
                    arg1 = o5;
                case 3:
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i2));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.b(arg1);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    api.kotlin.jvm.internal.p.x(o3);
                    arg1 = o5;
                case 5:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) self).b;
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) o2).l());
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i2));
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) self).b;
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) o2).l());
                    i6 = 0x3f800000;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i2));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i6));
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(bits2));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(arg1);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    api.kotlin.jvm.internal.p.x(o4);
                    arg1 = o5;
                case 7:
                    ((api.android.view.View) arg1).setVisibility(i1);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.b(arg1);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    api.kotlin.jvm.internal.p.x(o3);
                    block = 10; continue;
                case 9:
                    o5 = arg1;
                case 10:
                    ((api.android.view.View) o5).setVisibility(i0);
                    block = 21; continue;
                case 11:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.b(arg1);
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    api.kotlin.jvm.internal.p.x(o3);
                    arg1 = o5;
                case 13:
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i2));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(arg1);
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    api.kotlin.jvm.internal.p.x(o4);
                    arg1 = o5;
                case 15:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) self).b;
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) o2).l());
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i2));
                    bits2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits2)));
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) self).b;
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) o2).l());
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i2));
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(bits2));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(arg1);
                    if (arg1 != null) { block = 17; continue; }
                case 16:
                    api.kotlin.jvm.internal.p.x(o4);
                    arg1 = o5;
                case 17:
                    ((api.android.view.View) arg1).setVisibility(i0);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.b(arg1);
                    if (arg1 != null) { block = 19; continue; }
                case 18:
                    api.kotlin.jvm.internal.p.x(o3);
                    block = 20; continue;
                case 19:
                    o5 = arg1;
                case 20:
                    ((api.android.view.View) o5).setVisibility(i1);
                case 21:
                    return;
            }
        }
    }
}
