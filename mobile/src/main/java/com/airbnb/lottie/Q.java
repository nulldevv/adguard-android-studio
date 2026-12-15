package com.airbnb.lottie;

import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuff.Mode;

/** SimpleColorFilter.java */
public class Q extends PorterDuffColorFilter {
    public Q(int number) {
        super(number, Mode.SRC_ATOP);
    }
}
