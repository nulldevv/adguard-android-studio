package com.google.android.material.datepicker;

/** R8$$SyntheticClass */
public final class b implements Runnable {
    public final com.google.android.material.datepicker.DateFormatTextWatcher e;
    public final long i;

    public b(com.google.android.material.datepicker.DateFormatTextWatcher dateFormatTextWatcher, long value) {
        this.e = dateFormatTextWatcher;
        this.i = value;
    }

    public final void run() {
        com.google.android.material.datepicker.DateFormatTextWatcher dateFormatTextWatcher = this.e;
        long value = this.i;
        com.google.android.material.datepicker.DateFormatTextWatcher.a(dateFormatTextWatcher, value);
    }
}
