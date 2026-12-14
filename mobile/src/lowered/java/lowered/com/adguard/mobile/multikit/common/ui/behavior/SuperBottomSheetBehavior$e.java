package lowered.com.adguard.mobile.multikit.common.ui.behavior;

/** com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e */
public final class SuperBottomSheetBehavior$e {
    /** Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior; */
    public Object b;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b = arg1;
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f) self).$init(arg1);
        return;
    }

    /** onSlide(Landroid/view/View;F)V */
    public static void onSlide(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "bottomSheet";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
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
                    if (iA1 <= 0) { block = 19; continue; }
                case 1:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.b(arg1);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    api.kotlin.jvm.internal.p.x(o3);
                    arg1 = o5;
                case 3:
                    o6 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    o6 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(o6);
                    if (o6 != null) { block = 5; continue; }
                case 4:
                    api.kotlin.jvm.internal.p.x(o4);
                    o6 = o5;
                case 5:
                    i6 = ((api.android.view.View) o6).getHeight();
                    i6 = Float.floatToRawIntBits((float) i6);
                    i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i6));
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i6));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(arg1);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    api.kotlin.jvm.internal.p.x(o4);
                    arg1 = o5;
                case 7:
                    o6 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    o6 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(o6);
                    if (o6 != null) { block = 9; continue; }
                case 8:
                    api.kotlin.jvm.internal.p.x(o4);
                    o6 = o5;
                case 9:
                    i6 = ((api.android.view.View) o6).getHeight();
                    i6 = Float.floatToRawIntBits((float) i6);
                    i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i6));
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i6));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(arg1);
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    api.kotlin.jvm.internal.p.x(o4);
                    arg1 = o5;
                case 11:
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i2));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.b(arg1);
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    api.kotlin.jvm.internal.p.x(o3);
                    arg1 = o5;
                case 13:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) o2).l());
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i2));
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) o2).l());
                    i6 = 0x3f800000;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i2));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i6));
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(bits2));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(arg1);
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    api.kotlin.jvm.internal.p.x(o4);
                    arg1 = o5;
                case 15:
                    ((api.android.view.View) arg1).setVisibility(i1);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.b(arg1);
                    if (arg1 != null) { block = 17; continue; }
                case 16:
                    api.kotlin.jvm.internal.p.x(o3);
                    block = 18; continue;
                case 17:
                    o5 = arg1;
                case 18:
                    ((api.android.view.View) o5).setVisibility(i0);
                    block = 33; continue;
                case 19:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.b(arg1);
                    if (arg1 != null) { block = 21; continue; }
                case 20:
                    api.kotlin.jvm.internal.p.x(o3);
                    arg1 = o5;
                case 21:
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i2));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(arg1);
                    if (arg1 != null) { block = 23; continue; }
                case 22:
                    api.kotlin.jvm.internal.p.x(o4);
                    arg1 = o5;
                case 23:
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i2));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.b(arg1);
                    if (arg1 != null) { block = 25; continue; }
                case 24:
                    api.kotlin.jvm.internal.p.x(o3);
                    arg1 = o5;
                case 25:
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(i2));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(arg1);
                    if (arg1 != null) { block = 27; continue; }
                case 26:
                    api.kotlin.jvm.internal.p.x(o4);
                    arg1 = o5;
                case 27:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) o2).l());
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i2));
                    bits2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits2)));
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) o2).l());
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i2));
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(bits2));
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.d(arg1);
                    if (arg1 != null) { block = 29; continue; }
                case 28:
                    api.kotlin.jvm.internal.p.x(o4);
                    arg1 = o5;
                case 29:
                    ((api.android.view.View) arg1).setVisibility(i0);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) self).b;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.b(arg1);
                    if (arg1 != null) { block = 31; continue; }
                case 30:
                    api.kotlin.jvm.internal.p.x(o3);
                    block = 32; continue;
                case 31:
                    o5 = arg1;
                case 32:
                    ((api.android.view.View) o5).setVisibility(i1);
                case 33:
                    return;
            }
        }
    }
}
