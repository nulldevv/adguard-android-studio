package com.google.android.material.button;

/** MaterialButtonToggleGroup.java */
class MaterialButtonToggleGroup$PressedStateTracker implements com.google.android.material.button.MaterialButton$OnPressedChangeListener {
    final com.google.android.material.button.MaterialButtonToggleGroup this$0;

    private MaterialButtonToggleGroup$PressedStateTracker(com.google.android.material.button.MaterialButtonToggleGroup materialButtonToggleGroup) {
        this.this$0 = materialButtonToggleGroup;
    }

    public MaterialButtonToggleGroup$PressedStateTracker(com.google.android.material.button.MaterialButtonToggleGroup materialButtonToggleGroup, com.google.android.material.button.MaterialButtonToggleGroup$1 item) {
        this(materialButtonToggleGroup);
    }

    public void onPressedChanged(com.google.android.material.button.MaterialButton materialButton, boolean flag) {
        com.google.android.material.button.MaterialButtonToggleGroup materialButtonToggleGroup = this.this$0;
        ((android.view.View) materialButtonToggleGroup).invalidate();
    }
}
