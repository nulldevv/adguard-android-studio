package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IInterface;
import android.support.v4.media.MediaMetadataCompat;
import java.util.List;

/** IMediaControllerCallback.java */
public interface a extends IInterface {
    void H(boolean flag);

    void K(boolean flag);

    void M(CharSequence charSequence);

    void P();

    void R(MediaMetadataCompat mediaMetadataCompat);

    void T(int number);

    void Y(int number);

    void j0(PlaybackStateCompat playbackStateCompat);

    void k0(String text, Bundle bundle);

    void m0(ParcelableVolumeInfo parcelableVolumeInfo);

    void t();

    void u(Bundle bundle);

    void v(List list);
}
