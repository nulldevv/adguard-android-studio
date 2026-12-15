package lowered.com.google.android.material.floatingactionbutton;

/** FloatingActionButton.java (com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) */
public final class FloatingActionButton$BaseBehavior {
    public static final boolean AUTO_HIDE_DEFAULT = true;
    public boolean autoHideEnabled;
    /** Lcom/google/android/material/floatingactionbutton/FloatingActionButton$OnVisibilityChangedListener; */
    public Object internalAutoHideListener;
    /** Landroid/graphics/Rect; */
    public Object tmpRect;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init();
        i0 = 1;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).autoHideEnabled = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init(arg1, arg2);
        o0 = api.com.google.android.material.R$styleable.FloatingActionButton_Behavior_Layout;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
        iA2 = api.com.google.android.material.R$styleable.FloatingActionButton_Behavior_Layout_behavior_autoHide;
        i0 = 1;
        iA2 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, i0);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).autoHideEnabled = iA2;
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

    /** offsetIfNeeded(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/floatingactionbutton/FloatingActionButton;)V */
    public static void offsetIfNeeded(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg2).shadowPadding;
                    if (o0 == null) { block = 16; continue; }
                case 1:
                    i1 = ((api.android.graphics.Rect) o0).centerX();
                    if (i1 <= 0) { block = 16; continue; }
                case 2:
                    i1 = ((api.android.graphics.Rect) o0).centerY();
                    if (i1 <= 0) { block = 16; continue; }
                case 3:
                    o1 = ((api.android.view.View) arg2).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i2 = ((api.android.view.View) arg2).getRight();
                    i3 = ((api.android.view.View) arg1).getWidth();
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).rightMargin;
                    i3 = i3 - i4;
                    i4 = 0;
                    o4 = null;
                    if (i2 < i3) { block = 5; continue; }
                case 4:
                    i2 = ((api.android.graphics.Rect) o0).right;
                    block = 8; continue;
                case 5:
                    i2 = ((api.android.view.View) arg2).getLeft();
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).leftMargin;
                    if (i2 > i3) { block = 7; continue; }
                case 6:
                    i2 = ((api.android.graphics.Rect) o0).left;
                    i2 = -i2;
                    block = 8; continue;
                case 7:
                    i2 = i4;
                case 8:
                    i3 = ((api.android.view.View) arg2).getBottom();
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).bottomMargin;
                    iA1 = iA1 - i5;
                    if (i3 < iA1) { block = 10; continue; }
                case 9:
                    i4 = ((api.android.graphics.Rect) o0).bottom;
                    block = 12; continue;
                case 10:
                    iA1 = ((api.android.view.View) arg2).getTop();
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).topMargin;
                    if (iA1 > i1) { block = 12; continue; }
                case 11:
                    iA1 = ((api.android.graphics.Rect) o0).top;
                    i4 = -iA1;
                case 12:
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(arg2, i4);
                case 14:
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    api.androidx.core.view.ViewCompat.offsetLeftAndRight(arg2, i2);
                case 16:
                    return;
            }
        }
    }

    /** shouldUpdateVisibility(Landroid/view/View;Lcom/google/android/material/floatingactionbutton/FloatingActionButton;)Z */
    public static int shouldUpdateVisibility(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg2).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).autoHideEnabled;
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).getAnchorId();
                    iA1 = ((api.android.view.View) arg1).getId();
                    if (i0 == iA1) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    iA1 = ((api.com.google.android.material.internal.VisibilityAwareImageButton) arg2).getUserSetVisibility();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** updateFabVisibilityForAppBarLayout(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;Lcom/google/android/material/floatingactionbutton/FloatingActionButton;)Z */
    public static int updateFabVisibilityForAppBarLayout(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).shouldUpdateVisibility(arg2, arg3);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).tmpRect;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).tmpRect = o0;
                case 4:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).tmpRect;
                    api.com.google.android.material.internal.DescendantOffsetUtils.getDescendantRect(arg1, arg2, o0);
                    iA1 = ((api.android.graphics.Rect) o0).bottom;
                    iA2 = ((api.com.google.android.material.appbar.AppBarLayout) arg2).getMinimumHeightForVisibleOverlappingContent();
                    if (iA1 > iA2) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).internalAutoHideListener;
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg3).hide(arg1, i1);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).internalAutoHideListener;
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg3).show(arg1, i1);
                case 7:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** updateFabVisibilityForBottomSheet(Landroid/view/View;Lcom/google/android/material/floatingactionbutton/FloatingActionButton;)Z */
    public static int updateFabVisibilityForBottomSheet(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).shouldUpdateVisibility(arg1, arg2);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.android.view.View) arg2).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    iA1 = ((api.android.view.View) arg1).getTop();
                    i2 = ((api.android.view.View) arg2).getHeight();
                    i2 = i2 / 2;
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    i2 = i2 + i0;
                    if (iA1 >= i2) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).internalAutoHideListener;
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg2).hide(arg1, i1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).internalAutoHideListener;
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg2).show(arg1, i1);
                case 5:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** getInsetDodgeRect(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/graphics/Rect;)Z */
    public static int getInsetDodgeRect(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.floatingactionbutton.FloatingActionButton.class);
        iA1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).getInsetDodgeRect(arg1, arg2, arg3);
        return iA1;
    }

    /** getInsetDodgeRect(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/floatingactionbutton/FloatingActionButton;Landroid/graphics/Rect;)Z */
    public static int getInsetDodgeRect$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg2).shadowPadding;
        i0 = ((api.android.view.View) arg2).getLeft();
        i1 = ((api.android.graphics.Rect) arg1).left;
        i0 = i0 + i1;
        i1 = ((api.android.view.View) arg2).getTop();
        i2 = ((api.android.graphics.Rect) arg1).top;
        i1 = i1 + i2;
        i2 = ((api.android.view.View) arg2).getRight();
        i3 = ((api.android.graphics.Rect) arg1).right;
        i2 = i2 - i3;
        iA2 = ((api.android.view.View) arg2).getBottom();
        iA1 = ((api.android.graphics.Rect) arg1).bottom;
        iA2 = iA2 - iA1;
        ((api.android.graphics.Rect) arg3).set(i0, i1, i2, iA2);
        iA1 = 1;
        return iA1;
    }

    /** isAutoHideEnabled()Z */
    public static int isAutoHideEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).autoHideEnabled;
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
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.floatingactionbutton.FloatingActionButton.class);
        iA1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).onDependentViewChanged(arg1, arg2, arg3);
        return iA1;
    }

    /** onDependentViewChanged(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/floatingactionbutton/FloatingActionButton;Landroid/view/View;)Z */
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
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).updateFabVisibilityForAppBarLayout(arg1, arg3, arg2);
                    block = 4; continue;
                case 2:
                    iA1 = api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior.isBottomSheet(arg3);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).updateFabVisibilityForBottomSheet(arg3, arg2);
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
        arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.floatingactionbutton.FloatingActionButton.class);
        iA1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).onLayoutChild(arg1, arg2, arg3);
        return iA1;
    }

    /** onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/floatingactionbutton/FloatingActionButton;I)Z */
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
                    i3 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).updateFabVisibilityForAppBarLayout(arg1, o3, arg2);
                    if (i3 == 0) { block = 8; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    i4 = api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior.isBottomSheet(o3);
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    i3 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).updateFabVisibilityForBottomSheet(o3, arg2);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).onLayoutChild(arg2, arg3);
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).offsetIfNeeded(arg1, arg2);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** setAutoHideEnabled(Z)V */
    public static void setAutoHideEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).autoHideEnabled = arg1;
        return;
    }

    /** setInternalAutoHideListener(Lcom/google/android/material/floatingactionbutton/FloatingActionButton$OnVisibilityChangedListener;)V */
    public static void setInternalAutoHideListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior) self).internalAutoHideListener = arg1;
        return;
    }
}
