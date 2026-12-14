package com.google.android.material.timepicker;

/** R8$$SyntheticClass */
public final class e implements com.google.android.material.button.MaterialButtonToggleGroup$OnButtonCheckedListener {
    public final com.google.android.material.timepicker.TimePickerView a;

    public e(com.google.android.material.timepicker.TimePickerView timePickerView) {
        this.a = timePickerView;
    }

    public final void onButtonChecked(com.google.android.material.button.MaterialButtonToggleGroup materialButtonToggleGroup, int value, boolean flag) {
        com.google.android.material.timepicker.TimePickerView timePickerView = this.a;
        com.google.android.material.timepicker.TimePickerView.a(timePickerView, materialButtonToggleGroup, value, flag);
    }
}
