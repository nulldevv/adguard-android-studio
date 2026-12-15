package com.google.android.material.datepicker;

import com.google.android.material.datepicker.MaterialTextInputPicker;
import com.google.android.material.datepicker.OnSelectionChangedListener;
import java.util.AbstractCollection;
import java.util.Iterator;

/** MaterialTextInputPicker.java */
class MaterialTextInputPicker$1 extends OnSelectionChangedListener {
    final MaterialTextInputPicker this$0;

    public MaterialTextInputPicker$1(MaterialTextInputPicker materialTextInputPicker) {
        this.this$0 = materialTextInputPicker;
    }

    public void onIncompleteSelectionChanged() {
        Iterator iterator2 = ((AbstractCollection)this.this$0.onSelectionChangedListeners).iterator();
        while (iterator2.hasNext()) {
            ((OnSelectionChangedListener)iterator2.next()).onIncompleteSelectionChanged();
        }
    }

    public void onSelectionChanged(Object object) {
        Iterator iterator2 = ((AbstractCollection)this.this$0.onSelectionChangedListeners).iterator();
        while (iterator2.hasNext()) {
            ((OnSelectionChangedListener)iterator2.next()).onSelectionChanged(object);
        }
    }
}
