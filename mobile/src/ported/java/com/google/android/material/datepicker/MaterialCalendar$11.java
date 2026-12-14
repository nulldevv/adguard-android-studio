package com.google.android.material.datepicker;

/** MaterialCalendar.java */
class MaterialCalendar$11 implements Runnable {
    final com.google.android.material.datepicker.MaterialCalendar this$0;
    final int val$position;

    public MaterialCalendar$11(com.google.android.material.datepicker.MaterialCalendar materialCalendar, int value) {
        this.this$0 = materialCalendar;
        this.val$position = value;
    }

    public void run() {
        com.google.android.material.datepicker.MaterialCalendar materialCalendar = this.this$0;
        androidx.recyclerview.widget.RecyclerView recyclerView = com.google.android.material.datepicker.MaterialCalendar.access$000(materialCalendar);
        int value = this.val$position;
        recyclerView.smoothScrollToPosition(value);
    }
}
