package com.google.android.material.textfield;

/** EndCompoundLayout.java */
class EndCompoundLayout$2 implements com.google.android.material.textfield.TextInputLayout$OnEditTextAttachedListener {
    final com.google.android.material.textfield.EndCompoundLayout this$0;

    public EndCompoundLayout$2(com.google.android.material.textfield.EndCompoundLayout endCompoundLayout) {
        this.this$0 = endCompoundLayout;
    }

    public void onEditTextAttached(com.google.android.material.textfield.TextInputLayout textInputLayout) {
        com.google.android.material.textfield.EndCompoundLayout endCompoundLayout = this.this$0;
        android.widget.EditText editText = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout);
        android.widget.EditText editText2 = textInputLayout.getEditText();
        if (editText != editText2) {
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout2 = this.this$0;
            android.widget.EditText editText3 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout2);
            if (editText3 == null) {
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout3 = this.this$0;
                android.widget.EditText editText4 = textInputLayout.getEditText();
                com.google.android.material.textfield.EndCompoundLayout.access$002(endCompoundLayout3, editText4);
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout4 = this.this$0;
                android.widget.EditText editText5 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout4);
                if (editText5 == null) {
                    com.google.android.material.textfield.EndCompoundLayout endCompoundLayout5 = this.this$0;
                    com.google.android.material.textfield.EndIconDelegate endIconDelegate = endCompoundLayout5.getEndIconDelegate();
                    com.google.android.material.textfield.EndCompoundLayout endCompoundLayout6 = this.this$0;
                    android.widget.EditText editText6 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout6);
                    endIconDelegate.onEditTextAttached(editText6);
                    com.google.android.material.textfield.EndCompoundLayout endCompoundLayout7 = this.this$0;
                    com.google.android.material.textfield.EndIconDelegate endIconDelegate2 = endCompoundLayout7.getEndIconDelegate();
                    com.google.android.material.textfield.EndCompoundLayout.access$200(endCompoundLayout7, endIconDelegate2);
                    return;
                }
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout8 = this.this$0;
                android.widget.EditText editText7 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout8);
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout9 = this.this$0;
                android.text.TextWatcher textWatcher = com.google.android.material.textfield.EndCompoundLayout.access$100(endCompoundLayout9);
                ((android.widget.TextView) editText7).addTextChangedListener(textWatcher);
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout10 = this.this$0;
                com.google.android.material.textfield.EndIconDelegate endIconDelegate3 = endCompoundLayout10.getEndIconDelegate();
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout11 = this.this$0;
                android.widget.EditText editText8 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout11);
                endIconDelegate3.onEditTextAttached(editText8);
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout12 = this.this$0;
                com.google.android.material.textfield.EndIconDelegate endIconDelegate4 = endCompoundLayout12.getEndIconDelegate();
                com.google.android.material.textfield.EndCompoundLayout.access$200(endCompoundLayout12, endIconDelegate4);
                return;
            }
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout13 = this.this$0;
            android.widget.EditText editText9 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout13);
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout14 = this.this$0;
            android.text.TextWatcher textWatcher2 = com.google.android.material.textfield.EndCompoundLayout.access$100(endCompoundLayout14);
            ((android.widget.TextView) editText9).removeTextChangedListener(textWatcher2);
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout15 = this.this$0;
            android.widget.EditText editText10 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout15);
            android.view.View.OnFocusChangeListener onFocusChangeListener = ((android.view.View) editText10).getOnFocusChangeListener();
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout16 = this.this$0;
            com.google.android.material.textfield.EndIconDelegate endIconDelegate5 = endCompoundLayout16.getEndIconDelegate();
            android.view.View.OnFocusChangeListener onFocusChangeListener2 = endIconDelegate5.getOnEditTextFocusChangeListener();
            if (onFocusChangeListener != onFocusChangeListener2) {
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout17 = this.this$0;
                android.widget.EditText editText11 = textInputLayout.getEditText();
                com.google.android.material.textfield.EndCompoundLayout.access$002(endCompoundLayout17, editText11);
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout18 = this.this$0;
                android.widget.EditText editText12 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout18);
                if (editText12 == null) {
                    com.google.android.material.textfield.EndCompoundLayout endCompoundLayout19 = this.this$0;
                    com.google.android.material.textfield.EndIconDelegate endIconDelegate6 = endCompoundLayout19.getEndIconDelegate();
                    com.google.android.material.textfield.EndCompoundLayout endCompoundLayout20 = this.this$0;
                    android.widget.EditText editText13 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout20);
                    endIconDelegate6.onEditTextAttached(editText13);
                    com.google.android.material.textfield.EndCompoundLayout endCompoundLayout21 = this.this$0;
                    com.google.android.material.textfield.EndIconDelegate endIconDelegate7 = endCompoundLayout21.getEndIconDelegate();
                    com.google.android.material.textfield.EndCompoundLayout.access$200(endCompoundLayout21, endIconDelegate7);
                    return;
                }
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout22 = this.this$0;
                android.widget.EditText editText14 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout22);
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout23 = this.this$0;
                android.text.TextWatcher textWatcher3 = com.google.android.material.textfield.EndCompoundLayout.access$100(endCompoundLayout23);
                ((android.widget.TextView) editText14).addTextChangedListener(textWatcher3);
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout24 = this.this$0;
                com.google.android.material.textfield.EndIconDelegate endIconDelegate8 = endCompoundLayout24.getEndIconDelegate();
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout25 = this.this$0;
                android.widget.EditText editText15 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout25);
                endIconDelegate8.onEditTextAttached(editText15);
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout26 = this.this$0;
                com.google.android.material.textfield.EndIconDelegate endIconDelegate9 = endCompoundLayout26.getEndIconDelegate();
                com.google.android.material.textfield.EndCompoundLayout.access$200(endCompoundLayout26, endIconDelegate9);
                return;
            }
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout27 = this.this$0;
            android.widget.EditText editText16 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout27);
            ((android.view.View) editText16).setOnFocusChangeListener((android.view.View.OnFocusChangeListener) null);
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout28 = this.this$0;
            android.widget.EditText editText17 = textInputLayout.getEditText();
            com.google.android.material.textfield.EndCompoundLayout.access$002(endCompoundLayout28, editText17);
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout29 = this.this$0;
            android.widget.EditText editText18 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout29);
            if (editText18 == null) {
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout30 = this.this$0;
                com.google.android.material.textfield.EndIconDelegate endIconDelegate10 = endCompoundLayout30.getEndIconDelegate();
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout31 = this.this$0;
                android.widget.EditText editText19 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout31);
                endIconDelegate10.onEditTextAttached(editText19);
                com.google.android.material.textfield.EndCompoundLayout endCompoundLayout32 = this.this$0;
                com.google.android.material.textfield.EndIconDelegate endIconDelegate11 = endCompoundLayout32.getEndIconDelegate();
                com.google.android.material.textfield.EndCompoundLayout.access$200(endCompoundLayout32, endIconDelegate11);
                return;
            }
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout33 = this.this$0;
            android.widget.EditText editText20 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout33);
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout34 = this.this$0;
            android.text.TextWatcher textWatcher4 = com.google.android.material.textfield.EndCompoundLayout.access$100(endCompoundLayout34);
            ((android.widget.TextView) editText20).addTextChangedListener(textWatcher4);
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout35 = this.this$0;
            com.google.android.material.textfield.EndIconDelegate endIconDelegate12 = endCompoundLayout35.getEndIconDelegate();
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout36 = this.this$0;
            android.widget.EditText editText21 = com.google.android.material.textfield.EndCompoundLayout.access$000(endCompoundLayout36);
            endIconDelegate12.onEditTextAttached(editText21);
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout37 = this.this$0;
            com.google.android.material.textfield.EndIconDelegate endIconDelegate13 = endCompoundLayout37.getEndIconDelegate();
            com.google.android.material.textfield.EndCompoundLayout.access$200(endCompoundLayout37, endIconDelegate13);
            return;
        }
    }
}
