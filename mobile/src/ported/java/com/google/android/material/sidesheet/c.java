package com.google.android.material.sidesheet;

/** R8$$SyntheticClass */
public final class c implements androidx.core.view.accessibility.AccessibilityViewCommand {
    public final com.google.android.material.sidesheet.SideSheetBehavior a;
    public final int b;

    public c(com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior, int value) {
        this.a = sideSheetBehavior;
        this.b = value;
    }

    public final boolean perform(android.view.View view, androidx.core.view.accessibility.AccessibilityViewCommand$CommandArguments commandArguments) {
        com.google.android.material.sidesheet.SideSheetBehavior sideSheetBehavior = this.a;
        int value = this.b;
        return com.google.android.material.sidesheet.SideSheetBehavior.a(sideSheetBehavior, value, view, commandArguments);
    }
}
