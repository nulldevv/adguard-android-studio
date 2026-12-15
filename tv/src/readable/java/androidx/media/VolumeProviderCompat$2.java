package androidx.media;

import android.media.VolumeProvider;

/** VolumeProviderCompat.java */
class VolumeProviderCompat$2 extends VolumeProvider {
    final VolumeProviderCompat this$0;

    public VolumeProviderCompat$2(VolumeProviderCompat this$0, int number, int number2, int number3) {
        super(number, number2, number3);
        this.this$0 = this$0;
    }

    public void onAdjustVolume(int number) {
        this.this$0.onAdjustVolume(number);
    }

    public void onSetVolumeTo(int number) {
        this.this$0.onSetVolumeTo(number);
    }
}
