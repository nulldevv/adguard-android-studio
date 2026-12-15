package lowered.androidx.drawerlayout.widget;

/** DrawerLayout.java (androidx.drawerlayout.widget.DrawerLayout) */
public final class DrawerLayout {
    public static final String ACCESSIBILITY_CLASS_NAME = "androidx.drawerlayout.widget.DrawerLayout";
    public static final boolean ALLOW_EDGE_LOCK = false;
    public static final boolean CAN_HIDE_DESCENDANTS = false;
    public static final boolean CHILDREN_DISALLOW_INTERCEPT = true;
    public static final int DEFAULT_SCRIM_COLOR = -1728053248;
    /** [I */
    public static int[] LAYOUT_ATTRS;
    public static final int LOCK_MODE_LOCKED_CLOSED = 1;
    public static final int LOCK_MODE_LOCKED_OPEN = 2;
    public static final int LOCK_MODE_UNDEFINED = 3;
    public static final int LOCK_MODE_UNLOCKED = 0;
    public static final int MIN_DRAWER_MARGIN = 64;
    public static final int MIN_FLING_VELOCITY = 400;
    public static final int PEEK_DELAY = 160;
    public static final boolean SET_DRAWER_SHADOW_FROM_ELEVATION = false;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    public static final String TAG = "DrawerLayout";
    /** [I */
    public static int[] THEME_ATTRS;
    public static final float TOUCH_SLOP_SENSITIVITY = 0x1.0000000000000p+0f;
    public static boolean sEdgeSizeUsingSystemGestureInsets;
    /** Landroidx/core/view/accessibility/AccessibilityViewCommand; */
    public Object mActionDismiss;
    /** Landroidx/drawerlayout/widget/DrawerLayout$ChildAccessibilityDelegate; */
    public Object mChildAccessibilityDelegate;
    /** Landroid/graphics/Rect; */
    public Object mChildHitRect;
    /** Landroid/graphics/Matrix; */
    public Object mChildInvertedMatrix;
    public boolean mChildrenCanceledTouch;
    public boolean mDrawStatusBarBackground;
    public float mDrawerElevation;
    public int mDrawerState;
    public boolean mFirstLayout;
    public boolean mInLayout;
    public float mInitialMotionX;
    public float mInitialMotionY;
    /** Ljava/lang/Object; */
    public Object mLastInsets;
    /** Landroidx/drawerlayout/widget/DrawerLayout$ViewDragCallback; */
    public Object mLeftCallback;
    /** Landroidx/customview/widget/ViewDragHelper; */
    public Object mLeftDragger;
    /** Landroidx/drawerlayout/widget/DrawerLayout$DrawerListener; */
    public Object mListener;
    /** Ljava/util/List; */
    public Object mListeners;
    public int mLockModeEnd;
    public int mLockModeLeft;
    public int mLockModeRight;
    public int mLockModeStart;
    public int mMinDrawerMargin;
    /** Ljava/util/ArrayList; */
    public Object mNonDrawerViews;
    /** Landroidx/drawerlayout/widget/DrawerLayout$ViewDragCallback; */
    public Object mRightCallback;
    /** Landroidx/customview/widget/ViewDragHelper; */
    public Object mRightDragger;
    public int mScrimColor;
    public float mScrimOpacity;
    /** Landroid/graphics/Paint; */
    public Object mScrimPaint;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mShadowEnd;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mShadowLeft;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mShadowLeftResolved;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mShadowRight;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mShadowRightResolved;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mShadowStart;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mStatusBarBackground;
    /** Ljava/lang/CharSequence; */
    public Object mTitleLeft;
    /** Ljava/lang/CharSequence; */
    public Object mTitleRight;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x1010434;
                    o0 = new int[] {i0};
                    api.androidx.drawerlayout.widget.DrawerLayout.THEME_ATTRS = o0;
                    i0 = 0x10100b3;
                    o0 = new int[] {i0};
                    api.androidx.drawerlayout.widget.DrawerLayout.LAYOUT_ATTRS = o0;
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 1;
                    api.androidx.drawerlayout.widget.DrawerLayout.CAN_HIDE_DESCENDANTS = i1;
                    api.androidx.drawerlayout.widget.DrawerLayout.SET_DRAWER_SHADOW_FROM_ELEVATION = i1;
                    i2 = 29;
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    api.androidx.drawerlayout.widget.DrawerLayout.sEdgeSizeUsingSystemGestureInsets = i1;
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.drawerlayout.R$attr.drawerLayoutStyle;
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3);
                    o0 = api.androidx.drawerlayout.widget.DrawerLayout$ChildAccessibilityDelegate.$allocate();
                    ((api.androidx.drawerlayout.widget.DrawerLayout$ChildAccessibilityDelegate) o0).$init();
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildAccessibilityDelegate = o0;
                    i0 = -1728053248;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mScrimColor = i0;
                    o0 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o0).$init();
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mScrimPaint = o0;
                    i0 = 1;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mFirstLayout = i0;
                    i1 = 3;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeLeft = i1;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeRight = i1;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeStart = i1;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeEnd = i1;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowStart = o2;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowEnd = o2;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowLeft = o2;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowRight = o2;
                    o2 = api.androidx.drawerlayout.widget.DrawerLayout$1.$allocate();
                    ((api.androidx.drawerlayout.widget.DrawerLayout$1) o2).$init(self);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mActionDismiss = o2;
                    i2 = 0x40000;
                    ((api.android.view.ViewGroup) self).setDescendantFocusability(i2);
                    o2 = ((api.android.view.View) self).getResources();
                    o2 = ((api.android.content.res.Resources) o2).getDisplayMetrics();
                    i2 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o2).density);
                    i3 = 0x42800000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i2));
                    i4 = 0x3f000000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i4));
                    i3 = (int) Float.intBitsToFloat(i3);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mMinDrawerMargin = i3;
                    i3 = 0x43c80000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    o3 = api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback.$allocate();
                    ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) o3).$init(self, i1);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftCallback = o3;
                    o1 = api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback.$allocate();
                    i4 = 5;
                    ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) o1).$init(self, i4);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mRightCallback = o1;
                    i4 = 0x3f800000;
                    o5 = api.androidx.customview.widget.ViewDragHelper.create(self, Float.intBitsToFloat(i4), o3);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftDragger = o5;
                    ((api.androidx.customview.widget.ViewDragHelper) o5).setEdgeTrackingEnabled(i0);
                    ((api.androidx.customview.widget.ViewDragHelper) o5).setMinVelocity(Float.intBitsToFloat(i2));
                    ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) o3).setDragger(o5);
                    o3 = api.androidx.customview.widget.ViewDragHelper.create(self, Float.intBitsToFloat(i4), o1);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mRightDragger = o3;
                    i4 = 2;
                    ((api.androidx.customview.widget.ViewDragHelper) o3).setEdgeTrackingEnabled(i4);
                    ((api.androidx.customview.widget.ViewDragHelper) o3).setMinVelocity(Float.intBitsToFloat(i2));
                    ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) o1).setDragger(o3);
                    ((api.android.view.View) self).setFocusableInTouchMode(i0);
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(self, i0);
                    o0 = api.androidx.drawerlayout.widget.DrawerLayout$AccessibilityDelegate.$allocate();
                    ((api.androidx.drawerlayout.widget.DrawerLayout$AccessibilityDelegate) o0).$init(self);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(self, o0);
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.ViewGroup) self).setMotionEventSplittingEnabled(i0);
                    i1 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(self);
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    o1 = api.androidx.drawerlayout.widget.DrawerLayout$2.$allocate();
                    ((api.androidx.drawerlayout.widget.DrawerLayout$2) o1).$init(self);
                    ((api.android.view.View) self).setOnApplyWindowInsetsListener(o1);
                    i1 = 1280;
                    ((api.android.view.View) self).setSystemUiVisibility(i1);
                    o1 = api.androidx.drawerlayout.widget.DrawerLayout.THEME_ATTRS;
                    o1 = ((api.android.content.Context) arg1).obtainStyledAttributes(o1);
                case 2:
                    try {
                        o2 = ((api.android.content.res.TypedArray) o1).getDrawable(i0);
                        ((api.androidx.drawerlayout.widget.DrawerLayout) self).mStatusBarBackground = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.android.content.res.TypedArray) o1).recycle();
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    ((api.android.content.res.TypedArray) o1).recycle();
                    throw (Throwable) arg1;
                case 5:
                    o1 = api.androidx.drawerlayout.R$styleable.DrawerLayout;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1, arg3, i0);
                case 6:
                    try {
                        iA2 = api.androidx.drawerlayout.R$styleable.DrawerLayout_elevation;
                        iA2 = ((api.android.content.res.TypedArray) arg1).hasValue(iA2);
                        if (iA2 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        iA2 = api.androidx.drawerlayout.R$styleable.DrawerLayout_elevation;
                        arg3 = 0;
                        oA3 = null;
                        iA2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(iA2, Float.intBitsToFloat(arg3)));
                        ((api.androidx.drawerlayout.widget.DrawerLayout) self).mDrawerElevation = Float.intBitsToFloat(iA2);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg2 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        arg2 = ((api.android.view.View) self).getResources();
                        arg3 = api.androidx.drawerlayout.R$dimen.def_drawer_elevation;
                        iA2 = Float.floatToRawIntBits(((api.android.content.res.Resources) arg2).getDimension(arg3));
                        ((api.androidx.drawerlayout.widget.DrawerLayout) self).mDrawerElevation = Float.intBitsToFloat(iA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mNonDrawerViews = arg1;
                    return;
                case 11:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    throw (Throwable) arg2;
            }
        }
    }

    /** dispatchTransformedGenericPointerEvent(Landroid/view/MotionEvent;Landroid/view/View;)Z */
    public static int dispatchTransformedGenericPointerEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg2).getMatrix();
                    i0 = ((api.android.graphics.Matrix) o0).isIdentity();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).getTransformedMotionEvent(arg1, arg2);
                    iA2 = ((api.android.view.View) arg2).dispatchGenericMotionEvent(arg1);
                    ((api.android.view.MotionEvent) arg1).recycle();
                    block = 3; continue;
                case 2:
                    i0 = ((api.android.view.View) self).getScrollX();
                    i1 = ((api.android.view.View) arg2).getLeft();
                    i0 = i0 - i1;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.android.view.View) self).getScrollY();
                    i2 = ((api.android.view.View) arg2).getTop();
                    i1 = i1 - i2;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.view.MotionEvent) arg1).offsetLocation(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    iA2 = ((api.android.view.View) arg2).dispatchGenericMotionEvent(arg1);
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    ((api.android.view.MotionEvent) arg1).offsetLocation(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                case 3:
                    return iA2;
            }
        }
    }

    /** getTransformedMotionEvent(Landroid/view/MotionEvent;Landroid/view/View;)Landroid/view/MotionEvent; */
    public static Object getTransformedMotionEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getScrollX();
                    i1 = ((api.android.view.View) arg2).getLeft();
                    i0 = i0 - i1;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.android.view.View) self).getScrollY();
                    i2 = ((api.android.view.View) arg2).getTop();
                    i1 = i1 - i2;
                    i1 = Float.floatToRawIntBits((float) i1);
                    arg1 = api.android.view.MotionEvent.obtain(arg1);
                    ((api.android.view.MotionEvent) arg1).offsetLocation(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    arg2 = ((api.android.view.View) arg2).getMatrix();
                    i0 = ((api.android.graphics.Matrix) arg2).isIdentity();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildInvertedMatrix;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildInvertedMatrix = o0;
                case 3:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildInvertedMatrix;
                    ((api.android.graphics.Matrix) arg2).invert(o0);
                    arg2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildInvertedMatrix;
                    ((api.android.view.MotionEvent) arg1).transform(arg2);
                case 4:
                    return arg1;
            }
        }
    }

    /** gravityToString(I)Ljava/lang/String; */
    public static Object gravityToString(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & 3;
                    i1 = 3;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    oA0 = "LEFT";
                    return oA0;
                case 2:
                    i0 = arg1 & 5;
                    i1 = 5;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    oA0 = "RIGHT";
                    return oA0;
                case 4:
                    oA0 = api.java.lang.Integer.toHexString(arg1);
                    return oA0;
            }
        }
    }

    /** hasOpaqueBackground(Landroid/view/View;)Z */
    public static int hasOpaqueBackground(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getBackground();
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = ((api.android.graphics.drawable.Drawable) arg1).getOpacity();
                    i1 = -1;
                    if (iA0 != i1) { block = 3; continue; }
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** hasPeekingDrawer()Z */
    public static int hasPeekingDrawer(Object self) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    o3 = ((api.android.view.View) o3).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    i3 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o3).isPeeking;
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** hasVisibleDrawer()Z */
    public static int hasVisibleDrawer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).findVisibleDrawer();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** includeChildForAccessibility(Landroid/view/View;)Z */
    public static int includeChildForAccessibility(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getImportantForAccessibility(arg1);
                    i1 = 4;
                    if (i0 == i1) { block = 3; continue; }
                case 1:
                    iA0 = api.androidx.core.view.ViewCompat.getImportantForAccessibility(arg1);
                    i0 = 2;
                    if (iA0 == i0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** isInBoundsOfChild(FFLandroid/view/View;)Z */
    public static int isInBoundsOfChild(Object self, float arg1, float arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildHitRect;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildHitRect = o0;
                case 2:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildHitRect;
                    ((api.android.view.View) arg3).getHitRect(o0);
                    arg3 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildHitRect;
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    bits2 = (int) Float.intBitsToFloat(bits2);
                    bits1 = ((api.android.graphics.Rect) arg3).contains(bits1, bits2);
                    return bits1;
            }
        }
    }

    /** mirror(Landroid/graphics/drawable/Drawable;I)V */
    public static void mirror(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = api.androidx.core.graphics.drawable.DrawableCompat.isAutoMirrored(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    api.androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** resolveLeftShadow()Landroid/graphics/drawable/Drawable; */
    public static Object resolveLeftShadow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowStart;
                    if (o1 == null) { block = 5; continue; }
                case 2:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mirror(o1, i0);
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowStart;
                    return o0;
                case 3:
                    o1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowEnd;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mirror(o1, i0);
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowEnd;
                    return o0;
                case 5:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowLeft;
                    return o0;
            }
        }
    }

    /** resolveRightShadow()Landroid/graphics/drawable/Drawable; */
    public static Object resolveRightShadow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowEnd;
                    if (o1 == null) { block = 5; continue; }
                case 2:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mirror(o1, i0);
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowEnd;
                    return o0;
                case 3:
                    o1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowStart;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mirror(o1, i0);
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowStart;
                    return o0;
                case 5:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowRight;
                    return o0;
            }
        }
    }

    /** resolveShadowDrawables()V */
    public static void resolveShadowDrawables(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.drawerlayout.widget.DrawerLayout.SET_DRAWER_SHADOW_FROM_ELEVATION;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).resolveLeftShadow();
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowLeftResolved = o0;
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).resolveRightShadow();
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowRightResolved = o0;
                    return;
            }
        }
    }

    /** updateChildAccessibilityAction(Landroid/view/View;)V */
    public static void updateChildAccessibilityAction(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_DISMISS;
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o0).getId();
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(arg1, i1);
                    i1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerOpen(arg1);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).getDrawerLockMode(arg1);
                    i2 = 2;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mActionDismiss;
                    api.androidx.core.view.ViewCompat.replaceAccessibilityAction(arg1, o0, o1, o2);
                case 3:
                    return;
            }
        }
    }

    /** updateChildrenImportantForAccessibility(Landroid/view/View;Z)V */
    public static void updateChildrenImportantForAccessibility(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 9; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    i3 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerView(o2);
                    if (i3 == 0) { block = 6; continue; }
                case 4:
                    if (arg2 == 0) { block = 7; continue; }
                case 5:
                    if (o2 != arg1) { block = 7; continue; }
                case 6:
                    i3 = 1;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o2, i3);
                    block = 8; continue;
                case 7:
                    i3 = 4;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o2, i3);
                case 8:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** addDrawerListener(Landroidx/drawerlayout/widget/DrawerLayout$DrawerListener;)V */
    public static void addDrawerListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mListeners;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mListeners = o0;
                case 4:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mListeners;
                    ((api.java.util.List) o0).add(arg1);
                    return;
            }
        }
    }

    /** addFocusables(Ljava/util/ArrayList;II)V */
    public static void addFocusables(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getDescendantFocusability();
                    i1 = 0x60000;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 3:
                    if (i2 >= i0) { block = 9; continue; }
                case 4:
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i5 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerView(o4);
                    if (i5 == 0) { block = 7; continue; }
                case 5:
                    i5 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerOpen(o4);
                    if (i5 == 0) { block = 8; continue; }
                case 6:
                    ((api.android.view.View) o4).addFocusables(arg1, arg2, arg3);
                    i3 = 1;
                    block = 8; continue;
                case 7:
                    o5 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mNonDrawerViews;
                    ((api.java.util.ArrayList) o5).add(o4);
                case 8:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 9:
                    if (i3 != 0) { block = 15; continue; }
                case 10:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mNonDrawerViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                case 11:
                    if (i1 >= i0) { block = 15; continue; }
                case 12:
                    o2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mNonDrawerViews;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    i3 = ((api.android.view.View) o2).getVisibility();
                    if (i3 != 0) { block = 14; continue; }
                case 13:
                    ((api.android.view.View) o2).addFocusables(arg1, arg2, arg3);
                case 14:
                    i1 = i1 + 1;
                    block = 11; continue;
                case 15:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mNonDrawerViews;
                    ((api.java.util.ArrayList) arg1).clear();
                    return;
            }
        }
    }

    /** addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V */
    public static void addView(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$addView(arg1, arg2, arg3);
                    oA2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).findOpenDrawer();
                    if (oA2 != null) { block = 4; continue; }
                case 1:
                    arg2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerView(arg1);
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = 1;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(arg1, arg2);
                    block = 5; continue;
                case 4:
                    arg2 = 4;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(arg1, arg2);
                case 5:
                    arg2 = api.androidx.drawerlayout.widget.DrawerLayout.CAN_HIDE_DESCENDANTS;
                    if (arg2 != 0) { block = 7; continue; }
                case 6:
                    oA2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildAccessibilityDelegate;
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg1, oA2);
                case 7:
                    return;
            }
        }
    }

    /** cancelChildViewTouch()V */
    public static void cancelChildViewTouch(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildrenCanceledTouch;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    l3 = api.android.os.SystemClock.uptimeMillis();
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i5 = 3;
                    i6 = 0;
                    o6 = null;
                    l1 = l3;
                    o0 = api.android.view.MotionEvent.obtain(l1, l3, i5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), i8);
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    ((api.android.view.View) o3).dispatchTouchEvent(o0);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    ((api.android.view.MotionEvent) o0).recycle();
                    i0 = 1;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildrenCanceledTouch = i0;
                case 5:
                    return;
            }
        }
    }

    /** checkDrawerViewAbsoluteGravity(Landroid/view/View;I)Z */
    public static int checkDrawerViewAbsoluteGravity(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).getDrawerViewAbsoluteGravity(arg1);
                    iA1 = iA1 & arg2;
                    if (iA1 != arg2) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.android.view.ViewGroup) self).$parent$checkLayoutParams(arg1);
                    if (iA1 == 0) { block = 3; continue; }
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

    /** close()V */
    public static void close(Object self) throws Throwable {
        int i0 = 0;
        i0 = 0x800003;
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).closeDrawer(i0);
        return;
    }

    /** closeDrawer(I)V */
    public static void closeDrawer(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).closeDrawer(arg1, i0);
        return;
    }

    /** closeDrawer(IZ)V */
    public static void closeDrawer$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).findDrawerWithGravity(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).closeDrawer(o0, arg2);
                    return;
                case 2:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No drawer view found with gravity ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    oA1 = api.androidx.drawerlayout.widget.DrawerLayout.gravityToString(arg1);
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** closeDrawer(Landroid/view/View;)V */
    public static void closeDrawer$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).closeDrawer(arg1, i0);
        return;
    }

    /** closeDrawer(Landroid/view/View;Z)V */
    public static void closeDrawer$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerView(arg1);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    i1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mFirstLayout;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).onScreen = Float.intBitsToFloat(i3);
                    ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).openState = i2;
                    block = 8; continue;
                case 3:
                    i1 = 4;
                    if (arg2 == 0) { block = 7; continue; }
                case 4:
                    arg2 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).openState;
                    arg2 = arg2 | i1;
                    ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).openState = arg2;
                    arg2 = 3;
                    arg2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).checkDrawerViewAbsoluteGravity(arg1, arg2);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    oA2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftDragger;
                    i0 = ((api.android.view.View) arg1).getWidth();
                    i0 = -i0;
                    i1 = ((api.android.view.View) arg1).getTop();
                    ((api.androidx.customview.widget.ViewDragHelper) oA2).smoothSlideViewTo(arg1, i0, i1);
                    block = 8; continue;
                case 6:
                    oA2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mRightDragger;
                    i0 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.view.View) arg1).getTop();
                    ((api.androidx.customview.widget.ViewDragHelper) oA2).smoothSlideViewTo(arg1, i0, i1);
                    block = 8; continue;
                case 7:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).moveDrawerToOffset(arg1, Float.intBitsToFloat(i3));
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).updateDrawerState(i2, arg1);
                    ((api.android.view.View) arg1).setVisibility(i1);
                case 8:
                    ((api.android.view.View) self).invalidate();
                    return;
                case 9:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "View ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " is not a sliding drawer";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** closeDrawers()V */
    public static void closeDrawers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).closeDrawers(i0);
        return;
    }

    /** closeDrawers(Z)V */
    public static void closeDrawers$2(Object self, int arg1) throws Throwable {
        Object o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    if (i2 >= i0) { block = 12; continue; }
                case 2:
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    o5 = ((api.android.view.View) o4).getLayoutParams();
                    o5 = bridge.Runtime.cast(o5, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    i6 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerView(o4);
                    if (i6 == 0) { block = 11; continue; }
                case 3:
                    if (arg1 == 0) { block = 6; continue; }
                case 4:
                    i6 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o5).isPeeking;
                    if (i6 != 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    i6 = ((api.android.view.View) o4).getWidth();
                    i7 = 3;
                    i7 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).checkDrawerViewAbsoluteGravity(o4, i7);
                    if (i7 == 0) { block = 9; continue; }
                case 7:
                    o7 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftDragger;
                    i6 = -i6;
                    i8 = ((api.android.view.View) o4).getTop();
                    i4 = ((api.androidx.customview.widget.ViewDragHelper) o7).smoothSlideViewTo(o4, i6, i8);
                case 8:
                    i3 = i3 | i4;
                    block = 10; continue;
                case 9:
                    o6 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mRightDragger;
                    i7 = ((api.android.view.View) self).getWidth();
                    i8 = ((api.android.view.View) o4).getTop();
                    i4 = ((api.androidx.customview.widget.ViewDragHelper) o6).smoothSlideViewTo(o4, i7, i8);
                    block = 8; continue;
                case 10:
                    ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o5).isPeeking = i1;
                case 11:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 12:
                    oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftCallback;
                    ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) oA1).removeCallbacks();
                    oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mRightCallback;
                    ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) oA1).removeCallbacks();
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    ((api.android.view.View) self).invalidate();
                case 14:
                    return;
            }
        }
    }

    /** computeScroll()V */
    public static void computeScroll(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    o3 = ((api.android.view.View) o3).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    i3 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o3).onScreen);
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3)));
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mScrimOpacity = Float.intBitsToFloat(i1);
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftDragger;
                    i1 = 1;
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) o0).continueSettling(i1);
                    o2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mRightDragger;
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) o2).continueSettling(i1);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 6:
                    return;
            }
        }
    }

    /** dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z */
    public static int dispatchGenericMotionEvent(Object self, Object arg1) throws Throwable {
        Object o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getSource();
                    i0 = i0 & 2;
                    if (i0 == 0) { block = 14; continue; }
                case 1:
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    i1 = 10;
                    if (i0 == i1) { block = 14; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout) self).mScrimOpacity);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 > 0) { block = 4; continue; }
                case 3:
                    block = 14; continue;
                case 4:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 == 0) { block = 13; continue; }
                case 5:
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i3 = 1;
                    i0 = i0 - i3;
                case 6:
                    if (i0 < 0) { block = 13; continue; }
                case 7:
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    i5 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isInBoundsOfChild(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), o4);
                    if (i5 == 0) { block = 12; continue; }
                case 8:
                    i5 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isContentView(o4);
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    i4 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).dispatchTransformedGenericPointerEvent(arg1, o4);
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    return i3;
                case 12:
                    i0 = i0 + -1;
                    block = 6; continue;
                case 13:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 14:
                    iA1 = ((api.android.view.View) self).$parent$dispatchGenericMotionEvent(arg1);
                    return iA1;
            }
        }
    }

    /** dispatchOnDrawerClosed(Landroid/view/View;)V */
    public static void dispatchOnDrawerClosed(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    i1 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).openState;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 8; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).openState = i1;
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mListeners;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 - i2;
                case 3:
                    if (i0 < 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mListeners;
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.drawerlayout.widget.DrawerLayout$DrawerListener.class);
                    ((api.androidx.drawerlayout.widget.DrawerLayout$DrawerListener) o2).onDrawerClosed(arg1);
                    i0 = i0 + -1;
                    block = 3; continue;
                case 5:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).updateChildrenImportantForAccessibility(arg1, i1);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).updateChildAccessibilityAction(arg1);
                    iA1 = ((api.android.view.View) self).hasWindowFocus();
                    if (iA1 == 0) { block = 8; continue; }
                case 6:
                    arg1 = ((api.android.view.View) self).getRootView();
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    i0 = 32;
                    ((api.android.view.View) arg1).sendAccessibilityEvent(i0);
                case 8:
                    return;
            }
        }
    }

    /** dispatchOnDrawerOpened(Landroid/view/View;)V */
    public static void dispatchOnDrawerOpened(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    i1 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).openState;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != 0) { block = 7; continue; }
                case 1:
                    ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).openState = i2;
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mListeners;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 - i2;
                case 3:
                    if (i0 < 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mListeners;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.drawerlayout.widget.DrawerLayout$DrawerListener.class);
                    ((api.androidx.drawerlayout.widget.DrawerLayout$DrawerListener) o1).onDrawerOpened(arg1);
                    i0 = i0 + -1;
                    block = 3; continue;
                case 5:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).updateChildrenImportantForAccessibility(arg1, i2);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).updateChildAccessibilityAction(arg1);
                    iA1 = ((api.android.view.View) self).hasWindowFocus();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = 32;
                    ((api.android.view.View) self).sendAccessibilityEvent(iA1);
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnDrawerSlide(Landroid/view/View;F)V */
    public static void dispatchOnDrawerSlide(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mListeners;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 2:
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mListeners;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.drawerlayout.widget.DrawerLayout$DrawerListener.class);
                    ((api.androidx.drawerlayout.widget.DrawerLayout$DrawerListener) o1).onDrawerSlide(arg1, Float.intBitsToFloat(bits2));
                    i0 = i0 + -1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z */
    public static int drawChild(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o8 = null, o10 = null, o12 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = ((api.android.view.View) self).getHeight();
                    i4 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isContentView(o2);
                    i5 = ((api.android.view.View) self).getWidth();
                    i6 = ((api.android.graphics.Canvas) arg1).save();
                    i7 = 3;
                    i8 = 0;
                    o8 = null;
                    if (i4 == 0) { block = 16; continue; }
                case 1:
                    i9 = ((api.android.view.ViewGroup) self).getChildCount();
                    i10 = i8;
                    i11 = i10;
                case 2:
                    if (i10 >= i9) { block = 15; continue; }
                case 3:
                    o12 = ((api.android.view.ViewGroup) self).getChildAt(i10);
                    if (o12 == o2) { block = 14; continue; }
                case 4:
                    i13 = ((api.android.view.View) o12).getVisibility();
                    if (i13 != 0) { block = 14; continue; }
                case 5:
                    i13 = api.androidx.drawerlayout.widget.DrawerLayout.hasOpaqueBackground(o12);
                    if (i13 == 0) { block = 14; continue; }
                case 6:
                    i13 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerView(o12);
                    if (i13 == 0) { block = 14; continue; }
                case 7:
                    i13 = ((api.android.view.View) o12).getHeight();
                    if (i13 >= i3) { block = 9; continue; }
                case 8:
                    block = 14; continue;
                case 9:
                    i13 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).checkDrawerViewAbsoluteGravity(o12, i7);
                    if (i13 == 0) { block = 12; continue; }
                case 10:
                    i12 = ((api.android.view.View) o12).getRight();
                    if (i12 <= i11) { block = 14; continue; }
                case 11:
                    i11 = i12;
                    block = 14; continue;
                case 12:
                    i12 = ((api.android.view.View) o12).getLeft();
                    if (i12 >= i5) { block = 14; continue; }
                case 13:
                    i5 = i12;
                case 14:
                    i10 = i10 + 1;
                    block = 2; continue;
                case 15:
                    i3 = ((api.android.view.View) self).getHeight();
                    ((api.android.graphics.Canvas) arg1).clipRect(i11, i8, i5, i3);
                    i8 = i11;
                case 16:
                    i9 = ((api.android.view.ViewGroup) self).$parent$drawChild(arg1, arg2, arg3);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i6);
                    i3 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout) o0).mScrimOpacity);
                    i6 = 0;
                    o6 = null;
                    i10 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i6));
                    if (i10 <= 0) { block = 19; continue; }
                case 17:
                    if (i4 == 0) { block = 19; continue; }
                case 18:
                    i2 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mScrimColor;
                    i4 = -16777216;
                    i4 = i4 & i2;
                    i4 = i4 >>> 24;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i3));
                    i3 = (int) Float.intBitsToFloat(i4);
                    i3 = i3 << 24;
                    i4 = 0xffffff;
                    i2 = i2 & i4;
                    i2 = i2 | i3;
                    o3 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mScrimPaint;
                    ((api.android.graphics.Paint) o3).setColor(i2);
                    i2 = Float.floatToRawIntBits((float) i8);
                    i4 = Float.floatToRawIntBits((float) i5);
                    i3 = ((api.android.view.View) self).getHeight();
                    i5 = Float.floatToRawIntBits((float) i3);
                    o6 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mScrimPaint;
                    i3 = 0;
                    o3 = null;
                    o1 = arg1;
                    ((api.android.graphics.Canvas) o1).drawRect(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
                    block = 25; continue;
                case 19:
                    o3 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mShadowLeftResolved;
                    i4 = 0x437f0000;
                    i5 = 0x3f800000;
                    if (o3 == null) { block = 22; continue; }
                case 20:
                    i3 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).checkDrawerViewAbsoluteGravity(o2, i7);
                    if (i3 == 0) { block = 22; continue; }
                case 21:
                    o3 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mShadowLeftResolved;
                    i3 = ((api.android.graphics.drawable.Drawable) o3).getIntrinsicWidth();
                    i7 = ((api.android.view.View) arg2).getRight();
                    o8 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mLeftDragger;
                    i8 = ((api.androidx.customview.widget.ViewDragHelper) o8).getEdgeSize();
                    i10 = Float.floatToRawIntBits((float) i7);
                    i8 = Float.floatToRawIntBits((float) i8);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) / Float.intBitsToFloat(i8));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i5)));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i5)));
                    o6 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mShadowLeftResolved;
                    i8 = ((api.android.view.View) arg2).getTop();
                    i3 = i3 + i7;
                    i2 = ((api.android.view.View) arg2).getBottom();
                    ((api.android.graphics.drawable.Drawable) o6).setBounds(i7, i8, i3, i2);
                    o2 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mShadowLeftResolved;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
                    i3 = (int) Float.intBitsToFloat(i5);
                    ((api.android.graphics.drawable.Drawable) o2).setAlpha(i3);
                    o2 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mShadowLeftResolved;
                    ((api.android.graphics.drawable.Drawable) o2).draw(arg1);
                    block = 25; continue;
                case 22:
                    o3 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mShadowRightResolved;
                    if (o3 == null) { block = 25; continue; }
                case 23:
                    i3 = 5;
                    i3 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).checkDrawerViewAbsoluteGravity(o2, i3);
                    if (i3 == 0) { block = 25; continue; }
                case 24:
                    o3 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mShadowRightResolved;
                    i3 = ((api.android.graphics.drawable.Drawable) o3).getIntrinsicWidth();
                    i7 = ((api.android.view.View) arg2).getLeft();
                    i8 = ((api.android.view.View) self).getWidth();
                    i8 = i8 - i7;
                    o10 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mRightDragger;
                    i10 = ((api.androidx.customview.widget.ViewDragHelper) o10).getEdgeSize();
                    i8 = Float.floatToRawIntBits((float) i8);
                    i10 = Float.floatToRawIntBits((float) i10);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i10));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i8), Float.intBitsToFloat(i5)));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i5)));
                    o6 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mShadowRightResolved;
                    i3 = i7 - i3;
                    i8 = ((api.android.view.View) arg2).getTop();
                    i2 = ((api.android.view.View) arg2).getBottom();
                    ((api.android.graphics.drawable.Drawable) o6).setBounds(i3, i8, i7, i2);
                    o2 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mShadowRightResolved;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
                    i3 = (int) Float.intBitsToFloat(i5);
                    ((api.android.graphics.drawable.Drawable) o2).setAlpha(i3);
                    o2 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mShadowRightResolved;
                    ((api.android.graphics.drawable.Drawable) o2).draw(arg1);
                case 25:
                    return i9;
            }
        }
    }

    /** findDrawerWithGravity(I)Landroid/view/View; */
    public static Object findDrawerWithGravity(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    arg1 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(arg1, i0);
                    arg1 = arg1 & 7;
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    i3 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).getDrawerViewAbsoluteGravity(o2);
                    i3 = i3 & 7;
                    if (i3 != arg1) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** findOpenDrawer()Landroid/view/View; */
    public static Object findOpenDrawer(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o3 = ((api.android.view.View) o2).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    i3 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o3).openState;
                    i4 = 1;
                    i3 = i3 & i4;
                    if (i3 != i4) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** findVisibleDrawer()Landroid/view/View; */
    public static Object findVisibleDrawer(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    i3 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerView(o2);
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    i3 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerVisible(o2);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.$allocate();
        i1 = -1;
        ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).$init(i1, i1);
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).$init(o1, arg1);
        return o0;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).$init(arg1);
                    block = 5; continue;
                case 2:
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).$init$2(arg1);
                    block = 5; continue;
                case 4:
                    o0 = api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.$allocate();
                    ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).$init$3(arg1);
                case 5:
                    return o0;
            }
        }
    }

    /** getDrawerElevation()F */
    public static float getDrawerElevation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.drawerlayout.widget.DrawerLayout.SET_DRAWER_SHADOW_FROM_ELEVATION;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout) self).mDrawerElevation);
                    return Float.intBitsToFloat(i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getDrawerLockMode(I)I */
    public static int getDrawerLockMode(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    i1 = 3;
                    if (arg1 == i1) { block = 26; continue; }
                case 1:
                    i2 = 5;
                    if (arg1 == i2) { block = 19; continue; }
                case 2:
                    i2 = 0x800003;
                    if (arg1 == i2) { block = 12; continue; }
                case 3:
                    i2 = 0x800005;
                    if (arg1 == i2) { block = 5; continue; }
                case 4:
                    block = 33; continue;
                case 5:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeEnd;
                    if (arg1 == i1) { block = 7; continue; }
                case 6:
                    return arg1;
                case 7:
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeRight;
                    block = 10; continue;
                case 9:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeLeft;
                case 10:
                    if (arg1 == i1) { block = 33; continue; }
                case 11:
                    return arg1;
                case 12:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeStart;
                    if (arg1 == i1) { block = 14; continue; }
                case 13:
                    return arg1;
                case 14:
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeLeft;
                    block = 17; continue;
                case 16:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeRight;
                case 17:
                    if (arg1 == i1) { block = 33; continue; }
                case 18:
                    return arg1;
                case 19:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeRight;
                    if (arg1 == i1) { block = 21; continue; }
                case 20:
                    return arg1;
                case 21:
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeEnd;
                    block = 24; continue;
                case 23:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeStart;
                case 24:
                    if (arg1 == i1) { block = 33; continue; }
                case 25:
                    return arg1;
                case 26:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeLeft;
                    if (arg1 == i1) { block = 28; continue; }
                case 27:
                    return arg1;
                case 28:
                    if (i0 != 0) { block = 30; continue; }
                case 29:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeStart;
                    block = 31; continue;
                case 30:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeEnd;
                case 31:
                    if (arg1 == i1) { block = 33; continue; }
                case 32:
                    return arg1;
                case 33:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** getDrawerLockMode(Landroid/view/View;)I */
    public static int getDrawerLockMode$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerView(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    iA1 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) arg1).gravity;
                    iA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).getDrawerLockMode(iA1);
                    return iA1;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "View ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " is not a drawer";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getDrawerTitle(I)Ljava/lang/CharSequence; */
    public static Object getDrawerTitle(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    arg1 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(arg1, i0);
                    i0 = 3;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mTitleLeft;
                    return oA1;
                case 2:
                    i0 = 5;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mTitleRight;
                    return oA1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getDrawerViewAbsoluteGravity(Landroid/view/View;)I */
    public static int getDrawerViewAbsoluteGravity(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        arg1 = ((api.android.view.View) arg1).getLayoutParams();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
        iA1 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) arg1).gravity;
        i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
        iA1 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(iA1, i0);
        return iA1;
    }

    /** getDrawerViewOffset(Landroid/view/View;)F */
    public static float getDrawerViewOffset(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.android.view.View) arg1).getLayoutParams();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
        iA1 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) arg1).onScreen);
        return Float.intBitsToFloat(iA1);
    }

    /** getStatusBarBackgroundDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getStatusBarBackgroundDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mStatusBarBackground;
        return o0;
    }

    /** isContentView(Landroid/view/View;)Z */
    public static int isContentView(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    iA1 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) arg1).gravity;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** isDrawerOpen(I)Z */
    public static int isDrawerOpen(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).findDrawerWithGravity(arg1);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerOpen(oA1);
                    return arg1;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** isDrawerOpen(Landroid/view/View;)Z */
    public static int isDrawerOpen$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerView(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    iA1 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) arg1).openState;
                    i0 = 1;
                    iA1 = iA1 & i0;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "View ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " is not a drawer";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** isDrawerView(Landroid/view/View;)Z */
    public static int isDrawerView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).gravity;
                    iA1 = api.androidx.core.view.ViewCompat.getLayoutDirection(arg1);
                    iA1 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i0, iA1);
                    i0 = iA1 & 3;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    iA1 = iA1 & 5;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** isDrawerVisible(I)Z */
    public static int isDrawerVisible(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).findDrawerWithGravity(arg1);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerVisible(oA1);
                    return arg1;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** isDrawerVisible(Landroid/view/View;)Z */
    public static int isDrawerVisible$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerView(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    iA1 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) arg1).onScreen);
                    i0 = 0;
                    o0 = null;
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (iA1 <= 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "View ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " is not a drawer";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** isOpen()Z */
    public static int isOpen(Object self) throws Throwable {
        int i0 = 0;
        i0 = 0x800003;
        i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerOpen(i0);
        return i0;
    }

    /** moveDrawerToOffset(Landroid/view/View;F)V */
    public static void moveDrawerToOffset(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout) self).getDrawerViewOffset(arg1));
                    i1 = ((api.android.view.View) arg1).getWidth();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i1 = i1 - i0;
                    i0 = 3;
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).checkDrawerViewAbsoluteGravity(arg1, i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = -i1;
                case 3:
                    ((api.android.view.View) arg1).offsetLeftAndRight(i1);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).setDrawerViewOffset(arg1, Float.intBitsToFloat(bits2));
                    return;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        int i0 = 0;
        ((api.android.view.ViewGroup) self).$parent$onAttachedToWindow();
        i0 = 1;
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).mFirstLayout = i0;
        return;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        int i0 = 0;
        ((api.android.view.ViewGroup) self).$parent$onDetachedFromWindow();
        i0 = 1;
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).mFirstLayout = i0;
        return;
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onDraw(arg1);
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mDrawStatusBarBackground;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mStatusBarBackground;
                    if (o0 == null) { block = 7; continue; }
                case 2:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLastInsets;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.android.view.WindowInsets.class);
                    i0 = ((api.android.view.WindowInsets) o0).getSystemWindowInsetTop();
                    block = 5; continue;
                case 4:
                    i0 = i1;
                case 5:
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mStatusBarBackground;
                    i3 = ((api.android.view.View) self).getWidth();
                    ((api.android.graphics.drawable.Drawable) o2).setBounds(i1, i1, i3, i0);
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mStatusBarBackground;
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                case 7:
                    return;
            }
        }
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    o1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftDragger;
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) o1).shouldInterceptTouchEvent(arg1);
                    o2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mRightDragger;
                    i2 = ((api.androidx.customview.widget.ViewDragHelper) o2).shouldInterceptTouchEvent(arg1);
                    i1 = i1 | i2;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    if (i0 == i2) { block = 7; continue; }
                case 2:
                    iA1 = 2;
                    i4 = 3;
                    if (i0 == iA1) { block = 5; continue; }
                case 3:
                    if (i0 == i4) { block = 7; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftDragger;
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) arg1).checkTouchSlop(i4);
                    if (iA1 == 0) { block = 8; continue; }
                case 6:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftCallback;
                    ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) arg1).removeCallbacks();
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mRightCallback;
                    ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) arg1).removeCallbacks();
                    block = 8; continue;
                case 7:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).closeDrawers(i2);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildrenCanceledTouch = i3;
                case 8:
                    iA1 = i3;
                    block = 15; continue;
                case 9:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mInitialMotionX = Float.intBitsToFloat(i0);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mInitialMotionY = Float.intBitsToFloat(iA1);
                    i4 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout) self).mScrimOpacity);
                    i5 = 0;
                    o5 = null;
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    if (i4 <= 0) { block = 13; continue; }
                case 10:
                    o4 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftDragger;
                    i0 = (int) Float.intBitsToFloat(i0);
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    arg1 = ((api.androidx.customview.widget.ViewDragHelper) o4).findTopChildUnder(i0, iA1);
                    if (arg1 == null) { block = 13; continue; }
                case 11:
                    iA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isContentView(arg1);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    iA1 = i2;
                    block = 14; continue;
                case 13:
                    iA1 = i3;
                case 14:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildrenCanceledTouch = i3;
                case 15:
                    if (i1 != 0) { block = 21; continue; }
                case 16:
                    if (iA1 != 0) { block = 21; continue; }
                case 17:
                    iA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).hasPeekingDrawer();
                    if (iA1 != 0) { block = 21; continue; }
                case 18:
                    iA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildrenCanceledTouch;
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i2 = i3;
                case 21:
                    return i2;
            }
        }
    }

    /** onKeyDown(ILandroid/view/KeyEvent;)Z */
    public static int onKeyDown(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg1 != i0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).hasVisibleDrawer();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.android.view.KeyEvent) arg2).startTracking();
                    arg1 = 1;
                    return arg1;
                case 3:
                    arg1 = ((api.android.view.View) self).$parent$onKeyDown(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** onKeyUp(ILandroid/view/KeyEvent;)Z */
    public static int onKeyUp(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg1 != i0) { block = 8; continue; }
                case 1:
                    oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).findVisibleDrawer();
                    if (oA1 == null) { block = 4; continue; }
                case 2:
                    iA2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).getDrawerLockMode(oA1);
                    if (iA2 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).closeDrawers();
                case 4:
                    if (oA1 == null) { block = 6; continue; }
                case 5:
                    arg1 = 1;
                    block = 7; continue;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                case 7:
                    return arg1;
                case 8:
                    arg1 = ((api.android.view.View) self).$parent$onKeyUp(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = 1;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mInLayout = i1;
                    i2 = arg4 - arg2;
                    i3 = ((api.android.view.ViewGroup) self).getChildCount();
                    i5 = 0;
                    o5 = null;
                case 1:
                    if (i5 >= i3) { block = 29; continue; }
                case 2:
                    o6 = ((api.android.view.ViewGroup) o0).getChildAt(i5);
                    i7 = ((api.android.view.View) o6).getVisibility();
                    i8 = 8;
                    if (i7 != i8) { block = 4; continue; }
                case 3:
                    block = 28; continue;
                case 4:
                    o7 = ((api.android.view.View) o6).getLayoutParams();
                    o7 = bridge.Runtime.cast(o7, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    i8 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).isContentView(o6);
                    if (i8 == 0) { block = 6; continue; }
                case 5:
                    i8 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).leftMargin;
                    i9 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).topMargin;
                    i10 = ((api.android.view.View) o6).getMeasuredWidth();
                    i10 = i10 + i8;
                    i7 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).topMargin;
                    i11 = ((api.android.view.View) o6).getMeasuredHeight();
                    i7 = i7 + i11;
                    ((api.android.view.View) o6).layout(i8, i9, i10, i7);
                    block = 28; continue;
                case 6:
                    i8 = ((api.android.view.View) o6).getMeasuredWidth();
                    i9 = ((api.android.view.View) o6).getMeasuredHeight();
                    i10 = 3;
                    i10 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).checkDrawerViewAbsoluteGravity(o6, i10);
                    if (i10 == 0) { block = 8; continue; }
                case 7:
                    i10 = -i8;
                    i11 = Float.floatToRawIntBits((float) i8);
                    i12 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o7).onScreen);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i11));
                    i12 = (int) Float.intBitsToFloat(i12);
                    i10 = i10 + i12;
                    i12 = i8 + i10;
                    i12 = Float.floatToRawIntBits((float) i12);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) / Float.intBitsToFloat(i11));
                    block = 9; continue;
                case 8:
                    i10 = Float.floatToRawIntBits((float) i8);
                    i11 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o7).onScreen);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) * Float.intBitsToFloat(i10));
                    i11 = (int) Float.intBitsToFloat(i11);
                    i11 = i2 - i11;
                    i12 = i2 - i11;
                    i12 = Float.floatToRawIntBits((float) i12);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) / Float.intBitsToFloat(i10));
                    i10 = i11;
                case 9:
                    i11 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o7).onScreen);
                    i11 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i11));
                    if (i11 == 0) { block = 11; continue; }
                case 10:
                    i11 = i1;
                    block = 12; continue;
                case 11:
                    i11 = 0;
                    o11 = null;
                case 12:
                    i13 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o7).gravity;
                    i13 = i13 & 112;
                    i14 = 16;
                    if (i13 == i14) { block = 16; continue; }
                case 13:
                    i14 = 80;
                    if (i13 == i14) { block = 15; continue; }
                case 14:
                    i13 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).topMargin;
                    i8 = i8 + i10;
                    i9 = i9 + i13;
                    ((api.android.view.View) o6).layout(i10, i13, i8, i9);
                    block = 21; continue;
                case 15:
                    i9 = arg5 - arg3;
                    i13 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).bottomMargin;
                    i13 = i9 - i13;
                    i14 = ((api.android.view.View) o6).getMeasuredHeight();
                    i13 = i13 - i14;
                    i8 = i8 + i10;
                    i14 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).bottomMargin;
                    i9 = i9 - i14;
                    ((api.android.view.View) o6).layout(i10, i13, i8, i9);
                    block = 21; continue;
                case 16:
                    i13 = arg5 - arg3;
                    i14 = i13 - i9;
                    i14 = i14 / 2;
                    i15 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).topMargin;
                    if (i14 >= i15) { block = 18; continue; }
                case 17:
                    i14 = i15;
                    block = 20; continue;
                case 18:
                    i15 = i14 + i9;
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).bottomMargin;
                    i4 = i13 - i1;
                    if (i15 <= i4) { block = 20; continue; }
                case 19:
                    i13 = i13 - i1;
                    i14 = i13 - i9;
                case 20:
                    i8 = i8 + i10;
                    i9 = i9 + i14;
                    ((api.android.view.View) o6).layout(i10, i14, i8, i9);
                case 21:
                    if (i11 == 0) { block = 23; continue; }
                case 22:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) o0).setDrawerViewOffset(o6, Float.intBitsToFloat(i12));
                case 23:
                    i1 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o7).onScreen);
                    i4 = 0;
                    o4 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i4));
                    if (i1 <= 0) { block = 25; continue; }
                case 24:
                    i1 = 0;
                    o1 = null;
                    block = 26; continue;
                case 25:
                    i1 = 4;
                case 26:
                    i4 = ((api.android.view.View) o6).getVisibility();
                    if (i4 == i1) { block = 28; continue; }
                case 27:
                    ((api.android.view.View) o6).setVisibility(i1);
                case 28:
                    i5 = i5 + 1;
                    i1 = 1;
                    block = 1; continue;
                case 29:
                    i1 = api.androidx.drawerlayout.widget.DrawerLayout.sEdgeSizeUsingSystemGestureInsets;
                    if (i1 == 0) { block = 32; continue; }
                case 30:
                    o1 = ((api.android.view.View) self).getRootWindowInsets();
                    if (o1 == null) { block = 32; continue; }
                case 31:
                    o1 = api.androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(o1);
                    o1 = ((api.androidx.core.view.WindowInsetsCompat) o1).getSystemGestureInsets();
                    o2 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mLeftDragger;
                    i3 = ((api.androidx.customview.widget.ViewDragHelper) o2).getDefaultEdgeSize();
                    i4 = ((api.androidx.core.graphics.Insets) o1).left;
                    i3 = api.java.lang.Math.max(i3, i4);
                    ((api.androidx.customview.widget.ViewDragHelper) o2).setEdgeSize(i3);
                    o2 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mRightDragger;
                    i3 = ((api.androidx.customview.widget.ViewDragHelper) o2).getDefaultEdgeSize();
                    i1 = ((api.androidx.core.graphics.Insets) o1).right;
                    i1 = api.java.lang.Math.max(i3, i1);
                    ((api.androidx.customview.widget.ViewDragHelper) o2).setEdgeSize(i1);
                case 32:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mInLayout = i1;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mFirstLayout = i1;
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i2 = api.android.view.View$MeasureSpec.getMode(arg2);
                    i3 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i4 = api.android.view.View$MeasureSpec.getSize(arg2);
                    i5 = 0x40000000;
                    if (i1 != i5) { block = 2; continue; }
                case 1:
                    if (i2 == i5) { block = 7; continue; }
                case 2:
                    i6 = ((api.android.view.View) self).isInEditMode();
                    if (i6 == 0) { block = 50; continue; }
                case 3:
                    i6 = 300;
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    i3 = i6;
                case 5:
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    i4 = i6;
                case 7:
                    ((api.android.view.View) o0).setMeasuredDimension(i3, i4);
                    o1 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mLastInsets;
                    i6 = 0;
                    o6 = null;
                    if (o1 == null) { block = 10; continue; }
                case 8:
                    i1 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(self);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    i1 = 1;
                    block = 11; continue;
                case 10:
                    i1 = i6;
                case 11:
                    i7 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    i8 = ((api.android.view.ViewGroup) self).getChildCount();
                    i9 = i6;
                    i10 = i9;
                    i11 = i10;
                case 12:
                    if (i9 >= i8) { block = 49; continue; }
                case 13:
                    o12 = ((api.android.view.ViewGroup) o0).getChildAt(i9);
                    i13 = ((api.android.view.View) o12).getVisibility();
                    i14 = 8;
                    if (i13 != i14) { block = 15; continue; }
                case 14:
                    block = 29; continue;
                case 15:
                    o13 = ((api.android.view.View) o12).getLayoutParams();
                    o13 = bridge.Runtime.cast(o13, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    i14 = 3;
                    if (i1 == 0) { block = 27; continue; }
                case 16:
                    i15 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o13).gravity;
                    i15 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i15, i7);
                    i16 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(o12);
                    i2 = 5;
                    if (i16 == 0) { block = 22; continue; }
                case 17:
                    o5 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mLastInsets;
                    o5 = bridge.Runtime.cast(o5, api.android.view.WindowInsets.class);
                    if (i15 != i14) { block = 19; continue; }
                case 18:
                    i2 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetLeft();
                    i15 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetTop();
                    i14 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetBottom();
                    o5 = ((api.android.view.WindowInsets) o5).replaceSystemWindowInsets(i2, i15, i6, i14);
                    block = 21; continue;
                case 19:
                    if (i15 != i2) { block = 21; continue; }
                case 20:
                    i2 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetTop();
                    i14 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetRight();
                    i15 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetBottom();
                    o5 = ((api.android.view.WindowInsets) o5).replaceSystemWindowInsets(i6, i2, i14, i15);
                case 21:
                    ((api.android.view.View) o12).dispatchApplyWindowInsets(o5);
                    block = 27; continue;
                case 22:
                    o5 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mLastInsets;
                    o5 = bridge.Runtime.cast(o5, api.android.view.WindowInsets.class);
                    i14 = 3;
                    if (i15 != i14) { block = 24; continue; }
                case 23:
                    i2 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetLeft();
                    i14 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetTop();
                    i15 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetBottom();
                    o5 = ((api.android.view.WindowInsets) o5).replaceSystemWindowInsets(i2, i14, i6, i15);
                    block = 26; continue;
                case 24:
                    if (i15 != i2) { block = 26; continue; }
                case 25:
                    i2 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetTop();
                    i14 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetRight();
                    i15 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetBottom();
                    o5 = ((api.android.view.WindowInsets) o5).replaceSystemWindowInsets(i6, i2, i14, i15);
                case 26:
                    i2 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetLeft();
                    ((api.android.view.ViewGroup$MarginLayoutParams) o13).leftMargin = i2;
                    i2 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetTop();
                    ((api.android.view.ViewGroup$MarginLayoutParams) o13).topMargin = i2;
                    i2 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetRight();
                    ((api.android.view.ViewGroup$MarginLayoutParams) o13).rightMargin = i2;
                    i2 = ((api.android.view.WindowInsets) o5).getSystemWindowInsetBottom();
                    ((api.android.view.ViewGroup$MarginLayoutParams) o13).bottomMargin = i2;
                case 27:
                    i2 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).isContentView(o12);
                    if (i2 == 0) { block = 30; continue; }
                case 28:
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o13).leftMargin;
                    i2 = i3 - i2;
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o13).rightMargin;
                    i2 = i2 - i5;
                    i5 = 0x40000000;
                    i2 = api.android.view.View$MeasureSpec.makeMeasureSpec(i2, i5);
                    i14 = ((api.android.view.ViewGroup$MarginLayoutParams) o13).topMargin;
                    i14 = i4 - i14;
                    i13 = ((api.android.view.ViewGroup$MarginLayoutParams) o13).bottomMargin;
                    i14 = i14 - i13;
                    i13 = api.android.view.View$MeasureSpec.makeMeasureSpec(i14, i5);
                    ((api.android.view.View) o12).measure(i2, i13);
                case 29:
                    i15 = arg1;
                    i13 = arg2;
                    block = 47; continue;
                case 30:
                    i5 = 0x40000000;
                    i2 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).isDrawerView(o12);
                    if (i2 == 0) { block = 48; continue; }
                case 31:
                    i2 = api.androidx.drawerlayout.widget.DrawerLayout.SET_DRAWER_SHADOW_FROM_ELEVATION;
                    if (i2 == 0) { block = 34; continue; }
                case 32:
                    i2 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(o12));
                    i14 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout) o0).mDrawerElevation);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i14));
                    if (i2 == 0) { block = 34; continue; }
                case 33:
                    api.androidx.core.view.ViewCompat.setElevation(o12, Float.intBitsToFloat(i14));
                case 34:
                    i2 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).getDrawerViewAbsoluteGravity(o12);
                    i2 = i2 & 7;
                    i14 = 3;
                    if (i2 != i14) { block = 36; continue; }
                case 35:
                    i14 = 1;
                    block = 37; continue;
                case 36:
                    i14 = i6;
                case 37:
                    if (i14 == 0) { block = 39; continue; }
                case 38:
                    if (i10 != 0) { block = 42; continue; }
                case 39:
                    if (i14 != 0) { block = 43; continue; }
                case 40:
                    if (i11 != 0) { block = 42; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Child drawer has absolute gravity ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o2 = api.androidx.drawerlayout.widget.DrawerLayout.gravityToString(i2);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = " but this ";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "DrawerLayout";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = " already has a drawer view along that edge";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o2);
                    throw (Throwable) o1;
                case 43:
                    if (i14 == 0) { block = 45; continue; }
                case 44:
                    i10 = 1;
                    block = 46; continue;
                case 45:
                    i11 = 1;
                case 46:
                    i2 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).mMinDrawerMargin;
                    i14 = ((api.android.view.ViewGroup$MarginLayoutParams) o13).leftMargin;
                    i2 = i2 + i14;
                    i14 = ((api.android.view.ViewGroup$MarginLayoutParams) o13).rightMargin;
                    i2 = i2 + i14;
                    i14 = ((api.android.view.ViewGroup$MarginLayoutParams) o13).width;
                    i15 = arg1;
                    i2 = api.android.view.ViewGroup.getChildMeasureSpec(i15, i2, i14);
                    i14 = ((api.android.view.ViewGroup$MarginLayoutParams) o13).topMargin;
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o13).bottomMargin;
                    i14 = i14 + i5;
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o13).height;
                    i13 = arg2;
                    i5 = api.android.view.ViewGroup.getChildMeasureSpec(i13, i14, i5);
                    ((api.android.view.View) o12).measure(i2, i5);
                case 47:
                    i9 = i9 + 1;
                    i5 = 0x40000000;
                    block = 12; continue;
                case 48:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Child ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o12);
                    o3 = " at index ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i9);
                    o3 = " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o2);
                    throw (Throwable) o1;
                case 49:
                    return;
                case 50:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = "DrawerLayout must be measured with MeasureSpec.EXACTLY.";
                    ((api.java.lang.IllegalArgumentException) o1).$init(o2);
                    throw (Throwable) o1;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.drawerlayout.widget.DrawerLayout$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.drawerlayout.widget.DrawerLayout$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout$SavedState) arg1).openDrawerGravity;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).findDrawerWithGravity(i0);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).openDrawer(o0);
                case 5:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout$SavedState) arg1).lockModeLeft;
                    i1 = 3;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).setDrawerLockMode(i0, i1);
                case 7:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout$SavedState) arg1).lockModeRight;
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    i2 = 5;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).setDrawerLockMode(i0, i2);
                case 9:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout$SavedState) arg1).lockModeStart;
                    if (i0 == i1) { block = 11; continue; }
                case 10:
                    i2 = 0x800003;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).setDrawerLockMode(i0, i2);
                case 11:
                    iA1 = ((api.androidx.drawerlayout.widget.DrawerLayout$SavedState) arg1).lockModeEnd;
                    if (iA1 == i1) { block = 13; continue; }
                case 12:
                    i0 = 0x800005;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).setDrawerLockMode(iA1, i0);
                case 13:
                    return;
            }
        }
    }

    /** onRtlPropertiesChanged(I)V */
    public static void onRtlPropertiesChanged(Object self, int arg1) throws Throwable {
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).resolveShadowDrawables();
        return;
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
                    o1 = api.androidx.drawerlayout.widget.DrawerLayout$SavedState.$allocate();
                    ((api.androidx.drawerlayout.widget.DrawerLayout$SavedState) o1).$init(o0);
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i0) { block = 13; continue; }
                case 2:
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i3);
                    o4 = ((api.android.view.View) o4).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    i5 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o4).openState;
                    i6 = 1;
                    if (i5 != i6) { block = 4; continue; }
                case 3:
                    i7 = i6;
                    block = 5; continue;
                case 4:
                    i7 = i2;
                case 5:
                    i8 = 2;
                    if (i5 != i8) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i6 = i2;
                case 8:
                    if (i7 != 0) { block = 12; continue; }
                case 9:
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 12:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o4).gravity;
                    ((api.androidx.drawerlayout.widget.DrawerLayout$SavedState) o1).openDrawerGravity = i0;
                case 13:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeLeft;
                    ((api.androidx.drawerlayout.widget.DrawerLayout$SavedState) o1).lockModeLeft = i0;
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeRight;
                    ((api.androidx.drawerlayout.widget.DrawerLayout$SavedState) o1).lockModeRight = i0;
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeStart;
                    ((api.androidx.drawerlayout.widget.DrawerLayout$SavedState) o1).lockModeStart = i0;
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeEnd;
                    ((api.androidx.drawerlayout.widget.DrawerLayout$SavedState) o1).lockModeEnd = i0;
                    return o1;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftDragger;
                    ((api.androidx.customview.widget.ViewDragHelper) o0).processTouchEvent(arg1);
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mRightDragger;
                    ((api.androidx.customview.widget.ViewDragHelper) o0).processTouchEvent(arg1);
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    i0 = i0 & 255;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    if (i0 == i2) { block = 5; continue; }
                case 2:
                    iA1 = 3;
                    if (i0 == iA1) { block = 4; continue; }
                case 3:
                    block = 13; continue;
                case 4:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).closeDrawers(i2);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildrenCanceledTouch = i1;
                    block = 13; continue;
                case 5:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    o3 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftDragger;
                    i4 = (int) Float.intBitsToFloat(i0);
                    i5 = (int) Float.intBitsToFloat(iA1);
                    o3 = ((api.androidx.customview.widget.ViewDragHelper) o3).findTopChildUnder(i4, i5);
                    if (o3 == null) { block = 10; continue; }
                case 6:
                    i3 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isContentView(o3);
                    if (i3 == 0) { block = 10; continue; }
                case 7:
                    i3 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout) self).mInitialMotionX);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout) self).mInitialMotionY);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftDragger;
                    i3 = ((api.androidx.customview.widget.ViewDragHelper) o3).getTouchSlop();
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(iA1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(iA1));
                    i3 = i3 * i3;
                    iA1 = Float.floatToRawIntBits((float) i3);
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1));
                    if (iA1 >= 0) { block = 10; continue; }
                case 8:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).findOpenDrawer();
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    iA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).getDrawerLockMode(arg1);
                    i0 = 2;
                    if (iA1 != i0) { block = 11; continue; }
                case 10:
                    i1 = i2;
                case 11:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).closeDrawers(i1);
                    block = 13; continue;
                case 12:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mInitialMotionX = Float.intBitsToFloat(i0);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mInitialMotionY = Float.intBitsToFloat(iA1);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mChildrenCanceledTouch = i1;
                case 13:
                    return i2;
            }
        }
    }

    /** open()V */
    public static void open(Object self) throws Throwable {
        int i0 = 0;
        i0 = 0x800003;
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).openDrawer(i0);
        return;
    }

    /** openDrawer(I)V */
    public static void openDrawer(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).openDrawer(arg1, i0);
        return;
    }

    /** openDrawer(IZ)V */
    public static void openDrawer$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).findDrawerWithGravity(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).openDrawer(o0, arg2);
                    return;
                case 2:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No drawer view found with gravity ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    oA1 = api.androidx.drawerlayout.widget.DrawerLayout.gravityToString(arg1);
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** openDrawer(Landroid/view/View;)V */
    public static void openDrawer$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).openDrawer(arg1, i0);
        return;
    }

    /** openDrawer(Landroid/view/View;Z)V */
    public static void openDrawer$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerView(arg1);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    i1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mFirstLayout;
                    i2 = 0x3f800000;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).onScreen = Float.intBitsToFloat(i2);
                    arg2 = 1;
                    ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).openState = arg2;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).updateChildrenImportantForAccessibility(arg1, arg2);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).updateChildAccessibilityAction(arg1);
                    block = 8; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                    if (arg2 == 0) { block = 7; continue; }
                case 4:
                    arg2 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).openState;
                    arg2 = arg2 | 2;
                    ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).openState = arg2;
                    arg2 = 3;
                    arg2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).checkDrawerViewAbsoluteGravity(arg1, arg2);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    oA2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftDragger;
                    i0 = ((api.android.view.View) arg1).getTop();
                    ((api.androidx.customview.widget.ViewDragHelper) oA2).smoothSlideViewTo(arg1, i1, i0);
                    block = 8; continue;
                case 6:
                    oA2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mRightDragger;
                    i0 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.view.View) arg1).getWidth();
                    i0 = i0 - i1;
                    i1 = ((api.android.view.View) arg1).getTop();
                    ((api.androidx.customview.widget.ViewDragHelper) oA2).smoothSlideViewTo(arg1, i0, i1);
                    block = 8; continue;
                case 7:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).moveDrawerToOffset(arg1, Float.intBitsToFloat(i2));
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).updateDrawerState(i1, arg1);
                    ((api.android.view.View) arg1).setVisibility(i1);
                case 8:
                    ((api.android.view.View) self).invalidate();
                    return;
                case 9:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "View ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " is not a sliding drawer";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** removeDrawerListener(Landroidx/drawerlayout/widget/DrawerLayout$DrawerListener;)V */
    public static void removeDrawerListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mListeners;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.java.util.List) o0).remove(arg1);
                    return;
            }
        }
    }

    /** requestDisallowInterceptTouchEvent(Z)V */
    public static void requestDisallowInterceptTouchEvent(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$requestDisallowInterceptTouchEvent(arg1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).closeDrawers(arg1);
                case 2:
                    return;
            }
        }
    }

    /** requestLayout()V */
    public static void requestLayout(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mInLayout;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setChildInsets(Ljava/lang/Object;Z)V */
    public static void setChildInsets(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLastInsets = arg1;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mDrawStatusBarBackground = arg2;
                    if (arg2 != 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.android.view.View) self).getBackground();
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    ((api.android.view.View) self).setWillNotDraw(iA1);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).requestLayout();
                    return;
            }
        }
    }

    /** setDrawerElevation(F)V */
    public static void setDrawerElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mDrawerElevation = Float.intBitsToFloat(bits1);
                    bits1 = 0;
                    oA1 = null;
                case 1:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (bits1 >= i0) { block = 5; continue; }
                case 2:
                    o0 = ((api.android.view.ViewGroup) self).getChildAt(bits1);
                    i1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerView(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout) self).mDrawerElevation);
                    api.androidx.core.view.ViewCompat.setElevation(o0, Float.intBitsToFloat(i1));
                case 4:
                    bits1 = bits1 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** setDrawerListener(Landroidx/drawerlayout/widget/DrawerLayout$DrawerListener;)V */
    public static void setDrawerListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).removeDrawerListener(o0);
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).addDrawerListener(arg1);
                case 4:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mListener = arg1;
                    return;
            }
        }
    }

    /** setDrawerLockMode(I)V */
    public static void setDrawerLockMode(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 3;
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).setDrawerLockMode(arg1, i0);
        i0 = 5;
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).setDrawerLockMode(arg1, i0);
        return;
    }

    /** setDrawerLockMode(II)V */
    public static void setDrawerLockMode$2(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    i0 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(arg2, i0);
                    i1 = 3;
                    if (arg2 == i1) { block = 8; continue; }
                case 1:
                    i2 = 5;
                    if (arg2 == i2) { block = 7; continue; }
                case 2:
                    i2 = 0x800003;
                    if (arg2 == i2) { block = 6; continue; }
                case 3:
                    i2 = 0x800005;
                    if (arg2 == i2) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeEnd = arg1;
                    block = 9; continue;
                case 6:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeStart = arg1;
                    block = 9; continue;
                case 7:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeRight = arg1;
                    block = 9; continue;
                case 8:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLockModeLeft = arg1;
                case 9:
                    if (arg1 == 0) { block = 14; continue; }
                case 10:
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    oA2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftDragger;
                    block = 13; continue;
                case 12:
                    oA2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mRightDragger;
                case 13:
                    ((api.androidx.customview.widget.ViewDragHelper) oA2).cancel();
                case 14:
                    arg2 = 1;
                    if (arg1 == arg2) { block = 19; continue; }
                case 15:
                    arg2 = 2;
                    if (arg1 == arg2) { block = 17; continue; }
                case 16:
                    block = 21; continue;
                case 17:
                    oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).findDrawerWithGravity(i0);
                    if (oA1 == null) { block = 21; continue; }
                case 18:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).openDrawer(oA1);
                    block = 21; continue;
                case 19:
                    oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).findDrawerWithGravity(i0);
                    if (oA1 == null) { block = 21; continue; }
                case 20:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).closeDrawer(oA1);
                case 21:
                    return;
            }
        }
    }

    /** setDrawerLockMode(ILandroid/view/View;)V */
    public static void setDrawerLockMode$3(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).isDrawerView(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.view.View) arg2).getLayoutParams();
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    iA2 = ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) arg2).gravity;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).setDrawerLockMode(arg1, iA2);
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "View ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = " is not a drawer with appropriate layout_gravity";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setDrawerShadow(II)V */
    public static void setDrawerShadow(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.core.content.ContextCompat.getDrawable(o0, arg1);
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).setDrawerShadow(oA1, arg2);
        return;
    }

    /** setDrawerShadow(Landroid/graphics/drawable/Drawable;I)V */
    public static void setDrawerShadow$2(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.drawerlayout.widget.DrawerLayout.SET_DRAWER_SHADOW_FROM_ELEVATION;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0x800003;
                    i1 = arg2 & i0;
                    if (i1 != i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowStart = arg1;
                    block = 10; continue;
                case 4:
                    i0 = 0x800005;
                    i1 = arg2 & i0;
                    if (i1 != i0) { block = 6; continue; }
                case 5:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowEnd = arg1;
                    block = 10; continue;
                case 6:
                    i0 = arg2 & 3;
                    i1 = 3;
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowLeft = arg1;
                    block = 10; continue;
                case 8:
                    i0 = 5;
                    arg2 = arg2 & i0;
                    if (arg2 != i0) { block = 11; continue; }
                case 9:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mShadowRight = arg1;
                case 10:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).resolveShadowDrawables();
                    ((api.android.view.View) self).invalidate();
                case 11:
                    return;
            }
        }
    }

    /** setDrawerTitle(ILjava/lang/CharSequence;)V */
    public static void setDrawerTitle(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    arg1 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(arg1, i0);
                    i0 = 3;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mTitleLeft = arg2;
                    block = 4; continue;
                case 2:
                    i0 = 5;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mTitleRight = arg2;
                case 4:
                    return;
            }
        }
    }

    /** setDrawerViewOffset(Landroid/view/View;F)V */
    public static void setDrawerViewOffset(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    i1 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).onScreen);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).onScreen = Float.intBitsToFloat(bits2);
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).dispatchOnDrawerSlide(arg1, Float.intBitsToFloat(bits2));
                    return;
            }
        }
    }

    /** setScrimColor(I)V */
    public static void setScrimColor(Object self, int arg1) throws Throwable {
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).mScrimColor = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setStatusBarBackground(I)V */
    public static void setStatusBarBackground(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = api.androidx.core.content.ContextCompat.getDrawable(o0, arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mStatusBarBackground = oA1;
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** setStatusBarBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setStatusBarBackground$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).mStatusBarBackground = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setStatusBarBackgroundColor(I)V */
    public static void setStatusBarBackgroundColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.drawable.ColorDrawable.$allocate();
        ((api.android.graphics.drawable.ColorDrawable) o0).$init(arg1);
        ((api.androidx.drawerlayout.widget.DrawerLayout) self).mStatusBarBackground = o0;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** updateDrawerState(ILandroid/view/View;)V */
    public static void updateDrawerState(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mLeftDragger;
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) o0).getViewDragState();
                    o1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mRightDragger;
                    i1 = ((api.androidx.customview.widget.ViewDragHelper) o1).getViewDragState();
                    i2 = 1;
                    if (i0 == i2) { block = 7; continue; }
                case 1:
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    i3 = 2;
                    if (i0 == i3) { block = 8; continue; }
                case 4:
                    if (i1 != i3) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i3 = 0;
                    o3 = null;
                    block = 8; continue;
                case 7:
                    i3 = i2;
                case 8:
                    if (arg2 == null) { block = 14; continue; }
                case 9:
                    if (arg1 != 0) { block = 14; continue; }
                case 10:
                    oA1 = ((api.android.view.View) arg2).getLayoutParams();
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    arg1 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) oA1).onScreen);
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).dispatchOnDrawerClosed(arg2);
                    block = 14; continue;
                case 12:
                    i0 = 0x3f800000;
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i0));
                    if (arg1 != 0) { block = 14; continue; }
                case 13:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).dispatchOnDrawerOpened(arg2);
                case 14:
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mDrawerState;
                    if (i3 == arg1) { block = 19; continue; }
                case 15:
                    ((api.androidx.drawerlayout.widget.DrawerLayout) self).mDrawerState = i3;
                    oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mListeners;
                    if (oA1 == null) { block = 19; continue; }
                case 16:
                    arg1 = ((api.java.util.List) oA1).size();
                    arg1 = arg1 - i2;
                case 17:
                    if (arg1 < 0) { block = 19; continue; }
                case 18:
                    arg2 = ((api.androidx.drawerlayout.widget.DrawerLayout) self).mListeners;
                    arg2 = ((api.java.util.List) arg2).get(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.drawerlayout.widget.DrawerLayout$DrawerListener.class);
                    ((api.androidx.drawerlayout.widget.DrawerLayout$DrawerListener) arg2).onDrawerStateChanged(i3);
                    arg1 = arg1 + -1;
                    block = 17; continue;
                case 19:
                    return;
            }
        }
    }
}
