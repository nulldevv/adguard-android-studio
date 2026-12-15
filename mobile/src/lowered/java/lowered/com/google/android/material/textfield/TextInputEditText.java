package lowered.com.google.android.material.textfield;

/** TextInputEditText.java (com.google.android.material.textfield.TextInputEditText) */
public final class TextInputEditText {
    /** Landroid/graphics/Rect; */
    public Object parentRect;
    public boolean textInputLayoutFocusedRectEnabled;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.textfield.TextInputEditText) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.editTextStyle;
        ((api.com.google.android.material.textfield.TextInputEditText) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i5 = 0, i6 = 0, iA2 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i0);
        ((api.androidx.appcompat.widget.AppCompatEditText) self).$init(o1, arg2, arg3);
        o1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o1).$init();
        ((api.com.google.android.material.textfield.TextInputEditText) self).parentRect = o1;
        o4 = api.com.google.android.material.R$styleable.TextInputEditText;
        i6 = api.com.google.android.material.R$style.Widget_Design_TextInputEditText;
        o7 = new int[i0];
        o2 = arg1;
        o3 = arg2;
        i5 = arg3;
        arg1 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o2, o3, o4, i5, i6, o7);
        iA2 = api.com.google.android.material.R$styleable.TextInputEditText_textInputLayoutFocusedRectEnabled;
        iA2 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, i0);
        ((api.com.google.android.material.textfield.TextInputEditText) self).setTextInputLayoutFocusedRectEnabled(iA2);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** getAccessibilityNodeInfoText(Lcom/google/android/material/textfield/TextInputLayout;)Ljava/lang/String; */
    public static Object getAccessibilityNodeInfoText(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).getText();
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) arg1).getHint();
                    i1 = api.android.text.TextUtils.isEmpty(o0);
                    i1 = i1 ^ 1;
                    i2 = api.android.text.TextUtils.isEmpty(arg1);
                    i2 = i2 ^ 1;
                    o3 = "";
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.CharSequence) arg1).$toString();
                    block = 3; continue;
                case 2:
                    arg1 = o3;
                case 3:
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o3 = ((api.java.lang.StringBuilder) o0).$toString();
                case 6:
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
                case 7:
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    return arg1;
                case 9:
                    return o3;
            }
        }
    }

    /** getHintFromLayout()Ljava/lang/CharSequence; */
    public static Object getHintFromLayout(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputEditText) self).getTextInputLayout();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).getHint();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getTextInputLayout()Lcom/google/android/material/textfield/TextInputLayout; */
    public static Object getTextInputLayout(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getParent();
                case 1:
                    i1 = (o0 instanceof api.android.view.View ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    i1 = (o0 instanceof api.com.google.android.material.textfield.TextInputLayout ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.textfield.TextInputLayout.class);
                    return o0;
                case 4:
                    o0 = ((api.android.view.ViewParent) o0).getParent();
                    block = 1; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** shouldUseTextInputLayoutFocusedRect(Lcom/google/android/material/textfield/TextInputLayout;)Z */
    public static int shouldUseTextInputLayoutFocusedRect(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.google.android.material.textfield.TextInputEditText) self).textInputLayoutFocusedRectEnabled;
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

    /** getFocusedRect(Landroid/graphics/Rect;)V */
    public static void getFocusedRect(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$getFocusedRect(arg1);
                    o0 = ((api.com.google.android.material.textfield.TextInputEditText) self).getTextInputLayout();
                    i1 = ((api.com.google.android.material.textfield.TextInputEditText) self).shouldUseTextInputLayoutFocusedRect(o0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.textfield.TextInputEditText) self).parentRect;
                    ((api.android.view.View) o0).getFocusedRect(o1);
                    o0 = ((api.com.google.android.material.textfield.TextInputEditText) self).parentRect;
                    i0 = ((api.android.graphics.Rect) o0).bottom;
                    ((api.android.graphics.Rect) arg1).bottom = i0;
                case 3:
                    return;
            }
        }
    }

    /** getGlobalVisibleRect(Landroid/graphics/Rect;Landroid/graphics/Point;)Z */
    public static int getGlobalVisibleRect(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputEditText) self).getTextInputLayout();
                    i1 = ((api.com.google.android.material.textfield.TextInputEditText) self).shouldUseTextInputLayoutFocusedRect(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.view.View) o0).getGlobalVisibleRect(arg1, arg2);
                    block = 3; continue;
                case 2:
                    iA1 = ((api.android.view.View) self).$parent$getGlobalVisibleRect(arg1, arg2);
                case 3:
                    return iA1;
            }
        }
    }

    /** getHint()Ljava/lang/CharSequence; */
    public static Object getHint(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputEditText) self).getTextInputLayout();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) o0).isProvidingHint();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).getHint();
                    return o0;
                case 3:
                    o0 = ((api.android.widget.TextView) self).$parent$getHint();
                    return o0;
            }
        }
    }

    /** isTextInputLayoutFocusedRectEnabled()Z */
    public static int isTextInputLayoutFocusedRectEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputEditText) self).textInputLayoutFocusedRectEnabled;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    o0 = ((api.com.google.android.material.textfield.TextInputEditText) self).getTextInputLayout();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).isProvidingHint();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.android.widget.TextView) self).$parent$getHint();
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    i0 = api.com.google.android.material.internal.ManufacturerUtils.isMeizuDevice();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = "";
                    ((api.android.widget.TextView) self).setHint(o0);
                case 5:
                    return;
            }
        }
    }

    /** onCreateInputConnection(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection; */
    public static Object onCreateInputConnection(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).$parent$onCreateInputConnection(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.android.view.inputmethod.EditorInfo) arg1).hintText;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.textfield.TextInputEditText) self).getHintFromLayout();
                    ((api.android.view.inputmethod.EditorInfo) arg1).hintText = o1;
                case 3:
                    return o0;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
        ((api.com.google.android.material.textfield.TextInputEditText) self).getTextInputLayout();
        return;
    }

    /** requestRectangleOnScreen(Landroid/graphics/Rect;)Z */
    public static int requestRectangleOnScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputEditText) self).getTextInputLayout();
                    i1 = ((api.com.google.android.material.textfield.TextInputEditText) self).shouldUseTextInputLayoutFocusedRect(o0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.android.view.View) o0).getHeight();
                    i1 = ((api.android.view.View) self).getHeight();
                    i0 = i0 - i1;
                    o1 = ((api.com.google.android.material.textfield.TextInputEditText) self).parentRect;
                    i2 = ((api.android.graphics.Rect) arg1).left;
                    i3 = ((api.android.graphics.Rect) arg1).top;
                    i4 = ((api.android.graphics.Rect) arg1).right;
                    iA1 = ((api.android.graphics.Rect) arg1).bottom;
                    iA1 = iA1 + i0;
                    ((api.android.graphics.Rect) o1).set(i2, i3, i4, iA1);
                    arg1 = ((api.com.google.android.material.textfield.TextInputEditText) self).parentRect;
                    iA1 = ((api.android.view.View) self).$parent$requestRectangleOnScreen(arg1);
                    return iA1;
                case 3:
                    iA1 = ((api.android.view.View) self).$parent$requestRectangleOnScreen(arg1);
                    return iA1;
            }
        }
    }

    /** setTextInputLayoutFocusedRectEnabled(Z)V */
    public static void setTextInputLayoutFocusedRectEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.textfield.TextInputEditText) self).textInputLayoutFocusedRectEnabled = arg1;
        return;
    }
}
