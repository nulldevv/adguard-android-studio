package androidx.recyclerview.widget;

/** ItemTouchHelper.java */
class ItemTouchHelper$5 implements androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback {
    final androidx.recyclerview.widget.ItemTouchHelper this$0;

    public ItemTouchHelper$5(androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper) {
        this.this$0 = itemTouchHelper;
    }

    public int onGetChildDrawingOrder(int value, int value2) {
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper = this.this$0;
        android.view.View view = itemTouchHelper.mOverdrawChild;
        if (view != null) {
            int value3 = itemTouchHelper.mOverdrawChildPosition;
            if (value3 != -1) {
                int value4 = (value + -1);
                if (value2 != value4) {
                    if (value2 >= value3) {
                        return (value2 + 1);
                    }
                    return value2;
                }
                return value3;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView = itemTouchHelper.mRecyclerView;
            int value5 = ((android.view.ViewGroup) recyclerView).indexOfChild(view);
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper2 = this.this$0;
            itemTouchHelper2.mOverdrawChildPosition = value5;
            int value6 = (value + -1);
            if (value2 != value6) {
                if (value2 >= value5) {
                    return (value2 + 1);
                }
                return value2;
            }
            return value5;
        }
        return value2;
    }
}
