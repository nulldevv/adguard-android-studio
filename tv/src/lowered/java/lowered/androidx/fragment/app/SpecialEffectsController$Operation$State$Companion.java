package lowered.androidx.fragment.app;

/** SpecialEffectsController.kt (androidx.fragment.app.SpecialEffectsController$Operation$State$Companion) */
public final class SpecialEffectsController$Operation$State$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.fragment.app.SpecialEffectsController$Operation$State$Companion) self).$init();
        return;
    }

    /** asOperationState(Landroid/view/View;)Landroidx/fragment/app/SpecialEffectsController$Operation$State; */
    public static Object asOperationState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getAlpha());
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg1).getVisibility();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.INVISIBLE;
                    block = 4; continue;
                case 3:
                    iA1 = ((api.android.view.View) arg1).getVisibility();
                    arg1 = ((api.androidx.fragment.app.SpecialEffectsController$Operation$State$Companion) self).from(iA1);
                case 4:
                    return arg1;
            }
        }
    }

    /** from(I)Landroidx/fragment/app/SpecialEffectsController$Operation$State; */
    public static Object from(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 6; continue; }
                case 1:
                    i0 = 4;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 8;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    oA1 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.GONE;
                    block = 7; continue;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown visibility ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 5:
                    oA1 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.INVISIBLE;
                    block = 7; continue;
                case 6:
                    oA1 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE;
                case 7:
                    return oA1;
            }
        }
    }
}
