package lowered.com.google.android.material.floatingactionbutton;

/** ExtendedFloatingActionButton.java (com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) */
public final class ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior {
    public static final boolean AUTO_HIDE_DEFAULT = false;
    public static final boolean AUTO_SHRINK_DEFAULT = true;
    public boolean autoHideEnabled;
    public boolean autoShrinkEnabled;
    /** Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OnChangedCallback; */
    public Object internalAutoHideCallback;
    /** Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OnChangedCallback; */
    public Object internalAutoShrinkCallback;
    /** Landroid/graphics/Rect; */
    public Object tmpRect;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).autoHideEnabled = i0;
        i0 = 1;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).autoShrinkEnabled = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init(arg1, arg2);
        o0 = api.com.google.android.material.R$styleable.ExtendedFloatingActionButton_Behavior_Layout;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
        iA2 = api.com.google.android.material.R$styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoHide;
        i0 = 0;
        o0 = null;
        iA2 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, i0);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).autoHideEnabled = iA2;
        iA2 = api.com.google.android.material.R$styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoShrink;
        i0 = 1;
        iA2 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, i0);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).autoShrinkEnabled = iA2;
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** isBottomSheet(Landroid/view/View;)Z */
    public static int isBottomSheet(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    i0 = (arg1 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg1).getBehavior();
                    iA0 = (arg1 instanceof api.com.google.android.material.bottomsheet.BottomSheetBehavior ? 1 : 0);
                    return iA0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** shouldUpdateVisibility(Landroid/view/View;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)Z */
    public static int shouldUpdateVisibility(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.android.view.View) arg2).getLayoutParams();
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).autoHideEnabled;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).autoShrinkEnabled;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    iA2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg2).getAnchorId();
                    iA1 = ((api.android.view.View) arg1).getId();
                    if (iA2 == iA1) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** updateFabVisibilityForAppBarLayout(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)Z */
    public static int updateFabVisibilityForAppBarLayout(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).shouldUpdateVisibility(arg2, arg3);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).tmpRect;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).tmpRect = o0;
                case 4:
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).tmpRect;
                    api.com.google.android.material.internal.DescendantOffsetUtils.getDescendantRect(arg1, arg2, o0);
                    iA1 = ((api.android.graphics.Rect) o0).bottom;
                    iA2 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getMinimumHeightForVisibleOverlappingContent();
                    if (iA1 > iA2) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).shrinkOrHide(arg3);
                    block = 7; continue;
                case 6:
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).extendOrShow(arg3);
                case 7:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** updateFabVisibilityForBottomSheet(Landroid/view/View;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)Z */
    public static int updateFabVisibilityForBottomSheet(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).shouldUpdateVisibility(arg1, arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.android.view.View) arg2).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    iA1 = ((api.android.view.View) arg1).getTop();
                    i1 = ((api.android.view.View) arg2).getHeight();
                    i1 = i1 / 2;
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    i1 = i1 + i0;
                    if (iA1 >= i1) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).shrinkOrHide(arg2);
                    block = 5; continue;
                case 4:
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).extendOrShow(arg2);
                case 5:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** extendOrShow(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)V */
    public static void extendOrShow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).autoShrinkEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).internalAutoShrinkCallback;
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).internalAutoHideCallback;
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = 3;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$400(arg1, i0, o1);
                    return;
            }
        }
    }

    /** getInsetDodgeRect(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/graphics/Rect;)Z */
    public static int getInsetDodgeRect(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.class);
        iA1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).getInsetDodgeRect(arg1, arg2, arg3);
        return iA1;
    }

    /** getInsetDodgeRect(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Landroid/graphics/Rect;)Z */
    public static int getInsetDodgeRect$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$getInsetDodgeRect(arg1, arg2, arg3);
        return iA1;
    }

    /** isAutoHideEnabled()Z */
    public static int isAutoHideEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).autoHideEnabled;
        return i0;
    }

    /** isAutoShrinkEnabled()Z */
    public static int isAutoShrinkEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).autoShrinkEnabled;
        return i0;
    }

    /** onAttachedToLayoutParams(Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;)V */
    public static void onAttachedToLayoutParams(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg1).dodgeInsetEdges;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 80;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg1).dodgeInsetEdges = i0;
                case 2:
                    return;
            }
        }
    }

    /** onDependentViewChanged(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z */
    public static int onDependentViewChanged(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.class);
        iA1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).onDependentViewChanged(arg1, arg2, arg3);
        return iA1;
    }

    /** onDependentViewChanged(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Landroid/view/View;)Z */
    public static int onDependentViewChanged$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg3 instanceof api.com.google.android.material.appbar.AppBarLayout ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.android.material.appbar.AppBarLayout.class);
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).updateFabVisibilityForAppBarLayout(arg1, arg3, arg2);
                    block = 4; continue;
                case 2:
                    iA1 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior.isBottomSheet(arg3);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).updateFabVisibilityForBottomSheet(arg3, arg2);
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z */
    public static int onLayoutChild(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.class);
        iA1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).onLayoutChild(arg1, arg2, arg3);
        return iA1;
    }

    /** onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;I)Z */
    public static int onLayoutChild$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).getDependencies(arg2);
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 9; continue; }
                case 2:
                    o3 = ((api.java.util.List) o0).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    i4 = (o3 instanceof api.com.google.android.material.appbar.AppBarLayout ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.appbar.AppBarLayout.class);
                    i3 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).updateFabVisibilityForAppBarLayout(arg1, o3, arg2);
                    if (i3 == 0) { block = 8; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    i4 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior.isBottomSheet(o3);
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    i3 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).updateFabVisibilityForBottomSheet(o3, arg2);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).onLayoutChild(arg2, arg3);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** setAutoHideEnabled(Z)V */
    public static void setAutoHideEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).autoHideEnabled = arg1;
        return;
    }

    /** setAutoShrinkEnabled(Z)V */
    public static void setAutoShrinkEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).autoShrinkEnabled = arg1;
        return;
    }

    /** setInternalAutoHideCallback(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OnChangedCallback;)V */
    public static void setInternalAutoHideCallback(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).internalAutoHideCallback = arg1;
        return;
    }

    /** setInternalAutoShrinkCallback(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OnChangedCallback;)V */
    public static void setInternalAutoShrinkCallback(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).internalAutoShrinkCallback = arg1;
        return;
    }

    /** shrinkOrHide(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)V */
    public static void shrinkOrHide(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).autoShrinkEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).internalAutoShrinkCallback;
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior) self).internalAutoHideCallback;
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = 2;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$400(arg1, i0, o1);
                    return;
            }
        }
    }
}
