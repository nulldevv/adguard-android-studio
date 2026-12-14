package com.google.android.material.datepicker;

/** PickerFragment.java */
abstract class PickerFragment extends androidx.fragment.app.Fragment {
    protected final java.util.LinkedHashSet onSelectionChangedListeners;

    public PickerFragment() {
        super();
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        this.onSelectionChangedListeners = linkedHashSet;
    }

    public boolean addOnSelectionChangedListener(com.google.android.material.datepicker.OnSelectionChangedListener onSelectionChangedListener) {
        java.util.LinkedHashSet linkedHashSet = this.onSelectionChangedListeners;
        return ((java.util.AbstractCollection) linkedHashSet).add((Object) onSelectionChangedListener);
    }

    public void clearOnSelectionChangedListeners() {
        java.util.LinkedHashSet linkedHashSet = this.onSelectionChangedListeners;
        ((java.util.AbstractCollection) linkedHashSet).clear();
    }

    public abstract com.google.android.material.datepicker.DateSelector getDateSelector();

    public boolean removeOnSelectionChangedListener(com.google.android.material.datepicker.OnSelectionChangedListener onSelectionChangedListener) {
        java.util.LinkedHashSet linkedHashSet = this.onSelectionChangedListeners;
        return ((java.util.AbstractCollection) linkedHashSet).remove((Object) onSelectionChangedListener);
    }
}
