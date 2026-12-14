package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.SnapHelper$1 */
public final class SnapHelper$1 {
    public boolean mScrolled;
    /** Landroidx/recyclerview/widget/SnapHelper; */
    public Object this$0;

    /** <init>(Landroidx/recyclerview/widget/SnapHelper;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.recyclerview.widget.SnapHelper$1) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView$OnScrollListener) self).$init();
        iA1 = 0;
        arg1 = null;
        ((api.androidx.recyclerview.widget.SnapHelper$1) self).mScrolled = iA1;
        return;
    }

    /** onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V */
    public static void onScrollStateChanged(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$OnScrollListener) self).$parent$onScrollStateChanged(arg1, arg2);
                    if (arg2 != 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.SnapHelper$1) self).mScrolled;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.SnapHelper$1) self).mScrolled = iA1;
                    arg1 = ((api.androidx.recyclerview.widget.SnapHelper$1) self).this$0;
                    ((api.androidx.recyclerview.widget.SnapHelper) arg1).snapToTargetExistingView();
                case 3:
                    return;
            }
        }
    }

    /** onScrolled(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void onScrolled(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    ((api.androidx.recyclerview.widget.SnapHelper$1) self).mScrolled = iA1;
                case 3:
                    return;
            }
        }
    }
}
