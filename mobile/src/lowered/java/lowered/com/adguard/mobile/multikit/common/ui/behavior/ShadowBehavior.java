package lowered.com.adguard.mobile.multikit.common.ui.behavior;

/** com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior */
public final class ShadowBehavior {
    public float a;

    /** <init>(F)V */
    public static void initialize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init();
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior) self).a = Float.intBitsToFloat(bits1);
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 > 0) { block = 3; continue; }
                case 1:
                    i0 = 0x3f800000;
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (bits1 > 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Failed requirement.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/behavior/ShadowBehavior;)F */
    public static float a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior) arg1).a);
        return Float.intBitsToFloat(iA0);
    }

    /** layoutDependsOn(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z */
    public static int layoutDependsOn(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parent";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = "child";
                    api.kotlin.jvm.internal.p.g(arg2, arg1);
                    arg1 = "dependency";
                    api.kotlin.jvm.internal.p.g(arg3, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 1:
                    try {
                        arg3 = api.com.adguard.mobile.multikit.common.ui.behavior.a.a(arg3);
                        arg3 = bridge.Runtime.cast(arg3, api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.class);
                        if (arg3 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = api.com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior$a.$allocate();
                        ((api.com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior$a) o0).$init(self, arg2);
                        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg3).addBottomSheetCallback(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    iA1 = 1;
                case 4:
                    return iA1;
            }
        }
    }
}
