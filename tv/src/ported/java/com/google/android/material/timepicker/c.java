package com.google.android.material.timepicker;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final com.google.android.material.timepicker.RadialViewGroup e;

    public c(com.google.android.material.timepicker.RadialViewGroup radialViewGroup) {
        this.e = radialViewGroup;
    }

    public final void run() {
        com.google.android.material.timepicker.RadialViewGroup radialViewGroup = this.e;
        radialViewGroup.updateLayoutParams();
    }
}
