package com.google.android.material.datepicker;

import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;

/** RangeDateSelector.java */
class RangeDateSelector$2 extends DateFormatTextWatcher {
    final RangeDateSelector this$0;
    final TextInputLayout val$endTextInput;
    final OnSelectionChangedListener val$listener;
    final TextInputLayout val$startTextInput;

    public RangeDateSelector$2(
        RangeDateSelector var1,
        String var2,
        DateFormat var3,
        TextInputLayout var4,
        CalendarConstraints var5,
        TextInputLayout var6,
        TextInputLayout var7,
        OnSelectionChangedListener var8
    ) {
        super(var2, var3, var4, var5);
        this.this$0 = var1;
        this.val$startTextInput = var6;
        this.val$endTextInput = var7;
        this.val$listener = var8;
    }

    public void onInvalidDate() {
        RangeDateSelector.access$202(this.this$0, null);
        RangeDateSelector.access$100(this.this$0, this.val$startTextInput, this.val$endTextInput, this.val$listener);
    }

    public void onValidDate(Long value) {
        RangeDateSelector.access$202(this.this$0, value);
        RangeDateSelector.access$100(this.this$0, this.val$startTextInput, this.val$endTextInput, this.val$listener);
    }
}
