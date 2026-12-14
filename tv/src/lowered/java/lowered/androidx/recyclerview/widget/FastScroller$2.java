package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.FastScroller$2 */
public final class FastScroller$2 {
    /** Landroidx/recyclerview/widget/FastScroller; */
    public Object this$0;

    /** <init>(Landroidx/recyclerview/widget/FastScroller;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.FastScroller$2) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView$OnScrollListener) self).$init();
        return;
    }

    /** onScrolled(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void onScrolled(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        oA2 = ((api.androidx.recyclerview.widget.FastScroller$2) self).this$0;
        arg3 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).computeHorizontalScrollOffset();
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).computeVerticalScrollOffset();
        ((api.androidx.recyclerview.widget.FastScroller) oA2).updateScrollPosition(arg3, iA1);
        return;
    }
}
