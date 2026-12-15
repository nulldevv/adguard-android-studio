package lowered.androidx.constraintlayout.widget;

/** SharedValues.java (androidx.constraintlayout.widget.SharedValues) */
public final class SharedValues {
    public static final int UNSET = -1;
    /** Landroid/util/SparseIntArray; */
    public Object mValues;
    /** Ljava/util/HashMap; */
    public Object mValuesListeners;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) o0).$init();
        ((api.androidx.constraintlayout.widget.SharedValues) self).mValues = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.widget.SharedValues) self).mValuesListeners = o0;
        return;
    }

    /** addListener(ILandroidx/constraintlayout/widget/SharedValues$SharedValuesListener;)V */
    public static void addListener(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.SharedValues) self).mValuesListeners;
                    o1 = api.java.lang.Integer.valueOf(arg1);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.HashSet.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    o1 = ((api.androidx.constraintlayout.widget.SharedValues) self).mValuesListeners;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.java.util.HashMap) o1).put(oA1, o0);
                case 2:
                    oA1 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) oA1).$init(arg2);
                    ((api.java.util.HashSet) o0).add(oA1);
                    return;
            }
        }
    }

    /** clearListeners()V */
    public static void clearListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.SharedValues) self).mValuesListeners;
        ((api.java.util.HashMap) o0).clear();
        return;
    }

    /** fireNewValue(II)V */
    public static void fireNewValue(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.SharedValues) self).mValues;
                    i1 = -1;
                    i0 = ((api.android.util.SparseIntArray) o0).get(arg1, i1);
                    if (i0 != arg2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.constraintlayout.widget.SharedValues) self).mValues;
                    ((api.android.util.SparseIntArray) o1).put(arg1, arg2);
                    o1 = ((api.androidx.constraintlayout.widget.SharedValues) self).mValuesListeners;
                    o2 = api.java.lang.Integer.valueOf(arg1);
                    o1 = ((api.java.util.HashMap) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.java.util.HashSet.class);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = ((api.java.util.HashSet) o1).iterator();
                    i3 = 0;
                    o3 = null;
                case 5:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.ref.WeakReference.class);
                    o4 = ((api.java.lang.ref.Reference) o4).get();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.widget.SharedValues$SharedValuesListener.class);
                    if (o4 == null) { block = 8; continue; }
                case 7:
                    ((api.androidx.constraintlayout.widget.SharedValues$SharedValuesListener) o4).onNewValue(arg1, arg2, i0);
                    block = 5; continue;
                case 8:
                    i3 = 1;
                    block = 5; continue;
                case 9:
                    if (i3 == 0) { block = 15; continue; }
                case 10:
                    oA1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA1).$init();
                    oA2 = ((api.java.util.HashSet) o1).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) oA2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.ref.WeakReference.class);
                    o2 = ((api.java.lang.ref.Reference) o0).get();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.widget.SharedValues$SharedValuesListener.class);
                    if (o2 != null) { block = 11; continue; }
                case 13:
                    ((api.java.util.List) oA1).add(o0);
                    block = 11; continue;
                case 14:
                    ((api.java.util.AbstractCollection) o1).removeAll(oA1);
                case 15:
                    return;
            }
        }
    }

    /** getValue(I)I */
    public static int getValue(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.widget.SharedValues) self).mValues;
        i1 = -1;
        arg1 = ((api.android.util.SparseIntArray) o0).get(arg1, i1);
        return arg1;
    }

    /** removeListener(ILandroidx/constraintlayout/widget/SharedValues$SharedValuesListener;)V */
    public static void removeListener(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.SharedValues) self).mValuesListeners;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.HashMap) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.util.HashSet.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.util.HashSet) oA1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.ref.WeakReference.class);
                    o3 = ((api.java.lang.ref.Reference) o2).get();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.widget.SharedValues$SharedValuesListener.class);
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    if (o3 != arg2) { block = 3; continue; }
                case 6:
                    ((api.java.util.List) o0).add(o2);
                    block = 3; continue;
                case 7:
                    ((api.java.util.AbstractCollection) oA1).removeAll(o0);
                    return;
            }
        }
    }

    /** removeListener(Landroidx/constraintlayout/widget/SharedValues$SharedValuesListener;)V */
    public static void removeListener$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.SharedValues) self).mValuesListeners;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.androidx.constraintlayout.widget.SharedValues) self).removeListener(i1, arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
