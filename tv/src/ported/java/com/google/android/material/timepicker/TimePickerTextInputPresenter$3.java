package com.google.android.material.timepicker;

/** TimePickerTextInputPresenter.java */
class TimePickerTextInputPresenter$3 implements android.view.View.OnClickListener {
    final com.google.android.material.timepicker.TimePickerTextInputPresenter this$0;

    public TimePickerTextInputPresenter$3(com.google.android.material.timepicker.TimePickerTextInputPresenter timePickerTextInputPresenter) {
        this.this$0 = timePickerTextInputPresenter;
    }

    public void onClick(android.view.View view) {
        com.google.android.material.timepicker.TimePickerTextInputPresenter timePickerTextInputPresenter = this.this$0;
        int value = com.google.android.material.R.id.selection_type;
        Object object = view.getTag(value);
        Integer integer = (Integer) object;
        int value2 = integer.intValue();
        timePickerTextInputPresenter.onSelectionChanged(value2);
    }
}
