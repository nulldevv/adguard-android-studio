package com.google.android.material.chip;

/** ChipGroup.java */
class ChipGroup$1 implements com.google.android.material.internal.CheckableGroup$OnCheckedStateChangeListener {
    final com.google.android.material.chip.ChipGroup this$0;

    public ChipGroup$1(com.google.android.material.chip.ChipGroup chipGroup) {
        this.this$0 = chipGroup;
    }

    public void onCheckedStateChanged(java.util.Set set) {
        com.google.android.material.chip.ChipGroup chipGroup = this.this$0;
        com.google.android.material.chip.ChipGroup$OnCheckedStateChangeListener onCheckedStateChangeListener = com.google.android.material.chip.ChipGroup.access$100(chipGroup);
        if (onCheckedStateChangeListener == null) {
            return;
        }
        com.google.android.material.chip.ChipGroup chipGroup2 = this.this$0;
        com.google.android.material.chip.ChipGroup$OnCheckedStateChangeListener onCheckedStateChangeListener2 = com.google.android.material.chip.ChipGroup.access$100(chipGroup2);
        com.google.android.material.chip.ChipGroup chipGroup3 = this.this$0;
        com.google.android.material.internal.CheckableGroup checkableGroup = com.google.android.material.chip.ChipGroup.access$200(chipGroup3);
        com.google.android.material.chip.ChipGroup chipGroup4 = this.this$0;
        java.util.List list = checkableGroup.getCheckedIdsSortedByChildOrder((android.view.ViewGroup) chipGroup4);
        onCheckedStateChangeListener2.onCheckedChanged(chipGroup3, list);
    }
}
