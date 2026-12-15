package com.google.android.material.datepicker;

import android.view.View;
import com.google.android.material.datepicker.MaterialDatePicker;
import java.util.AbstractCollection;
import java.util.Iterator;

/** MaterialDatePicker.java */
class MaterialDatePicker$3 implements View.OnClickListener {
    final MaterialDatePicker this$0;

    public MaterialDatePicker$3(MaterialDatePicker materialDatePicker) {
        this.this$0 = materialDatePicker;
    }

    public void onClick(View view) {
        Iterator iterator2 = ((AbstractCollection)MaterialDatePicker.access$200(this.this$0)).iterator();
        while (iterator2.hasNext()) {
            ((View.OnClickListener)iterator2.next()).onClick(view);
        }
        this.this$0.dismiss();
    }
}
