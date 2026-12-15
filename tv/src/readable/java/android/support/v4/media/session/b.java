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
    void A(String text, Bundle bundle);

    void B();

    void D(Uri uri, Bundle bundle);

    void E(long number);

    void G(float amount);

    boolean H(KeyEvent keyEvent);

    void L(int number, int number2, String text);

    void M(RatingCompat ratingCompat, Bundle bundle);

    void O(MediaDescriptionCompat mediaDescriptionCompat, int number);

    void Q(boolean flag);

    PlaybackStateCompat S();

    int T();

    void U(int number);

    boolean V();

    void Y();

    void Z(String text, Bundle bundle, MediaSessionCompat$ResultReceiverWrapper resultReceiverWrapper);

    void a();

    List a0();

    void b(String text, Bundle bundle);

    void b0(int number);

    void c(a value);

    void c0();

    int d0();

    boolean e();

    void e0(long number);

    void f(RatingCompat ratingCompat);

    void f0(boolean flag);

    ParcelableVolumeInfo g0();

    Bundle getExtras();

    long getFlags();

    MediaMetadataCompat getMetadata();

    String getPackageName();

    String getTag();

    void h(int number, int number2, String text);

    void i(Uri uri, Bundle bundle);

    void i0(int number);

    void j(MediaDescriptionCompat mediaDescriptionCompat);

    boolean k();

    void l(MediaDescriptionCompat mediaDescriptionCompat);

    PendingIntent m();

    int n();

    void next();

    void p(String text, Bundle bundle);

    void previous();

    void q();

    void stop();

    CharSequence u();

    void w(String text, Bundle bundle);

    Bundle x();

    void y(a value);

    void z(String text, Bundle bundle);
}
