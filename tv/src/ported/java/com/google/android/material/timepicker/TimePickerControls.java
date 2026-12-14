package com.google.android.material.timepicker;

/** TimePickerControls.java */
interface TimePickerControls {
    void setActiveSelection(int value);

    void setHandRotation(float value);

    void setValues(String[] array, int value);

    void updateTime(int value, int value2, int value3);
}
