package com.google.android.material.textfield;

import android.text.Editable;
import com.google.android.material.internal.TextWatcherAdapter;

/** EndCompoundLayout.java */
class EndCompoundLayout$1 extends TextWatcherAdapter {
    final EndCompoundLayout this$0;

    public EndCompoundLayout$1(EndCompoundLayout this$0) {
        this.this$0 = this$0;
    }

    public void afterTextChanged(Editable editable) {
        this.this$0.getEndIconDelegate().afterEditTextChanged(editable);
    }

    public void beforeTextChanged(CharSequence charSequence, int number, int number2, int number3) {
        this.this$0.getEndIconDelegate().beforeEditTextChanged(charSequence, number, number2, number3);
    }
}
