package com.google.android.material.sidesheet;

/** R8$$SyntheticClass */
public final class d implements Runnable {
    public final com.google.android.material.sidesheet.SideSheetBehavior$StateSettlingTracker e;

    public d(com.google.android.material.sidesheet.SideSheetBehavior$StateSettlingTracker stateSettlingTracker) {
        this.e = stateSettlingTracker;
    }

    public final void run() {
        com.google.android.material.sidesheet.SideSheetBehavior$StateSettlingTracker stateSettlingTracker = this.e;
        com.google.android.material.sidesheet.SideSheetBehavior$StateSettlingTracker.a(stateSettlingTracker);
    }
}
