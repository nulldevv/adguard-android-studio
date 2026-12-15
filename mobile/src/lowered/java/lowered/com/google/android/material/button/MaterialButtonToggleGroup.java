package lowered.com.google.android.material.button;

/** MaterialButtonToggleGroup.java (com.google.android.material.button.MaterialButtonToggleGroup) */
public final class MaterialButtonToggleGroup {
    public static final int DEF_STYLE_RES = 0;
    public static final String LOG_TAG = "MButtonToggleGroup";
    /** Ljava/util/Set; */
    public Object checkedIds;
    /** [Ljava/lang/Integer; */
    public Object[] childOrder;
    /** Ljava/util/Comparator; */
    public Object childOrderComparator;
    public int defaultCheckId;
    /** Ljava/util/LinkedHashSet; */
    public Object onButtonCheckedListeners;
    /** Ljava/util/List; */
    public Object originalCornerData;
    /** Lcom/google/android/material/button/MaterialButtonToggleGroup$PressedStateTracker; */
    public Object pressedStateTracker;
    public boolean selectionRequired;
    public boolean singleSelection;
    public boolean skipCheckedStateTracker;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_MaterialButtonToggleGroup;
        api.com.google.android.material.button.MaterialButtonToggleGroup.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.materialButtonToggleGroupStyle;
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, iA1 = 0;
        i4 = api.com.google.android.material.button.MaterialButtonToggleGroup.DEF_STYLE_RES;
        arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i4);
        ((api.android.widget.LinearLayout) self).$init(arg1, arg2, arg3);
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).originalCornerData = arg1;
        arg1 = api.com.google.android.material.button.MaterialButtonToggleGroup$PressedStateTracker.$allocate();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.button.MaterialButtonToggleGroup$PressedStateTracker) arg1).$init(self, o0);
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).pressedStateTracker = arg1;
        arg1 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) arg1).$init();
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).onButtonCheckedListeners = arg1;
        arg1 = api.com.google.android.material.button.MaterialButtonToggleGroup$1.$allocate();
        ((api.com.google.android.material.button.MaterialButtonToggleGroup$1) arg1).$init(self);
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).childOrderComparator = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).skipCheckedStateTracker = iA1;
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).checkedIds = o0;
        o0 = ((api.android.view.View) self).getContext();
        o2 = api.com.google.android.material.R$styleable.MaterialButtonToggleGroup;
        o5 = new int[iA1];
        o1 = arg2;
        i3 = arg3;
        arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
        arg3 = api.com.google.android.material.R$styleable.MaterialButtonToggleGroup_singleSelection;
        arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, iA1);
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).setSingleSelection(arg3);
        arg3 = api.com.google.android.material.R$styleable.MaterialButtonToggleGroup_checkedButton;
        i0 = -1;
        arg3 = ((api.android.content.res.TypedArray) arg2).getResourceId(arg3, i0);
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).defaultCheckId = arg3;
        arg3 = api.com.google.android.material.R$styleable.MaterialButtonToggleGroup_selectionRequired;
        iA1 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, iA1);
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).selectionRequired = iA1;
        iA1 = 1;
        ((api.android.view.ViewGroup) self).setChildrenDrawingOrderEnabled(iA1);
        arg3 = api.com.google.android.material.R$styleable.MaterialButtonToggleGroup_android_enabled;
        arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, iA1);
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).setEnabled(arg3);
        ((api.android.content.res.TypedArray) arg2).recycle();
        api.androidx.core.view.ViewCompat.setImportantForAccessibility(self, iA1);
        return;
    }

    /** access$100(Lcom/google/android/material/button/MaterialButtonToggleGroup;Landroid/view/View;)I */
    public static int access$100(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) arg1).getIndexWithinVisibleButtons(arg2);
        return iA0;
    }

    /** adjustChildMarginsAndUpdateLayout()V */
    public static void adjustChildMarginsAndUpdateLayout(Object self) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).getFirstVisibleChildIndex();
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = i0 + 1;
                case 3:
                    i2 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i1 >= i2) { block = 8; continue; }
                case 4:
                    o2 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).getChildButton(i1);
                    i3 = i1 + -1;
                    o3 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).getChildButton(i3);
                    i4 = ((api.com.google.android.material.button.MaterialButton) o2).getStrokeWidth();
                    i3 = ((api.com.google.android.material.button.MaterialButton) o3).getStrokeWidth();
                    i3 = api.java.lang.Math.min(i4, i3);
                    o4 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).buildLayoutParams(o2);
                    i5 = ((api.android.widget.LinearLayout) self).getOrientation();
                    i6 = 0;
                    o6 = null;
                    if (i5 != 0) { block = 6; continue; }
                case 5:
                    api.androidx.core.view.MarginLayoutParamsCompat.setMarginEnd(o4, i6);
                    i3 = -i3;
                    api.androidx.core.view.MarginLayoutParamsCompat.setMarginStart(o4, i3);
                    ((api.android.widget.LinearLayout$LayoutParams) o4).topMargin = i6;
                    block = 7; continue;
                case 6:
                    ((api.android.widget.LinearLayout$LayoutParams) o4).bottomMargin = i6;
                    i3 = -i3;
                    ((api.android.widget.LinearLayout$LayoutParams) o4).topMargin = i3;
                    api.androidx.core.view.MarginLayoutParamsCompat.setMarginStart(o4, i6);
                case 7:
                    ((api.android.view.View) o2).setLayoutParams(o4);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 8:
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).resetChildMargins(i0);
                    return;
            }
        }
    }

    /** buildLayoutParams(Landroid/view/View;)Landroid/widget/LinearLayout$LayoutParams; */
    public static Object buildLayoutParams(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    i0 = (arg1 instanceof api.android.widget.LinearLayout$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.LinearLayout$LayoutParams.class);
                    return arg1;
                case 2:
                    o0 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    i1 = ((api.android.view.ViewGroup$LayoutParams) arg1).width;
                    iA1 = ((api.android.view.ViewGroup$LayoutParams) arg1).height;
                    ((api.android.widget.LinearLayout$LayoutParams) o0).$init(i1, iA1);
                    return o0;
            }
        }
    }

    /** checkInternal(IZ)V */
    public static void checkInternal(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "Button ID is not valid: ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = "MButtonToggleGroup";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA2, oA1);
                    return;
                case 2:
                    o0 = api.java.util.HashSet.$allocate();
                    o1 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).checkedIds;
                    ((api.java.util.HashSet) o0).$init(o1);
                    if (arg2 == 0) { block = 8; continue; }
                case 3:
                    o1 = api.java.lang.Integer.valueOf(arg1);
                    i1 = ((api.java.util.Set) o0).contains(o1);
                    if (i1 != 0) { block = 8; continue; }
                case 4:
                    arg2 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).singleSelection;
                    if (arg2 == 0) { block = 7; continue; }
                case 5:
                    arg2 = ((api.java.util.Set) o0).isEmpty();
                    if (arg2 != 0) { block = 7; continue; }
                case 6:
                    ((api.java.util.Set) o0).clear();
                case 7:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.java.util.Set) o0).add(oA1);
                    block = 13; continue;
                case 8:
                    if (arg2 != 0) { block = 14; continue; }
                case 9:
                    oA2 = api.java.lang.Integer.valueOf(arg1);
                    arg2 = ((api.java.util.Set) o0).contains(oA2);
                    if (arg2 == 0) { block = 14; continue; }
                case 10:
                    arg2 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).selectionRequired;
                    if (arg2 == 0) { block = 12; continue; }
                case 11:
                    arg2 = ((api.java.util.Set) o0).size();
                    i1 = 1;
                    if (arg2 <= i1) { block = 13; continue; }
                case 12:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.java.util.Set) o0).remove(oA1);
                case 13:
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).updateCheckedIds(o0);
                case 14:
                    return;
            }
        }
    }

    /** dispatchOnButtonChecked(IZ)V */
    public static void dispatchOnButtonChecked(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).onButtonCheckedListeners;
                    o0 = ((api.java.util.AbstractCollection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.button.MaterialButtonToggleGroup$OnButtonCheckedListener.class);
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup$OnButtonCheckedListener) o1).onButtonChecked(self, arg1, arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getChildButton(I)Lcom/google/android/material/button/MaterialButton; */
    public static Object getChildButton(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.button.MaterialButton.class);
        return oA1;
    }

    /** getFirstVisibleChildIndex()I */
    public static int getFirstVisibleChildIndex(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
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
                    i2 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).isChildVisible(i1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i0 = -1;
                    return i0;
            }
        }
    }

    /** getIndexWithinVisibleButtons(Landroid/view/View;)I */
    public static int getIndexWithinVisibleButtons(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.button.MaterialButton ? 1 : 0);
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
                    if (o3 != arg1) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    i3 = (o3 instanceof api.com.google.android.material.button.MaterialButton ? 1 : 0);
                    if (i3 == 0) { block = 9; continue; }
                case 7:
                    i3 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).isChildVisible(i0);
                    if (i3 == 0) { block = 9; continue; }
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

    /** getLastVisibleChildIndex()I */
    public static int getLastVisibleChildIndex(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    i1 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).isChildVisible(i0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    i0 = -1;
                    return i0;
            }
        }
    }

    /** getNewCornerData(III)Lcom/google/android/material/button/MaterialButtonToggleGroup$CornerData; */
    public static Object getNewCornerData(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).originalCornerData;
                    o0 = ((api.java.util.List) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.button.MaterialButtonToggleGroup$CornerData.class);
                    if (arg2 != arg3) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = ((api.android.widget.LinearLayout) self).getOrientation();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (arg1 != arg2) { block = 10; continue; }
                case 6:
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    oA1 = api.com.google.android.material.button.MaterialButtonToggleGroup$CornerData.start(o0, self);
                    block = 9; continue;
                case 8:
                    oA1 = api.com.google.android.material.button.MaterialButtonToggleGroup$CornerData.top(o0);
                case 9:
                    return oA1;
                case 10:
                    if (arg1 != arg3) { block = 15; continue; }
                case 11:
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    oA1 = api.com.google.android.material.button.MaterialButtonToggleGroup$CornerData.end(o0, self);
                    block = 14; continue;
                case 13:
                    oA1 = api.com.google.android.material.button.MaterialButtonToggleGroup$CornerData.bottom(o0);
                case 14:
                    return oA1;
                case 15:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getVisibleButtonCount()I */
    public static int getVisibleButtonCount(Object self) throws Throwable {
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
                    i2 = (o2 instanceof api.com.google.android.material.button.MaterialButton ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    i2 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).isChildVisible(i0);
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
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
                    arg1 = ((api.android.view.View) oA1).getVisibility();
                    i0 = 8;
                    if (arg1 == i0) { block = 2; continue; }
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

    /** resetChildMargins(I)V */
    public static void resetChildMargins(Object self, int arg1) throws Throwable {
        Object o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = -1;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    oA1 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).getChildButton(arg1);
                    oA1 = ((api.android.view.View) oA1).getLayoutParams();
                    oA1 = bridge.Runtime.cast(oA1, api.android.widget.LinearLayout$LayoutParams.class);
                    i0 = ((api.android.widget.LinearLayout) self).getOrientation();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    ((api.android.widget.LinearLayout$LayoutParams) oA1).topMargin = i2;
                    ((api.android.widget.LinearLayout$LayoutParams) oA1).bottomMargin = i2;
                    return;
                case 5:
                    api.androidx.core.view.MarginLayoutParamsCompat.setMarginEnd(oA1, i2);
                    api.androidx.core.view.MarginLayoutParamsCompat.setMarginStart(oA1, i2);
                    ((api.android.widget.LinearLayout$LayoutParams) oA1).leftMargin = i2;
                    ((api.android.widget.LinearLayout$LayoutParams) oA1).rightMargin = i2;
                case 6:
                    return;
            }
        }
    }

    /** setCheckedStateForView(IZ)V */
    public static void setCheckedStateForView(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.android.view.View) self).findViewById(arg1);
                    i0 = (oA1 instanceof api.com.google.android.material.button.MaterialButton ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).skipCheckedStateTracker = i0;
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.button.MaterialButton.class);
                    ((api.com.google.android.material.button.MaterialButton) oA1).setChecked(arg2);
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).skipCheckedStateTracker = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setGeneratedIdIfNeeded(Lcom/google/android/material/button/MaterialButton;)V */
    public static void setGeneratedIdIfNeeded(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getId();
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.core.view.ViewCompat.generateViewId();
                    ((api.android.view.View) arg1).setId(i0);
                case 2:
                    return;
            }
        }
    }

    /** setupButtonChild(Lcom/google/android/material/button/MaterialButton;)V */
    public static void setupButtonChild(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        i0 = 1;
        ((api.android.widget.TextView) arg1).setMaxLines(i0);
        o1 = api.android.text.TextUtils$TruncateAt.END;
        ((api.android.widget.TextView) arg1).setEllipsize(o1);
        ((api.com.google.android.material.button.MaterialButton) arg1).setCheckable(i0);
        o1 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).pressedStateTracker;
        ((api.com.google.android.material.button.MaterialButton) arg1).setOnPressedChangeListenerInternal(o1);
        ((api.com.google.android.material.button.MaterialButton) arg1).setShouldDrawSurfaceColorStroke(i0);
        return;
    }

    /** updateBuilderWithCornerData(Lcom/google/android/material/shape/ShapeAppearanceModel$Builder;Lcom/google/android/material/button/MaterialButtonToggleGroup$CornerData;)V */
    public static void updateBuilderWithCornerData(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                    ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).setAllCornerSizes(Float.intBitsToFloat(iA1));
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup$CornerData) arg2).topLeft;
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).setTopLeftCornerSize(o0);
                    o0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup$CornerData) arg2).bottomLeft;
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).setBottomLeftCornerSize(o0);
                    o0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup$CornerData) arg2).topRight;
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).setTopRightCornerSize(o0);
                    arg2 = ((api.com.google.android.material.button.MaterialButtonToggleGroup$CornerData) arg2).bottomRight;
                    ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).setBottomRightCornerSize(arg2);
                    return;
            }
        }
    }

    /** updateCheckedIds(Ljava/util/Set;)V */
    public static void updateCheckedIds(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).checkedIds;
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init(arg1);
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).checkedIds = o1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).getChildButton(i1);
                    i2 = ((api.android.view.View) o2).getId();
                    o3 = api.java.lang.Integer.valueOf(i2);
                    i3 = ((api.java.util.Set) arg1).contains(o3);
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).setCheckedStateForView(i2, i3);
                    o3 = api.java.lang.Integer.valueOf(i2);
                    i3 = ((api.java.util.Set) o0).contains(o3);
                    o4 = api.java.lang.Integer.valueOf(i2);
                    i4 = ((api.java.util.Set) arg1).contains(o4);
                    if (i3 == i4) { block = 4; continue; }
                case 3:
                    o3 = api.java.lang.Integer.valueOf(i2);
                    i3 = ((api.java.util.Set) arg1).contains(o3);
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).dispatchOnButtonChecked(i2, i3);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** updateChildOrder()V */
    public static void updateChildOrder(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.TreeMap.$allocate();
                    o1 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).childOrderComparator;
                    ((api.java.util.TreeMap) o0).$init$2(o1);
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 3; continue; }
                case 2:
                    o4 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).getChildButton(i3);
                    o5 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Map) o0).put(o4, o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.java.util.SortedMap) o0).values();
                    o1 = new api.java.lang.Integer[i2];
                    o0 = ((api.java.util.Collection) o0).toArray(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer[].class);
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).childOrder = o0;
                    return;
            }
        }
    }

    /** updateChildrenA11yClassName()V */
    public static void updateChildrenA11yClassName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 >= i1) { block = 7; continue; }
                case 2:
                    i1 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).singleSelection;
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = api.android.widget.RadioButton.class;
                case 4:
                    o1 = ((api.java.lang.Class) o1).getName();
                    block = 6; continue;
                case 5:
                    o1 = api.android.widget.ToggleButton.class;
                    block = 4; continue;
                case 6:
                    o2 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).getChildButton(i0);
                    ((api.com.google.android.material.button.MaterialButton) o2).setA11yClassName(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** addOnButtonCheckedListener(Lcom/google/android/material/button/MaterialButtonToggleGroup$OnButtonCheckedListener;)V */
    public static void addOnButtonCheckedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).onButtonCheckedListeners;
        ((api.java.util.AbstractCollection) o0).add(arg1);
        return;
    }

    /** addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V */
    public static void addView(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.button.MaterialButton ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = "MButtonToggleGroup";
                    oA2 = "Child views must be of type MaterialButton.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, oA2);
                    return;
                case 2:
                    ((api.android.view.ViewGroup) self).$parent$addView(arg1, arg2, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.button.MaterialButton.class);
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).setGeneratedIdIfNeeded(arg1);
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).setupButtonChild(arg1);
                    arg2 = ((api.android.view.View) arg1).getId();
                    iA3 = ((api.com.google.android.material.button.MaterialButton) arg1).isChecked();
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).checkInternal(arg2, iA3);
                    oA2 = ((api.com.google.android.material.button.MaterialButton) arg1).getShapeAppearanceModel();
                    arg3 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).originalCornerData;
                    o0 = api.com.google.android.material.button.MaterialButtonToggleGroup$CornerData.$allocate();
                    o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) oA2).getTopLeftCornerSize();
                    o2 = ((api.com.google.android.material.shape.ShapeAppearanceModel) oA2).getBottomLeftCornerSize();
                    o3 = ((api.com.google.android.material.shape.ShapeAppearanceModel) oA2).getTopRightCornerSize();
                    oA2 = ((api.com.google.android.material.shape.ShapeAppearanceModel) oA2).getBottomRightCornerSize();
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup$CornerData) o0).$init(o1, o2, o3, oA2);
                    ((api.java.util.List) arg3).add(o0);
                    arg2 = ((api.android.view.View) self).isEnabled();
                    ((api.android.view.View) arg1).setEnabled(arg2);
                    oA2 = api.com.google.android.material.button.MaterialButtonToggleGroup$2.$allocate();
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup$2) oA2).$init(self);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg1, oA2);
                    return;
            }
        }
    }

    /** check(I)V */
    public static void check(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).checkInternal(arg1, i0);
        return;
    }

    /** clearChecked()V */
    public static void clearChecked(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).updateCheckedIds(o0);
        return;
    }

    /** clearOnButtonCheckedListeners()V */
    public static void clearOnButtonCheckedListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).onButtonCheckedListeners;
        ((api.java.util.AbstractCollection) o0).clear();
        return;
    }

    /** dispatchDraw(Landroid/graphics/Canvas;)V */
    public static void dispatchDraw(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).updateChildOrder();
        ((api.android.view.View) self).$parent$dispatchDraw(arg1);
        return;
    }

    /** getCheckedButtonId()I */
    public static int getCheckedButtonId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).singleSelection;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).checkedIds;
                    i0 = ((api.java.util.Set) o0).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).checkedIds;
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

    /** getCheckedButtonIds()Ljava/util/List; */
    public static Object getCheckedButtonIds(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).getChildButton(i1);
                    i2 = ((api.android.view.View) o2).getId();
                    o3 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).checkedIds;
                    o4 = api.java.lang.Integer.valueOf(i2);
                    i3 = ((api.java.util.Set) o3).contains(o4);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.List) o0).add(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** getChildDrawingOrder(II)I */
    public static int getChildDrawingOrder(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).childOrder;
                    if (oA1 == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(oA1);
                    if (arg2 < i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = ((Object[]) oA1)[arg2];
                    arg1 = ((api.java.lang.Integer) oA1).intValue();
                    return arg1;
                case 4:
                    oA1 = "MButtonToggleGroup";
                    o0 = "Child order wasn\'t updated";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(oA1, o0);
                    return arg2;
            }
        }
    }

    /** isSelectionRequired()Z */
    public static int isSelectionRequired(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).selectionRequired;
        return i0;
    }

    /** isSingleSelection()Z */
    public static int isSingleSelection(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).singleSelection;
        return i0;
    }

    /** onButtonCheckedStateChanged(Lcom/google/android/material/button/MaterialButton;Z)V */
    public static void onButtonCheckedStateChanged(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).skipCheckedStateTracker;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA1 = ((api.android.view.View) arg1).getId();
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).checkInternal(iA1, arg2);
                    return;
            }
        }
    }

    /** onFinishInflate()V */
    public static void onFinishInflate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onFinishInflate();
                    i0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).defaultCheckId;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o0 = api.java.util.Collections.singleton(o0);
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).updateCheckedIds(o0);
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
                    i0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).getVisibleButtonCount();
                    i1 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).isSingleSelection();
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = 2;
                case 3:
                    i3 = 0;
                    o3 = null;
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat.obtain(i2, i0, i3, i1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setCollectionInfo(o0);
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).updateChildShapes();
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).adjustChildMarginsAndUpdateLayout();
        ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
        return;
    }

    /** onViewRemoved(Landroid/view/View;)V */
    public static void onViewRemoved(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$onViewRemoved(arg1);
                    i0 = (arg1 instanceof api.com.google.android.material.button.MaterialButton ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.button.MaterialButton.class);
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.button.MaterialButton) o0).setOnPressedChangeListenerInternal(o1);
                case 2:
                    iA1 = ((api.android.view.ViewGroup) self).indexOfChild(arg1);
                    if (iA1 < 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).originalCornerData;
                    ((api.java.util.List) o0).remove(iA1);
                case 4:
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).updateChildShapes();
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).adjustChildMarginsAndUpdateLayout();
                    return;
            }
        }
    }

    /** removeOnButtonCheckedListener(Lcom/google/android/material/button/MaterialButtonToggleGroup$OnButtonCheckedListener;)V */
    public static void removeOnButtonCheckedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).onButtonCheckedListeners;
        ((api.java.util.AbstractCollection) o0).remove(arg1);
        return;
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setEnabled(arg1);
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).getChildButton(i0);
                    ((api.android.view.View) o1).setEnabled(arg1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** setSelectionRequired(Z)V */
    public static void setSelectionRequired(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).selectionRequired = arg1;
        return;
    }

    /** setSingleSelection(I)V */
    public static void setSingleSelection(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getBoolean(arg1);
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).setSingleSelection(arg1);
        return;
    }

    /** setSingleSelection(Z)V */
    public static void setSingleSelection$2(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).singleSelection;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).singleSelection = arg1;
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).clearChecked();
                case 2:
                    ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).updateChildrenA11yClassName();
                    return;
            }
        }
    }

    /** uncheck(I)V */
    public static void uncheck(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).checkInternal(arg1, i0);
        return;
    }

    /** updateChildShapes()V */
    public static void updateChildShapes(Object self) throws Throwable {
        Object o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).getFirstVisibleChildIndex();
                    i2 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).getLastVisibleChildIndex();
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i0) { block = 6; continue; }
                case 2:
                    o4 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).getChildButton(i3);
                    i5 = ((api.android.view.View) o4).getVisibility();
                    i6 = 8;
                    if (i5 != i6) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o5 = ((api.com.google.android.material.button.MaterialButton) o4).getShapeAppearanceModel();
                    o5 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o5).toBuilder();
                    o6 = ((api.com.google.android.material.button.MaterialButtonToggleGroup) self).getNewCornerData(i3, i1, i2);
                    api.com.google.android.material.button.MaterialButtonToggleGroup.updateBuilderWithCornerData(o5, o6);
                    o5 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o5).build();
                    ((api.com.google.android.material.button.MaterialButton) o4).setShapeAppearanceModel(o5);
                case 5:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }
}
