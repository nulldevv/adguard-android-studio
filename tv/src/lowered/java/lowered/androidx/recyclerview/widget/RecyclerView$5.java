package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.RecyclerView$5 */
public final class RecyclerView$5 {
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object this$0;

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** addView(Landroid/view/View;I)V */
    public static void addView(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
        ((api.android.view.ViewGroup) o0).addView(arg1, arg2);
        oA2 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
        ((api.androidx.recyclerview.widget.RecyclerView) oA2).dispatchChildAttached(arg1);
        return;
    }

    /** attachViewToParent(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V */
    public static void attachViewToParent(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).isTmpDetached();
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).shouldIgnore();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    arg3 = "Called attach on a child which is not detached: ";
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    ((api.java.lang.StringBuilder) oA2).append$2(o0);
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView) arg3).exceptionLabel();
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 5:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).clearTmpDetachFlag();
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
                    api.androidx.recyclerview.widget.RecyclerView.access$000(o0, arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** detachViewFromParent(I)V */
    public static void detachViewFromParent(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).getChildAt(arg1);
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o0);
                    if (o0 == null) { block = 7; continue; }
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).isTmpDetached();
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).shouldIgnore();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "called detach on an already detached child ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).exceptionLabel();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 6:
                    i1 = 256;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).addFlags(i1);
                case 7:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
                    api.androidx.recyclerview.widget.RecyclerView.access$100(o0, arg1);
                    return;
            }
        }
    }

    /** getChildAt(I)Landroid/view/View; */
    public static Object getChildAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
        oA1 = ((api.android.view.ViewGroup) o0).getChildAt(arg1);
        return oA1;
    }

    /** getChildCount()I */
    public static int getChildCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
        i0 = ((api.android.view.ViewGroup) o0).getChildCount();
        return i0;
    }

    /** getChildViewHolder(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object getChildViewHolder(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
        return arg1;
    }

    /** indexOfChild(Landroid/view/View;)I */
    public static int indexOfChild(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
        iA1 = ((api.android.view.ViewGroup) o0).indexOfChild(arg1);
        return iA1;
    }

    /** onEnteredHiddenState(Landroid/view/View;)V */
    public static void onEnteredHiddenState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).onEnteredHiddenState(o0);
                case 2:
                    return;
            }
        }
    }

    /** onLeftHiddenState(Landroid/view/View;)V */
    public static void onLeftHiddenState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).onLeftHiddenState(o0);
                case 2:
                    return;
            }
        }
    }

    /** removeAllViews()V */
    public static void removeAllViews(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).getChildAt(i1);
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o3).dispatchChildDetached(o2);
                    ((api.android.view.View) o2).clearAnimation();
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
                    ((api.android.view.ViewGroup) o0).removeAllViews();
                    return;
            }
        }
    }

    /** removeViewAt(I)V */
    public static void removeViewAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
                    o0 = ((api.android.view.ViewGroup) o0).getChildAt(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).dispatchChildDetached(o0);
                    ((api.android.view.View) o0).clearAnimation();
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$5) self).this$0;
                    ((api.android.view.ViewGroup) o0).removeViewAt(arg1);
                    return;
            }
        }
    }
}
