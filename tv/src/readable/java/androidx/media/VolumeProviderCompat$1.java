package androidx.media;

import android.media.VolumeProvider;

/** VolumeProviderCompat.java */
class VolumeProviderCompat$1 extends VolumeProvider {
    final VolumeProviderCompat this$0;

    public VolumeProviderCompat$1(VolumeProviderCompat this$0, int number, int number2, int number3, String text) {
        super(number, number2, number3, text);
        this.this$0 = this$0;
    }

    public void onAdjustVolume(int number) {
        this.this$0.onAdjustVolume(number);
    }

    public void onSetVolumeTo(int number) {
        this.this$0.onSetVolumeTo(number);
    }
}
