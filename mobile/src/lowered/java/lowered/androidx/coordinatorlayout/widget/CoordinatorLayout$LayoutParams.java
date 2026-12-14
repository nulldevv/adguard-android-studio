package lowered.androidx.coordinatorlayout.widget;

/** androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams */
public final class CoordinatorLayout$LayoutParams {
    public int anchorGravity;
    public int dodgeInsetEdges;
    public int gravity;
    public int insetEdge;
    public int keyline;
    /** Landroid/view/View; */
    public Object mAnchorDirectChild;
    public int mAnchorId;
    /** Landroid/view/View; */
    public Object mAnchorView;
    /** Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior; */
    public Object mBehavior;
    public boolean mBehaviorResolved;
    /** Ljava/lang/Object; */
    public Object mBehaviorTag;
    public boolean mDidAcceptNestedScrollNonTouch;
    public boolean mDidAcceptNestedScrollTouch;
    public boolean mDidBlockInteraction;
    public boolean mDidChangeAfterNestedScroll;
    public int mInsetOffsetX;
    public int mInsetOffsetY;
    /** Landroid/graphics/Rect; */
    public Object mLastChildRect;

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        ((api.android.view.ViewGroup$MarginLayoutParams) self).$init(arg1, arg2);
        arg1 = 0;
        oA1 = null;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehaviorResolved = arg1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).gravity = arg1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).anchorGravity = arg1;
        arg2 = -1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).keyline = arg2;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorId = arg2;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).insetEdge = arg1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).dodgeInsetEdges = arg1;
        oA1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) oA1).$init();
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mLastChildRect = oA1;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup$MarginLayoutParams) self).$init(arg1, arg2);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehaviorResolved = i0;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).gravity = i0;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).anchorGravity = i0;
                    i1 = -1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).keyline = i1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorId = i1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).insetEdge = i0;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).dodgeInsetEdges = i0;
                    o2 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o2).$init();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mLastChildRect = o2;
                    o2 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout_Layout;
                    o2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o2);
                    i3 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout_Layout_android_layout_gravity;
                    i3 = ((api.android.content.res.TypedArray) o2).getInteger(i3, i0);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).gravity = i3;
                    i3 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout_Layout_layout_anchor;
                    i3 = ((api.android.content.res.TypedArray) o2).getResourceId(i3, i1);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorId = i3;
                    i3 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout_Layout_layout_anchorGravity;
                    i3 = ((api.android.content.res.TypedArray) o2).getInteger(i3, i0);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).anchorGravity = i3;
                    i3 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout_Layout_layout_keyline;
                    i1 = ((api.android.content.res.TypedArray) o2).getInteger(i3, i1);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).keyline = i1;
                    i1 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout_Layout_layout_insetEdge;
                    i1 = ((api.android.content.res.TypedArray) o2).getInt(i1, i0);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).insetEdge = i1;
                    i1 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout_Layout_layout_dodgeInsetEdges;
                    i0 = ((api.android.content.res.TypedArray) o2).getInt(i1, i0);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).dodgeInsetEdges = i0;
                    i0 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout_Layout_layout_behavior;
                    i0 = ((api.android.content.res.TypedArray) o2).hasValue(i0);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehaviorResolved = i0;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout_Layout_layout_behavior;
                    o0 = ((api.android.content.res.TypedArray) o2).getString(i0);
                    arg1 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.parseBehavior(arg1, arg2, o0);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehavior = arg1;
                case 2:
                    ((api.android.content.res.TypedArray) o2).recycle();
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehavior;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) arg1).onAttachedToLayoutParams(self);
                case 4:
                    return;
            }
        }
    }

    /** <init>(Landroid/view/ViewGroup$LayoutParams;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.android.view.ViewGroup$MarginLayoutParams) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehaviorResolved = iA1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).gravity = iA1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).anchorGravity = iA1;
        i0 = -1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).keyline = i0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorId = i0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).insetEdge = iA1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).dodgeInsetEdges = iA1;
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mLastChildRect = arg1;
        return;
    }

    /** <init>(Landroid/view/ViewGroup$MarginLayoutParams;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.android.view.ViewGroup$MarginLayoutParams) self).$init$2(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehaviorResolved = iA1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).gravity = iA1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).anchorGravity = iA1;
        i0 = -1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).keyline = i0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorId = i0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).insetEdge = iA1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).dodgeInsetEdges = iA1;
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mLastChildRect = arg1;
        return;
    }

    /** <init>(Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;)V */
    public static void initialize$5(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.android.view.ViewGroup$MarginLayoutParams) self).$init$2(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehaviorResolved = iA1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).gravity = iA1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).anchorGravity = iA1;
        i0 = -1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).keyline = i0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorId = i0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).insetEdge = iA1;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).dodgeInsetEdges = iA1;
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mLastChildRect = arg1;
        return;
    }

    /** resolveAnchorView(Landroid/view/View;Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V */
    public static void resolveAnchorView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorId;
                    o0 = ((api.android.view.View) arg2).findViewById(i0);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorView = o0;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 16; continue; }
                case 1:
                    if (o0 != arg2) { block = 5; continue; }
                case 2:
                    iA1 = ((api.android.view.View) arg2).isInEditMode();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorDirectChild = o1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorView = o1;
                    return;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "View can not be anchored to the the parent CoordinatorLayout";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    o2 = ((api.android.view.View) o0).getParent();
                case 6:
                    if (o2 == arg2) { block = 15; continue; }
                case 7:
                    if (o2 == null) { block = 15; continue; }
                case 8:
                    if (o2 != arg1) { block = 12; continue; }
                case 9:
                    iA1 = ((api.android.view.View) arg2).isInEditMode();
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorDirectChild = o1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorView = o1;
                    return;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Anchor must not be a descendant of the anchored view";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    i3 = (o2 instanceof api.android.view.View ? 1 : 0);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o0 = o2;
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                case 14:
                    o2 = ((api.android.view.ViewParent) o2).getParent();
                    block = 6; continue;
                case 15:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorDirectChild = o0;
                    return;
                case 16:
                    i0 = ((api.android.view.View) arg2).isInEditMode();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorDirectChild = o1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorView = o1;
                    return;
                case 18:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not find CoordinatorLayout descendant view with id ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg2 = ((api.android.view.View) arg2).getResources();
                    i2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorId;
                    arg2 = ((api.android.content.res.Resources) arg2).getResourceName(i2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = " to anchor view ";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** shouldDodge(Landroid/view/View;I)Z */
    public static int shouldDodge(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    iA1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg1).insetEdge;
                    iA1 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(iA1, arg2);
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).dodgeInsetEdges;
                    arg2 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i0, arg2);
                    arg2 = arg2 & iA1;
                    if (arg2 != iA1) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** verifyAnchorView(Landroid/view/View;Landroidx/coordinatorlayout/widget/CoordinatorLayout;)Z */
    public static int verifyAnchorView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorView;
                    i0 = ((api.android.view.View) o0).getId();
                    i1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorId;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorView;
                    o1 = ((api.android.view.View) o0).getParent();
                case 3:
                    if (o1 == arg2) { block = 11; continue; }
                case 4:
                    if (o1 == null) { block = 10; continue; }
                case 5:
                    if (o1 != arg1) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    i3 = (o1 instanceof api.android.view.View ? 1 : 0);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o0 = o1;
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                case 9:
                    o1 = ((api.android.view.ViewParent) o1).getParent();
                    block = 3; continue;
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorDirectChild = arg1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorView = arg1;
                    return i2;
                case 11:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorDirectChild = o0;
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** checkAnchorChanged()Z */
    public static int checkAnchorChanged(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorView;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorId;
                    i1 = -1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** dependsOn(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z */
    public static int dependsOn(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorDirectChild;
                    if (arg3 == o0) { block = 6; continue; }
                case 1:
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(arg1);
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).shouldDodge(arg3, i0);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehavior;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    iA1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o0).layoutDependsOn(arg1, arg2, arg3);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                case 7:
                    return iA1;
            }
        }
    }

    /** didBlockInteraction()Z */
    public static int didBlockInteraction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehavior;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mDidBlockInteraction = i0;
                case 2:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mDidBlockInteraction;
                    return i0;
            }
        }
    }

    /** findAnchorView(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/view/View; */
    public static Object findAnchorView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorId;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorDirectChild = arg1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorView = arg1;
                    return arg1;
                case 2:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).verifyAnchorView(arg2, arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).resolveAnchorView(arg2, arg1);
                case 5:
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorView;
                    return arg1;
            }
        }
    }

    /** getAnchorId()I */
    public static int getAnchorId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorId;
        return i0;
    }

    /** getBehavior()Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior; */
    public static Object getBehavior(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehavior;
        return o0;
    }

    /** getChangedAfterNestedScroll()Z */
    public static int getChangedAfterNestedScroll(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mDidChangeAfterNestedScroll;
        return i0;
    }

    /** getLastChildRect()Landroid/graphics/Rect; */
    public static Object getLastChildRect(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mLastChildRect;
        return o0;
    }

    /** invalidateAnchor()V */
    public static void invalidateAnchor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorDirectChild = o0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorView = o0;
        return;
    }

    /** isBlockingInteractionBelow(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Z */
    public static int isBlockingInteractionBelow(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mDidBlockInteraction;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehavior;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o1).blocksInteractionBelow(arg1, arg2);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    iA1 = iA1 | i0;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mDidBlockInteraction = iA1;
                    return iA1;
            }
        }
    }

    /** isNestedScrollAccepted(I)Z */
    public static int isNestedScrollAccepted(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 3:
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mDidAcceptNestedScrollNonTouch;
                    return arg1;
                case 4:
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mDidAcceptNestedScrollTouch;
                    return arg1;
            }
        }
    }

    /** resetChangedAfterNestedScroll()V */
    public static void resetChangedAfterNestedScroll(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mDidChangeAfterNestedScroll = i0;
        return;
    }

    /** resetNestedScroll(I)V */
    public static void resetNestedScroll(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).setNestedScrollAccepted(arg1, i0);
        return;
    }

    /** resetTouchBehaviorTracking()V */
    public static void resetTouchBehaviorTracking(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mDidBlockInteraction = i0;
        return;
    }

    /** setAnchorId(I)V */
    public static void setAnchorId(Object self, int arg1) throws Throwable {
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).invalidateAnchor();
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mAnchorId = arg1;
        return;
    }

    /** setBehavior(Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;)V */
    public static void setBehavior(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehavior;
                    if (o0 == arg1) { block = 5; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o0).onDetachedFromLayoutParams();
                case 3:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehavior = arg1;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehaviorTag = o0;
                    i0 = 1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mBehaviorResolved = i0;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) arg1).onAttachedToLayoutParams(self);
                case 5:
                    return;
            }
        }
    }

    /** setChangedAfterNestedScroll(Z)V */
    public static void setChangedAfterNestedScroll(Object self, int arg1) throws Throwable {
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mDidChangeAfterNestedScroll = arg1;
        return;
    }

    /** setLastChildRect(Landroid/graphics/Rect;)V */
    public static void setLastChildRect(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mLastChildRect;
        ((api.android.graphics.Rect) o0).set(arg1);
        return;
    }

    /** setNestedScrollAccepted(IZ)V */
    public static void setNestedScrollAccepted(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mDidAcceptNestedScrollNonTouch = arg2;
                    block = 5; continue;
                case 4:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) self).mDidAcceptNestedScrollTouch = arg2;
                case 5:
                    return;
            }
        }
    }
}
