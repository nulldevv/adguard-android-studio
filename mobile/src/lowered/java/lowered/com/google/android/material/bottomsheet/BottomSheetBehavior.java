package lowered.com.google.android.material.bottomsheet;

/** BottomSheetBehavior.java (com.google.android.material.bottomsheet.BottomSheetBehavior) */
public final class BottomSheetBehavior {
    public static final int CORNER_ANIMATION_DURATION = 500;
    public static final int DEFAULT_SIGNIFICANT_VEL_THRESHOLD = 500;
    public static final int DEF_STYLE_RES = 0;
    public static final float HIDE_FRICTION = 0x1.99999a0000000p-4f;
    public static final float HIDE_THRESHOLD = 0x1.0000000000000p-1f;
    public static final int NO_MAX_SIZE = -1;
    public static final int PEEK_HEIGHT_AUTO = -1;
    public static final int SAVE_ALL = -1;
    public static final int SAVE_FIT_TO_CONTENTS = 2;
    public static final int SAVE_HIDEABLE = 4;
    public static final int SAVE_NONE = 0;
    public static final int SAVE_PEEK_HEIGHT = 1;
    public static final int SAVE_SKIP_COLLAPSED = 8;
    public static final int STATE_COLLAPSED = 4;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_EXPANDED = 3;
    public static final int STATE_HALF_EXPANDED = 6;
    public static final int STATE_HIDDEN = 5;
    public static final int STATE_SETTLING = 2;
    public static final String TAG = "BottomSheetBehavior";
    public static final int VIEW_INDEX_ACCESSIBILITY_DELEGATE_VIEW = 1;
    public static int VIEW_INDEX_BOTTOM_SHEET;
    /** Ljava/lang/ref/WeakReference; */
    public Object accessibilityDelegateViewRef;
    public int activePointerId;
    /** Landroid/content/res/ColorStateList; */
    public Object backgroundTint;
    /** Ljava/util/ArrayList; */
    public Object callbacks;
    public int childHeight;
    public int collapsedOffset;
    /** Landroidx/customview/widget/ViewDragHelper$Callback; */
    public Object dragCallback;
    public boolean draggable;
    public float elevation;
    /** Landroid/util/SparseIntArray; */
    public Object expandHalfwayActionIds;
    public boolean expandedCornersRemoved;
    public int expandedOffset;
    public boolean fitToContents;
    public int fitToContentsOffset;
    public int gestureInsetBottom;
    public boolean gestureInsetBottomIgnored;
    public int halfExpandedOffset;
    public float halfExpandedRatio;
    public float hideFriction;
    public boolean hideable;
    public boolean ignoreEvents;
    /** Ljava/util/Map; */
    public Object importantForAccessibilityMap;
    public int initialY;
    public int insetBottom;
    public int insetTop;
    /** Landroid/animation/ValueAnimator; */
    public Object interpolatorAnimator;
    public int lastNestedScrollDy;
    public int lastStableState;
    public boolean marginLeftSystemWindowInsets;
    public boolean marginRightSystemWindowInsets;
    public boolean marginTopSystemWindowInsets;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object materialShapeDrawable;
    public int maxHeight;
    public int maxWidth;
    public float maximumVelocity;
    public boolean nestedScrolled;
    /** Ljava/lang/ref/WeakReference; */
    public Object nestedScrollingChildRef;
    public boolean paddingBottomSystemWindowInsets;
    public boolean paddingLeftSystemWindowInsets;
    public boolean paddingRightSystemWindowInsets;
    public boolean paddingTopSystemWindowInsets;
    public int parentHeight;
    public int parentWidth;
    public int peekHeight;
    public boolean peekHeightAuto;
    public int peekHeightGestureInsetBuffer;
    public int peekHeightMin;
    public int saveFlags;
    /** Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public Object shapeAppearanceModelDefault;
    public boolean shouldRemoveExpandedCorners;
    public int significantVelocityThreshold;
    public boolean skipCollapsed;
    public int state;
    /** Lcom/google/android/material/bottomsheet/BottomSheetBehavior$StateSettlingTracker; */
    public Object stateSettlingTracker;
    public boolean touchingScrollingChild;
    public boolean updateImportantForAccessibilityOnSiblings;
    /** Landroid/view/VelocityTracker; */
    public Object velocityTracker;
    /** Landroidx/customview/widget/ViewDragHelper; */
    public Object viewDragHelper;
    /** Ljava/lang/ref/WeakReference; */
    public Object viewRef;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_Design_BottomSheet_Modal;
        api.com.google.android.material.bottomsheet.BottomSheetBehavior.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).saveFlags = i0;
        i1 = 1;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents = i1;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateImportantForAccessibilityOnSiblings = i0;
        i0 = -1;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).maxWidth = i0;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).maxHeight = i0;
        o0 = api.com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker.$allocate();
        i2 = 0;
        o2 = null;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker) o0).$init(self, o2);
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).stateSettlingTracker = o0;
        i0 = 0x3f000000;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).halfExpandedRatio = Float.intBitsToFloat(i0);
        i0 = -1082130432;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).elevation = Float.intBitsToFloat(i0);
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).draggable = i1;
        i0 = 4;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state = i0;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).lastStableState = i0;
        i0 = 0x3dcccccd;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideFriction = Float.intBitsToFloat(i0);
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).callbacks = o0;
        o0 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) o0).$init();
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).expandHalfwayActionIds = o0;
        o0 = api.com.google.android.material.bottomsheet.BottomSheetBehavior$4.$allocate();
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) o0).$init(self);
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).dragCallback = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init(arg1, arg2);
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).saveFlags = i0;
                    i1 = 1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents = i1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateImportantForAccessibilityOnSiblings = i0;
                    i2 = -1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).maxWidth = i2;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).maxHeight = i2;
                    o3 = api.com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker.$allocate();
                    i4 = 0;
                    o4 = null;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker) o3).$init(self, o4);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).stateSettlingTracker = o3;
                    i3 = 0x3f000000;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).halfExpandedRatio = Float.intBitsToFloat(i3);
                    i4 = -1082130432;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).elevation = Float.intBitsToFloat(i4);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).draggable = i1;
                    i5 = 4;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state = i5;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).lastStableState = i5;
                    i5 = 0x3dcccccd;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideFriction = Float.intBitsToFloat(i5);
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).callbacks = o5;
                    o5 = api.android.util.SparseIntArray.$allocate();
                    ((api.android.util.SparseIntArray) o5).$init();
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).expandHalfwayActionIds = o5;
                    o5 = api.com.google.android.material.bottomsheet.BottomSheetBehavior$4.$allocate();
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$4) o5).$init(self);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).dragCallback = o5;
                    o5 = ((api.android.content.Context) arg1).getResources();
                    i6 = api.com.google.android.material.R$dimen.mtrl_min_touch_target_size;
                    i5 = ((api.android.content.res.Resources) o5).getDimensionPixelSize(i6);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeightGestureInsetBuffer = i5;
                    o5 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout;
                    o5 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o5);
                    i6 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_backgroundTint;
                    i6 = ((api.android.content.res.TypedArray) o5).hasValue(i6);
                    if (i6 == 0) { block = 2; continue; }
                case 1:
                    i6 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_backgroundTint;
                    o6 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, o5, i6);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).backgroundTint = o6;
                case 2:
                    i6 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_shapeAppearance;
                    i6 = ((api.android.content.res.TypedArray) o5).hasValue(i6);
                    if (i6 == 0) { block = 4; continue; }
                case 3:
                    i6 = api.com.google.android.material.R$attr.bottomSheetStyle;
                    i7 = api.com.google.android.material.bottomsheet.BottomSheetBehavior.DEF_STYLE_RES;
                    arg2 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(arg1, arg2, i6, i7);
                    arg2 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg2).build();
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).shapeAppearanceModelDefault = arg2;
                case 4:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).createMaterialShapeDrawableIfNeeded(arg1);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).createShapeValueAnimator();
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_android_elevation;
                    iA2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o5).getDimension(iA2, Float.intBitsToFloat(i4)));
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).elevation = Float.intBitsToFloat(iA2);
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_android_maxWidth;
                    iA2 = ((api.android.content.res.TypedArray) o5).hasValue(iA2);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_android_maxWidth;
                    iA2 = ((api.android.content.res.TypedArray) o5).getDimensionPixelSize(iA2, i2);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setMaxWidth(iA2);
                case 6:
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_android_maxHeight;
                    iA2 = ((api.android.content.res.TypedArray) o5).hasValue(iA2);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_android_maxHeight;
                    iA2 = ((api.android.content.res.TypedArray) o5).getDimensionPixelSize(iA2, i2);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setMaxHeight(iA2);
                case 8:
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight;
                    arg2 = ((api.android.content.res.TypedArray) o5).peekValue(iA2);
                    if (arg2 == null) { block = 11; continue; }
                case 9:
                    iA2 = ((api.android.util.TypedValue) arg2).data;
                    if (iA2 != i2) { block = 11; continue; }
                case 10:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setPeekHeight(iA2);
                    block = 12; continue;
                case 11:
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight;
                    iA2 = ((api.android.content.res.TypedArray) o5).getDimensionPixelSize(iA2, i2);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setPeekHeight(iA2);
                case 12:
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_hideable;
                    iA2 = ((api.android.content.res.TypedArray) o5).getBoolean(iA2, i0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setHideable(iA2);
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored;
                    iA2 = ((api.android.content.res.TypedArray) o5).getBoolean(iA2, i0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setGestureInsetBottomIgnored(iA2);
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_fitToContents;
                    iA2 = ((api.android.content.res.TypedArray) o5).getBoolean(iA2, i1);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setFitToContents(iA2);
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed;
                    iA2 = ((api.android.content.res.TypedArray) o5).getBoolean(iA2, i0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setSkipCollapsed(iA2);
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_draggable;
                    iA2 = ((api.android.content.res.TypedArray) o5).getBoolean(iA2, i1);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setDraggable(iA2);
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_saveFlags;
                    iA2 = ((api.android.content.res.TypedArray) o5).getInt(iA2, i0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setSaveFlags(iA2);
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio;
                    iA2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o5).getFloat(iA2, Float.intBitsToFloat(i3)));
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setHalfExpandedRatio(Float.intBitsToFloat(iA2));
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_expandedOffset;
                    arg2 = ((api.android.content.res.TypedArray) o5).peekValue(iA2);
                    if (arg2 == null) { block = 15; continue; }
                case 13:
                    i2 = ((api.android.util.TypedValue) arg2).type;
                    i3 = 16;
                    if (i2 != i3) { block = 15; continue; }
                case 14:
                    iA2 = ((api.android.util.TypedValue) arg2).data;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setExpandedOffset(iA2);
                    block = 16; continue;
                case 15:
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_expandedOffset;
                    iA2 = ((api.android.content.res.TypedArray) o5).getDimensionPixelOffset(iA2, i0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setExpandedOffset(iA2);
                case 16:
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_significantVelocityThreshold;
                    i2 = 500;
                    iA2 = ((api.android.content.res.TypedArray) o5).getInt(iA2, i2);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setSignificantVelocityThreshold(iA2);
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets;
                    iA2 = ((api.android.content.res.TypedArray) o5).getBoolean(iA2, i0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).paddingBottomSystemWindowInsets = iA2;
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets;
                    iA2 = ((api.android.content.res.TypedArray) o5).getBoolean(iA2, i0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).paddingLeftSystemWindowInsets = iA2;
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets;
                    iA2 = ((api.android.content.res.TypedArray) o5).getBoolean(iA2, i0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).paddingRightSystemWindowInsets = iA2;
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets;
                    iA2 = ((api.android.content.res.TypedArray) o5).getBoolean(iA2, i1);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).paddingTopSystemWindowInsets = iA2;
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_marginLeftSystemWindowInsets;
                    iA2 = ((api.android.content.res.TypedArray) o5).getBoolean(iA2, i0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).marginLeftSystemWindowInsets = iA2;
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_marginRightSystemWindowInsets;
                    iA2 = ((api.android.content.res.TypedArray) o5).getBoolean(iA2, i0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).marginRightSystemWindowInsets = iA2;
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_marginTopSystemWindowInsets;
                    iA2 = ((api.android.content.res.TypedArray) o5).getBoolean(iA2, i0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).marginTopSystemWindowInsets = iA2;
                    iA2 = api.com.google.android.material.R$styleable.BottomSheetBehavior_Layout_shouldRemoveExpandedCorners;
                    iA2 = ((api.android.content.res.TypedArray) o5).getBoolean(iA2, i1);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).shouldRemoveExpandedCorners = iA2;
                    ((api.android.content.res.TypedArray) o5).recycle();
                    arg1 = api.android.view.ViewConfiguration.get(arg1);
                    iA1 = ((api.android.view.ViewConfiguration) arg1).getScaledMaximumFlingVelocity();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).maximumVelocity = Float.intBitsToFloat(iA1);
                    return;
            }
        }
    }

    /** access$100(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Landroid/view/View;IZ)V */
    public static void access$100(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).startSettling(arg2, arg3, arg4);
        return;
    }

    /** access$1000(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z */
    public static int access$1000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).marginTopSystemWindowInsets;
        return iA0;
    }

    /** access$1102(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;I)I */
    public static int access$1102(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).gestureInsetBottom = arg2;
        return arg2;
    }

    /** access$1200(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Z)V */
    public static void access$1200(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).updatePeekHeight(arg2);
        return;
    }

    /** access$1300(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z */
    public static int access$1300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).draggable;
        return iA0;
    }

    /** access$1400(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z */
    public static int access$1400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).fitToContents;
        return iA0;
    }

    /** access$1500(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)I */
    public static int access$1500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).significantVelocityThreshold;
        return iA0;
    }

    /** access$1600(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z */
    public static int access$1600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).canBeHiddenByDragging();
        return iA0;
    }

    /** access$1900(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)I */
    public static int access$1900(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).peekHeight;
        return iA0;
    }

    /** access$200(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).materialShapeDrawable;
        return arg1;
    }

    /** access$2000(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z */
    public static int access$2000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).skipCollapsed;
        return iA0;
    }

    /** access$302(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;I)I */
    public static int access$302(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).insetTop = arg2;
        return arg2;
    }

    /** access$400(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z */
    public static int access$400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).paddingBottomSystemWindowInsets;
        return iA0;
    }

    /** access$500(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)I */
    public static int access$500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).insetBottom;
        return iA0;
    }

    /** access$502(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;I)I */
    public static int access$502(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).insetBottom = arg2;
        return arg2;
    }

    /** access$600(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z */
    public static int access$600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).paddingLeftSystemWindowInsets;
        return iA0;
    }

    /** access$700(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z */
    public static int access$700(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).paddingRightSystemWindowInsets;
        return iA0;
    }

    /** access$800(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z */
    public static int access$800(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).marginLeftSystemWindowInsets;
        return iA0;
    }

    /** access$900(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)Z */
    public static int access$900(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).marginRightSystemWindowInsets;
        return iA0;
    }

    /** addAccessibilityActionForState(Landroid/view/View;II)I */
    public static int addAccessibilityActionForState(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA1 = 0;
        o0 = ((api.android.view.View) arg1).getResources();
        oA2 = ((api.android.content.res.Resources) o0).getString(arg2);
        oA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).createAccessibilityViewCommandForState(arg3);
        iA1 = api.androidx.core.view.ViewCompat.addAccessibilityAction(arg1, oA2, oA3);
        return iA1;
    }

    /** calculateCollapsedOffset()V */
    public static void calculateCollapsedOffset(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).calculatePeekHeight();
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).parentHeight;
                    i1 = i1 - i0;
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContentsOffset;
                    i0 = api.java.lang.Math.max(i1, i0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset = i0;
                    block = 3; continue;
                case 2:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).parentHeight;
                    i1 = i1 - i0;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset = i1;
                case 3:
                    return;
            }
        }
    }

    /** calculateHalfExpandedOffset()V */
    public static void calculateHalfExpandedOffset(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).parentHeight;
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = 0x3f800000;
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).halfExpandedRatio);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
        i0 = (int) Float.intBitsToFloat(i0);
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).halfExpandedOffset = i0;
        return;
    }

    /** calculatePeekHeight()I */
    public static int calculatePeekHeight(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeightAuto;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeightMin;
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).parentHeight;
                    i2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).parentWidth;
                    i2 = i2 * 9;
                    i2 = i2 / 16;
                    i1 = i1 - i2;
                    i0 = api.java.lang.Math.max(i0, i1);
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).childHeight;
                    i0 = api.java.lang.Math.min(i0, i1);
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).insetBottom;
                    i0 = i0 + i1;
                    return i0;
                case 2:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).gestureInsetBottomIgnored;
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).paddingBottomSystemWindowInsets;
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).gestureInsetBottom;
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeight;
                    i2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeightGestureInsetBuffer;
                    i0 = i0 + i2;
                    i0 = api.java.lang.Math.max(i1, i0);
                    return i0;
                case 6:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeight;
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).insetBottom;
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** calculateSlideOffsetWithTop(I)F */
    public static float calculateSlideOffsetWithTop(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset;
                    if (arg1 > i0) { block = 5; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getExpandedOffset();
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset;
                    arg1 = i0 - arg1;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getExpandedOffset();
                    i0 = i0 - i1;
                    i0 = Float.floatToRawIntBits((float) i0);
                case 4:
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
                    block = 6; continue;
                case 5:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset;
                    arg1 = i0 - arg1;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).parentHeight;
                    i1 = i1 - i0;
                    i0 = Float.floatToRawIntBits((float) i1);
                    block = 4; continue;
                case 6:
                    return Float.intBitsToFloat(arg1);
            }
        }
    }

    /** canBeHiddenByDragging()Z */
    public static int canBeHiddenByDragging(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).isHideable();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).isHideableWhenDragging();
                    if (i0 == 0) { block = 3; continue; }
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

    /** clearAccessibilityAction(Landroid/view/View;I)V */
    public static void clearAccessibilityAction(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0x80000;
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(arg1, i0);
                    i0 = 0x40000;
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(arg1, i0);
                    i0 = 0x100000;
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(arg1, i0);
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).expandHalfwayActionIds;
                    i1 = -1;
                    i0 = ((api.android.util.SparseIntArray) o0).get(arg2, i1);
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(arg1, i0);
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).expandHalfwayActionIds;
                    ((api.android.util.SparseIntArray) arg1).delete(arg2);
                case 4:
                    return;
            }
        }
    }

    /** createAccessibilityViewCommandForState(I)Landroidx/core/view/accessibility/AccessibilityViewCommand; */
    public static Object createAccessibilityViewCommandForState(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.bottomsheet.BottomSheetBehavior$5.$allocate();
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$5) o0).$init(self, arg1);
        return o0;
    }

    /** createMaterialShapeDrawableIfNeeded(Landroid/content/Context;)V */
    public static void createMaterialShapeDrawableIfNeeded(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).shapeAppearanceModelDefault;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    o1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).shapeAppearanceModelDefault;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init(o1);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).materialShapeDrawable = o0;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).initializeElevationOverlay(arg1);
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).backgroundTint;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).materialShapeDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setFillColor(o0);
                    block = 5; continue;
                case 4:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    i1 = 0x1010031;
                    i2 = 1;
                    ((api.android.content.res.Resources$Theme) arg1).resolveAttribute(i1, o0, i2);
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).materialShapeDrawable;
                    i0 = ((api.android.util.TypedValue) o0).data;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setTint(i0);
                case 5:
                    return;
            }
        }
    }

    /** createShapeValueAnimator()V */
    public static void createShapeValueAnimator(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l1 = 0L;
        i0 = 2;
        o0 = new float[i0];
        ((float[]) o0)[0] = Float.intBitsToFloat(0);
        ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
        o0 = api.android.animation.ValueAnimator.ofFloat(o0);
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).interpolatorAnimator = o0;
        l1 = 500L;
        ((api.android.animation.ValueAnimator) o0).setDuration(l1);
        o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).interpolatorAnimator;
        o1 = api.com.google.android.material.bottomsheet.BottomSheetBehavior$2.$allocate();
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$2) o1).$init(self);
        ((api.android.animation.ValueAnimator) o0).addUpdateListener(o1);
        return;
    }

    /** from(Landroid/view/View;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null;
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
                    i0 = (arg1 instanceof api.com.google.android.material.bottomsheet.BottomSheetBehavior ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.bottomsheet.BottomSheetBehavior.class);
                    return arg1;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The view is not associated with BottomSheetBehavior";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The view is not a child of CoordinatorLayout";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getChildMeasureSpec(IIII)I */
    public static int getChildMeasureSpec(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.android.view.ViewGroup.getChildMeasureSpec(arg1, arg2, arg4);
                    arg2 = -1;
                    if (arg3 != arg2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg2 = api.android.view.View$MeasureSpec.getMode(arg1);
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    arg4 = 0x40000000;
                    if (arg2 == arg4) { block = 7; continue; }
                case 3:
                    if (arg1 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg3 = api.java.lang.Math.min(arg1, arg3);
                case 6:
                    arg1 = -2147483648;
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg3, arg1);
                    return arg1;
                case 7:
                    arg1 = api.java.lang.Math.min(arg1, arg3);
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, arg4);
                    return arg1;
            }
        }
    }

    /** getTopOffsetForState(I)I */
    public static int getTopOffsetForState(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    if (arg1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 4;
                    if (arg1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 5;
                    if (arg1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 6;
                    if (arg1 != i0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).halfExpandedOffset;
                    return arg1;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid state to get top offset: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 6:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).parentHeight;
                    return arg1;
                case 7:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset;
                    return arg1;
                case 8:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getExpandedOffset();
                    return arg1;
            }
        }
    }

    /** getYVelocity()F */
    public static float getYVelocity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).velocityTracker;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
                case 2:
                    i1 = 1000;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).maximumVelocity);
                    ((api.android.view.VelocityTracker) o0).computeCurrentVelocity(i1, Float.intBitsToFloat(i2));
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).velocityTracker;
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).activePointerId;
                    i0 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getYVelocity(i1));
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** isExpandedAndShouldRemoveCorners()Z */
    public static int isExpandedAndShouldRemoveCorners(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).shouldRemoveExpandedCorners;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getExpandedOffset();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** isLayouting(Landroid/view/View;)Z */
    public static int isLayouting(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.ViewParent) o0).isLayoutRequested();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    iA1 = api.androidx.core.view.ViewCompat.isAttachedToWindow(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** replaceAccessibilityActionForState(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$AccessibilityActionCompat;I)V */
    public static void replaceAccessibilityActionForState(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).createAccessibilityViewCommandForState(arg3);
        api.androidx.core.view.ViewCompat.replaceAccessibilityAction(arg1, arg2, o0, oA3);
        return;
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).activePointerId = i0;
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).velocityTracker;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.VelocityTracker) o0).recycle();
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).velocityTracker = o0;
                case 2:
                    return;
            }
        }
    }

    /** restoreOptionalState(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$SavedState;)V */
    public static void restoreOptionalState(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).saveFlags;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = -1;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    i2 = i0 & 1;
                    i3 = 1;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    i2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState) arg1).peekHeight;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeight = i2;
                case 5:
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    i2 = i0 & 2;
                    i3 = 2;
                    if (i2 != i3) { block = 8; continue; }
                case 7:
                    i2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState) arg1).fitToContents;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents = i2;
                case 8:
                    if (i0 == i1) { block = 10; continue; }
                case 9:
                    i2 = i0 & 4;
                    i3 = 4;
                    if (i2 != i3) { block = 11; continue; }
                case 10:
                    i2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState) arg1).hideable;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideable = i2;
                case 11:
                    if (i0 == i1) { block = 13; continue; }
                case 12:
                    i1 = 8;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 14; continue; }
                case 13:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState) arg1).skipCollapsed;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).skipCollapsed = iA1;
                case 14:
                    return;
            }
        }
    }

    /** runAfterLayout(Landroid/view/View;Ljava/lang/Runnable;)V */
    public static void runAfterLayout(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).isLayouting(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg1).post(arg2);
                    block = 3; continue;
                case 2:
                    ((api.java.lang.Runnable) arg2).run();
                case 3:
                    return;
            }
        }
    }

    /** setWindowInsetsListener(Landroid/view/View;)V */
    public static void setWindowInsetsListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).isGestureInsetBottomIgnored();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeightAuto;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).paddingBottomSystemWindowInsets;
                    if (i1 != 0) { block = 13; continue; }
                case 6:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).paddingLeftSystemWindowInsets;
                    if (i1 != 0) { block = 13; continue; }
                case 7:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).paddingRightSystemWindowInsets;
                    if (i1 != 0) { block = 13; continue; }
                case 8:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).marginLeftSystemWindowInsets;
                    if (i1 != 0) { block = 13; continue; }
                case 9:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).marginRightSystemWindowInsets;
                    if (i1 != 0) { block = 13; continue; }
                case 10:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).marginTopSystemWindowInsets;
                    if (i1 != 0) { block = 13; continue; }
                case 11:
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    o1 = api.com.google.android.material.bottomsheet.BottomSheetBehavior$3.$allocate();
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$3) o1).$init(self, i0);
                    api.com.google.android.material.internal.ViewUtils.doOnApplyWindowInsets(arg1, o1);
                    return;
            }
        }
    }

    /** shouldHandleDraggingWithHelper()Z */
    public static int shouldHandleDraggingWithHelper(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewDragHelper;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).draggable;
                    i1 = 1;
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    return i1;
            }
        }
    }

    /** startSettling(Landroid/view/View;IZ)V */
    public static void startSettling(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getTopOffsetForState(arg2);
                    o1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewDragHelper;
                    if (o1 == null) { block = 6; continue; }
                case 1:
                    if (arg3 == 0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.android.view.View) arg1).getLeft();
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) o1).settleCapturedViewAt(iA1, i0);
                    if (iA1 == 0) { block = 6; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg3 = ((api.android.view.View) arg1).getLeft();
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) o1).smoothSlideViewTo(arg1, arg3, i0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 2;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setStateInternal(iA1);
                    iA1 = 1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateDrawableForTargetState(arg2, iA1);
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).stateSettlingTracker;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$StateSettlingTracker) arg1).continueSettlingToState(arg2);
                    block = 7; continue;
                case 6:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setStateInternal(arg2);
                case 7:
                    return;
            }
        }
    }

    /** updateAccessibilityActions()V */
    public static void updateAccessibilityActions(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateAccessibilityActions(o0, i1);
                case 2:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).accessibilityDelegateViewRef;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    i1 = 1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateAccessibilityActions(o0, i1);
                case 4:
                    return;
            }
        }
    }

    /** updateAccessibilityActions(Landroid/view/View;I)V */
    public static void updateAccessibilityActions$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).clearAccessibilityAction(arg1, arg2);
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents;
                    i1 = 6;
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).expandHalfwayActionIds;
                    i2 = api.com.google.android.material.R$string.bottomsheet_action_expand_halfway;
                    i2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).addAccessibilityActionForState(arg1, i2, i1);
                    ((api.android.util.SparseIntArray) o0).put(arg2, i2);
                case 5:
                    arg2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideable;
                    if (arg2 == 0) { block = 9; continue; }
                case 6:
                    arg2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).isHideableWhenDragging();
                    if (arg2 == 0) { block = 9; continue; }
                case 7:
                    arg2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    i0 = 5;
                    if (arg2 == i0) { block = 9; continue; }
                case 8:
                    oA2 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_DISMISS;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).replaceAccessibilityActionForState(arg1, oA2, i0);
                case 9:
                    arg2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    i0 = 4;
                    i2 = 3;
                    if (arg2 == i2) { block = 17; continue; }
                case 10:
                    if (arg2 == i0) { block = 14; continue; }
                case 11:
                    if (arg2 == i1) { block = 13; continue; }
                case 12:
                    block = 20; continue;
                case 13:
                    oA2 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_COLLAPSE;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).replaceAccessibilityActionForState(arg1, oA2, i0);
                    oA2 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_EXPAND;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).replaceAccessibilityActionForState(arg1, oA2, i2);
                    block = 20; continue;
                case 14:
                    arg2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents;
                    if (arg2 == 0) { block = 16; continue; }
                case 15:
                    i1 = i2;
                case 16:
                    oA2 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_EXPAND;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).replaceAccessibilityActionForState(arg1, oA2, i1);
                    block = 20; continue;
                case 17:
                    arg2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents;
                    if (arg2 == 0) { block = 19; continue; }
                case 18:
                    i1 = i0;
                case 19:
                    oA2 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_COLLAPSE;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).replaceAccessibilityActionForState(arg1, oA2, i1);
                case 20:
                    return;
            }
        }
    }

    /** updateDrawableForTargetState(IZ)V */
    public static void updateDrawableForTargetState(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).isExpandedAndShouldRemoveCorners();
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).expandedCornersRemoved;
                    if (i1 == arg1) { block = 20; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).materialShapeDrawable;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 20; continue;
                case 5:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).expandedCornersRemoved = arg1;
                    i1 = 0;
                    o1 = null;
                    i2 = 0x3f800000;
                    if (arg2 == 0) { block = 13; continue; }
                case 6:
                    oA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).interpolatorAnimator;
                    if (oA2 == null) { block = 13; continue; }
                case 7:
                    arg2 = ((api.android.animation.ValueAnimator) oA2).isRunning();
                    if (arg2 == 0) { block = 9; continue; }
                case 8:
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).interpolatorAnimator;
                    ((api.android.animation.ValueAnimator) oA1).reverse();
                    block = 20; continue;
                case 9:
                    if (arg1 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = i2;
                case 12:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i1));
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).interpolatorAnimator;
                    oA2 = new float[i0];
                    i0 = 0;
                    o0 = null;
                    ((float[]) oA2)[i0] = Float.intBitsToFloat(i2);
                    i0 = 1;
                    ((float[]) oA2)[i0] = Float.intBitsToFloat(i1);
                    ((api.android.animation.ValueAnimator) oA1).setFloatValues(oA2);
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).interpolatorAnimator;
                    ((api.android.animation.ValueAnimator) oA1).start();
                    block = 20; continue;
                case 13:
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).interpolatorAnimator;
                    if (oA1 == null) { block = 16; continue; }
                case 14:
                    arg1 = ((api.android.animation.ValueAnimator) oA1).isRunning();
                    if (arg1 == 0) { block = 16; continue; }
                case 15:
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).interpolatorAnimator;
                    ((api.android.animation.ValueAnimator) oA1).cancel();
                case 16:
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).materialShapeDrawable;
                    arg2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).expandedCornersRemoved;
                    if (arg2 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i1 = i2;
                case 19:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) oA1).setInterpolation(Float.intBitsToFloat(i1));
                case 20:
                    return;
            }
        }
    }

    /** updateImportantForAccessibility(Z)V */
    public static void updateImportantForAccessibility(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    o0 = ((api.android.view.View) o0).getParent();
                    i1 = (o0 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout.class);
                    i1 = ((api.android.view.ViewGroup) o0).getChildCount();
                    if (arg1 == 0) { block = 8; continue; }
                case 5:
                    o2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).importantForAccessibilityMap;
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init(i1);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).importantForAccessibilityMap = o2;
                    block = 8; continue;
                case 7:
                    return;
                case 8:
                    i2 = 0;
                    o2 = null;
                case 9:
                    if (i2 >= i1) { block = 20; continue; }
                case 10:
                    o3 = ((api.android.view.ViewGroup) o0).getChildAt(i2);
                    o4 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    o4 = ((api.java.lang.ref.Reference) o4).get();
                    if (o3 != o4) { block = 12; continue; }
                case 11:
                    block = 19; continue;
                case 12:
                    if (arg1 == 0) { block = 15; continue; }
                case 13:
                    o4 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).importantForAccessibilityMap;
                    i5 = ((api.android.view.View) o3).getImportantForAccessibility();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Map) o4).put(o3, o5);
                    i4 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateImportantForAccessibilityOnSiblings;
                    if (i4 == 0) { block = 19; continue; }
                case 14:
                    i4 = 4;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o3, i4);
                    block = 19; continue;
                case 15:
                    i4 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateImportantForAccessibilityOnSiblings;
                    if (i4 == 0) { block = 19; continue; }
                case 16:
                    o4 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).importantForAccessibilityMap;
                    if (o4 == null) { block = 19; continue; }
                case 17:
                    i4 = ((api.java.util.Map) o4).containsKey(o3);
                    if (i4 == 0) { block = 19; continue; }
                case 18:
                    o4 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).importantForAccessibilityMap;
                    o4 = ((api.java.util.Map) o4).get(o3);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o3, i4);
                case 19:
                    i2 = i2 + 1;
                    block = 9; continue;
                case 20:
                    if (arg1 != 0) { block = 22; continue; }
                case 21:
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).importantForAccessibilityMap = oA1;
                    block = 24; continue;
                case 22:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateImportantForAccessibilityOnSiblings;
                    if (arg1 == 0) { block = 24; continue; }
                case 23:
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    oA1 = ((api.java.lang.ref.Reference) oA1).get();
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.View.class);
                    i0 = 8;
                    ((api.android.view.View) oA1).sendAccessibilityEvent(i0);
                case 24:
                    return;
            }
        }
    }

    /** updatePeekHeight(Z)V */
    public static void updatePeekHeight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).calculateCollapsedOffset();
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    i1 = 4;
                    if (i0 != i1) { block = 6; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setState(i1);
                    block = 6; continue;
                case 5:
                    ((api.android.view.View) o0).requestLayout();
                case 6:
                    return;
            }
        }
    }

    /** addBottomSheetCallback(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;)V */
    public static void addBottomSheetCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).callbacks;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).callbacks;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 2:
                    return;
            }
        }
    }

    /** calculateSlideOffset()F */
    public static float calculateSlideOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    i0 = ((api.android.view.View) o0).getTop();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).calculateSlideOffsetWithTop(i0));
                    return Float.intBitsToFloat(i0);
                case 4:
                    i0 = -1082130432;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** disableShapeAnimations()V */
    public static void disableShapeAnimations(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).interpolatorAnimator = o0;
        return;
    }

    /** dispatchOnSlide(I)V */
    public static void dispatchOnSlide(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).callbacks;
                    i1 = ((api.java.util.ArrayList) o1).isEmpty();
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).calculateSlideOffsetWithTop(arg1));
                    i1 = 0;
                    o1 = null;
                case 3:
                    o2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).callbacks;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i1 >= i2) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).callbacks;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback.class);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback) o2).onSlide(o0, Float.intBitsToFloat(arg1));
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** findScrollingChild(Landroid/view/View;)Landroid/view/View; */
    public static Object findScrollingChild(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getVisibility();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = api.androidx.core.view.ViewCompat.isNestedScrollingEnabled(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i2 = 0;
                    o2 = null;
                case 6:
                    if (i2 >= i0) { block = 10; continue; }
                case 7:
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i2);
                    o3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).findScrollingChild(o3);
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    return o3;
                case 9:
                    i2 = i2 + 1;
                    block = 6; continue;
                case 10:
                    return o1;
            }
        }
    }

    /** getExpandedOffset()I */
    public static int getExpandedOffset(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContentsOffset;
                    block = 6; continue;
                case 2:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).expandedOffset;
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).paddingTopSystemWindowInsets;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).insetTop;
                case 5:
                    i0 = api.java.lang.Math.max(i0, i1);
                case 6:
                    return i0;
            }
        }
    }

    /** getHalfExpandedRatio()F */
    public static float getHalfExpandedRatio(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).halfExpandedRatio);
        return Float.intBitsToFloat(i0);
    }

    /** getHideFriction()F */
    public static float getHideFriction(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideFriction);
        return Float.intBitsToFloat(i0);
    }

    /** getLastStableState()I */
    public static int getLastStableState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).lastStableState;
        return i0;
    }

    /** getMaterialShapeDrawable()Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object getMaterialShapeDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).materialShapeDrawable;
        return o0;
    }

    /** getMaxHeight()I */
    public static int getMaxHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).maxHeight;
        return i0;
    }

    /** getMaxWidth()I */
    public static int getMaxWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).maxWidth;
        return i0;
    }

    /** getPeekHeight()I */
    public static int getPeekHeight(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeightAuto;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeight;
                case 3:
                    return i0;
            }
        }
    }

    /** getPeekHeightMin()I */
    public static int getPeekHeightMin(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeightMin;
        return i0;
    }

    /** getSaveFlags()I */
    public static int getSaveFlags(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).saveFlags;
        return i0;
    }

    /** getSignificantVelocityThreshold()I */
    public static int getSignificantVelocityThreshold(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).significantVelocityThreshold;
        return i0;
    }

    /** getSkipCollapsed()Z */
    public static int getSkipCollapsed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).skipCollapsed;
        return i0;
    }

    /** getState()I */
    public static int getState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
        return i0;
    }

    /** isDraggable()Z */
    public static int isDraggable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).draggable;
        return i0;
    }

    /** isFitToContents()Z */
    public static int isFitToContents(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents;
        return i0;
    }

    /** isGestureInsetBottomIgnored()Z */
    public static int isGestureInsetBottomIgnored(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).gestureInsetBottomIgnored;
        return i0;
    }

    /** isHideable()Z */
    public static int isHideable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideable;
        return i0;
    }

    /** isHideableWhenDragging()Z */
    public static int isHideableWhenDragging(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isNestedScrollingCheckEnabled()Z */
    public static int isNestedScrollingCheckEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** onAttachedToLayoutParams(Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;)V */
    public static void onAttachedToLayoutParams(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onAttachedToLayoutParams(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef = arg1;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewDragHelper = arg1;
        return;
    }

    /** onDetachedFromLayoutParams()V */
    public static void onDetachedFromLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onDetachedFromLayoutParams();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef = o0;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewDragHelper = o0;
        return;
    }

    /** onInterceptTouchEvent(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o3 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg2).isShown();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 40; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).draggable;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 40; continue;
                case 3:
                    i0 = ((api.android.view.MotionEvent) arg3).getActionMasked();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).reset();
                case 5:
                    o3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).velocityTracker;
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    o3 = api.android.view.VelocityTracker.obtain();
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).velocityTracker = o3;
                case 7:
                    o3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).velocityTracker;
                    ((api.android.view.VelocityTracker) o3).addMovement(arg3);
                    i3 = 0;
                    o3 = null;
                    i4 = 2;
                    i5 = -1;
                    if (i0 == 0) { block = 13; continue; }
                case 8:
                    if (i0 == i2) { block = 11; continue; }
                case 9:
                    iA2 = 3;
                    if (i0 == iA2) { block = 11; continue; }
                case 10:
                    block = 25; continue;
                case 11:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).touchingScrollingChild = i1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).activePointerId = i5;
                    iA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).ignoreEvents;
                    if (iA2 == 0) { block = 25; continue; }
                case 12:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).ignoreEvents = i1;
                    return i1;
                case 13:
                    i6 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getX());
                    i6 = (int) Float.intBitsToFloat(i6);
                    i7 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getY());
                    i7 = (int) Float.intBitsToFloat(i7);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).initialY = i7;
                    i7 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    if (i7 == i4) { block = 20; continue; }
                case 14:
                    o7 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).nestedScrollingChildRef;
                    if (o7 == null) { block = 16; continue; }
                case 15:
                    o7 = ((api.java.lang.ref.Reference) o7).get();
                    o7 = bridge.Runtime.cast(o7, api.android.view.View.class);
                    block = 17; continue;
                case 16:
                    o7 = o3;
                case 17:
                    if (o7 == null) { block = 20; continue; }
                case 18:
                    i8 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).initialY;
                    i7 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).isPointInChildBounds(o7, i6, i8);
                    if (i7 == 0) { block = 20; continue; }
                case 19:
                    i7 = ((api.android.view.MotionEvent) arg3).getActionIndex();
                    i7 = ((api.android.view.MotionEvent) arg3).getPointerId(i7);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).activePointerId = i7;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).touchingScrollingChild = i2;
                case 20:
                    i7 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).activePointerId;
                    if (i7 != i5) { block = 23; continue; }
                case 21:
                    i5 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).initialY;
                    iA2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).isPointInChildBounds(arg2, i6, i5);
                    if (iA2 != 0) { block = 23; continue; }
                case 22:
                    iA2 = i2;
                    block = 24; continue;
                case 23:
                    iA2 = i1;
                case 24:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).ignoreEvents = iA2;
                case 25:
                    iA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).ignoreEvents;
                    if (iA2 != 0) { block = 29; continue; }
                case 26:
                    arg2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewDragHelper;
                    if (arg2 == null) { block = 29; continue; }
                case 27:
                    iA2 = ((api.androidx.customview.widget.ViewDragHelper) arg2).shouldInterceptTouchEvent(arg3);
                    if (iA2 == 0) { block = 29; continue; }
                case 28:
                    return i2;
                case 29:
                    arg2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).nestedScrollingChildRef;
                    if (arg2 == null) { block = 31; continue; }
                case 30:
                    arg2 = ((api.java.lang.ref.Reference) arg2).get();
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                case 31:
                    if (i0 != i4) { block = 39; continue; }
                case 32:
                    if (o3 == null) { block = 39; continue; }
                case 33:
                    iA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).ignoreEvents;
                    if (iA2 != 0) { block = 39; continue; }
                case 34:
                    iA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    if (iA2 == i2) { block = 39; continue; }
                case 35:
                    iA2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getX());
                    iA2 = (int) Float.intBitsToFloat(iA2);
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getY());
                    i0 = (int) Float.intBitsToFloat(i0);
                    iA1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).isPointInChildBounds(o3, iA2, i0);
                    if (iA1 != 0) { block = 39; continue; }
                case 36:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewDragHelper;
                    if (arg1 == null) { block = 39; continue; }
                case 37:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).initialY;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getY());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    arg2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewDragHelper;
                    iA2 = ((api.androidx.customview.widget.ViewDragHelper) arg2).getTouchSlop();
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA2));
                    if (iA1 <= 0) { block = 39; continue; }
                case 38:
                    i1 = i2;
                case 39:
                    return i1;
                case 40:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).ignoreEvents = i2;
                    return i1;
            }
        }
    }

    /** onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z */
    public static int onLayoutChild(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(arg1);
                    i1 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(arg2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) arg2).setFitsSystemWindows(i1);
                case 3:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    if (o0 != null) { block = 12; continue; }
                case 4:
                    o0 = ((api.android.view.View) arg1).getResources();
                    i2 = api.com.google.android.material.R$dimen.design_bottom_sheet_peek_height_min;
                    i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i2);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeightMin = i0;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setWindowInsetsListener(arg2);
                    o0 = api.com.google.android.material.bottomsheet.InsetsAnimationCallback.$allocate();
                    ((api.com.google.android.material.bottomsheet.InsetsAnimationCallback) o0).$init(arg2);
                    api.androidx.core.view.ViewCompat.setWindowInsetsAnimationCallback(arg2, o0);
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg2);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef = o0;
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).materialShapeDrawable;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    api.androidx.core.view.ViewCompat.setBackground(arg2, o0);
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).materialShapeDrawable;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).elevation);
                    i3 = -1082130432;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    i2 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(arg2));
                case 7:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setElevation(Float.intBitsToFloat(i2));
                    block = 10; continue;
                case 8:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).backgroundTint;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    api.androidx.core.view.ViewCompat.setBackgroundTintList(arg2, o0);
                case 10:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateAccessibilityActions();
                    i0 = api.androidx.core.view.ViewCompat.getImportantForAccessibility(arg2);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(arg2, i1);
                case 12:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewDragHelper;
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).dragCallback;
                    o0 = api.androidx.customview.widget.ViewDragHelper.create(arg1, o0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewDragHelper = o0;
                case 14:
                    i0 = ((api.android.view.View) arg2).getTop();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).onLayoutChild(arg2, arg3);
                    arg3 = ((api.android.view.View) arg1).getWidth();
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).parentWidth = arg3;
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).parentHeight = iA1;
                    iA1 = ((api.android.view.View) arg2).getHeight();
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).childHeight = iA1;
                    arg3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).parentHeight;
                    iA1 = arg3 - iA1;
                    i2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).insetTop;
                    if (iA1 >= i2) { block = 18; continue; }
                case 15:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).paddingTopSystemWindowInsets;
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).childHeight = arg3;
                    block = 18; continue;
                case 17:
                    iA1 = arg3 - i2;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).childHeight = iA1;
                case 18:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).childHeight;
                    arg3 = arg3 - iA1;
                    iA1 = 0;
                    arg1 = null;
                    arg3 = api.java.lang.Math.max(iA1, arg3);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContentsOffset = arg3;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).calculateHalfExpandedOffset();
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).calculateCollapsedOffset();
                    arg3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    i2 = 3;
                    if (arg3 != i2) { block = 20; continue; }
                case 19:
                    arg3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getExpandedOffset();
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(arg2, arg3);
                    block = 30; continue;
                case 20:
                    i2 = 6;
                    if (arg3 != i2) { block = 22; continue; }
                case 21:
                    arg3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).halfExpandedOffset;
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(arg2, arg3);
                    block = 30; continue;
                case 22:
                    i2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideable;
                    if (i2 == 0) { block = 25; continue; }
                case 23:
                    i2 = 5;
                    if (arg3 != i2) { block = 25; continue; }
                case 24:
                    arg3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).parentHeight;
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(arg2, arg3);
                    block = 30; continue;
                case 25:
                    i2 = 4;
                    if (arg3 != i2) { block = 27; continue; }
                case 26:
                    arg3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset;
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(arg2, arg3);
                    block = 30; continue;
                case 27:
                    if (arg3 == i1) { block = 29; continue; }
                case 28:
                    i2 = 2;
                    if (arg3 != i2) { block = 30; continue; }
                case 29:
                    arg3 = ((api.android.view.View) arg2).getTop();
                    i0 = i0 - arg3;
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(arg2, i0);
                case 30:
                    arg3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateDrawableForTargetState(arg3, iA1);
                    oA3 = api.java.lang.ref.WeakReference.$allocate();
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).findScrollingChild(arg2);
                    ((api.java.lang.ref.WeakReference) oA3).$init(o0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).nestedScrollingChildRef = oA3;
                case 31:
                    oA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).callbacks;
                    arg3 = ((api.java.util.ArrayList) oA3).size();
                    if (iA1 >= arg3) { block = 33; continue; }
                case 32:
                    oA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).callbacks;
                    oA3 = ((api.java.util.ArrayList) oA3).get(iA1);
                    oA3 = bridge.Runtime.cast(oA3, api.com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback.class);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback) oA3).onLayout(arg2);
                    iA1 = iA1 + 1;
                    block = 31; continue;
                case 33:
                    return i1;
            }
        }
    }

    /** onMeasureChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;IIII)Z */
    public static int onMeasureChild(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        o0 = ((api.android.view.View) arg2).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
        i1 = ((api.android.view.View) arg1).getPaddingLeft();
        i2 = ((api.android.view.View) arg1).getPaddingRight();
        i1 = i1 + i2;
        i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
        i1 = i1 + i2;
        i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
        i1 = i1 + i2;
        i1 = i1 + arg4;
        arg4 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).maxWidth;
        i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).width;
        arg3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getChildMeasureSpec(arg3, i1, arg4, i2);
        arg4 = ((api.android.view.View) arg1).getPaddingTop();
        iA1 = ((api.android.view.View) arg1).getPaddingBottom();
        arg4 = arg4 + iA1;
        iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
        arg4 = arg4 + iA1;
        iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
        arg4 = arg4 + iA1;
        arg4 = arg4 + arg6;
        iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).maxHeight;
        arg6 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).height;
        iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getChildMeasureSpec(arg5, arg4, iA1, arg6);
        ((api.android.view.View) arg2).measure(arg3, iA1);
        iA1 = 1;
        return iA1;
    }

    /** onNestedPreFling(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;FF)Z */
    public static int onNestedPreFling(Object self, Object arg1, Object arg2, Object arg3, float arg4, float arg5) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).isNestedScrollingCheckEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).nestedScrollingChildRef;
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    if (arg3 != o0) { block = 6; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    i2 = 3;
                    if (i0 != i2) { block = 5; continue; }
                case 4:
                    iA1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onNestedPreFling(arg1, arg2, arg3, Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5));
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** onNestedPreScroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;II[II)V */
    public static void onNestedPreScroll(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6, int arg7) throws Throwable {
        Object oA4 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 1;
                    if (arg7 != iA1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA4 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).nestedScrollingChildRef;
                    if (oA4 == null) { block = 4; continue; }
                case 3:
                    oA4 = ((api.java.lang.ref.Reference) oA4).get();
                    oA4 = bridge.Runtime.cast(oA4, api.android.view.View.class);
                    block = 5; continue;
                case 4:
                    arg4 = 0;
                    oA4 = null;
                case 5:
                    arg7 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).isNestedScrollingCheckEnabled();
                    if (arg7 == 0) { block = 8; continue; }
                case 6:
                    if (arg3 == oA4) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    arg4 = ((api.android.view.View) arg2).getTop();
                    arg7 = arg4 - arg5;
                    if (arg5 <= 0) { block = 14; continue; }
                case 9:
                    iA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getExpandedOffset();
                    if (arg7 >= iA3) { block = 11; continue; }
                case 10:
                    iA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getExpandedOffset();
                    arg4 = arg4 - iA3;
                    ((int[]) arg6)[iA1] = arg4;
                    iA3 = -arg4;
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(arg2, iA3);
                    iA3 = 3;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setStateInternal(iA3);
                    block = 23; continue;
                case 11:
                    iA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).draggable;
                    if (iA3 != 0) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    ((int[]) arg6)[iA1] = arg5;
                    iA3 = -arg5;
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(arg2, iA3);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setStateInternal(iA1);
                    block = 23; continue;
                case 14:
                    if (arg5 >= 0) { block = 23; continue; }
                case 15:
                    i0 = -1;
                    iA3 = ((api.android.view.View) arg3).canScrollVertically(i0);
                    if (iA3 != 0) { block = 23; continue; }
                case 16:
                    iA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset;
                    if (arg7 <= iA3) { block = 20; continue; }
                case 17:
                    iA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).canBeHiddenByDragging();
                    if (iA3 == 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    iA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset;
                    arg4 = arg4 - iA3;
                    ((int[]) arg6)[iA1] = arg4;
                    iA3 = -arg4;
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(arg2, iA3);
                    iA3 = 4;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setStateInternal(iA3);
                    block = 23; continue;
                case 20:
                    iA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).draggable;
                    if (iA3 != 0) { block = 22; continue; }
                case 21:
                    return;
                case 22:
                    ((int[]) arg6)[iA1] = arg5;
                    iA3 = -arg5;
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(arg2, iA3);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setStateInternal(iA1);
                case 23:
                    iA2 = ((api.android.view.View) arg2).getTop();
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).dispatchOnSlide(iA2);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).lastNestedScrollDy = arg5;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).nestedScrolled = iA1;
                    return;
            }
        }
    }

    /** onNestedScroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;IIIII[I)V */
    public static void onNestedScroll(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, int arg7, int arg8, Object arg9) throws Throwable {
        return;
    }

    /** onRestoreInstanceState(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg3).getSuperState();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onRestoreInstanceState(arg1, arg2, o0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).restoreOptionalState(arg3);
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState) arg3).state;
                    iA2 = 1;
                    if (iA1 == iA2) { block = 4; continue; }
                case 1:
                    iA2 = 2;
                    if (iA1 != iA2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state = iA1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).lastStableState = iA1;
                    block = 5; continue;
                case 4:
                    iA1 = 4;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state = iA1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).lastStableState = iA1;
                case 5:
                    return;
            }
        }
    }

    /** onSaveInstanceState(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState.$allocate();
        arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onSaveInstanceState(arg1, arg2);
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState) o0).$init(arg1, self);
        return o0;
    }

    /** onStartNestedScroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;II)Z */
    public static int onStartNestedScroll(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).lastNestedScrollDy = iA1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).nestedScrolled = iA1;
                    iA2 = arg5 & 2;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                case 2:
                    return iA1;
            }
        }
    }

    /** onStopNestedScroll(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;I)V */
    public static void onStopNestedScroll(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.android.view.View) arg2).getTop();
                    arg4 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getExpandedOffset();
                    i0 = 3;
                    if (iA1 != arg4) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setStateInternal(i0);
                    return;
                case 2:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).isNestedScrollingCheckEnabled();
                    if (iA1 == 0) { block = 7; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).nestedScrollingChildRef;
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    if (arg3 != arg1) { block = 6; continue; }
                case 5:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).nestedScrolled;
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).lastNestedScrollDy;
                    iA3 = 6;
                    if (iA1 <= 0) { block = 12; continue; }
                case 8:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents;
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    block = 30; continue;
                case 10:
                    iA1 = ((api.android.view.View) arg2).getTop();
                    arg4 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).halfExpandedOffset;
                    if (iA1 <= arg4) { block = 30; continue; }
                case 11:
                    block = 29; continue;
                case 12:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideable;
                    if (iA1 == 0) { block = 15; continue; }
                case 13:
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getYVelocity());
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).shouldHide(arg2, Float.intBitsToFloat(iA1));
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    i0 = 5;
                    block = 30; continue;
                case 15:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).lastNestedScrollDy;
                    arg4 = 4;
                    if (iA1 != 0) { block = 26; continue; }
                case 16:
                    iA1 = ((api.android.view.View) arg2).getTop();
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents;
                    if (i1 == 0) { block = 19; continue; }
                case 17:
                    iA3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContentsOffset;
                    iA3 = iA1 - iA3;
                    iA3 = api.java.lang.Math.abs(iA3);
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset;
                    iA1 = iA1 - i1;
                    iA1 = api.java.lang.Math.abs(iA1);
                    if (iA3 >= iA1) { block = 27; continue; }
                case 18:
                    block = 30; continue;
                case 19:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).halfExpandedOffset;
                    if (iA1 >= i1) { block = 24; continue; }
                case 20:
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset;
                    i1 = iA1 - i1;
                    i1 = api.java.lang.Math.abs(i1);
                    if (iA1 >= i1) { block = 22; continue; }
                case 21:
                    block = 30; continue;
                case 22:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).shouldSkipHalfExpandedStateWhenDragging();
                    if (iA1 == 0) { block = 29; continue; }
                case 23:
                    block = 27; continue;
                case 24:
                    i0 = iA1 - i1;
                    i0 = api.java.lang.Math.abs(i0);
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset;
                    iA1 = iA1 - i1;
                    iA1 = api.java.lang.Math.abs(iA1);
                    if (i0 >= iA1) { block = 27; continue; }
                case 25:
                    block = 29; continue;
                case 26:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents;
                    if (iA1 == 0) { block = 28; continue; }
                case 27:
                    i0 = arg4;
                    block = 30; continue;
                case 28:
                    iA1 = ((api.android.view.View) arg2).getTop();
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).halfExpandedOffset;
                    i0 = iA1 - i0;
                    i0 = api.java.lang.Math.abs(i0);
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset;
                    iA1 = iA1 - i1;
                    iA1 = api.java.lang.Math.abs(iA1);
                    if (i0 >= iA1) { block = 27; continue; }
                case 29:
                    i0 = iA3;
                case 30:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).startSettling(arg2, i0, iA1);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).nestedScrolled = iA1;
                    return;
            }
        }
    }

    /** onTouchEvent(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.android.view.View) arg2).isShown();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.android.view.MotionEvent) arg3).getActionMasked();
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    i1 = 1;
                    if (i0 != i1) { block = 5; continue; }
                case 3:
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).shouldHandleDraggingWithHelper();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewDragHelper;
                    ((api.androidx.customview.widget.ViewDragHelper) o0).processTouchEvent(arg3);
                case 7:
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).reset();
                case 9:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).velocityTracker;
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).velocityTracker = o0;
                case 11:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).velocityTracker;
                    ((api.android.view.VelocityTracker) o0).addMovement(arg3);
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).shouldHandleDraggingWithHelper();
                    if (i0 == 0) { block = 16; continue; }
                case 12:
                    i0 = 2;
                    if (iA1 != i0) { block = 16; continue; }
                case 13:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).ignoreEvents;
                    if (iA1 != 0) { block = 16; continue; }
                case 14:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).initialY;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getY());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewDragHelper;
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) o0).getTouchSlop();
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (iA1 <= 0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewDragHelper;
                    i0 = ((api.android.view.MotionEvent) arg3).getActionIndex();
                    iA3 = ((api.android.view.MotionEvent) arg3).getPointerId(i0);
                    ((api.androidx.customview.widget.ViewDragHelper) arg1).captureChildView(arg2, iA3);
                case 16:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).ignoreEvents;
                    iA1 = iA1 ^ i1;
                    return iA1;
            }
        }
    }

    /** removeBottomSheetCallback(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;)V */
    public static void removeBottomSheetCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).callbacks;
        ((api.java.util.ArrayList) o0).remove(arg1);
        return;
    }

    /** setAccessibilityDelegateView(Landroid/view/View;)V */
    public static void setAccessibilityDelegateView(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).accessibilityDelegateViewRef;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.lang.ref.Reference) o1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).clearAccessibilityAction(arg1, i0);
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).accessibilityDelegateViewRef = arg1;
                    return;
                case 3:
                    o1 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o1).$init(arg1);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).accessibilityDelegateViewRef = o1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateAccessibilityActions(arg1, i0);
                    return;
            }
        }
    }

    /** setBottomSheetCallback(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;)V */
    public static void setBottomSheetCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "BottomSheetBehavior";
                    o1 = "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).callbacks;
                    ((api.java.util.ArrayList) o0).clear();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).callbacks;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setDraggable(Z)V */
    public static void setDraggable(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).draggable = arg1;
        return;
    }

    /** setExpandedOffset(I)V */
    public static void setExpandedOffset(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).expandedOffset = arg1;
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    i0 = 1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateDrawableForTargetState(arg1, i0);
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "offset must be greater than or equal to 0";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setFitToContents(Z)V */
    public static void setFitToContents(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents = arg1;
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).calculateCollapsedOffset();
                case 4:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents;
                    if (arg1 == 0) { block = 7; continue; }
                case 5:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    i0 = 6;
                    if (arg1 != i0) { block = 7; continue; }
                case 6:
                    arg1 = 3;
                    block = 8; continue;
                case 7:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                case 8:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setStateInternal(arg1);
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    i0 = 1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateDrawableForTargetState(arg1, i0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateAccessibilityActions();
                    return;
            }
        }
    }

    /** setGestureInsetBottomIgnored(Z)V */
    public static void setGestureInsetBottomIgnored(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).gestureInsetBottomIgnored = arg1;
        return;
    }

    /** setHalfExpandedRatio(F)V */
    public static void setHalfExpandedRatio(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 5; continue; }
                case 1:
                    i0 = 0x3f800000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 >= 0) { block = 5; continue; }
                case 2:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).halfExpandedRatio = Float.intBitsToFloat(bits1);
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).calculateHalfExpandedOffset();
                case 4:
                    return;
                case 5:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "ratio must be a float value between 0 and 1";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setHideFriction(F)V */
    public static void setHideFriction(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideFriction = Float.intBitsToFloat(bits1);
        return;
    }

    /** setHideable(Z)V */
    public static void setHideable(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideable;
                    if (i0 == arg1) { block = 5; continue; }
                case 1:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideable = arg1;
                    if (arg1 != 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    i0 = 5;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = 4;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setState(arg1);
                case 4:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateAccessibilityActions();
                case 5:
                    return;
            }
        }
    }

    /** setHideableInternal(Z)V */
    public static void setHideableInternal(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideable = arg1;
        return;
    }

    /** setMaxHeight(I)V */
    public static void setMaxHeight(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).maxHeight = arg1;
        return;
    }

    /** setMaxWidth(I)V */
    public static void setMaxWidth(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).maxWidth = arg1;
        return;
    }

    /** setPeekHeight(I)V */
    public static void setPeekHeight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setPeekHeight(arg1, i0);
        return;
    }

    /** setPeekHeight(IZ)V */
    public static void setPeekHeight$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 != i0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeightAuto;
                    if (arg1 != 0) { block = 7; continue; }
                case 2:
                    arg1 = 1;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeightAuto = arg1;
                    block = 6; continue;
                case 3:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeightAuto;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeight;
                    if (i0 == arg1) { block = 7; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeightAuto = i0;
                    arg1 = api.java.lang.Math.max(i0, arg1);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).peekHeight = arg1;
                case 6:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updatePeekHeight(arg2);
                case 7:
                    return;
            }
        }
    }

    /** setSaveFlags(I)V */
    public static void setSaveFlags(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).saveFlags = arg1;
        return;
    }

    /** setSignificantVelocityThreshold(I)V */
    public static void setSignificantVelocityThreshold(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).significantVelocityThreshold = arg1;
        return;
    }

    /** setSkipCollapsed(Z)V */
    public static void setSkipCollapsed(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).skipCollapsed = arg1;
        return;
    }

    /** setState(I)V */
    public static void setState(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 17; continue; }
                case 1:
                    i1 = 2;
                    if (arg1 != i1) { block = 3; continue; }
                case 2:
                    block = 17; continue;
                case 3:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideable;
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    i0 = 5;
                    if (arg1 != i0) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot set state: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "BottomSheetBehavior";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, oA1);
                    return;
                case 6:
                    i0 = 6;
                    if (arg1 != i0) { block = 10; continue; }
                case 7:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContents;
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getTopOffsetForState(arg1);
                    i1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).fitToContentsOffset;
                    if (i0 > i1) { block = 10; continue; }
                case 9:
                    i0 = 3;
                    block = 11; continue;
                case 10:
                    i0 = arg1;
                case 11:
                    o1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    if (o1 == null) { block = 15; continue; }
                case 12:
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    oA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    oA1 = ((api.java.lang.ref.Reference) oA1).get();
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.View.class);
                    o1 = api.com.google.android.material.bottomsheet.BottomSheetBehavior$1.$allocate();
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$1) o1).$init(self, oA1, i0);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).runAfterLayout(oA1, o1);
                    block = 16; continue;
                case 15:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setStateInternal(arg1);
                case 16:
                    return;
                case 17:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "STATE_";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    if (arg1 != i0) { block = 19; continue; }
                case 18:
                    oA1 = "DRAGGING";
                    block = 20; continue;
                case 19:
                    oA1 = "SETTLING";
                case 20:
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    oA1 = " should not be set externally.";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(oA1);
                    throw (Throwable) o1;
            }
        }
    }

    /** setStateInternal(I)V */
    public static void setStateInternal(Object self, int arg1) throws Throwable {
        Object o0 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).state = arg1;
                    i0 = 5;
                    i1 = 6;
                    i2 = 3;
                    i3 = 4;
                    if (arg1 == i3) { block = 7; continue; }
                case 3:
                    if (arg1 == i2) { block = 7; continue; }
                case 4:
                    if (arg1 == i1) { block = 7; continue; }
                case 5:
                    i4 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideable;
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    if (arg1 != i0) { block = 8; continue; }
                case 7:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).lastStableState = arg1;
                case 8:
                    o4 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).viewRef;
                    if (o4 != null) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    o4 = ((api.java.lang.ref.Reference) o4).get();
                    o4 = bridge.Runtime.cast(o4, api.android.view.View.class);
                    if (o4 != null) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    if (arg1 != i2) { block = 14; continue; }
                case 13:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateImportantForAccessibility(i6);
                    block = 18; continue;
                case 14:
                    if (arg1 == i1) { block = 17; continue; }
                case 15:
                    if (arg1 == i0) { block = 17; continue; }
                case 16:
                    if (arg1 != i3) { block = 18; continue; }
                case 17:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateImportantForAccessibility(i5);
                case 18:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateDrawableForTargetState(arg1, i6);
                case 19:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).callbacks;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i5 >= i0) { block = 21; continue; }
                case 20:
                    o0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).callbacks;
                    o0 = ((api.java.util.ArrayList) o0).get(i5);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback.class);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback) o0).onStateChanged(o4, arg1);
                    i5 = i5 + 1;
                    block = 19; continue;
                case 21:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateAccessibilityActions();
                    return;
            }
        }
    }

    /** setUpdateImportantForAccessibilityOnSiblings(Z)V */
    public static void setUpdateImportantForAccessibilityOnSiblings(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).updateImportantForAccessibilityOnSiblings = arg1;
        return;
    }

    /** shouldExpandOnUpwardDrag(JF)Z */
    public static int shouldExpandOnUpwardDrag(Object self, long arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        int iA1 = 0;
        iA1 = 0;
        oA1 = null;
        return iA1;
    }

    /** shouldHide(Landroid/view/View;F)Z */
    public static int shouldHide(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).skipCollapsed;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).isHideableWhenDragging();
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i0 = ((api.android.view.View) arg1).getTop();
                    i3 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset;
                    if (i0 >= i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i0 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).calculatePeekHeight();
                    iA1 = ((api.android.view.View) arg1).getTop();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).hideFriction);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i3));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(bits2));
                    bits2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).collapsedOffset;
                    bits2 = Float.floatToRawIntBits((float) bits2);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(bits2));
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    bits2 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(bits2));
                    bits2 = 0x3f000000;
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(bits2));
                    if (iA1 <= 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = i2;
                case 9:
                    return i1;
            }
        }
    }

    /** shouldSkipHalfExpandedStateWhenDragging()Z */
    public static int shouldSkipHalfExpandedStateWhenDragging(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** shouldSkipSmoothAnimation()Z */
    public static int shouldSkipSmoothAnimation(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
