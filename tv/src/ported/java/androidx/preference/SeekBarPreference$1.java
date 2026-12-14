package androidx.preference;

/** SeekBarPreference.java */
class SeekBarPreference$1 implements android.widget.SeekBar.OnSeekBarChangeListener {
    final androidx.preference.SeekBarPreference this$0;

    public SeekBarPreference$1(androidx.preference.SeekBarPreference seekBarPreference) {
        this.this$0 = seekBarPreference;
    }

    public void onProgressChanged(android.widget.SeekBar seekBar, int value, boolean flag) {
        if (!flag) {
            androidx.preference.SeekBarPreference seekBarPreference = this.this$0;
            int value2 = seekBarPreference.mMin;
            int value3 = (value + value2);
            seekBarPreference.updateLabelValue(value3);
            return;
        }
        androidx.preference.SeekBarPreference seekBarPreference2 = this.this$0;
        boolean flag2 = seekBarPreference2.mUpdatesContinuously;
        if (flag2) {
            seekBarPreference2.syncValueInternal(seekBar);
            return;
        }
        boolean flag3 = seekBarPreference2.mTrackingTouch;
        if (flag3) {
            androidx.preference.SeekBarPreference seekBarPreference3 = this.this$0;
            int value4 = seekBarPreference3.mMin;
            int value5 = (value + value4);
            seekBarPreference3.updateLabelValue(value5);
            return;
        }
        seekBarPreference2.syncValueInternal(seekBar);
    }

    public void onStartTrackingTouch(android.widget.SeekBar seekBar) {
        androidx.preference.SeekBarPreference seekBarPreference = this.this$0;
        seekBarPreference.mTrackingTouch = true;
    }

    public void onStopTrackingTouch(android.widget.SeekBar seekBar) {
        androidx.preference.SeekBarPreference seekBarPreference = this.this$0;
        seekBarPreference.mTrackingTouch = false;
        int value = ((android.widget.ProgressBar) seekBar).getProgress();
        androidx.preference.SeekBarPreference seekBarPreference2 = this.this$0;
        int value2 = seekBarPreference2.mMin;
        int value3 = (value + value2);
        int value4 = seekBarPreference2.mSeekBarValue;
        if (value3 == value4) {
            return;
        }
        seekBarPreference2.syncValueInternal(seekBar);
    }
}
