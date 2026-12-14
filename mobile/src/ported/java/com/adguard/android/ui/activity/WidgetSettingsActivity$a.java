package com.adguard.android.ui.activity;

/** WidgetSettingsActivity.kt */
public final class WidgetSettingsActivity$a implements android.widget.SeekBar.OnSeekBarChangeListener {
    public final android.widget.TextView a;
    public int b;

    public WidgetSettingsActivity$a(android.widget.TextView percents) {
        kotlin.jvm.internal.p.g((Object) percents, "percents");
        this.a = percents;
        this.b = 255;
    }

    public final int a() {
        return this.b;
    }

    public void onProgressChanged(android.widget.SeekBar seekBar, int value, boolean flag) {
        float value2 = (float) value;
        float value3 = (float) 100;
        float value4 = (value2 / value3);
        float value5 = (float) 255;
        float value6 = (value4 * value5);
        int value7 = v7.a.d(value6);
        int value8 = (255 - value7);
        this.b = value8;
        android.widget.TextView textView = this.a;
        kotlin.jvm.internal.L item = kotlin.jvm.internal.L.a;
        java.util.Locale locale = java.util.Locale.US;
        Integer integer = Integer.valueOf(value);
        Object[] array = new Object[] {integer};
        Object[] array2 = java.util.Arrays.copyOf(array, 1);
        String text = String.format(locale, "%d%%", array2);
        kotlin.jvm.internal.p.f((Object) text, "format(...)");
        textView.setText((CharSequence) text);
    }

    public void onStartTrackingTouch(android.widget.SeekBar seekBar) {

    }

    public void onStopTrackingTouch(android.widget.SeekBar seekBar) {

    }
}
