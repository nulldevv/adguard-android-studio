package lowered.androidx.transition;

/** androidx.transition.GhostViewHolder */
public final class GhostViewHolder {
    public boolean mAttached;
    /** Landroid/view/ViewGroup; */
    public Object mParent;

    /** <init>(Landroid/view/ViewGroup;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = ((api.android.view.View) arg1).getContext();
        ((api.android.widget.FrameLayout) self).$init(o0);
        i0 = 0;
        o0 = null;
        ((api.android.view.ViewGroup) self).setClipChildren(i0);
        ((api.androidx.transition.GhostViewHolder) self).mParent = arg1;
        i0 = api.androidx.transition.R$id.ghost_view_holder;
        ((api.android.view.View) arg1).setTag(i0, self);
        arg1 = ((api.androidx.transition.GhostViewHolder) self).mParent;
        arg1 = api.androidx.transition.ViewGroupUtils.getOverlay(arg1);
        ((api.androidx.transition.ViewGroupOverlayImpl) arg1).add(self);
        iA1 = 1;
        ((api.androidx.transition.GhostViewHolder) self).mAttached = iA1;
        return;
    }

    /** getHolder(Landroid/view/ViewGroup;)Landroidx/transition/GhostViewHolder; */
    public static Object getHolder(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.transition.R$id.ghost_view_holder;
        arg1 = ((api.android.view.View) arg1).getTag(i0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.GhostViewHolder.class);
        return arg1;
    }

    /** getInsertIndex(Ljava/util/ArrayList;)I */
    public static int getInsertIndex(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = i1 + -1;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 > i1) { block = 6; continue; }
                case 2:
                    i3 = i2 + i1;
                    i3 = i3 / 2;
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.transition.GhostViewPort.class);
                    o4 = ((api.androidx.transition.GhostViewPort) o4).mView;
                    api.androidx.transition.GhostViewHolder.getParents(o4, o0);
                    i4 = api.androidx.transition.GhostViewHolder.isOnTop(arg1, o0);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    i3 = i3 + 1;
                    i2 = i3;
                    block = 5; continue;
                case 4:
                    i3 = i3 + -1;
                    i1 = i3;
                case 5:
                    ((api.java.util.ArrayList) o0).clear();
                    block = 1; continue;
                case 6:
                    return i2;
            }
        }
    }

    /** getParents(Landroid/view/View;Ljava/util/ArrayList;)V */
    public static void getParents(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    api.androidx.transition.GhostViewHolder.getParents(o0, arg2);
                case 2:
                    ((api.java.util.ArrayList) arg2).add(arg1);
                    return;
            }
        }
    }

    /** isOnTop(Landroid/view/View;Landroid/view/View;)Z */
    public static int isOnTop(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    i1 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i2 = Float.floatToRawIntBits(((api.android.view.View) arg1).getZ());
                    i3 = Float.floatToRawIntBits(((api.android.view.View) arg2).getZ());
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 == 0) { block = 4; continue; }
                case 1:
                    iA0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getZ());
                    iA1 = Float.floatToRawIntBits(((api.android.view.View) arg2).getZ());
                    iA0 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA0), Float.intBitsToFloat(iA1));
                    if (iA0 <= 0) { block = 3; continue; }
                case 2:
                    i3 = i4;
                case 3:
                    return i3;
                case 4:
                    i2 = i3;
                case 5:
                    if (i2 >= i1) { block = 9; continue; }
                case 6:
                    i5 = api.androidx.transition.ViewGroupUtils.getChildDrawingOrder(o0, i2);
                    o5 = ((api.android.view.ViewGroup) o0).getChildAt(i5);
                    if (o5 != arg1) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    if (o5 != arg2) { block = 10; continue; }
                case 9:
                    i3 = i4;
                    block = 11; continue;
                case 10:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 11:
                    return i3;
            }
        }
    }

    /** isOnTop(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z */
    public static int isOnTop$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.ArrayList) arg1).isEmpty();
                    i1 = 1;
                    if (i0 != 0) { block = 12; continue; }
                case 1:
                    i0 = ((api.java.util.ArrayList) arg2).isEmpty();
                    if (i0 != 0) { block = 12; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    o2 = ((api.java.util.ArrayList) arg1).get(i0);
                    o3 = ((api.java.util.ArrayList) arg2).get(i0);
                    if (o2 == o3) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    i2 = ((api.java.util.ArrayList) arg1).size();
                    i3 = ((api.java.util.ArrayList) arg2).size();
                    i2 = api.java.lang.Math.min(i2, i3);
                    i3 = i1;
                case 5:
                    if (i3 >= i2) { block = 9; continue; }
                case 6:
                    o4 = ((api.java.util.ArrayList) arg1).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.android.view.View.class);
                    o5 = ((api.java.util.ArrayList) arg2).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.android.view.View.class);
                    if (o4 == o5) { block = 8; continue; }
                case 7:
                    iA0 = api.androidx.transition.GhostViewHolder.isOnTop$2(o4, o5);
                    return iA0;
                case 8:
                    i3 = i3 + 1;
                    block = 5; continue;
                case 9:
                    iA0 = ((api.java.util.ArrayList) arg2).size();
                    if (iA0 != i2) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = i0;
                case 12:
                    return i1;
            }
        }
    }

    /** addGhostView(Landroidx/transition/GhostViewPort;)V */
    public static void addGhostView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.transition.GhostViewPort) arg1).mView;
                    api.androidx.transition.GhostViewHolder.getParents(o1, o0);
                    i0 = ((api.androidx.transition.GhostViewHolder) self).getInsertIndex(o0);
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 < i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.view.ViewGroup) self).addView(arg1, i0);
                    block = 5; continue;
                case 4:
                    ((api.android.view.ViewGroup) self).addView(arg1);
                case 5:
                    return;
            }
        }
    }

    /** onViewAdded(Landroid/view/View;)V */
    public static void onViewAdded(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.transition.GhostViewHolder) self).mAttached;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) self).$parent$onViewAdded(arg1);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "This GhostViewHolder is detached!";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onViewRemoved(Landroid/view/View;)V */
    public static void onViewRemoved(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$onViewRemoved(arg1);
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    if (o0 == arg1) { block = 3; continue; }
                case 2:
                    iA1 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.transition.GhostViewHolder) self).mParent;
                    i0 = api.androidx.transition.R$id.ghost_view_holder;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) arg1).setTag(i0, o1);
                    arg1 = ((api.androidx.transition.GhostViewHolder) self).mParent;
                    arg1 = api.androidx.transition.ViewGroupUtils.getOverlay(arg1);
                    ((api.androidx.transition.ViewGroupOverlayImpl) arg1).remove(self);
                    ((api.androidx.transition.GhostViewHolder) self).mAttached = i2;
                case 4:
                    return;
            }
        }
    }

    /** popToOverlayTop()V */
    public static void popToOverlayTop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.transition.GhostViewHolder) self).mAttached;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.transition.GhostViewHolder) self).mParent;
                    o0 = api.androidx.transition.ViewGroupUtils.getOverlay(o0);
                    ((api.androidx.transition.ViewGroupOverlayImpl) o0).remove(self);
                    o0 = ((api.androidx.transition.GhostViewHolder) self).mParent;
                    o0 = api.androidx.transition.ViewGroupUtils.getOverlay(o0);
                    ((api.androidx.transition.ViewGroupOverlayImpl) o0).add(self);
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "This GhostViewHolder is detached!";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
