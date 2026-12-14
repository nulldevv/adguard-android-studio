package com.google.android.material.timepicker;

/** MaterialTimePicker.java */
class MaterialTimePicker$3 implements android.view.View.OnClickListener {
    final com.google.android.material.timepicker.MaterialTimePicker this$0;

    public MaterialTimePicker$3(com.google.android.material.timepicker.MaterialTimePicker materialTimePicker) {
        this.this$0 = materialTimePicker;
    }

    public void onClick(android.view.View view) {
        com.google.android.material.timepicker.MaterialTimePicker materialTimePicker = this.this$0;
        int value = com.google.android.material.timepicker.MaterialTimePicker.access$1100(materialTimePicker);
        if (value != 0) {
            com.google.android.material.timepicker.MaterialTimePicker.access$1102(materialTimePicker, 0);
            com.google.android.material.timepicker.MaterialTimePicker materialTimePicker2 = this.this$0;
            com.google.android.material.button.MaterialButton materialButton = com.google.android.material.timepicker.MaterialTimePicker.access$1200(materialTimePicker2);
            com.google.android.material.timepicker.MaterialTimePicker.access$1300(materialTimePicker2, materialButton);
            return;
        }
        com.google.android.material.timepicker.MaterialTimePicker.access$1102(materialTimePicker, 1);
        com.google.android.material.timepicker.MaterialTimePicker materialTimePicker3 = this.this$0;
        com.google.android.material.button.MaterialButton materialButton2 = com.google.android.material.timepicker.MaterialTimePicker.access$1200(materialTimePicker3);
        com.google.android.material.timepicker.MaterialTimePicker.access$1300(materialTimePicker3, materialButton2);
    }
}
