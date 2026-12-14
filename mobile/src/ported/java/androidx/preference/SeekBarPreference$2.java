package androidx.preference;

/** SeekBarPreference.java */
class SeekBarPreference$2 implements android.view.View.OnKeyListener {
    final androidx.preference.SeekBarPreference this$0;

    public SeekBarPreference$2(androidx.preference.SeekBarPreference seekBarPreference) {
        this.this$0 = seekBarPreference;
    }

    public boolean onKey(android.view.View view, int value, android.view.KeyEvent keyEvent) {
        int value2 = keyEvent.getAction();
        if (value2 == 0) {
            androidx.preference.SeekBarPreference seekBarPreference = this.this$0;
            boolean flag = seekBarPreference.mAdjustable;
            if (flag) {
                if (value == 23) {
                    return false;
                }
                if (value != 66) {
                    android.widget.SeekBar seekBar = seekBarPreference.mSeekBar;
                    if (seekBar != null) {
                        return ((android.view.View) seekBar).onKeyDown(value, keyEvent);
                    }
                    io.sentry.android.core.w0.d("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
                    return false;
                }
                return false;
            }
            if (value == 21) {
                return false;
            }
            if (value != 22) {
                if (value == 23) {
                    return false;
                }
                if (value != 66) {
                    android.widget.SeekBar seekBar2 = seekBarPreference.mSeekBar;
                    if (seekBar2 != null) {
                        return ((android.view.View) seekBar2).onKeyDown(value, keyEvent);
                    }
                    io.sentry.android.core.w0.d("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
