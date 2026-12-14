package com.google.android.material.textfield;

/** R8$$SyntheticClass */
public final class b implements android.view.View.OnFocusChangeListener {
    public final com.google.android.material.textfield.ClearTextEndIconDelegate e;

    public b(com.google.android.material.textfield.ClearTextEndIconDelegate clearTextEndIconDelegate) {
        this.e = clearTextEndIconDelegate;
    }

    public final void onFocusChange(android.view.View view, boolean flag) {
        com.google.android.material.textfield.ClearTextEndIconDelegate clearTextEndIconDelegate = this.e;
        com.google.android.material.textfield.ClearTextEndIconDelegate.b(clearTextEndIconDelegate, view, flag);
    }
}
