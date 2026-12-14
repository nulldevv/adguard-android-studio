package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.RecyclerView$AdapterDataObservable */
public final class RecyclerView$AdapterDataObservable {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.database.Observable) self).$init();
        return;
    }

    /** hasObservers()Z */
    public static int hasObservers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.android.database.Observable) self).mObservers;
        i0 = ((api.java.util.ArrayList) o0).isEmpty();
        i0 = i0 ^ 1;
        return i0;
    }

    /** notifyChanged()V */
    public static void notifyChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.database.Observable) self).mObservers;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.android.database.Observable) self).mObservers;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$AdapterDataObserver.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObserver) o1).onChanged();
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** notifyItemMoved(II)V */
    public static void notifyItemMoved(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.database.Observable) self).mObservers;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 1;
                    i0 = i0 - i1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.android.database.Observable) self).mObservers;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$AdapterDataObserver.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObserver) o2).onItemRangeMoved(arg1, arg2, i1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** notifyItemRangeChanged(II)V */
    public static void notifyItemRangeChanged(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObservable) self).notifyItemRangeChanged(arg1, arg2, o0);
        return;
    }

    /** notifyItemRangeChanged(IILjava/lang/Object;)V */
    public static void notifyItemRangeChanged$2(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.database.Observable) self).mObservers;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.android.database.Observable) self).mObservers;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$AdapterDataObserver.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObserver) o1).onItemRangeChanged(arg1, arg2, arg3);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** notifyItemRangeInserted(II)V */
    public static void notifyItemRangeInserted(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.database.Observable) self).mObservers;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.android.database.Observable) self).mObservers;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$AdapterDataObserver.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObserver) o1).onItemRangeInserted(arg1, arg2);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** notifyItemRangeRemoved(II)V */
    public static void notifyItemRangeRemoved(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.database.Observable) self).mObservers;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.android.database.Observable) self).mObservers;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$AdapterDataObserver.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObserver) o1).onItemRangeRemoved(arg1, arg2);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
