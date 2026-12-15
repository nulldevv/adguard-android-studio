package lowered.androidx.viewpager2.widget;

/** AnimateLayoutChangeDetector.java (androidx.viewpager2.widget.AnimateLayoutChangeDetector) */
public final class AnimateLayoutChangeDetector {
    /** Landroid/view/ViewGroup$MarginLayoutParams; */
    public static Object ZERO_MARGIN_LAYOUT_PARAMS;
    /** Landroidx/recyclerview/widget/LinearLayoutManager; */
    public Object mLayoutManager;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.android.view.ViewGroup$MarginLayoutParams.$allocate();
        i1 = -1;
        ((api.android.view.ViewGroup$MarginLayoutParams) o0).$init(i1, i1);
        api.androidx.viewpager2.widget.AnimateLayoutChangeDetector.ZERO_MARGIN_LAYOUT_PARAMS = o0;
        i1 = 0;
        o1 = null;
        ((api.android.view.ViewGroup$MarginLayoutParams) o0).setMargins(i1, i1, i1, i1);
        return;
    }

    /** <init>(Landroidx/recyclerview/widget/LinearLayoutManager;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.viewpager2.widget.AnimateLayoutChangeDetector) self).mLayoutManager = arg1;
        return;
    }

    /** arePagesLaidOutContiguously()Z */
    public static int arePagesLaidOutContiguously(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.AnimateLayoutChangeDetector) self).mLayoutManager;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getChildCount();
                    i1 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = ((api.androidx.viewpager2.widget.AnimateLayoutChangeDetector) self).mLayoutManager;
                    i2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o2).getOrientation();
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    i2 = i1;
                    block = 5; continue;
                case 4:
                    i2 = i3;
                case 5:
                    i4 = 2;
                    o5 = new int[i4];
                    ((int[]) o5)[i1] = i4;
                    ((int[]) o5)[i3] = i0;
                    o4 = api.java.lang.Integer.TYPE;
                    o4 = api.java.lang.reflect.Array.newInstance(o4, o5);
                    o4 = bridge.Runtime.cast(o4, int[][].class);
                    i5 = i3;
                case 6:
                    if (i5 >= i0) { block = 21; continue; }
                case 7:
                    o6 = ((api.androidx.viewpager2.widget.AnimateLayoutChangeDetector) self).mLayoutManager;
                    o6 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o6).getChildAt(i5);
                    if (o6 == null) { block = 20; continue; }
                case 8:
                    o7 = ((api.android.view.View) o6).getLayoutParams();
                    i8 = (o7 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i8 == 0) { block = 10; continue; }
                case 9:
                    o7 = bridge.Runtime.cast(o7, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 11; continue;
                case 10:
                    o7 = api.androidx.viewpager2.widget.AnimateLayoutChangeDetector.ZERO_MARGIN_LAYOUT_PARAMS;
                case 11:
                    o8 = ((Object[]) o4)[i5];
                    if (i2 == 0) { block = 14; continue; }
                case 12:
                    i9 = ((api.android.view.View) o6).getLeft();
                    i10 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).leftMargin;
                case 13:
                    i9 = i9 - i10;
                    block = 15; continue;
                case 14:
                    i9 = ((api.android.view.View) o6).getTop();
                    i10 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).topMargin;
                    block = 13; continue;
                case 15:
                    ((int[]) o8)[i3] = i9;
                    o8 = ((Object[]) o4)[i5];
                    if (i2 == 0) { block = 18; continue; }
                case 16:
                    i6 = ((api.android.view.View) o6).getRight();
                    i7 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).rightMargin;
                case 17:
                    i6 = i6 + i7;
                    block = 19; continue;
                case 18:
                    i6 = ((api.android.view.View) o6).getBottom();
                    i7 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).bottomMargin;
                    block = 17; continue;
                case 19:
                    ((int[]) o8)[i1] = i6;
                    i5 = i5 + 1;
                    block = 6; continue;
                case 20:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "null view contained in the view hierarchy";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 21:
                    o2 = api.androidx.viewpager2.widget.AnimateLayoutChangeDetector$1.$allocate();
                    ((api.androidx.viewpager2.widget.AnimateLayoutChangeDetector$1) o2).$init(self);
                    api.java.util.Arrays.sort(o4, o2);
                    i2 = i1;
                case 22:
                    if (i2 >= i0) { block = 26; continue; }
                case 23:
                    i5 = i2 + -1;
                    o5 = ((Object[]) o4)[i5];
                    i5 = ((int[]) o5)[i1];
                    o6 = ((Object[]) o4)[i2];
                    i6 = ((int[]) o6)[i3];
                    if (i5 == i6) { block = 25; continue; }
                case 24:
                    return i3;
                case 25:
                    i2 = i2 + 1;
                    block = 22; continue;
                case 26:
                    o2 = ((Object[]) o4)[i3];
                    i5 = ((int[]) o2)[i1];
                    i2 = ((int[]) o2)[i3];
                    i5 = i5 - i2;
                    if (i2 > 0) { block = 30; continue; }
                case 27:
                    i0 = i0 - i1;
                    o0 = ((Object[]) o4)[i0];
                    i0 = ((int[]) o0)[i1];
                    if (i0 >= i5) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    return i1;
                case 30:
                    return i3;
            }
        }
    }

    /** hasRunningChangingLayoutTransition()Z */
    public static int hasRunningChangingLayoutTransition(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.AnimateLayoutChangeDetector) self).mLayoutManager;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.viewpager2.widget.AnimateLayoutChangeDetector) self).mLayoutManager;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o3).getChildAt(i2);
                    i3 = api.androidx.viewpager2.widget.AnimateLayoutChangeDetector.hasRunningChangingLayoutTransition(o3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** hasRunningChangingLayoutTransition(Landroid/view/View;)Z */
    public static int hasRunningChangingLayoutTransition$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    o0 = ((api.android.view.ViewGroup) arg1).getLayoutTransition();
                    i2 = 1;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.android.animation.LayoutTransition) o0).isChangingLayout();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i3 = i1;
                case 5:
                    if (i3 >= i0) { block = 9; continue; }
                case 6:
                    o4 = ((api.android.view.ViewGroup) arg1).getChildAt(i3);
                    i4 = api.androidx.viewpager2.widget.AnimateLayoutChangeDetector.hasRunningChangingLayoutTransition(o4);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i3 = i3 + 1;
                    block = 5; continue;
                case 9:
                    return i1;
            }
        }
    }

    /** mayHaveInterferingAnimations()Z */
    public static int mayHaveInterferingAnimations(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager2.widget.AnimateLayoutChangeDetector) self).arePagesLaidOutContiguously();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager2.widget.AnimateLayoutChangeDetector) self).mLayoutManager;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getChildCount();
                    if (i0 > i1) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.viewpager2.widget.AnimateLayoutChangeDetector) self).hasRunningChangingLayoutTransition();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    return i1;
            }
        }
    }
}
