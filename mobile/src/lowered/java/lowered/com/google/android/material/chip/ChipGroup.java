package lowered.com.google.android.material.chip;

/** ChipGroup.java (com.google.android.material.chip.ChipGroup) */
public final class ChipGroup {
    public static int DEF_STYLE_RES;
    /** Lcom/google/android/material/internal/CheckableGroup; */
    public Object checkableGroup;
    public int chipSpacingHorizontal;
    public int chipSpacingVertical;
    public int defaultCheckedId;
    /** Lcom/google/android/material/chip/ChipGroup$OnCheckedStateChangeListener; */
    public Object onCheckedStateChangeListener;
    /** Lcom/google/android/material/chip/ChipGroup$PassThroughHierarchyChangeListener; */
    public Object passThroughListener;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_ChipGroup;
        api.com.google.android.material.chip.ChipGroup.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.chip.ChipGroup) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.chipGroupStyle;
        ((api.com.google.android.material.chip.ChipGroup) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i3 = 0, i4 = 0, i7 = 0, iA1 = 0;
        i4 = api.com.google.android.material.chip.ChipGroup.DEF_STYLE_RES;
        arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i4);
        ((api.com.google.android.material.internal.FlowLayout) self).$init(arg1, arg2, arg3);
        arg1 = api.com.google.android.material.internal.CheckableGroup.$allocate();
        ((api.com.google.android.material.internal.CheckableGroup) arg1).$init();
        ((api.com.google.android.material.chip.ChipGroup) self).checkableGroup = arg1;
        o6 = api.com.google.android.material.chip.ChipGroup$PassThroughHierarchyChangeListener.$allocate();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.chip.ChipGroup$PassThroughHierarchyChangeListener) o6).$init(self, o0);
        ((api.com.google.android.material.chip.ChipGroup) self).passThroughListener = o6;
        o0 = ((api.android.view.View) self).getContext();
        o2 = api.com.google.android.material.R$styleable.ChipGroup;
        i7 = 0;
        o7 = null;
        o5 = new int[i7];
        o1 = arg2;
        i3 = arg3;
        arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
        arg3 = api.com.google.android.material.R$styleable.ChipGroup_chipSpacing;
        arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelOffset(arg3, i7);
        i0 = api.com.google.android.material.R$styleable.ChipGroup_chipSpacingHorizontal;
        i0 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelOffset(i0, arg3);
        ((api.com.google.android.material.chip.ChipGroup) self).setChipSpacingHorizontal(i0);
        i0 = api.com.google.android.material.R$styleable.ChipGroup_chipSpacingVertical;
        arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelOffset(i0, arg3);
        ((api.com.google.android.material.chip.ChipGroup) self).setChipSpacingVertical(arg3);
        arg3 = api.com.google.android.material.R$styleable.ChipGroup_singleLine;
        arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, i7);
        ((api.com.google.android.material.chip.ChipGroup) self).setSingleLine(arg3);
        arg3 = api.com.google.android.material.R$styleable.ChipGroup_singleSelection;
        arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, i7);
        ((api.com.google.android.material.chip.ChipGroup) self).setSingleSelection(arg3);
        arg3 = api.com.google.android.material.R$styleable.ChipGroup_selectionRequired;
        arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, i7);
        ((api.com.google.android.material.chip.ChipGroup) self).setSelectionRequired(arg3);
        arg3 = api.com.google.android.material.R$styleable.ChipGroup_checkedChip;
        i0 = -1;
        arg3 = ((api.android.content.res.TypedArray) arg2).getResourceId(arg3, i0);
        ((api.com.google.android.material.chip.ChipGroup) self).defaultCheckedId = arg3;
        ((api.android.content.res.TypedArray) arg2).recycle();
        arg2 = api.com.google.android.material.chip.ChipGroup$1.$allocate();
        ((api.com.google.android.material.chip.ChipGroup$1) arg2).$init(self);
        ((api.com.google.android.material.internal.CheckableGroup) arg1).setOnCheckedStateChangeListener(arg2);
        ((api.android.view.ViewGroup) self).$parent$setOnHierarchyChangeListener(o6);
        iA1 = 1;
        api.androidx.core.view.ViewCompat.setImportantForAccessibility(self, iA1);
        return;
    }

    /** access$100(Lcom/google/android/material/chip/ChipGroup;)Lcom/google/android/material/chip/ChipGroup$OnCheckedStateChangeListener; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.chip.ChipGroup) arg1).onCheckedStateChangeListener;
        return arg1;
    }

    /** access$200(Lcom/google/android/material/chip/ChipGroup;)Lcom/google/android/material/internal/CheckableGroup; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.chip.ChipGroup) arg1).checkableGroup;
        return arg1;
    }

    /** getVisibleChipCount()I */
    public static int getVisibleChipCount(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 >= i2) { block = 6; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    i2 = (o2 instanceof api.com.google.android.material.chip.Chip ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    i2 = ((api.com.google.android.material.chip.ChipGroup) self).isChildVisible(i0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i1 = i1 + 1;
                case 5:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** isChildVisible(I)Z */
    public static int isChildVisible(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
                    arg1 = ((api.android.view.View) oA1).getVisibility();
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** check(I)V */
    public static void check(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipGroup) self).checkableGroup;
        ((api.com.google.android.material.internal.CheckableGroup) o0).check(arg1);
        return;
    }

    /** checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).$parent$checkLayoutParams(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = (arg1 instanceof api.com.google.android.material.chip.ChipGroup$LayoutParams ? 1 : 0);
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

    /** clearCheck()V */
    public static void clearCheck(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipGroup) self).checkableGroup;
        ((api.com.google.android.material.internal.CheckableGroup) o0).clearCheck();
        return;
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.com.google.android.material.chip.ChipGroup$LayoutParams.$allocate();
        i1 = -2;
        ((api.com.google.android.material.chip.ChipGroup$LayoutParams) o0).$init(i1, i1);
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.chip.ChipGroup$LayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.com.google.android.material.chip.ChipGroup$LayoutParams) o0).$init(o1, arg1);
        return o0;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.chip.ChipGroup$LayoutParams.$allocate();
        ((api.com.google.android.material.chip.ChipGroup$LayoutParams) o0).$init(arg1);
        return o0;
    }

    /** getCheckedChipId()I */
    public static int getCheckedChipId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.chip.ChipGroup) self).checkableGroup;
        i0 = ((api.com.google.android.material.internal.CheckableGroup) o0).getSingleCheckedId();
        return i0;
    }

    /** getCheckedChipIds()Ljava/util/List; */
    public static Object getCheckedChipIds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipGroup) self).checkableGroup;
        o0 = ((api.com.google.android.material.internal.CheckableGroup) o0).getCheckedIdsSortedByChildOrder(self);
        return o0;
    }

    /** getChipSpacingHorizontal()I */
    public static int getChipSpacingHorizontal(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.ChipGroup) self).chipSpacingHorizontal;
        return i0;
    }

    /** getChipSpacingVertical()I */
    public static int getChipSpacingVertical(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.ChipGroup) self).chipSpacingVertical;
        return i0;
    }

    /** getIndexOfChip(Landroid/view/View;)I */
    public static int getIndexOfChip(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.chip.Chip ? 1 : 0);
                    i1 = -1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i2 = i0;
                case 3:
                    i3 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 >= i3) { block = 10; continue; }
                case 4:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    i4 = (o3 instanceof api.com.google.android.material.chip.Chip ? 1 : 0);
                    if (i4 == 0) { block = 9; continue; }
                case 5:
                    i4 = ((api.com.google.android.material.chip.ChipGroup) self).isChildVisible(i0);
                    if (i4 == 0) { block = 9; continue; }
                case 6:
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.chip.Chip.class);
                    if (o3 != arg1) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i2 = i2 + 1;
                case 9:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 10:
                    return i1;
            }
        }
    }

    /** isSelectionRequired()Z */
    public static int isSelectionRequired(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.chip.ChipGroup) self).checkableGroup;
        i0 = ((api.com.google.android.material.internal.CheckableGroup) o0).isSelectionRequired();
        return i0;
    }

    /** isSingleLine()Z */
    public static int isSingleLine(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.FlowLayout) self).$parent$isSingleLine();
        return i0;
    }

    /** isSingleSelection()Z */
    public static int isSingleSelection(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.chip.ChipGroup) self).checkableGroup;
        i0 = ((api.com.google.android.material.internal.CheckableGroup) o0).isSingleSelection();
        return i0;
    }

    /** onFinishInflate()V */
    public static void onFinishInflate(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onFinishInflate();
                    i0 = ((api.com.google.android.material.chip.ChipGroup) self).defaultCheckedId;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.chip.ChipGroup) self).checkableGroup;
                    ((api.com.google.android.material.internal.CheckableGroup) o1).check(i0);
                case 2:
                    return;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(arg1);
                    i0 = ((api.com.google.android.material.chip.ChipGroup) self).isSingleLine();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.chip.ChipGroup) self).getVisibleChipCount();
                    block = 3; continue;
                case 2:
                    i0 = -1;
                case 3:
                    i1 = ((api.com.google.android.material.internal.FlowLayout) self).getRowCount();
                    i2 = ((api.com.google.android.material.chip.ChipGroup) self).isSingleSelection();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i2 = 1;
                    block = 6; continue;
                case 5:
                    i2 = 2;
                case 6:
                    i3 = 0;
                    o3 = null;
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat.obtain(i1, i0, i3, i2);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setCollectionInfo(o0);
                    return;
            }
        }
    }

    /** setChipSpacing(I)V */
    public static void setChipSpacing(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.ChipGroup) self).setChipSpacingHorizontal(arg1);
        ((api.com.google.android.material.chip.ChipGroup) self).setChipSpacingVertical(arg1);
        return;
    }

    /** setChipSpacingHorizontal(I)V */
    public static void setChipSpacingHorizontal(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipGroup) self).chipSpacingHorizontal;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipGroup) self).chipSpacingHorizontal = arg1;
                    ((api.com.google.android.material.internal.FlowLayout) self).setItemSpacing(arg1);
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setChipSpacingHorizontalResource(I)V */
    public static void setChipSpacingHorizontalResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelOffset(arg1);
        ((api.com.google.android.material.chip.ChipGroup) self).setChipSpacingHorizontal(arg1);
        return;
    }

    /** setChipSpacingResource(I)V */
    public static void setChipSpacingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelOffset(arg1);
        ((api.com.google.android.material.chip.ChipGroup) self).setChipSpacing(arg1);
        return;
    }

    /** setChipSpacingVertical(I)V */
    public static void setChipSpacingVertical(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipGroup) self).chipSpacingVertical;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipGroup) self).chipSpacingVertical = arg1;
                    ((api.com.google.android.material.internal.FlowLayout) self).setLineSpacing(arg1);
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setChipSpacingVerticalResource(I)V */
    public static void setChipSpacingVerticalResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelOffset(arg1);
        ((api.com.google.android.material.chip.ChipGroup) self).setChipSpacingVertical(arg1);
        return;
    }

    /** setDividerDrawableHorizontal(Landroid/graphics/drawable/Drawable;)V */
    public static void setDividerDrawableHorizontal(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** setDividerDrawableVertical(Landroid/graphics/drawable/Drawable;)V */
    public static void setDividerDrawableVertical(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** setFlexWrap(I)V */
    public static void setFlexWrap(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.";
        ((api.java.lang.UnsupportedOperationException) oA1).$init(o0);
        throw (Throwable) oA1;
    }

    /** setOnCheckedChangeListener(Lcom/google/android/material/chip/ChipGroup$OnCheckedChangeListener;)V */
    public static void setOnCheckedChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.chip.ChipGroup) self).setOnCheckedStateChangeListener(arg1);
                    return;
                case 2:
                    o0 = api.com.google.android.material.chip.ChipGroup$2.$allocate();
                    ((api.com.google.android.material.chip.ChipGroup$2) o0).$init(self, arg1);
                    ((api.com.google.android.material.chip.ChipGroup) self).setOnCheckedStateChangeListener(o0);
                    return;
            }
        }
    }

    /** setOnCheckedStateChangeListener(Lcom/google/android/material/chip/ChipGroup$OnCheckedStateChangeListener;)V */
    public static void setOnCheckedStateChangeListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.chip.ChipGroup) self).onCheckedStateChangeListener = arg1;
        return;
    }

    /** setOnHierarchyChangeListener(Landroid/view/ViewGroup$OnHierarchyChangeListener;)V */
    public static void setOnHierarchyChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipGroup) self).passThroughListener;
        api.com.google.android.material.chip.ChipGroup$PassThroughHierarchyChangeListener.access$302(o0, arg1);
        return;
    }

    /** setSelectionRequired(Z)V */
    public static void setSelectionRequired(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipGroup) self).checkableGroup;
        ((api.com.google.android.material.internal.CheckableGroup) o0).setSelectionRequired(arg1);
        return;
    }

    /** setShowDividerHorizontal(I)V */
    public static void setShowDividerHorizontal(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.";
        ((api.java.lang.UnsupportedOperationException) oA1).$init(o0);
        throw (Throwable) oA1;
    }

    /** setShowDividerVertical(I)V */
    public static void setShowDividerVertical(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.";
        ((api.java.lang.UnsupportedOperationException) oA1).$init(o0);
        throw (Throwable) oA1;
    }

    /** setSingleLine(I)V */
    public static void setSingleLine(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getBoolean(arg1);
        ((api.com.google.android.material.chip.ChipGroup) self).setSingleLine(arg1);
        return;
    }

    /** setSingleLine(Z)V */
    public static void setSingleLine$2(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.FlowLayout) self).$parent$setSingleLine(arg1);
        return;
    }

    /** setSingleSelection(I)V */
    public static void setSingleSelection(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getBoolean(arg1);
        ((api.com.google.android.material.chip.ChipGroup) self).setSingleSelection(arg1);
        return;
    }

    /** setSingleSelection(Z)V */
    public static void setSingleSelection$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipGroup) self).checkableGroup;
        ((api.com.google.android.material.internal.CheckableGroup) o0).setSingleSelection(arg1);
        return;
    }
}
