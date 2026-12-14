package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.ItemTouchHelper$3 */
public final class ItemTouchHelper$3 {
    /** Landroidx/recyclerview/widget/ItemTouchHelper; */
    public Object this$0;
    /** Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public Object val$prevSelected;
    public int val$swipeDir;

    /** <init>(Landroidx/recyclerview/widget/ItemTouchHelper;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIFFFFILandroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, float arg5, float arg6, float arg7, float arg8, int arg9, Object arg10) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits7 = Float.floatToRawIntBits(arg7);
        int bits8 = Float.floatToRawIntBits(arg8);
        Object o0 = null, o1 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o8 = self;
        o0 = arg1;
        ((api.androidx.recyclerview.widget.ItemTouchHelper$3) o8).this$0 = o0;
        i0 = arg9;
        ((api.androidx.recyclerview.widget.ItemTouchHelper$3) o8).val$swipeDir = i0;
        o0 = arg10;
        ((api.androidx.recyclerview.widget.ItemTouchHelper$3) o8).val$prevSelected = o0;
        o0 = self;
        o1 = arg2;
        i2 = arg3;
        i3 = arg4;
        i4 = bits5;
        i5 = bits6;
        i6 = bits7;
        i7 = bits8;
        ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o0).$init(o1, i2, i3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) self).$parent$onAnimationEnd(arg1);
                    iA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) self).mOverridden;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$3) self).val$swipeDir;
                    if (iA1 > 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$3) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) arg1).mCallback;
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) arg1).mRecyclerView;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$3) self).val$prevSelected;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o0).clearView(arg1, o1);
                    block = 6; continue;
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$3) self).this$0;
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) arg1).mPendingCleanup;
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper$3) self).val$prevSelected;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    ((api.java.util.List) arg1).add(o0);
                    iA1 = 1;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) self).mIsPendingCleanup = iA1;
                    iA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$3) self).val$swipeDir;
                    if (iA1 <= 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper$3) self).this$0;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).postDispatchSwipe(self, iA1);
                case 6:
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$3) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) arg1).mOverdrawChild;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$3) self).val$prevSelected;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).itemView;
                    if (o0 != o1) { block = 8; continue; }
                case 7:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) arg1).removeChildDrawingOrderCallbackIfNecessary(o1);
                case 8:
                    return;
            }
        }
    }
}
