package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper;
import android.view.KeyEvent;
import java.util.List;

/** IMediaSession.java */
public interface b extends IInterface {
    void A(a value);

    void B(String text, Bundle bundle);

    void C(String text, Bundle bundle);

    void D();

    void F(Uri uri, Bundle bundle);

    void G(long number);

    void I(float amount);

    boolean J(KeyEvent keyEvent);

    void N(int number, int number2, String text);

    void O(RatingCompat ratingCompat, Bundle bundle);

    void Q(MediaDescriptionCompat mediaDescriptionCompat, int number);

    void S(boolean flag);

    int U();

    void V(int number);

    boolean W();

    void Z(String text, Bundle bundle, MediaSessionCompat$ResultReceiverWrapper resultReceiverWrapper);

    void a();

    List a0();

    PlaybackStateCompat b();

    void b0(int number);

    void c();

    void c0();

    void d(String text, Bundle bundle);

    int d0();

    void e(a value);

    void e0(long number);

    void f0(boolean flag);

    boolean g();

    ParcelableVolumeInfo g0();

    Bundle getExtras();

    long getFlags();

    MediaMetadataCompat getMetadata();

    String getPackageName();

    String getTag();

    void h(RatingCompat ratingCompat);

    void i0(int number);

    void j(int number, int number2, String text);

    void k(Uri uri, Bundle bundle);

    void l(MediaDescriptionCompat mediaDescriptionCompat);

    boolean m();

    void n(MediaDescriptionCompat mediaDescriptionCompat);

    void next();

    PendingIntent o();

    int p();

    void previous();

    void r(String text, Bundle bundle);

    void s();

    void stop();

    CharSequence w();

    void y(String text, Bundle bundle);

    Bundle z();
}
