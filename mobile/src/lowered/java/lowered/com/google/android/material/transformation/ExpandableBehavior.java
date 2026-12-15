package lowered.com.google.android.material.transformation;

/** ExpandableBehavior.java (com.google.android.material.transformation.ExpandableBehavior) */
public abstract class ExpandableBehavior {
    public static final int STATE_COLLAPSED = 2;
    public static final int STATE_EXPANDED = 1;
    public static int STATE_UNINITIALIZED;
    public int currentState;

    /** layoutDependsOn(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z */
    public abstract boolean layoutDependsOn(Object arg1, Object arg2, Object arg3);

    /** onExpandedStateChange(Landroid/view/View;Landroid/view/View;ZZ)Z */
    public abstract boolean onExpandedStateChange(Object arg1, Object arg2, boolean arg3, boolean arg4);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.transformation.ExpandableBehavior) self).currentState = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init(arg1, arg2);
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.transformation.ExpandableBehavior) self).currentState = iA1;
        return;
    }

    /** access$000(Lcom/google/android/material/transformation/ExpandableBehavior;)I */
    public static int access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.transformation.ExpandableBehavior) arg1).currentState;
        return iA0;
    }

    /** didStateChange(Z)Z */
    public static int didStateChange(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg1 == 0) { block = 5; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.transformation.ExpandableBehavior) self).currentState;
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    i2 = 2;
                    if (arg1 != i2) { block = 4; continue; }
                case 3:
                    i0 = i1;
                case 4:
                    return i0;
                case 5:
                    arg1 = ((api.com.google.android.material.transformation.ExpandableBehavior) self).currentState;
                    if (arg1 != i1) { block = 7; continue; }
                case 6:
                    i0 = i1;
                case 7:
                    return i0;
            }
        }
    }

    /** from(Landroid/view/View;Ljava/lang/Class;)Lcom/google/android/material/transformation/ExpandableBehavior; */
    public static Object from(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    i0 = (arg1 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg1).getBehavior();
                    i0 = (arg1 instanceof api.com.google.android.material.transformation.ExpandableBehavior ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.lang.Class) arg2).cast(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.transformation.ExpandableBehavior.class);
                    return arg1;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "The view is not associated with ExpandableBehavior";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "The view is not a child of CoordinatorLayout";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** findExpandableWidget(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Lcom/google/android/material/expandable/ExpandableWidget; */
    public static Object findExpandableWidget(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).getDependencies(arg2);
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.List) o0).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    i4 = ((api.com.google.android.material.transformation.ExpandableBehavior) self).layoutDependsOn(arg1, arg2, o3);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.expandable.ExpandableWidget.class);
                    return o3;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** onDependentViewChanged(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z */
    public static int onDependentViewChanged(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.android.material.expandable.ExpandableWidget.class);
                    iA1 = ((api.com.google.android.material.expandable.ExpandableWidget) arg3).isExpanded();
                    iA1 = ((api.com.google.android.material.transformation.ExpandableBehavior) self).didStateChange(iA1);
                    if (iA1 == 0) { block = 5; continue; }
                case 1:
                    iA1 = ((api.com.google.android.material.expandable.ExpandableWidget) arg3).isExpanded();
                    i0 = 1;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = i0;
                    block = 4; continue;
                case 3:
                    iA1 = 2;
                case 4:
                    ((api.com.google.android.material.transformation.ExpandableBehavior) self).currentState = iA1;
                    arg1 = arg3;
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    iA3 = ((api.com.google.android.material.expandable.ExpandableWidget) arg3).isExpanded();
                    iA1 = ((api.com.google.android.material.transformation.ExpandableBehavior) self).onExpandedStateChange(arg1, arg2, iA3, i0);
                    return iA1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z */
    public static int onLayoutChild(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.androidx.core.view.ViewCompat.isLaidOut(arg2);
                    if (arg3 != 0) { block = 7; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.transformation.ExpandableBehavior) self).findExpandableWidget(arg1, arg2);
                    if (arg1 == null) { block = 7; continue; }
                case 2:
                    arg3 = ((api.com.google.android.material.expandable.ExpandableWidget) arg1).isExpanded();
                    arg3 = ((api.com.google.android.material.transformation.ExpandableBehavior) self).didStateChange(arg3);
                    if (arg3 == 0) { block = 7; continue; }
                case 3:
                    arg3 = ((api.com.google.android.material.expandable.ExpandableWidget) arg1).isExpanded();
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    arg3 = 1;
                    block = 6; continue;
                case 5:
                    arg3 = 2;
                case 6:
                    ((api.com.google.android.material.transformation.ExpandableBehavior) self).currentState = arg3;
                    o0 = ((api.android.view.View) arg2).getViewTreeObserver();
                    o1 = api.com.google.android.material.transformation.ExpandableBehavior$1.$allocate();
                    ((api.com.google.android.material.transformation.ExpandableBehavior$1) o1).$init(self, arg2, arg3, arg1);
                    ((api.android.view.ViewTreeObserver) o0).addOnPreDrawListener(o1);
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }
}
