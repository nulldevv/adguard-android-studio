package com.google.android.material.timepicker;

/** TimePickerView.java */
class TimePickerView$1 implements android.view.View.OnClickListener {
    final com.google.android.material.timepicker.TimePickerView this$0;

    public TimePickerView$1(com.google.android.material.timepicker.TimePickerView timePickerView) {
        this.this$0 = timePickerView;
    }

    public void onClick(android.view.View view) {
        com.google.android.material.timepicker.TimePickerView timePickerView = this.this$0;
        com.google.android.material.timepicker.TimePickerView$OnSelectionChange onSelectionChange = com.google.android.material.timepicker.TimePickerView.access$000(timePickerView);
        if (onSelectionChange == null) {
            return;
        }
        com.google.android.material.timepicker.TimePickerView timePickerView2 = this.this$0;
        com.google.android.material.timepicker.TimePickerView$OnSelectionChange onSelectionChange2 = com.google.android.material.timepicker.TimePickerView.access$000(timePickerView2);
        int value = com.google.android.material.R.id.selection_type;
        Object object = view.getTag(value);
        Integer integer = (Integer) object;
        int value2 = integer.intValue();
        onSelectionChange2.onSelectionChanged(value2);
    }
}
