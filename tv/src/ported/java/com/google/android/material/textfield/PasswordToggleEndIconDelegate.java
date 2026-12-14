package com.google.android.material.textfield;

/** PasswordToggleEndIconDelegate.java */
class PasswordToggleEndIconDelegate extends com.google.android.material.textfield.EndIconDelegate {
    private android.widget.EditText editText;
    private int iconResId;
    private final android.view.View.OnClickListener onIconClickListener;

    public PasswordToggleEndIconDelegate(com.google.android.material.textfield.EndCompoundLayout endCompoundLayout, int value) {
        super(endCompoundLayout);
        int value2 = com.google.android.material.R.drawable.design_password_eye;
        this.iconResId = value2;
        com.google.android.material.textfield.m item = new com.google.android.material.textfield.m(this);
        this.onIconClickListener = item;
        if (value == 0) {
            return;
        }
        this.iconResId = value;
    }

    public static void a(com.google.android.material.textfield.PasswordToggleEndIconDelegate passwordToggleEndIconDelegate, android.view.View view) {
        passwordToggleEndIconDelegate.lambda$new$0(view);
    }

    private boolean hasPasswordTransformation() {
        android.widget.EditText editText2 = this.editText;
        if (editText2 == null) {
            return false;
        }
        android.text.method.TransformationMethod transformationMethod = ((android.widget.TextView) editText2).getTransformationMethod();
        boolean flag = transformationMethod instanceof android.text.method.PasswordTransformationMethod;
        if (!flag) {
            return false;
        }
        return true;
    }

    private static boolean isInputTypePassword(android.widget.EditText editText) {
        if (editText == null) {
            return false;
        }
        int value = ((android.widget.TextView) editText).getInputType();
        if (value == 16) {
            return true;
        }
        int value2 = ((android.widget.TextView) editText).getInputType();
        if (value2 == 128) {
            return true;
        }
        int value3 = ((android.widget.TextView) editText).getInputType();
        if (value3 == 144) {
            return true;
        }
        int value4 = ((android.widget.TextView) editText).getInputType();
        if (value4 != 224) {
            return false;
        }
        return true;
    }

    private void lambda$new$0(android.view.View view) {
        android.widget.EditText editText2 = this.editText;
        if (editText2 != null) {
            int value = ((android.widget.TextView) editText2).getSelectionEnd();
            boolean flag = this.hasPasswordTransformation();
            if (!flag) {
                android.widget.EditText editText3 = this.editText;
                android.text.method.PasswordTransformationMethod passwordTransformationMethod = android.text.method.PasswordTransformationMethod.getInstance();
                ((android.widget.TextView) editText3).setTransformationMethod((android.text.method.TransformationMethod) passwordTransformationMethod);
                if (value < 0) {
                    this.refreshIconState();
                    return;
                }
                android.widget.EditText editText4 = this.editText;
                editText4.setSelection(value);
                this.refreshIconState();
                return;
            }
            android.widget.EditText editText5 = this.editText;
            ((android.widget.TextView) editText5).setTransformationMethod((android.text.method.TransformationMethod) null);
            if (value < 0) {
                this.refreshIconState();
                return;
            }
            android.widget.EditText editText6 = this.editText;
            editText6.setSelection(value);
            this.refreshIconState();
            return;
        }
    }

    public void beforeEditTextChanged(CharSequence charSequence, int value, int value2, int value3) {
        this.refreshIconState();
    }

    public int getIconContentDescriptionResId() {
        return com.google.android.material.R.string.password_toggle_content_description;
    }

    public int getIconDrawableResId() {
        return this.iconResId;
    }

    public android.view.View.OnClickListener getOnIconClickListener() {
        return this.onIconClickListener;
    }

    public boolean isIconCheckable() {
        return true;
    }

    public boolean isIconChecked() {
        boolean flag = this.hasPasswordTransformation();
        return (flag ^ true);
    }

    public void onEditTextAttached(android.widget.EditText editText) {
        this.editText = editText;
        this.refreshIconState();
    }

    public void setUp() {
        android.widget.EditText editText2 = this.editText;
        boolean flag = com.google.android.material.textfield.PasswordToggleEndIconDelegate.isInputTypePassword(editText2);
        if (!flag) {
            return;
        }
        android.widget.EditText editText3 = this.editText;
        android.text.method.PasswordTransformationMethod passwordTransformationMethod = android.text.method.PasswordTransformationMethod.getInstance();
        ((android.widget.TextView) editText3).setTransformationMethod((android.text.method.TransformationMethod) passwordTransformationMethod);
    }

    public void tearDown() {
        android.widget.EditText editText2 = this.editText;
        if (editText2 == null) {
            return;
        }
        android.text.method.PasswordTransformationMethod passwordTransformationMethod = android.text.method.PasswordTransformationMethod.getInstance();
        ((android.widget.TextView) editText2).setTransformationMethod((android.text.method.TransformationMethod) passwordTransformationMethod);
    }
}
