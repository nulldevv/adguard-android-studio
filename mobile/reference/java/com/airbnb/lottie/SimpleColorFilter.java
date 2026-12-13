package com.airbnb.lottie;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import androidx.annotation.ColorInt;

/* JADX INFO: renamed from: com.airbnb.lottie.Q, reason: use source file name */
/* JADX INFO: compiled from: SimpleColorFilter.java */
/* JADX INFO: loaded from: classes2.dex */
public class SimpleColorFilter extends PorterDuffColorFilter {
    public SimpleColorFilter(@ColorInt int i10) {
        super(i10, PorterDuff.Mode.SRC_ATOP);
    }
}
