package lowered.com.google.android.material.internal;

/** CheckableGroup.java (com.google.android.material.internal.CheckableGroup) */
public final class CheckableGroup {
    /** Ljava/util/Map; */
    public Object checkables;
    /** Ljava/util/Set; */
    public Object checkedIds;
    /** Lcom/google/android/material/internal/CheckableGroup$OnCheckedStateChangeListener; */
    public Object onCheckedStateChangeListener;
    public boolean selectionRequired;
    public boolean singleSelection;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.com.google.android.material.internal.CheckableGroup) self).checkables = o0;
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.com.google.android.material.internal.CheckableGroup) self).checkedIds = o0;
        return;
    }

    /** access$000(Lcom/google/android/material/internal/CheckableGroup;Lcom/google/android/material/internal/MaterialCheckable;)Z */
    public static int access$000(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.internal.CheckableGroup) arg1).checkInternal(arg2);
        return iA0;
    }

    /** access$100(Lcom/google/android/material/internal/CheckableGroup;)Z */
    public static int access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.internal.CheckableGroup) arg1).selectionRequired;
        return iA0;
    }

    /** access$200(Lcom/google/android/material/internal/CheckableGroup;Lcom/google/android/material/internal/MaterialCheckable;Z)Z */
    public static int access$200(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.internal.CheckableGroup) arg1).uncheckInternal(arg2, arg3);
        return iA0;
    }

    /** access$300(Lcom/google/android/material/internal/CheckableGroup;)V */
    public static void access$300(Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.CheckableGroup) arg1).onCheckedStateChanged();
        return;
    }

    /** checkInternal(Lcom/google/android/material/internal/MaterialCheckable;)Z */
    public static int checkInternal(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.MaterialCheckable) arg1).getId();
                    o1 = ((api.com.google.android.material.internal.CheckableGroup) self).checkedIds;
                    o2 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.java.util.Set) o1).contains(o2);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    o1 = ((api.com.google.android.material.internal.CheckableGroup) self).checkables;
                    i3 = ((api.com.google.android.material.internal.CheckableGroup) self).getSingleCheckedId();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o1 = ((api.java.util.Map) o1).get(o3);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.internal.MaterialCheckable.class);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.internal.CheckableGroup) self).uncheckInternal(o1, i2);
                case 4:
                    o1 = ((api.com.google.android.material.internal.CheckableGroup) self).checkedIds;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i0 = ((api.java.util.Set) o1).add(o0);
                    i1 = ((api.android.widget.Checkable) arg1).isChecked();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    i1 = 1;
                    ((api.android.widget.Checkable) arg1).setChecked(i1);
                case 6:
                    return i0;
            }
        }
    }

    /** onCheckedStateChanged()V */
    public static void onCheckedStateChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CheckableGroup) self).onCheckedStateChangeListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.internal.CheckableGroup) self).getCheckedIds();
                    ((api.com.google.android.material.internal.CheckableGroup$OnCheckedStateChangeListener) o0).onCheckedStateChanged(o1);
                case 2:
                    return;
            }
        }
    }

    /** uncheckInternal(Lcom/google/android/material/internal/MaterialCheckable;Z)Z */
    public static int uncheckInternal(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.MaterialCheckable) arg1).getId();
                    o1 = ((api.com.google.android.material.internal.CheckableGroup) self).checkedIds;
                    o2 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.java.util.Set) o1).contains(o2);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    if (arg2 == 0) { block = 6; continue; }
                case 3:
                    oA2 = ((api.com.google.android.material.internal.CheckableGroup) self).checkedIds;
                    arg2 = ((api.java.util.Set) oA2).size();
                    i1 = 1;
                    if (arg2 != i1) { block = 6; continue; }
                case 4:
                    oA2 = ((api.com.google.android.material.internal.CheckableGroup) self).checkedIds;
                    o3 = api.java.lang.Integer.valueOf(i0);
                    arg2 = ((api.java.util.Set) oA2).contains(o3);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    ((api.android.widget.Checkable) arg1).setChecked(i1);
                    return i2;
                case 6:
                    oA2 = ((api.com.google.android.material.internal.CheckableGroup) self).checkedIds;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg2 = ((api.java.util.Set) oA2).remove(o0);
                    i0 = ((api.android.widget.Checkable) arg1).isChecked();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.android.widget.Checkable) arg1).setChecked(i2);
                case 8:
                    return arg2;
            }
        }
    }

    /** addCheckable(Lcom/google/android/material/internal/MaterialCheckable;)V */
    public static void addCheckable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CheckableGroup) self).checkables;
                    i1 = ((api.com.google.android.material.internal.MaterialCheckable) arg1).getId();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Map) o0).put(o1, arg1);
                    i0 = ((api.android.widget.Checkable) arg1).isChecked();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CheckableGroup) self).checkInternal(arg1);
                case 2:
                    o0 = api.com.google.android.material.internal.CheckableGroup$1.$allocate();
                    ((api.com.google.android.material.internal.CheckableGroup$1) o0).$init(self);
                    ((api.com.google.android.material.internal.MaterialCheckable) arg1).setInternalOnCheckedChangeListener(o0);
                    return;
            }
        }
    }

    /** check(I)V */
    public static void check(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CheckableGroup) self).checkables;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.internal.MaterialCheckable.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.com.google.android.material.internal.CheckableGroup) self).checkInternal(oA1);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.internal.CheckableGroup) self).onCheckedStateChanged();
                case 4:
                    return;
            }
        }
    }

    /** clearCheck()V */
    public static void clearCheck(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CheckableGroup) self).checkedIds;
                    i0 = ((api.java.util.Set) o0).isEmpty();
                    i0 = i0 ^ 1;
                    o1 = ((api.com.google.android.material.internal.CheckableGroup) self).checkables;
                    o1 = ((api.java.util.Map) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.internal.MaterialCheckable.class);
                    i3 = 0;
                    o3 = null;
                    ((api.com.google.android.material.internal.CheckableGroup) self).uncheckInternal(o2, i3);
                    block = 1; continue;
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.internal.CheckableGroup) self).onCheckedStateChanged();
                case 5:
                    return;
            }
        }
    }

    /** getCheckedIds()Ljava/util/Set; */
    public static Object getCheckedIds(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.HashSet.$allocate();
        o1 = ((api.com.google.android.material.internal.CheckableGroup) self).checkedIds;
        ((api.java.util.HashSet) o0).$init(o1);
        return o0;
    }

    /** getCheckedIdsSortedByChildOrder(Landroid/view/ViewGroup;)Ljava/util/List; */
    public static Object getCheckedIdsSortedByChildOrder(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CheckableGroup) self).getCheckedIds();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i2 >= i3) { block = 6; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i2);
                    i4 = (o3 instanceof api.com.google.android.material.internal.MaterialCheckable ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    i4 = ((api.android.view.View) o3).getId();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    i4 = ((api.java.util.Set) o0).contains(o4);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    i3 = ((api.android.view.View) o3).getId();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.List) o1).add(o3);
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return o1;
            }
        }
    }

    /** getSingleCheckedId()I */
    public static int getSingleCheckedId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.CheckableGroup) self).singleSelection;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.CheckableGroup) self).checkedIds;
                    i0 = ((api.java.util.Set) o0).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.internal.CheckableGroup) self).checkedIds;
                    o0 = ((api.java.util.Set) o0).iterator();
                    o0 = ((api.java.util.Iterator) o0).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 4; continue;
                case 3:
                    i0 = -1;
                case 4:
                    return i0;
            }
        }
    }

    /** isSelectionRequired()Z */
    public static int isSelectionRequired(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.CheckableGroup) self).selectionRequired;
        return i0;
    }

    /** isSingleSelection()Z */
    public static int isSingleSelection(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.CheckableGroup) self).singleSelection;
        return i0;
    }

    /** removeCheckable(Lcom/google/android/material/internal/MaterialCheckable;)V */
    public static void removeCheckable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.MaterialCheckable) arg1).setInternalOnCheckedChangeListener(o0);
        o0 = ((api.com.google.android.material.internal.CheckableGroup) self).checkables;
        i1 = ((api.com.google.android.material.internal.MaterialCheckable) arg1).getId();
        o1 = api.java.lang.Integer.valueOf(i1);
        ((api.java.util.Map) o0).remove(o1);
        o0 = ((api.com.google.android.material.internal.CheckableGroup) self).checkedIds;
        iA1 = ((api.com.google.android.material.internal.MaterialCheckable) arg1).getId();
        arg1 = api.java.lang.Integer.valueOf(iA1);
        ((api.java.util.Set) o0).remove(arg1);
        return;
    }

    /** setOnCheckedStateChangeListener(Lcom/google/android/material/internal/CheckableGroup$OnCheckedStateChangeListener;)V */
    public static void setOnCheckedStateChangeListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.CheckableGroup) self).onCheckedStateChangeListener = arg1;
        return;
    }

    /** setSelectionRequired(Z)V */
    public static void setSelectionRequired(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.CheckableGroup) self).selectionRequired = arg1;
        return;
    }

    /** setSingleSelection(Z)V */
    public static void setSingleSelection(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.CheckableGroup) self).singleSelection;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CheckableGroup) self).singleSelection = arg1;
                    ((api.com.google.android.material.internal.CheckableGroup) self).clearCheck();
                case 2:
                    return;
            }
        }
    }

    /** uncheck(I)V */
    public static void uncheck(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CheckableGroup) self).checkables;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.internal.MaterialCheckable.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.google.android.material.internal.CheckableGroup) self).selectionRequired;
                    arg1 = ((api.com.google.android.material.internal.CheckableGroup) self).uncheckInternal(oA1, i0);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.internal.CheckableGroup) self).onCheckedStateChanged();
                case 4:
                    return;
            }
        }
    }
}
