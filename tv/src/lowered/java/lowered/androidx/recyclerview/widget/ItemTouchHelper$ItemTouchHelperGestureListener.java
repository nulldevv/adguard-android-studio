package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener */
public final class ItemTouchHelper$ItemTouchHelperGestureListener {
    public boolean mShouldReactToLongPress;
    /** Landroidx/recyclerview/widget/ItemTouchHelper; */
    public Object this$0;

    /** <init>(Landroidx/recyclerview/widget/ItemTouchHelper;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener) self).this$0 = arg1;
        ((api.android.view.GestureDetector$SimpleOnGestureListener) self).$init();
        iA1 = 1;
        ((api.androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener) self).mShouldReactToLongPress = iA1;
        return;
    }

    /** doNotReactToLongPress()V */
    public static void doNotReactToLongPress(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener) self).mShouldReactToLongPress = i0;
        return;
    }

    /** onDown(Landroid/view/MotionEvent;)Z */
    public static int onDown(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        return iA1;
    }

    /** onLongPress(Landroid/view/MotionEvent;)V */
    public static void onLongPress(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener) self).mShouldReactToLongPress;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).findChildView(arg1);
                    if (o0 == null) { block = 9; continue; }
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o1).mRecyclerView;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o1).getChildViewHolder(o0);
                    if (o0 == null) { block = 9; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener) self).this$0;
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o1).mCallback;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o1).mRecyclerView;
                    i1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o2).hasDragFlag(o1, o0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    i1 = 0;
                    o1 = null;
                    i1 = ((api.android.view.MotionEvent) arg1).getPointerId(i1);
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener) self).this$0;
                    i2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o2).mActivePointerId;
                    if (i1 != i2) { block = 9; continue; }
                case 7:
                    i1 = ((api.android.view.MotionEvent) arg1).findPointerIndex(i2);
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i1));
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i1));
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener) self).this$0;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o1).mInitialTouchX = Float.intBitsToFloat(i2);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o1).mInitialTouchY = Float.intBitsToFloat(iA1);
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o1).mDy = Float.intBitsToFloat(iA1);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o1).mDx = Float.intBitsToFloat(iA1);
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o1).mCallback;
                    iA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) arg1).isLongPressDragEnabled();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener) self).this$0;
                    i1 = 2;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) arg1).select(o0, i1);
                case 9:
                    return;
            }
        }
    }
}
