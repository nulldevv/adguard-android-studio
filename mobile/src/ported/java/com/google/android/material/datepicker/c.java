package com.google.android.material.datepicker;

/** R8$$SyntheticClass */
public final class c implements android.view.View.OnFocusChangeListener {
    public final android.widget.EditText[] e;

    public c(android.widget.EditText[] array) {
        this.e = array;
    }

    public final void onFocusChange(android.view.View view, boolean flag) {
        android.widget.EditText[] array = this.e;
        com.google.android.material.datepicker.DateSelector.c(array, view, flag);
    }
}
