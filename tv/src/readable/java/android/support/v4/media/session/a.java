package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IInterface;
import android.support.v4.media.MediaMetadataCompat;
import java.util.List;

/** IMediaControllerCallback.java */
public interface a extends IInterface {
    void F(boolean flag);

    void I(boolean flag);

    void K(CharSequence charSequence);

    void N();

    void P(MediaMetadataCompat mediaMetadataCompat);

    void R(int number);

    void X(int number);

    void j0(PlaybackStateCompat playbackStateCompat);

    void k0(String text, Bundle bundle);

    void m0(ParcelableVolumeInfo parcelableVolumeInfo);

    void r();

    void s(Bundle bundle);

    void t(List list);
}
