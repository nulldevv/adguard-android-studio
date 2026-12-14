package com.google.android.material.chip;

/** ChipGroup.java */
class ChipGroup$PassThroughHierarchyChangeListener implements android.view.ViewGroup.OnHierarchyChangeListener {
    private android.view.ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener;
    final com.google.android.material.chip.ChipGroup this$0;

    private ChipGroup$PassThroughHierarchyChangeListener(com.google.android.material.chip.ChipGroup chipGroup) {
        this.this$0 = chipGroup;
    }

    public ChipGroup$PassThroughHierarchyChangeListener(com.google.android.material.chip.ChipGroup chipGroup, com.google.android.material.chip.ChipGroup$1 item) {
        this(chipGroup);
    }

    public static android.view.ViewGroup.OnHierarchyChangeListener access$302(com.google.android.material.chip.ChipGroup$PassThroughHierarchyChangeListener passThroughHierarchyChangeListener, android.view.ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        passThroughHierarchyChangeListener.onHierarchyChangeListener = onHierarchyChangeListener;
        return onHierarchyChangeListener;
    }

    public void onChildViewAdded(android.view.View view, android.view.View view2) {
        com.google.android.material.chip.ChipGroup chipGroup = this.this$0;
        if (view != chipGroup) {
            android.view.ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener2 = this.onHierarchyChangeListener;
            if (onHierarchyChangeListener2 == null) {
                return;
            }
            onHierarchyChangeListener2.onChildViewAdded(view, view2);
            return;
        }
        boolean flag = view2 instanceof com.google.android.material.chip.Chip;
        if (!flag) {
            android.view.ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener3 = this.onHierarchyChangeListener;
            if (onHierarchyChangeListener3 == null) {
                return;
            }
            onHierarchyChangeListener3.onChildViewAdded(view, view2);
            return;
        }
        int value = view2.getId();
        if (value != -1) {
            com.google.android.material.chip.ChipGroup chipGroup2 = this.this$0;
            com.google.android.material.internal.CheckableGroup checkableGroup = com.google.android.material.chip.ChipGroup.access$200(chipGroup2);
            com.google.android.material.chip.Chip chip = (com.google.android.material.chip.Chip) view2;
            checkableGroup.addCheckable((com.google.android.material.internal.MaterialCheckable) chip);
            android.view.ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener4 = this.onHierarchyChangeListener;
            if (onHierarchyChangeListener4 == null) {
                return;
            }
            onHierarchyChangeListener4.onChildViewAdded(view, view2);
            return;
        }
        int value2 = androidx.core.view.ViewCompat.generateViewId();
        view2.setId(value2);
        com.google.android.material.chip.ChipGroup chipGroup3 = this.this$0;
        com.google.android.material.internal.CheckableGroup checkableGroup2 = com.google.android.material.chip.ChipGroup.access$200(chipGroup3);
        com.google.android.material.chip.Chip chip2 = (com.google.android.material.chip.Chip) view2;
        checkableGroup2.addCheckable((com.google.android.material.internal.MaterialCheckable) chip2);
        android.view.ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener5 = this.onHierarchyChangeListener;
        if (onHierarchyChangeListener5 == null) {
            return;
        }
        onHierarchyChangeListener5.onChildViewAdded(view, view2);
    }

    public void onChildViewRemoved(android.view.View view, android.view.View view2) {
        com.google.android.material.chip.ChipGroup chipGroup = this.this$0;
        if (view != chipGroup) {
            android.view.ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener2 = this.onHierarchyChangeListener;
            if (onHierarchyChangeListener2 == null) {
                return;
            }
            onHierarchyChangeListener2.onChildViewRemoved(view, view2);
            return;
        }
        boolean flag = view2 instanceof com.google.android.material.chip.Chip;
        if (!flag) {
            android.view.ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener3 = this.onHierarchyChangeListener;
            if (onHierarchyChangeListener3 == null) {
                return;
            }
            onHierarchyChangeListener3.onChildViewRemoved(view, view2);
            return;
        }
        com.google.android.material.internal.CheckableGroup checkableGroup = com.google.android.material.chip.ChipGroup.access$200(chipGroup);
        com.google.android.material.chip.Chip chip = (com.google.android.material.chip.Chip) view2;
        checkableGroup.removeCheckable((com.google.android.material.internal.MaterialCheckable) chip);
        android.view.ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener4 = this.onHierarchyChangeListener;
        if (onHierarchyChangeListener4 == null) {
            return;
        }
        onHierarchyChangeListener4.onChildViewRemoved(view, view2);
    }
}
