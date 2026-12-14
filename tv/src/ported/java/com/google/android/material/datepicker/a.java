package com.google.android.material.datepicker;

/** R8$$SyntheticClass */
public final class a implements Runnable {
    public final com.google.android.material.datepicker.DateFormatTextWatcher e;
    public final String i;

    public a(com.google.android.material.datepicker.DateFormatTextWatcher dateFormatTextWatcher, String text) {
        this.e = dateFormatTextWatcher;
        this.i = text;
    }

    public final void run() {
        com.google.android.material.datepicker.DateFormatTextWatcher dateFormatTextWatcher = this.e;
        String text = this.i;
        com.google.android.material.datepicker.DateFormatTextWatcher.b(dateFormatTextWatcher, text);
    }
}
