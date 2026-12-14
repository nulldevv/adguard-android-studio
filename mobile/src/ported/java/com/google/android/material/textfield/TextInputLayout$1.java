package com.google.android.material.textfield;

/** TextInputLayout.java */
class TextInputLayout$1 implements android.text.TextWatcher {
    final com.google.android.material.textfield.TextInputLayout this$0;

    public TextInputLayout$1(com.google.android.material.textfield.TextInputLayout textInputLayout) {
        this.this$0 = textInputLayout;
    }

    public void afterTextChanged(android.text.Editable editable) {
        com.google.android.material.textfield.TextInputLayout textInputLayout = this.this$0;
        boolean flag = com.google.android.material.textfield.TextInputLayout.access$000(textInputLayout);
        boolean flag2 = (flag ^ true);
        textInputLayout.updateLabelState(flag2);
        com.google.android.material.textfield.TextInputLayout textInputLayout2 = this.this$0;
        boolean flag3 = textInputLayout2.counterEnabled;
        if (!flag3) {
            com.google.android.material.textfield.TextInputLayout textInputLayout3 = this.this$0;
            boolean flag4 = com.google.android.material.textfield.TextInputLayout.access$100(textInputLayout3);
            if (!flag4) {
                return;
            }
            com.google.android.material.textfield.TextInputLayout textInputLayout4 = this.this$0;
            com.google.android.material.textfield.TextInputLayout.access$200(textInputLayout4, editable);
            return;
        }
        textInputLayout2.updateCounter(editable);
        com.google.android.material.textfield.TextInputLayout textInputLayout5 = this.this$0;
        boolean flag5 = com.google.android.material.textfield.TextInputLayout.access$100(textInputLayout5);
        if (!flag5) {
            return;
        }
        com.google.android.material.textfield.TextInputLayout textInputLayout6 = this.this$0;
        com.google.android.material.textfield.TextInputLayout.access$200(textInputLayout6, editable);
    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }
}
