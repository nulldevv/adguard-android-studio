package com.google.android.material.textfield;

/** TextInputLayout.java */
class TextInputLayout$3 implements Runnable {
    final com.google.android.material.textfield.TextInputLayout this$0;

    public TextInputLayout$3(com.google.android.material.textfield.TextInputLayout textInputLayout) {
        this.this$0 = textInputLayout;
    }

    public void run() {
        com.google.android.material.textfield.TextInputLayout textInputLayout = this.this$0;
        android.widget.EditText editText = textInputLayout.editText;
        ((android.view.View) editText).requestLayout();
    }
}
