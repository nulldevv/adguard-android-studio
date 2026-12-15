package com.google.android.material.timepicker;

import android.text.InputFilter;
import android.text.Spanned;

class MaxInputValidator implements InputFilter {
    private int max;

    public MaxInputValidator(int max) {
        this.max = max;
    }

    public CharSequence filter(CharSequence charSequence, int max, int number, Spanned spanned, int number2, int number3) {
        try {
            StringBuilder builder = new StringBuilder(spanned);
            builder.replace(number2, number3, charSequence.subSequence(max, number).toString());
            number = Integer.parseInt(builder.toString());
            max = this.max;
        } catch (NumberFormatException numberFormatException) {
            return "";
        }

        return number <= max ? null : "";
    }

    public int getMax() {
        return this.max;
    }

    public void setMax(int max) {
        this.max = max;
    }
}
