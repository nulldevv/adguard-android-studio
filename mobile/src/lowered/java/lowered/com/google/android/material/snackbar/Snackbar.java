package lowered.com.google.android.material.snackbar;

/** com.google.android.material.snackbar.Snackbar */
public final class Snackbar {
    /** [I */
    public static int[] SNACKBAR_BUTTON_STYLE_ATTR;
    /** [I */
    public static int[] SNACKBAR_CONTENT_STYLE_ATTRS;
    /** Landroid/view/accessibility/AccessibilityManager; */
    public Object accessibilityManager;
    /** Lcom/google/android/material/snackbar/BaseTransientBottomBar$BaseCallback; */
    public Object callback;
    public boolean hasAction;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = api.com.google.android.material.R$attr.snackbarButtonStyle;
        o1 = new int[] {i0};
        api.com.google.android.material.snackbar.Snackbar.SNACKBAR_BUTTON_STYLE_ATTR = o1;
        i1 = api.com.google.android.material.R$attr.snackbarTextViewStyle;
        o0 = new int[] {i0, i1};
        api.com.google.android.material.snackbar.Snackbar.SNACKBAR_CONTENT_STYLE_ATTRS = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/View;Lcom/google/android/material/snackbar/ContentViewCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).$init(arg1, arg2, arg3, arg4);
        arg1 = ((api.android.view.View) arg2).getContext();
        arg2 = "accessibility";
        arg1 = ((api.android.content.Context) arg1).getSystemService(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.android.view.accessibility.AccessibilityManager.class);
        ((api.com.google.android.material.snackbar.Snackbar) self).accessibilityManager = arg1;
        return;
    }

    /** a(Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View$OnClickListener;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.snackbar.Snackbar) arg1).lambda$setAction$0(arg2, arg3);
        return;
    }

    /** findSuitableParent(Landroid/view/View;)Landroid/view/ViewGroup; */
    public static Object findSuitableParent(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                case 1:
                    i2 = (arg1 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    return arg1;
                case 3:
                    i2 = (arg1 instanceof api.android.widget.FrameLayout ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    i1 = ((api.android.view.View) arg1).getId();
                    i2 = 0x1020002;
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    return arg1;
                case 6:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                case 7:
                    if (arg1 == null) { block = 11; continue; }
                case 8:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    i2 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    block = 11; continue;
                case 10:
                    arg1 = o0;
                case 11:
                    if (arg1 != null) { block = 1; continue; }
                case 12:
                    return o1;
            }
        }
    }

    /** getActionView()Landroid/widget/Button; */
    public static Object getActionView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.Snackbar) self).getContentLayout();
        o0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) o0).getActionView();
        return o0;
    }

    /** getContentLayout()Lcom/google/android/material/snackbar/SnackbarContentLayout; */
    public static Object getContentLayout(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
        i1 = 0;
        o1 = null;
        o0 = ((api.android.view.ViewGroup) o0).getChildAt(i1);
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.snackbar.SnackbarContentLayout.class);
        return o0;
    }

    /** getMessageView()Landroid/widget/TextView; */
    public static Object getMessageView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.Snackbar) self).getContentLayout();
        o0 = ((api.com.google.android.material.snackbar.SnackbarContentLayout) o0).getMessageView();
        return o0;
    }

    /** hasSnackbarButtonStyleAttr(Landroid/content/Context;)Z */
    public static int hasSnackbarButtonStyleAttr(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.snackbar.Snackbar.SNACKBAR_BUTTON_STYLE_ATTR;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(o0);
                    i0 = 0;
                    o0 = null;
                    i1 = -1;
                    i2 = ((api.android.content.res.TypedArray) arg1).getResourceId(i0, i1);
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    if (i2 == i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    return i0;
            }
        }
    }

    /** hasSnackbarContentStyleAttrs(Landroid/content/Context;)Z */
    public static int hasSnackbarContentStyleAttrs(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.snackbar.Snackbar.SNACKBAR_CONTENT_STYLE_ATTRS;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(o0);
                    i0 = 0;
                    o0 = null;
                    i1 = -1;
                    i2 = ((api.android.content.res.TypedArray) arg1).getResourceId(i0, i1);
                    i3 = 1;
                    i4 = ((api.android.content.res.TypedArray) arg1).getResourceId(i3, i1);
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    if (i2 == i1) { block = 3; continue; }
                case 1:
                    if (i4 == i1) { block = 3; continue; }
                case 2:
                    i0 = i3;
                case 3:
                    return i0;
            }
        }
    }

    /** lambda$setAction$0(Landroid/view/View$OnClickListener;Landroid/view/View;)V */
    public static void lambda$setAction$0(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.android.view.View$OnClickListener) arg1).onClick(arg2);
        iA1 = 1;
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).dispatchDismiss(iA1);
        return;
    }

    /** make(Landroid/content/Context;Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object make(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        arg1 = api.com.google.android.material.snackbar.Snackbar.makeInternal(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** make(Landroid/view/View;II)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object make$2(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) arg1).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getText(arg2);
        arg1 = api.com.google.android.material.snackbar.Snackbar.make(arg1, oA1, arg3);
        return arg1;
    }

    /** make(Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object make$3(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.android.material.snackbar.Snackbar.makeInternal(o0, arg1, arg2, arg3);
        return arg1;
    }

    /** makeInternal(Landroid/content/Context;Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object makeInternal(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.com.google.android.material.snackbar.Snackbar.findSuitableParent(arg2);
                    if (arg2 == null) { block = 7; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.view.View) arg2).getContext();
                case 3:
                    o0 = api.android.view.LayoutInflater.from(arg1);
                    i1 = api.com.google.android.material.snackbar.Snackbar.hasSnackbarContentStyleAttrs(arg1);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = api.com.google.android.material.R$layout.mtrl_layout_snackbar_include;
                    block = 6; continue;
                case 5:
                    i1 = api.com.google.android.material.R$layout.design_layout_snackbar_include;
                case 6:
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, arg2, i2);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.snackbar.SnackbarContentLayout.class);
                    o1 = api.com.google.android.material.snackbar.Snackbar.$allocate();
                    ((api.com.google.android.material.snackbar.Snackbar) o1).$init(arg1, arg2, o0, o0);
                    ((api.com.google.android.material.snackbar.Snackbar) o1).setText(arg3);
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) o1).setDuration(arg4);
                    return o1;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "No suitable parent found from the given view. Please provide a valid view.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).$parent$dismiss();
        return;
    }

    /** getDuration()I */
    public static int getDuration(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).$parent$getDuration();
                    i1 = -2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = 29;
                    if (i2 < i3) { block = 7; continue; }
                case 3:
                    i1 = ((api.com.google.android.material.snackbar.Snackbar) self).hasAction;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 4;
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    o2 = ((api.com.google.android.material.snackbar.Snackbar) self).accessibilityManager;
                    i1 = i1 | 3;
                    i0 = api.com.google.android.material.snackbar.a.a(o2, i0, i1);
                    return i0;
                case 7:
                    i2 = ((api.com.google.android.material.snackbar.Snackbar) self).hasAction;
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    o2 = ((api.com.google.android.material.snackbar.Snackbar) self).accessibilityManager;
                    i2 = ((api.android.view.accessibility.AccessibilityManager) o2).isTouchExplorationEnabled();
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    i0 = i1;
                case 10:
                    return i0;
            }
        }
    }

    /** isShown()Z */
    public static int isShown(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).$parent$isShown();
        return i0;
    }

    /** setAction(ILandroid/view/View$OnClickListener;)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object setAction(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).getContext();
        oA1 = ((api.android.content.Context) o0).getText(arg1);
        oA1 = ((api.com.google.android.material.snackbar.Snackbar) self).setAction(oA1, arg2);
        return oA1;
    }

    /** setAction(Ljava/lang/CharSequence;Landroid/view/View$OnClickListener;)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object setAction$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.Snackbar) self).getActionView();
                    i1 = api.android.text.TextUtils.isEmpty(arg1);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 1;
                    ((api.com.google.android.material.snackbar.Snackbar) self).hasAction = i1;
                    ((api.android.view.View) o0).setVisibility(i2);
                    ((api.android.widget.TextView) o0).setText(arg1);
                    arg1 = api.com.google.android.material.snackbar.b.$allocate();
                    ((api.com.google.android.material.snackbar.b) arg1).$init(self, arg2);
                    ((api.android.view.View) o0).setOnClickListener(arg1);
                    block = 5; continue;
                case 4:
                    iA1 = 8;
                    ((api.android.view.View) o0).setVisibility(iA1);
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.view.View) o0).setOnClickListener(arg1);
                    ((api.com.google.android.material.snackbar.Snackbar) self).hasAction = i2;
                case 5:
                    return self;
            }
        }
    }

    /** setActionTextColor(I)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object setActionTextColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.Snackbar) self).getActionView();
        ((api.android.widget.TextView) o0).setTextColor(arg1);
        return self;
    }

    /** setActionTextColor(Landroid/content/res/ColorStateList;)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object setActionTextColor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.Snackbar) self).getActionView();
        ((api.android.widget.TextView) o0).setTextColor(arg1);
        return self;
    }

    /** setBackgroundTint(I)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object setBackgroundTint(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        oA1 = ((api.com.google.android.material.snackbar.Snackbar) self).setBackgroundTintList(oA1);
        return oA1;
    }

    /** setBackgroundTintList(Landroid/content/res/ColorStateList;)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object setBackgroundTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) o0).setBackgroundTintList(arg1);
        return self;
    }

    /** setBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object setBackgroundTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).view;
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) o0).setBackgroundTintMode(arg1);
        return self;
    }

    /** setCallback(Lcom/google/android/material/snackbar/Snackbar$Callback;)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object setCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.Snackbar) self).callback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).removeCallback(o0);
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).addCallback(arg1);
                case 4:
                    ((api.com.google.android.material.snackbar.Snackbar) self).callback = arg1;
                    return self;
            }
        }
    }

    /** setMaxInlineActionWidth(I)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object setMaxInlineActionWidth(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.Snackbar) self).getContentLayout();
        ((api.com.google.android.material.snackbar.SnackbarContentLayout) o0).setMaxInlineActionWidth(arg1);
        return self;
    }

    /** setText(I)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object setText(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).getContext();
        oA1 = ((api.android.content.Context) o0).getText(arg1);
        oA1 = ((api.com.google.android.material.snackbar.Snackbar) self).setText(oA1);
        return oA1;
    }

    /** setText(Ljava/lang/CharSequence;)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object setText$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.Snackbar) self).getMessageView();
        ((api.android.widget.TextView) o0).setText(arg1);
        return self;
    }

    /** setTextColor(I)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object setTextColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.Snackbar) self).getMessageView();
        ((api.android.widget.TextView) o0).setTextColor(arg1);
        return self;
    }

    /** setTextColor(Landroid/content/res/ColorStateList;)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object setTextColor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.Snackbar) self).getMessageView();
        ((api.android.widget.TextView) o0).setTextColor(arg1);
        return self;
    }

    /** setTextMaxLines(I)Lcom/google/android/material/snackbar/Snackbar; */
    public static Object setTextMaxLines(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.snackbar.Snackbar) self).getMessageView();
        ((api.android.widget.TextView) o0).setMaxLines(arg1);
        return self;
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) self).$parent$show();
        return;
    }
}
