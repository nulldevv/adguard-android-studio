package com.google.android.material.datepicker;

/** MaterialDatePicker.java */
class MaterialDatePicker$6 implements android.view.View.OnClickListener {
    final com.google.android.material.datepicker.MaterialDatePicker this$0;

    public MaterialDatePicker$6(com.google.android.material.datepicker.MaterialDatePicker materialDatePicker) {
        this.this$0 = materialDatePicker;
    }

    public void onClick(android.view.View view) {
        com.google.android.material.datepicker.MaterialDatePicker materialDatePicker = this.this$0;
        android.widget.Button button = com.google.android.material.datepicker.MaterialDatePicker.access$300(materialDatePicker);
        com.google.android.material.datepicker.MaterialDatePicker materialDatePicker2 = this.this$0;
        com.google.android.material.datepicker.DateSelector dateSelector = com.google.android.material.datepicker.MaterialDatePicker.access$100(materialDatePicker2);
        boolean flag = dateSelector.isSelectionComplete();
        ((android.view.View) button).setEnabled(flag);
        com.google.android.material.datepicker.MaterialDatePicker materialDatePicker3 = this.this$0;
        com.google.android.material.internal.CheckableImageButton checkableImageButton = com.google.android.material.datepicker.MaterialDatePicker.access$400(materialDatePicker3);
        checkableImageButton.toggle();
        com.google.android.material.datepicker.MaterialDatePicker materialDatePicker4 = this.this$0;
        com.google.android.material.internal.CheckableImageButton checkableImageButton2 = com.google.android.material.datepicker.MaterialDatePicker.access$400(materialDatePicker4);
        com.google.android.material.datepicker.MaterialDatePicker.access$500(materialDatePicker4, checkableImageButton2);
        com.google.android.material.datepicker.MaterialDatePicker materialDatePicker5 = this.this$0;
        com.google.android.material.datepicker.MaterialDatePicker.access$600(materialDatePicker5);
    }
}
