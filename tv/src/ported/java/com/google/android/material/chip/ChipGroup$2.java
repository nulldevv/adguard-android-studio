package com.google.android.material.chip;

/** ChipGroup.java */
class ChipGroup$2 implements com.google.android.material.chip.ChipGroup$OnCheckedStateChangeListener {
    final com.google.android.material.chip.ChipGroup this$0;
    final com.google.android.material.chip.ChipGroup$OnCheckedChangeListener val$listener;

    public ChipGroup$2(com.google.android.material.chip.ChipGroup chipGroup, com.google.android.material.chip.ChipGroup$OnCheckedChangeListener onCheckedChangeListener) {
        this.this$0 = chipGroup;
        this.val$listener = onCheckedChangeListener;
    }

    public void onCheckedChanged(com.google.android.material.chip.ChipGroup chipGroup, java.util.List list) {
        com.google.android.material.chip.ChipGroup chipGroup2 = this.this$0;
        com.google.android.material.internal.CheckableGroup checkableGroup = com.google.android.material.chip.ChipGroup.access$200(chipGroup2);
        boolean flag = checkableGroup.isSingleSelection();
        if (flag) {
            com.google.android.material.chip.ChipGroup$OnCheckedChangeListener onCheckedChangeListener = this.val$listener;
            com.google.android.material.chip.ChipGroup chipGroup3 = this.this$0;
            int value = chipGroup3.getCheckedChipId();
            onCheckedChangeListener.onCheckedChanged(chipGroup, value);
            return;
        }
    }
}
