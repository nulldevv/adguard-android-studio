package com.google.android.material.internal;

/** MaterialCheckable.java */
public interface MaterialCheckable extends android.widget.Checkable {
    int getId();

    void setInternalOnCheckedChangeListener(com.google.android.material.internal.MaterialCheckable$OnCheckedChangeListener onCheckedChangeListener);
}
