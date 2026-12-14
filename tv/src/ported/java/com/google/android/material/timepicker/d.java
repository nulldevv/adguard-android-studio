package com.google.android.material.timepicker;

/** R8$$SyntheticClass */
public final class d implements com.google.android.material.button.MaterialButtonToggleGroup$OnButtonCheckedListener {
    public final com.google.android.material.timepicker.TimePickerTextInputPresenter a;

    public d(com.google.android.material.timepicker.TimePickerTextInputPresenter timePickerTextInputPresenter) {
        this.a = timePickerTextInputPresenter;
    }

    public final void onButtonChecked(com.google.android.material.button.MaterialButtonToggleGroup materialButtonToggleGroup, int value, boolean flag) {
        com.google.android.material.timepicker.TimePickerTextInputPresenter timePickerTextInputPresenter = this.a;
        com.google.android.material.timepicker.TimePickerTextInputPresenter.a(timePickerTextInputPresenter, materialButtonToggleGroup, value, flag);
    }
}
