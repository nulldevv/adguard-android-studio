package com.google.android.material.textfield;

/** R8$$SyntheticClass */
public final class j implements android.view.View.OnFocusChangeListener {
    public final com.google.android.material.textfield.DropdownMenuEndIconDelegate e;

    public j(com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate) {
        this.e = dropdownMenuEndIconDelegate;
    }

    public final void onFocusChange(android.view.View view, boolean flag) {
        com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate = this.e;
        com.google.android.material.textfield.DropdownMenuEndIconDelegate.d(dropdownMenuEndIconDelegate, view, flag);
    }
}
