package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver */
public final class RecyclerView$RecyclerViewDataObserver {
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object this$0;

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObserver) self).$init();
        return;
    }

    /** onChanged()V */
    public static void onChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).assertNotInLayoutOrScroll(o1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
                    i2 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o1).mStructureChanged = i2;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).processDataSetCompletelyChanged(i2);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapterHelper;
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).hasPendingUpdates();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** onItemRangeChanged(IILjava/lang/Object;)V */
    public static void onItemRangeChanged(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).assertNotInLayoutOrScroll(o1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapterHelper;
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).onItemRangeChanged(arg1, arg2, arg3);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).triggerUpdateProcessor();
                case 2:
                    return;
            }
        }
    }

    /** onItemRangeInserted(II)V */
    public static void onItemRangeInserted(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).assertNotInLayoutOrScroll(o1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapterHelper;
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).onItemRangeInserted(arg1, arg2);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).triggerUpdateProcessor();
                case 2:
                    return;
            }
        }
    }

    /** onItemRangeMoved(III)V */
    public static void onItemRangeMoved(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).assertNotInLayoutOrScroll(o1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapterHelper;
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).onItemRangeMoved(arg1, arg2, arg3);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).triggerUpdateProcessor();
                case 2:
                    return;
            }
        }
    }

    /** onItemRangeRemoved(II)V */
    public static void onItemRangeRemoved(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).assertNotInLayoutOrScroll(o1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapterHelper;
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).onItemRangeRemoved(arg1, arg2);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).triggerUpdateProcessor();
                case 2:
                    return;
            }
        }
    }

    /** triggerUpdateProcessor()V */
    public static void triggerUpdateProcessor(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.recyclerview.widget.RecyclerView.POST_UPDATES_ON_ANIMATION;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mHasFixedSize;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mIsAttached;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mUpdateChildViewsRunnable;
                    api.androidx.core.view.ViewCompat.postOnAnimation(o0, o1);
                    block = 5; continue;
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) self).this$0;
                    i1 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapterUpdateDuringMeasure = i1;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).requestLayout();
                case 5:
                    return;
            }
        }
    }
}
