package lowered.androidx.coordinatorlayout.widget;

/** CoordinatorLayout.java (androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState) */
public final class CoordinatorLayout$SavedState {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    /** Landroid/util/SparseArray; */
    public Object behaviorStates;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState$1.$allocate();
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState$1) o0).$init();
        api.androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.customview.view.AbsSavedState) self).$init(arg1, arg2);
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    o1 = new int[i0];
                    ((api.android.os.Parcel) arg1).readIntArray(o1);
                    arg1 = ((api.android.os.Parcel) arg1).readParcelableArray(arg2);
                    arg2 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) arg2).$init(i0);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState) self).behaviorStates = arg2;
                    iA2 = 0;
                    arg2 = null;
                case 1:
                    if (iA2 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState) self).behaviorStates;
                    i3 = ((int[]) o1)[iA2];
                    o4 = ((Object[]) arg1)[iA2];
                    ((api.android.util.SparseArray) o2).append(i3, o4);
                    iA2 = iA2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Landroid/os/Parcelable;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.customview.view.AbsSavedState) self).$init(arg1);
        return;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.customview.view.AbsSavedState) self).$parent$writeToParcel(arg1, arg2);
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState) self).behaviorStates;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.util.SparseArray) o0).size();
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    ((api.android.os.Parcel) arg1).writeInt(i0);
                    o2 = new int[i0];
                    o3 = new api.android.os.Parcelable[i0];
                case 4:
                    if (i1 >= i0) { block = 6; continue; }
                case 5:
                    o4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState) self).behaviorStates;
                    i4 = ((api.android.util.SparseArray) o4).keyAt(i1);
                    ((int[]) o2)[i1] = i4;
                    o4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState) self).behaviorStates;
                    o4 = ((api.android.util.SparseArray) o4).valueAt(i1);
                    o4 = bridge.Runtime.cast(o4, api.android.os.Parcelable.class);
                    ((Object[]) o3)[i1] = o4;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    ((api.android.os.Parcel) arg1).writeIntArray(o2);
                    ((api.android.os.Parcel) arg1).writeParcelableArray(o3, arg2);
                    return;
            }
        }
    }
}
