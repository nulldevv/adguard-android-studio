package com.google.android.material.sidesheet;

/** R8$$SyntheticClass */
public final class b implements Runnable {
    public final com.google.android.material.sidesheet.SideSheetBehavior e;
    public final int i;

    public b(com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior, int value) {
        this.e = sideSheetBehavior;
        this.i = value;
    }

    public final void run() {
        com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior = this.e;
        int value = this.i;
        com.google.android.material.sidesheet.SideSheetBehavior.b(sideSheetBehavior, value);
    }
}
