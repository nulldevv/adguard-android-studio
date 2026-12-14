package com.google.android.material.chip;

/** R8$$SyntheticClass */
public final class a implements android.widget.CompoundButton.OnCheckedChangeListener {
    public final com.google.android.material.chip.Chip a;

    public a(com.google.android.material.chip.Chip chip) {
        this.a = chip;
    }

    public final void onCheckedChanged(android.widget.CompoundButton compoundButton, boolean flag) {
        com.google.android.material.chip.Chip chip = this.a;
        com.google.android.material.chip.Chip.a(chip, compoundButton, flag);
    }
}
