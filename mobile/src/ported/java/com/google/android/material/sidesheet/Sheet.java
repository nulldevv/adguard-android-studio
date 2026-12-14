package com.google.android.material.sidesheet;

/** Sheet.java */
interface Sheet {
    public static final int EDGE_RIGHT = 0;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_EXPANDED = 3;
    public static final int STATE_HIDDEN = 5;
    public static final int STATE_SETTLING = 2;

    void addCallback(com.google.android.material.sidesheet.SheetCallback sheetCallback);

    int getState();

    void removeCallback(com.google.android.material.sidesheet.SheetCallback sheetCallback);

    void setState(int value);
}
