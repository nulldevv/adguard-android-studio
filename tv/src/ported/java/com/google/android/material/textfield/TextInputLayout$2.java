package com.google.android.material.textfield;

/** TextInputLayout.java */
class TextInputLayout$2 implements Runnable {
    final com.google.android.material.textfield.TextInputLayout this$0;

    public TextInputLayout$2(com.google.android.material.textfield.TextInputLayout textInputLayout) {
        this.this$0 = textInputLayout;
    }

    public void run() {
        com.google.android.material.textfield.TextInputLayout textInputLayout = this.this$0;
        com.google.android.material.textfield.EndCompoundLayout endCompoundLayout = com.google.android.material.textfield.TextInputLayout.access$300(textInputLayout);
        endCompoundLayout.checkEndIcon();
    }
}
