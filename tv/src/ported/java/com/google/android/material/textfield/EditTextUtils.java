package com.google.android.material.textfield;

/** EditTextUtils.java */
class EditTextUtils {
    private EditTextUtils() {}

    public static boolean isEditable(android.widget.EditText editText) {
        int value = ((android.widget.TextView) editText).getInputType();
        if (value == 0) {
            return false;
        }
        return true;
    }
}
