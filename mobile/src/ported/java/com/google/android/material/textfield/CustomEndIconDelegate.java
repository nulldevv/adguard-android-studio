package com.google.android.material.textfield;

/** CustomEndIconDelegate.java */
class CustomEndIconDelegate extends com.google.android.material.textfield.EndIconDelegate {
    public CustomEndIconDelegate(com.google.android.material.textfield.EndCompoundLayout endCompoundLayout) {
        super(endCompoundLayout);
    }

    public void setUp() {
        com.google.android.material.textfield.EndCompoundLayout endCompoundLayout = this.endLayout;
        endCompoundLayout.setEndIconOnLongClickListener((android.view.View.OnLongClickListener) null);
    }
}
