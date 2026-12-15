package lowered.androidx.recyclerview.widget;

/** RecyclerView.java (androidx.recyclerview.widget.RecyclerView$Adapter) */
public abstract class RecyclerView$Adapter {
    public boolean mHasStableIds;
    /** Landroidx/recyclerview/widget/RecyclerView$AdapterDataObservable; */
    public Object mObservable;

    /** getItemCount()I */
    public abstract int getItemCount();

    /** onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public abstract void onBindViewHolder$(Object arg1, int arg2);

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public abstract Object onCreateViewHolder(Object arg1, int arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.recyclerview.widget.RecyclerView$AdapterDataObservable.$allocate();
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObservable) o0).$init();
        ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mObservable = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mHasStableIds = i0;
        return;
    }

    /** bindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public static void bindViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mPosition = arg2;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).hasStableIds();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).getItemId(arg2);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mItemId = l0;
                case 2:
                    i0 = 519;
                    i1 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).setFlags(i1, i0);
                    o0 = "RV OnBindView";
                    api.androidx.core.os.TraceCompat.beginSection(o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getUnmodifiedPayloads();
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).onBindViewHolder(arg1, arg2, o0);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).clearPayload();
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg2 = (arg1 instanceof api.androidx.recyclerview.widget.RecyclerView$LayoutParams ? 1 : 0);
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) arg1).mInsetsDirty = i1;
                case 4:
                    api.androidx.core.os.TraceCompat.endSection();
                    return;
            }
        }
    }

    /** createViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object createViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "RV CreateView";
                        api.androidx.core.os.TraceCompat.beginSection(o0);
                        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).onCreateViewHolder(arg1, arg2);
                        o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                        o0 = ((api.android.view.View) o0).getParent();
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mItemViewType = arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.androidx.core.os.TraceCompat.endSection();
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    try {
                        arg1 = api.java.lang.IllegalStateException.$allocate();
                        oA2 = "ViewHolder views must not be attached when created. Ensure that you are not passing \'true\' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)";
                        ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    api.androidx.core.os.TraceCompat.endSection();
                    throw (Throwable) arg1;
            }
        }
    }

    /** getItemId(I)J */
    public static long getItemId(Object self, int arg1) throws Throwable {
        long l0 = 0L;
        l0 = -1L;
        return l0;
    }

    /** getItemViewType(I)I */
    public static int getItemViewType(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** hasObservers()Z */
    public static int hasObservers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mObservable;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObservable) o0).hasObservers();
        return i0;
    }

    /** hasStableIds()Z */
    public static int hasStableIds(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mHasStableIds;
        return i0;
    }

    /** notifyDataSetChanged()V */
    public static void notifyDataSetChanged(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mObservable;
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObservable) o0).notifyChanged();
        return;
    }

    /** notifyItemChanged(I)V */
    public static void notifyItemChanged(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mObservable;
        i1 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObservable) o0).notifyItemRangeChanged(arg1, i1);
        return;
    }

    /** notifyItemChanged(ILjava/lang/Object;)V */
    public static void notifyItemChanged$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mObservable;
        i1 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObservable) o0).notifyItemRangeChanged(arg1, i1, arg2);
        return;
    }

    /** notifyItemInserted(I)V */
    public static void notifyItemInserted(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mObservable;
        i1 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObservable) o0).notifyItemRangeInserted(arg1, i1);
        return;
    }

    /** notifyItemMoved(II)V */
    public static void notifyItemMoved(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mObservable;
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObservable) o0).notifyItemMoved(arg1, arg2);
        return;
    }

    /** notifyItemRangeChanged(II)V */
    public static void notifyItemRangeChanged(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mObservable;
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObservable) o0).notifyItemRangeChanged(arg1, arg2);
        return;
    }

    /** notifyItemRangeChanged(IILjava/lang/Object;)V */
    public static void notifyItemRangeChanged$2(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mObservable;
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObservable) o0).notifyItemRangeChanged(arg1, arg2, arg3);
        return;
    }

    /** notifyItemRangeInserted(II)V */
    public static void notifyItemRangeInserted(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mObservable;
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObservable) o0).notifyItemRangeInserted(arg1, arg2);
        return;
    }

    /** notifyItemRangeRemoved(II)V */
    public static void notifyItemRangeRemoved(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mObservable;
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObservable) o0).notifyItemRangeRemoved(arg1, arg2);
        return;
    }

    /** notifyItemRemoved(I)V */
    public static void notifyItemRemoved(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mObservable;
        i1 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObservable) o0).notifyItemRangeRemoved(arg1, i1);
        return;
    }

    /** onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void onAttachedToRecyclerView(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V */
    public static void onBindViewHolder(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).onBindViewHolder(arg1, arg2);
        return;
    }

    /** onDetachedFromRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void onDetachedFromRecyclerView(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onFailedToRecycleView(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int onFailedToRecycleView(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** onViewAttachedToWindow(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onViewAttachedToWindow(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onViewDetachedFromWindow(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onViewDetachedFromWindow(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onViewRecycled(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void onViewRecycled(Object self, Object arg1) throws Throwable {
        return;
    }

    /** registerAdapterDataObserver(Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;)V */
    public static void registerAdapterDataObserver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mObservable;
        ((api.android.database.Observable) o0).registerObserver(arg1);
        return;
    }

    /** setHasStableIds(Z)V */
    public static void setHasStableIds(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).hasObservers();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mHasStableIds = arg1;
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Cannot change whether this adapter has stable IDs while the adapter has registered observers.";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** unregisterAdapterDataObserver(Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;)V */
    public static void unregisterAdapterDataObserver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).mObservable;
        ((api.android.database.Observable) o0).unregisterObserver(arg1);
        return;
    }
}
