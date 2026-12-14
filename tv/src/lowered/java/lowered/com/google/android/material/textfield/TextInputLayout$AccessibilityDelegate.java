package lowered.com.google.android.material.textfield;

/** com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate */
public final class TextInputLayout$AccessibilityDelegate {
    /** Lcom/google/android/material/textfield/TextInputLayout; */
    public Object layout;

    /** <init>(Lcom/google/android/material/textfield/TextInputLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        ((api.com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate) self).layout = arg1;
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate) self).layout;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).getEditText();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.EditText) o0).getText();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate) self).layout;
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) o1).getHint();
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate) self).layout;
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) o2).getError();
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate) self).layout;
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) o3).getPlaceholderText();
                    o4 = ((api.com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate) self).layout;
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) o4).getCounterMaxLength();
                    o5 = ((api.com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate) self).layout;
                    o5 = ((api.com.google.android.material.textfield.TextInputLayout) o5).getCounterOverflowDescription();
                    i6 = api.android.text.TextUtils.isEmpty(o0);
                    i7 = i6 ^ 1;
                    i8 = api.android.text.TextUtils.isEmpty(o1);
                    i9 = 1;
                    i8 = i8 ^ i9;
                    o10 = ((api.com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate) self).layout;
                    i10 = ((api.com.google.android.material.textfield.TextInputLayout) o10).isHintExpanded();
                    i10 = i10 ^ i9;
                    i11 = api.android.text.TextUtils.isEmpty(o2);
                    i11 = i11 ^ i9;
                    if (i11 != 0) { block = 7; continue; }
                case 4:
                    i12 = api.android.text.TextUtils.isEmpty(o5);
                    if (i12 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i9 = 0;
                    o9 = null;
                case 7:
                    if (i8 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.java.lang.CharSequence) o1).$toString();
                    block = 10; continue;
                case 9:
                    o1 = "";
                case 10:
                    o8 = ((api.com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate) self).layout;
                    o8 = api.com.google.android.material.textfield.TextInputLayout.access$400(o8);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) o8).setupAccessibilityNodeInfo(arg2);
                    if (i7 == 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setText(o0);
                    block = 18; continue;
                case 12:
                    i7 = api.android.text.TextUtils.isEmpty(o1);
                    if (i7 != 0) { block = 16; continue; }
                case 13:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setText(o1);
                    if (i10 == 0) { block = 18; continue; }
                case 14:
                    if (o3 == null) { block = 18; continue; }
                case 15:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o1);
                    o8 = ", ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o3);
                    o3 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setText(o3);
                    block = 18; continue;
                case 16:
                    if (o3 == null) { block = 18; continue; }
                case 17:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setText(o3);
                case 18:
                    i3 = api.android.text.TextUtils.isEmpty(o1);
                    if (i3 != 0) { block = 20; continue; }
                case 19:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setHintText(o1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setShowingHintText(i6);
                case 20:
                    if (o0 == null) { block = 23; continue; }
                case 21:
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != i4) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    i4 = -1;
                case 24:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setMaxTextLength(i4);
                    if (i9 == 0) { block = 29; continue; }
                case 25:
                    if (i11 == 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    o2 = o5;
                case 28:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setError(o2);
                case 29:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate) self).layout;
                    o0 = api.com.google.android.material.textfield.TextInputLayout.access$500(o0);
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) o0).getHelperTextView();
                    if (o0 == null) { block = 31; continue; }
                case 30:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setLabelFor(o0);
                case 31:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate) self).layout;
                    o0 = api.com.google.android.material.textfield.TextInputLayout.access$300(o0);
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getEndIconDelegate();
                    ((api.com.google.android.material.textfield.EndIconDelegate) o0).onInitializeAccessibilityNodeInfo(arg1, arg2);
                    return;
            }
        }
    }

    /** onPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onPopulateAccessibilityEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onPopulateAccessibilityEvent(arg1, arg2);
        o0 = ((api.com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate) self).layout;
        o0 = api.com.google.android.material.textfield.TextInputLayout.access$300(o0);
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getEndIconDelegate();
        ((api.com.google.android.material.textfield.EndIconDelegate) o0).onPopulateAccessibilityEvent(arg1, arg2);
        return;
    }
}
