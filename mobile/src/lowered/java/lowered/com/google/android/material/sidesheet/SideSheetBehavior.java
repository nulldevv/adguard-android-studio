package lowered.com.google.android.material.sidesheet;

/** SideSheetBehavior.java (com.google.android.material.sidesheet.SideSheetBehavior) */
public final class SideSheetBehavior {
    public static final int DEFAULT_ACCESSIBILITY_PANE_TITLE = 0;
    public static final int DEF_STYLE_RES = 0;
    public static final float HIDE_FRICTION = 0x1.99999a0000000p-4f;
    public static final float HIDE_THRESHOLD = 0x1.0000000000000p-1f;
    public static final int NO_MAX_SIZE = -1;
    public static final int SIGNIFICANT_VEL_THRESHOLD = 500;
    /** Landroid/content/res/ColorStateList; */
    public Object backgroundTint;
    /** Ljava/util/Set; */
    public Object callbacks;
    public int childWidth;
    public int coplanarSiblingViewId;
    /** Ljava/lang/ref/WeakReference; */
    public Object coplanarSiblingViewRef;
    /** Landroidx/customview/widget/ViewDragHelper$Callback; */
    public Object dragCallback;
    public boolean draggable;
    public float elevation;
    public float hideFriction;
    public boolean ignoreEvents;
    public int initialX;
    public int innerMargin;
    public int lastStableState;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object materialShapeDrawable;
    public float maximumVelocity;
    public int parentWidth;
    /** Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public Object shapeAppearanceModel;
    /** Lcom/google/android/material/sidesheet/SheetDelegate; */
    public Object sheetDelegate;
    public int state;
    /** Lcom/google/android/material/sidesheet/SideSheetBehavior$StateSettlingTracker; */
    public Object stateSettlingTracker;
    /** Landroid/view/VelocityTracker; */
    public Object velocityTracker;
    /** Landroidx/customview/widget/ViewDragHelper; */
    public Object viewDragHelper;
    /** Ljava/lang/ref/WeakReference; */
    public Object viewRef;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$string.side_sheet_accessibility_pane_title;
        api.com.google.android.material.sidesheet.SideSheetBehavior.DEFAULT_ACCESSIBILITY_PANE_TITLE = i0;
        i0 = api.com.google.android.material.R$style.Widget_Material3_SideSheet;
        api.com.google.android.material.sidesheet.SideSheetBehavior.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init();
        o0 = api.com.google.android.material.sidesheet.SideSheetBehavior$StateSettlingTracker.$allocate();
        ((api.com.google.android.material.sidesheet.SideSheetBehavior$StateSettlingTracker) o0).$init(self);
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).stateSettlingTracker = o0;
        i0 = 1;
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).draggable = i0;
        i0 = 5;
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).state = i0;
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).lastStableState = i0;
        i0 = 0x3dcccccd;
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).hideFriction = Float.intBitsToFloat(i0);
        i0 = -1;
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).coplanarSiblingViewId = i0;
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).callbacks = o0;
        o0 = api.com.google.android.material.sidesheet.SideSheetBehavior$1.$allocate();
        ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) o0).$init(self);
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).dragCallback = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$init(arg1, arg2);
                    o0 = api.com.google.android.material.sidesheet.SideSheetBehavior$StateSettlingTracker.$allocate();
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior$StateSettlingTracker) o0).$init(self);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).stateSettlingTracker = o0;
                    i0 = 1;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).draggable = i0;
                    i1 = 5;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).state = i1;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).lastStableState = i1;
                    i1 = 0x3dcccccd;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).hideFriction = Float.intBitsToFloat(i1);
                    i1 = -1;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).coplanarSiblingViewId = i1;
                    o2 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o2).$init();
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).callbacks = o2;
                    o2 = api.com.google.android.material.sidesheet.SideSheetBehavior$1.$allocate();
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior$1) o2).$init(self);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).dragCallback = o2;
                    o2 = api.com.google.android.material.R$styleable.SideSheetBehavior_Layout;
                    o2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o2);
                    i3 = api.com.google.android.material.R$styleable.SideSheetBehavior_Layout_backgroundTint;
                    i3 = ((api.android.content.res.TypedArray) o2).hasValue(i3);
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    i3 = api.com.google.android.material.R$styleable.SideSheetBehavior_Layout_backgroundTint;
                    o3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, o2, i3);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).backgroundTint = o3;
                case 2:
                    i3 = api.com.google.android.material.R$styleable.SideSheetBehavior_Layout_shapeAppearance;
                    i3 = ((api.android.content.res.TypedArray) o2).hasValue(i3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i3 = 0;
                    o3 = null;
                    i4 = api.com.google.android.material.sidesheet.SideSheetBehavior.DEF_STYLE_RES;
                    arg2 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(arg1, arg2, i3, i4);
                    arg2 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg2).build();
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).shapeAppearanceModel = arg2;
                case 4:
                    iA2 = api.com.google.android.material.R$styleable.SideSheetBehavior_Layout_coplanarSiblingViewId;
                    iA2 = ((api.android.content.res.TypedArray) o2).hasValue(iA2);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    iA2 = api.com.google.android.material.R$styleable.SideSheetBehavior_Layout_coplanarSiblingViewId;
                    iA2 = ((api.android.content.res.TypedArray) o2).getResourceId(iA2, i1);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).setCoplanarSiblingViewId(iA2);
                case 6:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).createMaterialShapeDrawableIfNeeded(arg1);
                    iA2 = api.com.google.android.material.R$styleable.SideSheetBehavior_Layout_android_elevation;
                    i1 = -1082130432;
                    iA2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o2).getDimension(iA2, Float.intBitsToFloat(i1)));
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).elevation = Float.intBitsToFloat(iA2);
                    iA2 = api.com.google.android.material.R$styleable.SideSheetBehavior_Layout_behavior_draggable;
                    iA2 = ((api.android.content.res.TypedArray) o2).getBoolean(iA2, i0);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).setDraggable(iA2);
                    ((api.android.content.res.TypedArray) o2).recycle();
                    iA2 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).getDefaultSheetEdge();
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).setSheetEdge(iA2);
                    arg1 = api.android.view.ViewConfiguration.get(arg1);
                    iA1 = ((api.android.view.ViewConfiguration) arg1).getScaledMaximumFlingVelocity();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).maximumVelocity = Float.intBitsToFloat(iA1);
                    return;
            }
        }
    }

    /** a(Lcom/google/android/material/sidesheet/SideSheetBehavior;ILandroid/view/View;Landroidx/core/view/accessibility/AccessibilityViewCommand$CommandArguments;)Z */
    public static int a(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) arg1).lambda$createAccessibilityViewCommandForState$1(arg2, arg3, arg4);
        return iA0;
    }

    /** access$000(Lcom/google/android/material/sidesheet/SideSheetBehavior;)I */
    public static int access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) arg1).state;
        return iA0;
    }

    /** access$100(Lcom/google/android/material/sidesheet/SideSheetBehavior;)Ljava/lang/ref/WeakReference; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) arg1).viewRef;
        return arg1;
    }

    /** access$200(Lcom/google/android/material/sidesheet/SideSheetBehavior;)Lcom/google/android/material/sidesheet/SheetDelegate; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) arg1).sheetDelegate;
        return arg1;
    }

    /** access$300(Lcom/google/android/material/sidesheet/SideSheetBehavior;Landroid/view/View;I)V */
    public static void access$300(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) arg1).dispatchOnSlide(arg2, arg3);
        return;
    }

    /** access$400(Lcom/google/android/material/sidesheet/SideSheetBehavior;)Z */
    public static int access$400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) arg1).draggable;
        return iA0;
    }

    /** access$500(Lcom/google/android/material/sidesheet/SideSheetBehavior;Landroid/view/View;IZ)V */
    public static void access$500(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) arg1).startSettling(arg2, arg3, arg4);
        return;
    }

    /** access$600(Lcom/google/android/material/sidesheet/SideSheetBehavior;)I */
    public static int access$600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) arg1).parentWidth;
        return iA0;
    }

    /** access$700(Lcom/google/android/material/sidesheet/SideSheetBehavior;)Landroidx/customview/widget/ViewDragHelper; */
    public static Object access$700(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) arg1).viewDragHelper;
        return arg1;
    }

    /** b(Lcom/google/android/material/sidesheet/SideSheetBehavior;I)V */
    public static void b(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) arg1).lambda$setState$0(arg2);
        return;
    }

    /** calculateCurrentOffset(ILandroid/view/View;)I */
    public static int calculateCurrentOffset(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).state;
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    arg1 = 3;
                    if (i0 == arg1) { block = 6; continue; }
                case 3:
                    arg1 = 5;
                    if (i0 != arg1) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).sheetDelegate;
                    arg1 = ((api.com.google.android.material.sidesheet.SheetDelegate) oA1).getHiddenOffset();
                    block = 8; continue;
                case 5:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Unexpected value: ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).state;
                    ((api.java.lang.StringBuilder) arg2).append(i0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(arg2);
                    throw (Throwable) oA1;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                    block = 8; continue;
                case 7:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).sheetDelegate;
                    iA2 = ((api.com.google.android.material.sidesheet.SheetDelegate) o0).getOuterEdge(arg2);
                    arg1 = arg1 - iA2;
                case 8:
                    return arg1;
            }
        }
    }

    /** calculateDragDistance(FF)F */
    public static float calculateDragDistance(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(bits2));
        bits1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits1)));
        return Float.intBitsToFloat(bits1);
    }

    /** clearCoplanarSiblingView()V */
    public static void clearCoplanarSiblingView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).coplanarSiblingViewRef;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.lang.ref.Reference) o0).clear();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).coplanarSiblingViewRef = o0;
                    return;
            }
        }
    }

    /** createAccessibilityViewCommandForState(I)Landroidx/core/view/accessibility/AccessibilityViewCommand; */
    public static Object createAccessibilityViewCommandForState(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.sidesheet.c.$allocate();
        ((api.com.google.android.material.sidesheet.c) o0).$init(self, arg1);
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
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).shapeAppearanceModel;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    o1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).shapeAppearanceModel;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init(o1);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).materialShapeDrawable = o0;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).initializeElevationOverlay(arg1);
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).backgroundTint;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).materialShapeDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setFillColor(o0);
                    block = 5; continue;
                case 4:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    i1 = 0x1010031;
                    i2 = 1;
                    ((api.android.content.res.Resources$Theme) arg1).resolveAttribute(i1, o0, i2);
                    arg1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).materialShapeDrawable;
                    i0 = ((api.android.util.TypedValue) o0).data;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setTint(i0);
                case 5:
                    return;
            }
        }
    }

    /** dispatchOnSlide(Landroid/view/View;I)V */
    public static void dispatchOnSlide(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).callbacks;
                    i0 = ((api.java.util.Set) o0).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).sheetDelegate;
                    arg2 = Float.floatToRawIntBits(((api.com.google.android.material.sidesheet.SheetDelegate) o0).calculateSlideOffset(arg2));
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).callbacks;
                    o0 = ((api.java.util.Set) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.sidesheet.SheetCallback.class);
                    ((api.com.google.android.material.sidesheet.SheetCallback) o1).onSlide(arg1, Float.intBitsToFloat(arg2));
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** ensureAccessibilityPaneTitleIsSet(Landroid/view/View;)V */
    public static void ensureAccessibilityPaneTitleIsSet(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.ViewCompat.getAccessibilityPaneTitle(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) arg1).getResources();
                    i1 = api.com.google.android.material.sidesheet.SideSheetBehavior.DEFAULT_ACCESSIBILITY_PANE_TITLE;
                    o0 = ((api.android.content.res.Resources) o0).getString(i1);
                    api.androidx.core.view.ViewCompat.setAccessibilityPaneTitle(arg1, o0);
                case 2:
                    return;
            }
        }
    }

    /** from(Landroid/view/View;)Lcom/google/android/material/sidesheet/SideSheetBehavior; */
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
                    i0 = (arg1 instanceof api.com.google.android.material.sidesheet.SideSheetBehavior ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.sidesheet.SideSheetBehavior.class);
                    return arg1;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The view is not associated with SideSheetBehavior";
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

    /** getDefaultSheetEdge()I */
    public static int getDefaultSheetEdge(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isDraggedFarEnough(Landroid/view/MotionEvent;)Z */
    public static int isDraggedFarEnough(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).shouldHandleDraggingWithHelper();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).initialX;
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.sidesheet.SideSheetBehavior) self).calculateDragDistance(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1)));
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewDragHelper;
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) o0).getTouchSlop();
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (iA1 <= 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** isLayingOut(Landroid/view/View;)Z */
    public static int isLayingOut(Object self, Object arg1) throws Throwable {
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

    /** lambda$createAccessibilityViewCommandForState$1(ILandroid/view/View;Landroidx/core/view/accessibility/AccessibilityViewCommand$CommandArguments;)Z */
    public static int lambda$createAccessibilityViewCommandForState$1(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).setState(arg1);
        arg1 = 1;
        return arg1;
    }

    /** lambda$setState$0(I)V */
    public static void lambda$setState$0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewRef;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).startSettling(o0, arg1, i1);
                case 2:
                    return;
            }
        }
    }

    /** maybeAssignCoplanarSiblingViewBasedId(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V */
    public static void maybeAssignCoplanarSiblingViewBasedId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).coplanarSiblingViewRef;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).coplanarSiblingViewId;
                    i1 = -1;
                    if (i0 == i1) { block = 4; continue; }
                case 2:
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).coplanarSiblingViewRef = o0;
                case 4:
                    return;
            }
        }
    }

    /** replaceAccessibilityActionForState(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$AccessibilityActionCompat;I)V */
    public static void replaceAccessibilityActionForState(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA3 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).createAccessibilityViewCommandForState(arg3);
        api.androidx.core.view.ViewCompat.replaceAccessibilityAction(arg1, arg2, o0, oA3);
        return;
    }

    /** resetVelocity()V */
    public static void resetVelocity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).velocityTracker;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.VelocityTracker) o0).recycle();
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).velocityTracker = o0;
                case 2:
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
                    i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).isLayingOut(arg1);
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

    /** setSheetEdge(I)V */
    public static void setSheetEdge(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).sheetDelegate;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.sidesheet.SheetDelegate) o0).getSheetEdge();
                    if (i0 == arg1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    return;
                case 4:
                    if (arg1 != 0) { block = 6; continue; }
                case 5:
                    oA1 = api.com.google.android.material.sidesheet.RightSheetDelegate.$allocate();
                    ((api.com.google.android.material.sidesheet.RightSheetDelegate) oA1).$init(self);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).sheetDelegate = oA1;
                    return;
                case 6:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid sheet edge position value: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ". Must be ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    arg1 = 0;
                    oA1 = null;
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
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
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewDragHelper;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).draggable;
                    i1 = 1;
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).state;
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

    /** shouldInterceptTouchEvent(Landroid/view/View;)Z */
    public static int shouldInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).isShown();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.view.ViewCompat.getAccessibilityPaneTitle(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    iA1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).draggable;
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

    /** startSettling(Landroid/view/View;IZ)V */
    public static void startSettling(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).sheetDelegate;
                    iA1 = ((api.com.google.android.material.sidesheet.SheetDelegate) o0).isSettling(arg1, arg2, arg3);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 2;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).setStateInternal(iA1);
                    arg1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).stateSettlingTracker;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior$StateSettlingTracker) arg1).continueSettlingToState(arg2);
                    block = 3; continue;
                case 2:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).setStateInternal(arg2);
                case 3:
                    return;
            }
        }
    }

    /** updateAccessibilityActions()V */
    public static void updateAccessibilityActions(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewRef;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i1 = 0x40000;
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(o0, i1);
                    i1 = 0x100000;
                    api.androidx.core.view.ViewCompat.removeAccessibilityAction(o0, i1);
                    i1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).state;
                    i2 = 5;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    o1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_DISMISS;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).replaceAccessibilityActionForState(o0, o1, i2);
                case 6:
                    i1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).state;
                    i2 = 3;
                    if (i1 == i2) { block = 8; continue; }
                case 7:
                    o1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_EXPAND;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).replaceAccessibilityActionForState(o0, o1, i2);
                case 8:
                    return;
            }
        }
    }

    /** updateSheetVisibility(Landroid/view/View;)V */
    public static void updateSheetVisibility(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).state;
                    i1 = 5;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.android.view.View) arg1).getVisibility();
                    if (i1 == i0) { block = 5; continue; }
                case 4:
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 5:
                    return;
            }
        }
    }

    /** addCallback(Lcom/google/android/material/sidesheet/SheetCallback;)V */
    public static void addCallback(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.sidesheet.SideSheetCallback.class);
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).addCallback(arg1);
        return;
    }

    /** addCallback(Lcom/google/android/material/sidesheet/SideSheetCallback;)V */
    public static void addCallback$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).callbacks;
        ((api.java.util.Set) o0).add(arg1);
        return;
    }

    /** expand()V */
    public static void expand(Object self) throws Throwable {
        int i0 = 0;
        i0 = 3;
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).setState(i0);
        return;
    }

    /** getChildWidth()I */
    public static int getChildWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).childWidth;
        return i0;
    }

    /** getCoplanarSiblingView()Landroid/view/View; */
    public static Object getCoplanarSiblingView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).coplanarSiblingViewRef;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getExpandedOffset()I */
    public static int getExpandedOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).sheetDelegate;
        i0 = ((api.com.google.android.material.sidesheet.SheetDelegate) o0).getExpandedOffset();
        return i0;
    }

    /** getHideFriction()F */
    public static float getHideFriction(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.sidesheet.SideSheetBehavior) self).hideFriction);
        return Float.intBitsToFloat(i0);
    }

    /** getHideThreshold()F */
    public static float getHideThreshold(Object self) throws Throwable {
        int i0 = 0;
        i0 = 0x3f000000;
        return Float.intBitsToFloat(i0);
    }

    /** getInnerMargin()I */
    public static int getInnerMargin(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).innerMargin;
        return i0;
    }

    /** getLastStableState()I */
    public static int getLastStableState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).lastStableState;
        return i0;
    }

    /** getOuterEdgeOffsetForState(I)I */
    public static int getOuterEdgeOffsetForState(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 5;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).sheetDelegate;
                    arg1 = ((api.com.google.android.material.sidesheet.SheetDelegate) oA1).getHiddenOffset();
                    return arg1;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid state to get outer edge offset: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 4:
                    arg1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).getExpandedOffset();
                    return arg1;
            }
        }
    }

    /** getParentWidth()I */
    public static int getParentWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).parentWidth;
        return i0;
    }

    /** getSignificantVelocityThreshold()I */
    public static int getSignificantVelocityThreshold(Object self) throws Throwable {
        int i0 = 0;
        i0 = 500;
        return i0;
    }

    /** getState()I */
    public static int getState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).state;
        return i0;
    }

    /** getViewDragHelper()Landroidx/customview/widget/ViewDragHelper; */
    public static Object getViewDragHelper(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewDragHelper;
        return o0;
    }

    /** getXVelocity()F */
    public static float getXVelocity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).velocityTracker;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
                case 2:
                    i1 = 1000;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.sidesheet.SideSheetBehavior) self).maximumVelocity);
                    ((api.android.view.VelocityTracker) o0).computeCurrentVelocity(i1, Float.intBitsToFloat(i2));
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).velocityTracker;
                    i0 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getXVelocity());
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** hide()V */
    public static void hide(Object self) throws Throwable {
        int i0 = 0;
        i0 = 5;
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).setState(i0);
        return;
    }

    /** isDraggable()Z */
    public static int isDraggable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).draggable;
        return i0;
    }

    /** onAttachedToLayoutParams(Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;)V */
    public static void onAttachedToLayoutParams(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onAttachedToLayoutParams(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewRef = arg1;
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewDragHelper = arg1;
        return;
    }

    /** onDetachedFromLayoutParams()V */
    public static void onDetachedFromLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onDetachedFromLayoutParams();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewRef = o0;
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewDragHelper = o0;
        return;
    }

    /** onInterceptTouchEvent(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).shouldInterceptTouchEvent(arg2);
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).ignoreEvents = iA2;
                    return i0;
                case 2:
                    iA1 = ((api.android.view.MotionEvent) arg3).getActionMasked();
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).resetVelocity();
                case 4:
                    o1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).velocityTracker;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.android.view.VelocityTracker.obtain();
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).velocityTracker = o1;
                case 6:
                    o1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).velocityTracker;
                    ((api.android.view.VelocityTracker) o1).addMovement(arg3);
                    if (iA1 == 0) { block = 12; continue; }
                case 7:
                    if (iA1 == iA2) { block = 10; continue; }
                case 8:
                    i1 = 3;
                    if (iA1 == i1) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    iA1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).ignoreEvents;
                    if (iA1 == 0) { block = 13; continue; }
                case 11:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).ignoreEvents = i0;
                    return i0;
                case 12:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getX());
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).initialX = iA1;
                case 13:
                    iA1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).ignoreEvents;
                    if (iA1 != 0) { block = 17; continue; }
                case 14:
                    arg1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewDragHelper;
                    if (arg1 == null) { block = 17; continue; }
                case 15:
                    iA1 = ((api.androidx.customview.widget.ViewDragHelper) arg1).shouldInterceptTouchEvent(arg3);
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    iA2 = i0;
                case 18:
                    return iA2;
            }
        }
    }

    /** onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z */
    public static int onLayoutChild(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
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
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewRef;
                    if (o0 != null) { block = 13; continue; }
                case 4:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg2);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewRef = o0;
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).materialShapeDrawable;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    api.androidx.core.view.ViewCompat.setBackground(arg2, o0);
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).materialShapeDrawable;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.sidesheet.SideSheetBehavior) self).elevation);
                    i3 = -1082130432;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    i2 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(arg2));
                case 7:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setElevation(Float.intBitsToFloat(i2));
                    block = 10; continue;
                case 8:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).backgroundTint;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    api.androidx.core.view.ViewCompat.setBackgroundTintList(arg2, o0);
                case 10:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).updateSheetVisibility(arg2);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).updateAccessibilityActions();
                    i0 = api.androidx.core.view.ViewCompat.getImportantForAccessibility(arg2);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(arg2, i1);
                case 12:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).ensureAccessibilityPaneTitleIsSet(arg2);
                case 13:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewDragHelper;
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).dragCallback;
                    o0 = api.androidx.customview.widget.ViewDragHelper.create(arg1, o0);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewDragHelper = o0;
                case 15:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).sheetDelegate;
                    i0 = ((api.com.google.android.material.sidesheet.SheetDelegate) o0).getOuterEdge(arg2);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) arg1).onLayoutChild(arg2, arg3);
                    arg3 = ((api.android.view.View) arg1).getWidth();
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).parentWidth = arg3;
                    arg3 = ((api.android.view.View) arg2).getWidth();
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).childWidth = arg3;
                    oA3 = ((api.android.view.View) arg2).getLayoutParams();
                    oA3 = bridge.Runtime.cast(oA3, api.android.view.ViewGroup$MarginLayoutParams.class);
                    if (oA3 == null) { block = 17; continue; }
                case 16:
                    o2 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).sheetDelegate;
                    arg3 = ((api.com.google.android.material.sidesheet.SheetDelegate) o2).calculateInnerMargin(oA3);
                    block = 18; continue;
                case 17:
                    arg3 = 0;
                    oA3 = null;
                case 18:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).innerMargin = arg3;
                    arg3 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).calculateCurrentOffset(i0, arg2);
                    api.androidx.core.view.ViewCompat.offsetLeftAndRight(arg2, arg3);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).maybeAssignCoplanarSiblingViewBasedId(arg1);
                    arg1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).callbacks;
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 19:
                    arg3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (arg3 == 0) { block = 22; continue; }
                case 20:
                    oA3 = ((api.java.util.Iterator) arg1).next();
                    oA3 = bridge.Runtime.cast(oA3, api.com.google.android.material.sidesheet.SheetCallback.class);
                    i0 = (oA3 instanceof api.com.google.android.material.sidesheet.SideSheetCallback ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 21:
                    oA3 = bridge.Runtime.cast(oA3, api.com.google.android.material.sidesheet.SideSheetCallback.class);
                    ((api.com.google.android.material.sidesheet.SideSheetCallback) oA3).onLayout(arg2);
                    block = 19; continue;
                case 22:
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
        arg4 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).width;
        i2 = -1;
        arg3 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).getChildMeasureSpec(arg3, i1, i2, arg4);
        arg4 = ((api.android.view.View) arg1).getPaddingTop();
        iA1 = ((api.android.view.View) arg1).getPaddingBottom();
        arg4 = arg4 + iA1;
        iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
        arg4 = arg4 + iA1;
        iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
        arg4 = arg4 + iA1;
        arg4 = arg4 + arg6;
        iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).height;
        iA1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).getChildMeasureSpec(arg5, arg4, i2, iA1);
        ((api.android.view.View) arg2).measure(arg3, iA1);
        iA1 = 1;
        return iA1;
    }

    /** onRestoreInstanceState(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.android.material.sidesheet.SideSheetBehavior$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg3).getSuperState();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg3).getSuperState();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onRestoreInstanceState(arg1, arg2, o0);
                case 2:
                    iA1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior$SavedState) arg3).state;
                    iA2 = 1;
                    if (iA1 == iA2) { block = 4; continue; }
                case 3:
                    iA2 = 2;
                    if (iA1 != iA2) { block = 5; continue; }
                case 4:
                    iA1 = 5;
                case 5:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).state = iA1;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).lastStableState = iA1;
                    return;
            }
        }
    }

    /** onSaveInstanceState(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.sidesheet.SideSheetBehavior$SavedState.$allocate();
        arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) self).$parent$onSaveInstanceState(arg1, arg2);
        ((api.com.google.android.material.sidesheet.SideSheetBehavior$SavedState) o0).$init(arg1, self);
        return o0;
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
                    i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).state;
                    i1 = 1;
                    if (i0 != i1) { block = 5; continue; }
                case 3:
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).shouldHandleDraggingWithHelper();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewDragHelper;
                    ((api.androidx.customview.widget.ViewDragHelper) o0).processTouchEvent(arg3);
                case 7:
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).resetVelocity();
                case 9:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).velocityTracker;
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).velocityTracker = o0;
                case 11:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).velocityTracker;
                    ((api.android.view.VelocityTracker) o0).addMovement(arg3);
                    i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).shouldHandleDraggingWithHelper();
                    if (i0 == 0) { block = 16; continue; }
                case 12:
                    i0 = 2;
                    if (iA1 != i0) { block = 16; continue; }
                case 13:
                    iA1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).ignoreEvents;
                    if (iA1 != 0) { block = 16; continue; }
                case 14:
                    iA1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).isDraggedFarEnough(arg3);
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewDragHelper;
                    i0 = ((api.android.view.MotionEvent) arg3).getActionIndex();
                    iA3 = ((api.android.view.MotionEvent) arg3).getPointerId(i0);
                    ((api.androidx.customview.widget.ViewDragHelper) arg1).captureChildView(arg2, iA3);
                case 16:
                    iA1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).ignoreEvents;
                    iA1 = iA1 ^ i1;
                    return iA1;
            }
        }
    }

    /** removeCallback(Lcom/google/android/material/sidesheet/SheetCallback;)V */
    public static void removeCallback(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.sidesheet.SideSheetCallback.class);
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).removeCallback(arg1);
        return;
    }

    /** removeCallback(Lcom/google/android/material/sidesheet/SideSheetCallback;)V */
    public static void removeCallback$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).callbacks;
        ((api.java.util.Set) o0).remove(arg1);
        return;
    }

    /** setCoplanarSiblingView(Landroid/view/View;)V */
    public static void setCoplanarSiblingView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).coplanarSiblingViewId = i0;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).clearCoplanarSiblingView();
                    block = 5; continue;
                case 2:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).coplanarSiblingViewRef = o0;
                    arg1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewRef;
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    i0 = api.androidx.core.view.ViewCompat.isLaidOut(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    ((api.android.view.View) arg1).requestLayout();
                case 5:
                    return;
            }
        }
    }

    /** setCoplanarSiblingViewId(I)V */
    public static void setCoplanarSiblingViewId(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).coplanarSiblingViewId = arg1;
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).clearCoplanarSiblingView();
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewRef;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    i1 = -1;
                    if (arg1 == i1) { block = 4; continue; }
                case 2:
                    arg1 = api.androidx.core.view.ViewCompat.isLaidOut(o0);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) o0).requestLayout();
                case 4:
                    return;
            }
        }
    }

    /** setDraggable(Z)V */
    public static void setDraggable(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).draggable = arg1;
        return;
    }

    /** setHideFriction(F)V */
    public static void setHideFriction(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).hideFriction = Float.intBitsToFloat(bits1);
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
                    if (arg1 == i0) { block = 9; continue; }
                case 1:
                    i1 = 2;
                    if (arg1 != i1) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewRef;
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewRef;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    o1 = api.com.google.android.material.sidesheet.b.$allocate();
                    ((api.com.google.android.material.sidesheet.b) o1).$init(self, arg1);
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).runAfterLayout(o0, o1);
                    block = 8; continue;
                case 7:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).setStateInternal(arg1);
                case 8:
                    return;
                case 9:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "STATE_";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    if (arg1 != i0) { block = 11; continue; }
                case 10:
                    oA1 = "DRAGGING";
                    block = 12; continue;
                case 11:
                    oA1 = "SETTLING";
                case 12:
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
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).state;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).state = arg1;
                    i0 = 3;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    i0 = 5;
                    if (arg1 != i0) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).lastStableState = arg1;
                case 5:
                    o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).viewRef;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).updateSheetVisibility(o0);
                    o1 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).callbacks;
                    o1 = ((api.java.util.Set) o1).iterator();
                case 10:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.sidesheet.SheetCallback.class);
                    ((api.com.google.android.material.sidesheet.SheetCallback) o2).onStateChanged(o0, arg1);
                    block = 10; continue;
                case 12:
                    ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).updateAccessibilityActions();
                    return;
            }
        }
    }

    /** shouldHide(Landroid/view/View;F)Z */
    public static int shouldHide(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.sidesheet.SideSheetBehavior) self).sheetDelegate;
        iA1 = ((api.com.google.android.material.sidesheet.SheetDelegate) o0).shouldHide(arg1, Float.intBitsToFloat(bits2));
        return iA1;
    }

    /** shouldSkipSmoothAnimation()Z */
    public static int shouldSkipSmoothAnimation(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
