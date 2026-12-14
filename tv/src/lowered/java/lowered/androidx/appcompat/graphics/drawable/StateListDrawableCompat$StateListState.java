package lowered.androidx.appcompat.graphics.drawable;

/** androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState */
public final class StateListDrawableCompat$StateListState {
    /** [[I */
    public int[][] mStateSets;

    /** <init>(Landroidx/appcompat/graphics/drawable/StateListDrawableCompat$StateListState;Landroidx/appcompat/graphics/drawable/StateListDrawableCompat;Landroid/content/res/Resources;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).$init(arg1, arg2, arg3);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) arg1).mStateSets;
                    ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) self).mStateSets = arg1;
                    block = 3; continue;
                case 2:
                    iA1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).getCapacity();
                    arg1 = new int[iA1][];
                    ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) self).mStateSets = arg1;
                case 3:
                    return;
            }
        }
    }

    /** addStateSet([ILandroid/graphics/drawable/Drawable;)I */
    public static int addStateSet(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        iA2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).addChild(arg2);
        o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) self).mStateSets;
        ((Object[]) o0)[iA2] = arg1;
        return iA2;
    }

    /** growArray(II)V */
    public static void growArray(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i1 = 0;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).$parent$growArray(arg1, arg2);
        oA2 = new int[arg2][];
        o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) self).mStateSets;
        i1 = 0;
        o1 = null;
        api.java.lang.System.arraycopy(o0, i1, oA2, i1, arg1);
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) self).mStateSets = oA2;
        return;
    }

    /** indexOfStateSet([I)I */
    public static int indexOfStateSet(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) self).mStateSets;
                    i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).getChildCount();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    i3 = api.android.util.StateSet.stateSetMatches(o3, arg1);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** mutate()V */
    public static void mutate(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) self).mStateSets;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o1 = new int[i1][];
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) self).mStateSets;
                    o2 = ((Object[]) o2)[i0];
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.arrays.int$1) o2).$clone();
                    o2 = bridge.Runtime.cast(o2, int[].class);
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    ((Object[]) o1)[i0] = o2;
                    i0 = i0 + -1;
                    block = 1; continue;
                case 6:
                    ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat$StateListState) self).mStateSets = o1;
                    return;
            }
        }
    }

    /** newDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object newDrawable(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.appcompat.graphics.drawable.StateListDrawableCompat.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) o0).$init(self, o1);
        return o0;
    }

    /** newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable; */
    public static Object newDrawable$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.graphics.drawable.StateListDrawableCompat.$allocate();
        ((api.androidx.appcompat.graphics.drawable.StateListDrawableCompat) o0).$init(self, arg1);
        return o0;
    }
}
