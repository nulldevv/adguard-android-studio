package lowered.com.google.android.material.internal;

/** ViewUtils.java (com.google.android.material.internal.ViewUtils) */
public final class ViewUtils {
    public static final int EDGE_TO_EDGE_FLAGS = 768;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** addOnGlobalLayoutListener(Landroid/view/View;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V */
    public static void addOnGlobalLayoutListener(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg1).getViewTreeObserver();
                    ((api.android.view.ViewTreeObserver) arg1).addOnGlobalLayoutListener(arg2);
                case 2:
                    return;
            }
        }
    }

    /** calculateRectFromBounds(Landroid/view/View;)Landroid/graphics/Rect; */
    public static Object calculateRectFromBounds(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.android.material.internal.ViewUtils.calculateRectFromBounds(arg1, i0);
        return arg1;
    }

    /** calculateRectFromBounds(Landroid/view/View;I)Landroid/graphics/Rect; */
    public static Object calculateRectFromBounds$2(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        o0 = api.android.graphics.Rect.$allocate();
        i1 = ((api.android.view.View) arg1).getLeft();
        i2 = ((api.android.view.View) arg1).getTop();
        i2 = i2 + arg2;
        i3 = ((api.android.view.View) arg1).getRight();
        iA0 = ((api.android.view.View) arg1).getBottom();
        iA0 = iA0 + arg2;
        ((api.android.graphics.Rect) o0).$init(i1, i2, i3, iA0);
        return o0;
    }

    /** doOnApplyWindowInsets(Landroid/view/View;Landroid/util/AttributeSet;II)V */
    public static void doOnApplyWindowInsets(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.com.google.android.material.internal.ViewUtils.doOnApplyWindowInsets(arg1, arg2, arg3, arg4, o0);
        return;
    }

    /** doOnApplyWindowInsets(Landroid/view/View;Landroid/util/AttributeSet;IILcom/google/android/material/internal/ViewUtils$OnApplyWindowInsetsListener;)V */
    public static void doOnApplyWindowInsets$2(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.android.view.View) arg1).getContext();
        o1 = api.com.google.android.material.R$styleable.Insets;
        arg2 = ((api.android.content.Context) o0).obtainStyledAttributes(arg2, o1, arg3, arg4);
        arg3 = api.com.google.android.material.R$styleable.Insets_paddingBottomSystemWindowInsets;
        arg4 = 0;
        oA3 = null;
        arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, arg4);
        i0 = api.com.google.android.material.R$styleable.Insets_paddingLeftSystemWindowInsets;
        i0 = ((api.android.content.res.TypedArray) arg2).getBoolean(i0, arg4);
        i1 = api.com.google.android.material.R$styleable.Insets_paddingRightSystemWindowInsets;
        arg4 = ((api.android.content.res.TypedArray) arg2).getBoolean(i1, arg4);
        ((api.android.content.res.TypedArray) arg2).recycle();
        arg2 = api.com.google.android.material.internal.ViewUtils$2.$allocate();
        ((api.com.google.android.material.internal.ViewUtils$2) arg2).$init(arg3, i0, arg4, arg5);
        api.com.google.android.material.internal.ViewUtils.doOnApplyWindowInsets(arg1, arg2);
        return;
    }

    /** doOnApplyWindowInsets(Landroid/view/View;Lcom/google/android/material/internal/ViewUtils$OnApplyWindowInsetsListener;)V */
    public static void doOnApplyWindowInsets$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = api.com.google.android.material.internal.ViewUtils$RelativePadding.$allocate();
        i1 = api.androidx.core.view.ViewCompat.getPaddingStart(arg1);
        i2 = ((api.android.view.View) arg1).getPaddingTop();
        i3 = api.androidx.core.view.ViewCompat.getPaddingEnd(arg1);
        i4 = ((api.android.view.View) arg1).getPaddingBottom();
        ((api.com.google.android.material.internal.ViewUtils$RelativePadding) o0).$init(i1, i2, i3, i4);
        o1 = api.com.google.android.material.internal.ViewUtils$3.$allocate();
        ((api.com.google.android.material.internal.ViewUtils$3) o1).$init(arg2, o0);
        api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(arg1, o1);
        api.com.google.android.material.internal.ViewUtils.requestApplyInsetsWhenAttached(arg1);
        return;
    }

    /** dpToPx(Landroid/content/Context;I)F */
    public static float dpToPx(Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        arg1 = ((api.android.content.Context) arg1).getResources();
        arg2 = Float.floatToRawIntBits((float) arg2);
        arg1 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
        i0 = 1;
        iA0 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(i0, Float.intBitsToFloat(arg2), arg1));
        return Float.intBitsToFloat(iA0);
    }

    /** getBackgroundColor(Landroid/view/View;)Ljava/lang/Integer; */
    public static Object getBackgroundColor(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getBackground();
                    i0 = (o0 instanceof api.android.graphics.drawable.ColorDrawable ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg1).getBackground();
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.ColorDrawable.class);
                    iA0 = ((api.android.graphics.drawable.ColorDrawable) arg1).getColor();
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** getChildren(Landroid/view/View;)Ljava/util/List; */
    public static Object getChildren(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i1 = 0;
                    o1 = null;
                case 2:
                    i2 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i1 >= i2) { block = 4; continue; }
                case 3:
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    ((api.java.util.List) o0).add(o2);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** getContentView(Landroid/view/View;)Landroid/view/ViewGroup; */
    public static Object getContentView(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.android.view.View) arg1).getRootView();
                    i2 = 0x1020002;
                    o2 = ((api.android.view.View) o1).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    if (o1 == arg1) { block = 7; continue; }
                case 5:
                    iA0 = (o1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (iA0 == 0) { block = 7; continue; }
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    return o1;
                case 7:
                    return o0;
            }
        }
    }

    /** getContentViewOverlay(Landroid/view/View;)Lcom/google/android/material/internal/ViewOverlayImpl; */
    public static Object getContentViewOverlay(Object arg1) throws Throwable {
        arg1 = api.com.google.android.material.internal.ViewUtils.getContentView(arg1);
        arg1 = api.com.google.android.material.internal.ViewUtils.getOverlay(arg1);
        return arg1;
    }

    /** getInputMethodManager(Landroid/view/View;)Landroid/view/inputmethod/InputMethodManager; */
    public static Object getInputMethodManager(Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.android.view.View) arg1).getContext();
        o0 = api.android.view.inputmethod.InputMethodManager.class;
        arg1 = api.androidx.core.content.ContextCompat.getSystemService(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.view.inputmethod.InputMethodManager.class);
        return arg1;
    }

    /** getOverlay(Landroid/view/View;)Lcom/google/android/material/internal/ViewOverlayImpl; */
    public static Object getOverlay(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.com.google.android.material.internal.ViewOverlayApi18.$allocate();
                    ((api.com.google.android.material.internal.ViewOverlayApi18) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** getParentAbsoluteElevation(Landroid/view/View;)F */
    public static float getParentAbsoluteElevation(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    i1 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(o1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    arg1 = ((api.android.view.ViewParent) arg1).getParent();
                    block = 1; continue;
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** hideKeyboard(Landroid/view/View;)V */
    public static void hideKeyboard(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        api.com.google.android.material.internal.ViewUtils.hideKeyboard(arg1, i0);
        return;
    }

    /** hideKeyboard(Landroid/view/View;Z)V */
    public static void hideKeyboard$2(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    oA1 = api.androidx.core.view.ViewCompat.getWindowInsetsController(arg1);
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    iA0 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    ((api.androidx.core.view.WindowInsetsControllerCompat) oA1).hide(iA0);
                    return;
                case 3:
                    oA1 = api.com.google.android.material.internal.ViewUtils.getInputMethodManager(arg1);
                    if (oA1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.android.view.View) arg1).getWindowToken();
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.inputmethod.InputMethodManager) oA1).hideSoftInputFromWindow(arg1, i0);
                case 5:
                    return;
            }
        }
    }

    /** isLayoutRtl(Landroid/view/View;)Z */
    public static int isLayoutRtl(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = api.androidx.core.view.ViewCompat.getLayoutDirection(arg1);
                    i0 = 1;
                    if (iA0 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** parseTintMode(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode; */
    public static Object parseTintMode(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    if (arg1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 5;
                    if (arg1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 9;
                    if (arg1 == i0) { block = 8; continue; }
                case 3:
                    switch (arg1) {
                        case 14: block = 7; continue;
                        case 15: block = 6; continue;
                        case 16: block = 5; continue;
                    }
                case 4:
                    return arg2;
                case 5:
                    oA0 = api.android.graphics.PorterDuff$Mode.ADD;
                    return oA0;
                case 6:
                    oA0 = api.android.graphics.PorterDuff$Mode.SCREEN;
                    return oA0;
                case 7:
                    oA0 = api.android.graphics.PorterDuff$Mode.MULTIPLY;
                    return oA0;
                case 8:
                    oA0 = api.android.graphics.PorterDuff$Mode.SRC_ATOP;
                    return oA0;
                case 9:
                    oA0 = api.android.graphics.PorterDuff$Mode.SRC_IN;
                    return oA0;
                case 10:
                    oA0 = api.android.graphics.PorterDuff$Mode.SRC_OVER;
                    return oA0;
            }
        }
    }

    /** removeOnGlobalLayoutListener(Landroid/view/View;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V */
    public static void removeOnGlobalLayoutListener(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg1).getViewTreeObserver();
                    api.com.google.android.material.internal.ViewUtils.removeOnGlobalLayoutListener(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V */
    public static void removeOnGlobalLayoutListener$2(Object arg1, Object arg2) throws Throwable {
        ((api.android.view.ViewTreeObserver) arg1).removeOnGlobalLayoutListener(arg2);
        return;
    }

    /** requestApplyInsetsWhenAttached(Landroid/view/View;)V */
    public static void requestApplyInsetsWhenAttached(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.isAttachedToWindow(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.androidx.core.view.ViewCompat.requestApplyInsets(arg1);
                    block = 3; continue;
                case 2:
                    o0 = api.com.google.android.material.internal.ViewUtils$4.$allocate();
                    ((api.com.google.android.material.internal.ViewUtils$4) o0).$init();
                    ((api.android.view.View) arg1).addOnAttachStateChangeListener(o0);
                case 3:
                    return;
            }
        }
    }

    /** requestFocusAndShowKeyboard(Landroid/view/View;)V */
    public static void requestFocusAndShowKeyboard(Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) arg1).requestFocus();
        o0 = api.com.google.android.material.internal.ViewUtils$1.$allocate();
        ((api.com.google.android.material.internal.ViewUtils$1) o0).$init(arg1);
        ((api.android.view.View) arg1).post(o0);
        return;
    }

    /** setBoundsFromRect(Landroid/view/View;Landroid/graphics/Rect;)V */
    public static void setBoundsFromRect(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.android.graphics.Rect) arg2).left;
        ((api.android.view.View) arg1).setLeft(i0);
        i0 = ((api.android.graphics.Rect) arg2).top;
        ((api.android.view.View) arg1).setTop(i0);
        i0 = ((api.android.graphics.Rect) arg2).right;
        ((api.android.view.View) arg1).setRight(i0);
        iA1 = ((api.android.graphics.Rect) arg2).bottom;
        ((api.android.view.View) arg1).setBottom(iA1);
        return;
    }

    /** showKeyboard(Landroid/view/View;)V */
    public static void showKeyboard(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        api.com.google.android.material.internal.ViewUtils.showKeyboard(arg1, i0);
        return;
    }

    /** showKeyboard(Landroid/view/View;Z)V */
    public static void showKeyboard$2(Object arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    oA1 = api.androidx.core.view.ViewCompat.getWindowInsetsController(arg1);
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    iA0 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    ((api.androidx.core.view.WindowInsetsControllerCompat) oA1).show(iA0);
                    return;
                case 3:
                    oA1 = api.com.google.android.material.internal.ViewUtils.getInputMethodManager(arg1);
                    i0 = 1;
                    ((api.android.view.inputmethod.InputMethodManager) oA1).showSoftInput(arg1, i0);
                    return;
            }
        }
    }
}
