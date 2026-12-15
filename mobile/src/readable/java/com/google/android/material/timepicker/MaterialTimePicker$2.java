package com.google.android.material.timepicker;

import android.view.View;
import android.view.View.OnClickListener;
import java.util.Iterator;

/** MaterialTimePicker.java */
class MaterialTimePicker$2 implements OnClickListener {
    final MaterialTimePicker this$0;

    public MaterialTimePicker$2(MaterialTimePicker this$0) {
        this.this$0 = this$0;
    }

    public void onClick(View view) {
        Iterator iterator = MaterialTimePicker.access$1000(this.this$0).iterator();

        while (iterator.hasNext()) {
            ((OnClickListener)iterator.next()).onClick(view);
        }

        this.this$0.dismiss();
    }
}
