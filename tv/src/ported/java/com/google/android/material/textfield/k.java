package com.google.android.material.textfield;

/** R8$$SyntheticClass */
public final class k implements androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener {
    public final com.google.android.material.textfield.DropdownMenuEndIconDelegate a;

    public k(com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate) {
        this.a = dropdownMenuEndIconDelegate;
    }

    public final void onTouchExplorationStateChanged(boolean flag) {
        com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate = this.a;
        com.google.android.material.textfield.DropdownMenuEndIconDelegate.b(dropdownMenuEndIconDelegate, flag);
    }
}
