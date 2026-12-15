package com.google.android.material.bottomappbar;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.internal.ViewUtils$OnApplyWindowInsetsListener;
import com.google.android.material.internal.ViewUtils$RelativePadding;

/** BottomAppBar.java */
class BottomAppBar$3 implements ViewUtils$OnApplyWindowInsetsListener {
    final BottomAppBar this$0;

    public BottomAppBar$3(BottomAppBar this$0) {
        this.this$0 = this$0;
    }

    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat, ViewUtils$RelativePadding relativePadding) {
        if (BottomAppBar.access$700(this.this$0)) {
            BottomAppBar.access$802(this.this$0, windowInsetsCompat.getSystemWindowInsetBottom());
        }

        boolean flag = BottomAppBar.access$900(this.this$0);
        boolean flag2 = true;
        boolean flag3 = false;
        boolean flag4;
        if (flag) {
            boolean flag5 = BottomAppBar.access$1000(this.this$0) != windowInsetsCompat.getSystemWindowInsetLeft();

            BottomAppBar.access$1002(this.this$0, windowInsetsCompat.getSystemWindowInsetLeft());
            flag4 = flag5;
        } else {
            flag4 = false;
        }

        boolean flag6 = flag3;
        if (BottomAppBar.access$1100(this.this$0)) {
            if (BottomAppBar.access$1200(this.this$0) != windowInsetsCompat.getSystemWindowInsetRight()) {
                flag6 = flag2;
            } else {
                flag6 = false;
            }

            BottomAppBar.access$1202(this.this$0, windowInsetsCompat.getSystemWindowInsetRight());
        }

        if (flag4 || flag6) {
            BottomAppBar.access$1300(this.this$0);
            BottomAppBar.access$1400(this.this$0);
            BottomAppBar.access$1500(this.this$0);
        }

        return windowInsetsCompat;
    }
}
