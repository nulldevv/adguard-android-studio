package com.google.android.material.textfield;

/** EndIconDelegate.java */
abstract class EndIconDelegate {
    final android.content.Context context;
    final com.google.android.material.internal.CheckableImageButton endIconView;
    final com.google.android.material.textfield.EndCompoundLayout endLayout;
    final com.google.android.material.textfield.TextInputLayout textInputLayout;

    public EndIconDelegate(com.google.android.material.textfield.EndCompoundLayout endCompoundLayout) {
        com.google.android.material.textfield.TextInputLayout textInputLayout = endCompoundLayout.textInputLayout;
        this.textInputLayout = textInputLayout;
        this.endLayout = endCompoundLayout;
        android.content.Context context = ((android.view.View) endCompoundLayout).getContext();
        this.context = context;
        com.google.android.material.internal.CheckableImageButton checkableImageButton = endCompoundLayout.getEndIconView();
        this.endIconView = checkableImageButton;
    }

    public void afterEditTextChanged(android.text.Editable editable) {

    }

    public void beforeEditTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public int getIconContentDescriptionResId() {
        return 0;
    }

    public int getIconDrawableResId() {
        return 0;
    }

    public android.view.View.OnFocusChangeListener getOnEditTextFocusChangeListener() {
        return null;
    }

    public android.view.View.OnClickListener getOnIconClickListener() {
        return null;
    }

    public android.view.View.OnFocusChangeListener getOnIconViewFocusChangeListener() {
        return null;
    }

    public androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener getTouchExplorationStateChangeListener() {
        return null;
    }

    public boolean isBoxBackgroundModeSupported(int value) {
        return true;
    }

    public boolean isIconActivable() {
        return false;
    }

    public boolean isIconActivated() {
        return false;
    }

    public boolean isIconCheckable() {
        return false;
    }

    public boolean isIconChecked() {
        return false;
    }

    public void onEditTextAttached(android.widget.EditText editText) {

    }

    public void onInitializeAccessibilityNodeInfo(android.view.View view, androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {

    }

    public void onPopulateAccessibilityEvent(android.view.View view, android.view.accessibility.AccessibilityEvent accessibilityEvent) {

    }

    public void onSuffixVisibilityChanged(boolean flag) {

    }

    public final void refreshIconState() {
        com.google.android.material.textfield.EndCompoundLayout endCompoundLayout = this.endLayout;
        endCompoundLayout.refreshIconState(false);
    }

    public void setUp() {

    }

    public boolean shouldTintIconOnError() {
        return false;
    }

    public void tearDown() {

    }
}
