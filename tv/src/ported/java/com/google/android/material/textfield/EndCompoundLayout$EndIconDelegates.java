package com.google.android.material.textfield;

/** EndCompoundLayout.java */
class EndCompoundLayout$EndIconDelegates {
    private final int customEndIconDrawableId;
    private final android.util.SparseArray delegates;
    private final com.google.android.material.textfield.EndCompoundLayout endLayout;
    private final int passwordIconDrawableId;

    public EndCompoundLayout$EndIconDelegates(com.google.android.material.textfield.EndCompoundLayout endCompoundLayout, androidx.appcompat.widget.TintTypedArray tintTypedArray) {
        android.util.SparseArray sparseArray = new android.util.SparseArray();
        this.delegates = sparseArray;
        this.endLayout = endCompoundLayout;
        int value = com.google.android.material.R.styleable.TextInputLayout_endIconDrawable;
        int value2 = tintTypedArray.getResourceId(value, 0);
        this.customEndIconDrawableId = value2;
        int value3 = com.google.android.material.R.styleable.TextInputLayout_passwordToggleDrawable;
        int value4 = tintTypedArray.getResourceId(value3, 0);
        this.passwordIconDrawableId = value4;
    }

    public static int access$500(com.google.android.material.textfield.EndCompoundLayout$EndIconDelegates endIconDelegates) {
        return endIconDelegates.customEndIconDrawableId;
    }

    private com.google.android.material.textfield.EndIconDelegate create(int value) {
        if (value == -1) {
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout = this.endLayout;
            com.google.android.material.textfield.CustomEndIconDelegate customEndIconDelegate = new com.google.android.material.textfield.CustomEndIconDelegate(endCompoundLayout);
            return customEndIconDelegate;
        }
        if (value == 0) {
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout2 = this.endLayout;
            com.google.android.material.textfield.NoEndIconDelegate noEndIconDelegate = new com.google.android.material.textfield.NoEndIconDelegate(endCompoundLayout2);
            return noEndIconDelegate;
        }
        if (value == 1) {
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout3 = this.endLayout;
            int value2 = this.passwordIconDrawableId;
            com.google.android.material.textfield.PasswordToggleEndIconDelegate passwordToggleEndIconDelegate = new com.google.android.material.textfield.PasswordToggleEndIconDelegate(endCompoundLayout3, value2);
            return passwordToggleEndIconDelegate;
        }
        if (value == 2) {
            com.google.android.material.textfield.EndCompoundLayout endCompoundLayout4 = this.endLayout;
            com.google.android.material.textfield.ClearTextEndIconDelegate clearTextEndIconDelegate = new com.google.android.material.textfield.ClearTextEndIconDelegate(endCompoundLayout4);
            return clearTextEndIconDelegate;
        }
        if (value != 3) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid end icon mode: ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        com.google.android.material.textfield.EndCompoundLayout endCompoundLayout5 = this.endLayout;
        com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate = new com.google.android.material.textfield.DropdownMenuEndIconDelegate(endCompoundLayout5);
        return dropdownMenuEndIconDelegate;
    }

    public com.google.android.material.textfield.EndIconDelegate get(int value) {
        android.util.SparseArray sparseArray = this.delegates;
        Object object = sparseArray.get(value);
        com.google.android.material.textfield.EndIconDelegate endIconDelegate = (com.google.android.material.textfield.EndIconDelegate) object;
        if (endIconDelegate != null) {
            return endIconDelegate;
        }
        com.google.android.material.textfield.EndIconDelegate endIconDelegate2 = this.create(value);
        android.util.SparseArray sparseArray2 = this.delegates;
        sparseArray2.append(value, (Object) endIconDelegate2);
        return endIconDelegate2;
    }
}
