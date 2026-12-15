package lowered.androidx.fragment.app;

/** SpecialEffectsController.kt (androidx.fragment.app.SpecialEffectsController$Operation$State) */
public final class SpecialEffectsController$Operation$State {
    /** [Landroidx/fragment/app/SpecialEffectsController$Operation$State; */
    public static Object[] $VALUES;
    /** Landroidx/fragment/app/SpecialEffectsController$Operation$State$Companion; */
    public static Object Companion;
    /** Landroidx/fragment/app/SpecialEffectsController$Operation$State; */
    public static Object GONE;
    /** Landroidx/fragment/app/SpecialEffectsController$Operation$State; */
    public static Object INVISIBLE;
    /** Landroidx/fragment/app/SpecialEffectsController$Operation$State; */
    public static Object REMOVED;
    /** Landroidx/fragment/app/SpecialEffectsController$Operation$State; */
    public static Object VISIBLE;

    /** $values()[Landroidx/fragment/app/SpecialEffectsController$Operation$State; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.REMOVED;
        o1 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE;
        o2 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.GONE;
        o3 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.INVISIBLE;
        o0 = new api.androidx.fragment.app.SpecialEffectsController$Operation$State[] {(api.androidx.fragment.app.SpecialEffectsController$Operation$State) o0, (api.androidx.fragment.app.SpecialEffectsController$Operation$State) o1, (api.androidx.fragment.app.SpecialEffectsController$Operation$State) o2, (api.androidx.fragment.app.SpecialEffectsController$Operation$State) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.$allocate();
        o1 = "REMOVED";
        i2 = 0;
        o2 = null;
        ((api.androidx.fragment.app.SpecialEffectsController$Operation$State) o0).$init(o1, i2);
        api.androidx.fragment.app.SpecialEffectsController$Operation$State.REMOVED = o0;
        o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.$allocate();
        o1 = "VISIBLE";
        i2 = 1;
        ((api.androidx.fragment.app.SpecialEffectsController$Operation$State) o0).$init(o1, i2);
        api.androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE = o0;
        o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.$allocate();
        o1 = "GONE";
        i2 = 2;
        ((api.androidx.fragment.app.SpecialEffectsController$Operation$State) o0).$init(o1, i2);
        api.androidx.fragment.app.SpecialEffectsController$Operation$State.GONE = o0;
        o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.$allocate();
        o1 = "INVISIBLE";
        i2 = 3;
        ((api.androidx.fragment.app.SpecialEffectsController$Operation$State) o0).$init(o1, i2);
        api.androidx.fragment.app.SpecialEffectsController$Operation$State.INVISIBLE = o0;
        o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.$values();
        api.androidx.fragment.app.SpecialEffectsController$Operation$State.$VALUES = o0;
        o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$State$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.fragment.app.SpecialEffectsController$Operation$State$Companion) o0).$init(o1);
        api.androidx.fragment.app.SpecialEffectsController$Operation$State.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** from(I)Landroidx/fragment/app/SpecialEffectsController$Operation$State; */
    public static Object from(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.Companion;
        oA0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation$State$Companion) o0).from(arg1);
        return oA0;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/fragment/app/SpecialEffectsController$Operation$State; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.SpecialEffectsController$Operation$State.class);
        return arg1;
    }

    /** values()[Landroidx/fragment/app/SpecialEffectsController$Operation$State; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.SpecialEffectsController$Operation$State[].class);
        return o0;
    }

    /** applyState(Landroid/view/View;)V */
    public static void applyState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.androidx.fragment.app.SpecialEffectsController$Operation$State$WhenMappings.$EnumSwitchMapping$0;
                    i1 = ((api.java.lang.Enum) self).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    o2 = "FragmentManager";
                    i3 = 2;
                    if (i0 == i1) { block = 14; continue; }
                case 1:
                    o1 = "SpecialEffectsController: Setting view ";
                    if (i0 == i3) { block = 11; continue; }
                case 2:
                    i4 = 3;
                    if (i0 == i4) { block = 8; continue; }
                case 3:
                    i4 = 4;
                    if (i0 == i4) { block = 5; continue; }
                case 4:
                    block = 21; continue;
                case 5:
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i3);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o1 = " to INVISIBLE";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.v(o2, o0);
                case 7:
                    ((api.android.view.View) arg1).setVisibility(i4);
                    block = 21; continue;
                case 8:
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i3);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o1 = " to GONE";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.v(o2, o0);
                case 10:
                    i0 = 8;
                    ((api.android.view.View) arg1).setVisibility(i0);
                    block = 21; continue;
                case 11:
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i3);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o1 = " to VISIBLE";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.v(o2, o0);
                case 13:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setVisibility(i0);
                    block = 21; continue;
                case 14:
                    o0 = ((api.android.view.View) arg1).getParent();
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    block = 17; continue;
                case 16:
                    i0 = 0;
                    o0 = null;
                case 17:
                    if (o0 == null) { block = 21; continue; }
                case 18:
                    i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i3);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "SpecialEffectsController: Removing view ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o3 = " from container ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.v(o2, o1);
                case 20:
                    ((api.android.view.ViewGroup) o0).removeView(arg1);
                case 21:
                    return;
            }
        }
    }
}
