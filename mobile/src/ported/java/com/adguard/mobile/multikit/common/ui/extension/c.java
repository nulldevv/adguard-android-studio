package com.adguard.mobile.multikit.common.ui.extension;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final android.widget.CompoundButton e;
    public final boolean i;
    public final boolean j;
    public final android.widget.CompoundButton.OnCheckedChangeListener k;

    public c(android.widget.CompoundButton compoundButton, boolean flag, boolean flag2, android.widget.CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.e = compoundButton;
        this.i = flag;
        this.j = flag2;
        this.k = onCheckedChangeListener;
    }

    public final void run() {
        android.widget.CompoundButton compoundButton = this.e;
        boolean flag = this.i;
        boolean flag2 = this.j;
        android.widget.CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.k;
        com.adguard.mobile.multikit.common.ui.extension.d.a(compoundButton, flag, flag2, onCheckedChangeListener);
    }
}
