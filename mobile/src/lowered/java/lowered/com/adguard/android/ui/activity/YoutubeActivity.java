package lowered.com.adguard.android.ui.activity;

/** YoutubeActivity.kt (com.adguard.android.ui.activity.YoutubeActivity) */
public final class YoutubeActivity {
    /** Le7/g; */
    public Object configuration;
    /** LS4/e; */
    public Object currentNotificationId;
    /** Landroid/support/v4/media/session/MediaSessionCompat; */
    public Object mediaSession;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object notificationManager;
    /** Le7/g; */
    public Object distributionManager;
    /** Le7/g; */
    public Object localization;
    /** Le7/g; */
    public Object N;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.g3.BaseYoutubeActivity) self).$init();
        o0 = api.com.adguard.android.ui.activity.YoutubeActivity$a.$allocate();
        ((api.com.adguard.android.ui.activity.YoutubeActivity$a) o0).$init(self);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).configuration = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.activity.YoutubeActivity$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.YoutubeActivity$d) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).bus = o0;
        o0 = api.com.adguard.android.ui.activity.YoutubeActivity$e.$allocate();
        ((api.com.adguard.android.ui.activity.YoutubeActivity$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).notificationManager = o0;
        o0 = api.com.adguard.android.ui.activity.YoutubeActivity$f.$allocate();
        ((api.com.adguard.android.ui.activity.YoutubeActivity$f) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).distributionManager = o0;
        o0 = api.com.adguard.android.ui.activity.YoutubeActivity$g.$allocate();
        ((api.com.adguard.android.ui.activity.YoutubeActivity$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).localization = o0;
        o0 = api.com.adguard.android.ui.activity.YoutubeActivity$h.$allocate();
        ((api.com.adguard.android.ui.activity.YoutubeActivity$h) o0).$init(o1);
        o2 = api.androidx.lifecycle.ViewModelLazy.$allocate();
        o3 = api.I2.YoutubeViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.activity.YoutubeActivity$i.$allocate();
        ((api.com.adguard.android.ui.activity.YoutubeActivity$i) o4).$init(self);
        o5 = api.com.adguard.android.ui.activity.YoutubeActivity$j.$allocate();
        ((api.com.adguard.android.ui.activity.YoutubeActivity$j) o5).$init(o1, self);
        ((api.androidx.lifecycle.ViewModelLazy) o2).$init(o3, o4, o0, o5);
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).N = o2;
        return;
    }

    /** d0(Lcom/adguard/android/ui/activity/YoutubeActivity;)LF5/f; */
    public static Object d0(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.YoutubeActivity) arg1).getLocalization();
        return arg1;
    }

    /** e0(Lcom/adguard/android/ui/activity/YoutubeActivity;)Landroid/support/v4/media/session/MediaSessionCompat; */
    public static Object e0(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.YoutubeActivity) arg1).mediaSession;
        return arg1;
    }

    /** f0(Lcom/adguard/android/ui/activity/YoutubeActivity;F)V */
    public static void f0(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.g3.BaseYoutubeActivity) arg1).Y(Float.intBitsToFloat(bits1));
        return;
    }

    /** g0()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** k0()LG0/c; */
    public static Object getNotificationManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).notificationManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.G0.NotificationManager.class);
        return o0;
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).currentNotificationId;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).getNotificationManager();
                    ((api.S4.BaseNotificationManager) o1).k(o0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.activity.YoutubeActivity) self).currentNotificationId = o0;
                    return;
            }
        }
    }

    /** N()Lg3/d$d; */
    public static Object getConfiguration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).configuration;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.g3.BaseYoutubeActivity$d.class);
        return o0;
    }

    /** U()V */
    public static void U(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).getDistributionManager();
                    i0 = ((api.x.DistributionManager) o0).e();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.g5.Navigation.a;
                    o4 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o4).$init();
                    o0 = "open disabled youtube player dialog";
                    i2 = 1;
                    ((api.android.os.BaseBundle) o4).putBoolean(o0, i2);
                    o0 = api.e7.Unit.a;
                    i8 = 56;
                    i9 = 0;
                    o9 = null;
                    o3 = api.com.adguard.android.ui.activity.MainActivity.class;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = self;
                    api.g5.Navigation.x(o1, o2, o3, o4, o5, o6, i7, i8, o9);
                    ((api.android.app.Activity) self).finish();
                    return;
                case 2:
                    o0 = ((api.g3.BaseYoutubeActivity) self).getVideoId();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = api.z.EventRefererPage.YoutubePlayerScreen;
                    block = 5; continue;
                case 4:
                    o0 = api.z.EventRefererPage.YoutubePlayerFailedScreen;
                case 5:
                    o1 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).getBus();
                    ((api.com.adguard.android.ui.activity.YoutubeActivity) self).b(self, o1, o0);
                    o1 = ((api.g3.BaseYoutubeActivity) self).getVideoId();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).getVm();
                    ((api.com.adguard.android.ui.activity.YoutubeActivity) self).i(o1, o0);
                case 7:
                    ((api.g3.BaseYoutubeActivity) self).$parent$U();
                    return;
            }
        }
    }

    /** a0()V */
    public static void a0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.g3.BaseYoutubeActivity) self).$parent$a0();
        o0 = api.z.EventRefererPage.YoutubePlayerFailedScreen;
        o1 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).getBus();
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).b(self, o1, o0);
        o1 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).getVm();
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).i(o1, o0);
        return;
    }

    /** b(Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.d(self, arg1, arg2, arg3);
        return;
    }

    /** b0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;ZFF)V */
    public static void b0(Object self, Object videoTitle, Object channel, Object thumbnail, int playing, float currentTime, float duration) throws Throwable {
        int bits5 = Float.floatToRawIntBits(currentTime);
        int bits6 = Float.floatToRawIntBits(duration);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA4 = null, oA6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (videoTitle == null) { block = 7; continue; }
                case 1:
                    if (channel != null) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    ((api.com.adguard.android.ui.activity.YoutubeActivity) self).o0(videoTitle, channel, thumbnail, playing, Float.intBitsToFloat(bits5), Float.intBitsToFloat(bits6));
                    o7 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).currentNotificationId;
                    if (o7 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).getNotificationManager();
                    o1 = api.G0.ChannelInfo.Media;
                    o3 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).m0(videoTitle, channel, thumbnail, playing);
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = o7;
                    api.S4.NotificationManager$a.c(o0, o1, o2, o3, o4, i5, o6);
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).getNotificationManager();
                    o1 = api.G0.ChannelInfo.Media;
                    o2 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).m0(videoTitle, channel, thumbnail, playing);
                    i3 = 4;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    videoTitle = o0;
                    channel = o1;
                    thumbnail = o2;
                    oA4 = o5;
                    bits5 = i3;
                    oA6 = o4;
                    o7 = api.S4.NotificationManager$a.b(videoTitle, channel, thumbnail, oA4, bits5, oA6);
                case 6:
                    ((api.com.adguard.android.ui.activity.YoutubeActivity) self).currentNotificationId = o7;
                    return;
                case 7:
                    o0 = api.g3.BaseYoutubeActivity.O();
                    o1 = "Some meta info is null, not showing notification";
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1);
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).h0();
        return o0;
    }

    /** h0()Lz/e; */
    public static Object h0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.OtherActivityScreen;
        return o0;
    }

    /** i(LM5/a;LJ3/k;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.b(self, arg1, arg2);
        return;
    }

    /** i0()Lx/a; */
    public static Object getDistributionManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).distributionManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x.DistributionManager.class);
        return o0;
    }

    /** j0()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** l0()LI2/f0; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).N;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.YoutubeViewModel.class);
        return o0;
    }

    /** m0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Z)Lkotlin/jvm/functions/Function2; */
    public static Object m0(Object self, Object videoTitle, Object channel, Object thumbnail, int playing) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA4 = null;
        int i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (playing == 0) { block = 3; continue; }
                case 1:
                    playing = api.e.e.u3;
                case 2:
                    i5 = playing;
                    block = 4; continue;
                case 3:
                    playing = api.e.e.v3;
                    block = 2; continue;
                case 4:
                    oA4 = api.com.adguard.android.ui.activity.YoutubeActivity$b.$allocate();
                    o0 = oA4;
                    o1 = videoTitle;
                    o2 = channel;
                    o3 = self;
                    o4 = thumbnail;
                    ((api.com.adguard.android.ui.activity.YoutubeActivity$b) o0).$init(o1, o2, o3, o4, i5);
                    return oA4;
            }
        }
    }

    /** n0()V */
    public static void n0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.android.support.v4.media.session.MediaSessionCompat.$allocate();
        o1 = "AdGuardYouTubePlayer";
        ((api.android.support.v4.media.session.MediaSessionCompat) o0).$init(self, o1);
        i1 = 1;
        ((api.android.support.v4.media.session.MediaSessionCompat) o0).g(i1);
        o1 = api.com.adguard.android.ui.activity.YoutubeActivity$c.$allocate();
        ((api.com.adguard.android.ui.activity.YoutubeActivity$c) o1).$init(self);
        ((api.android.support.v4.media.session.MediaSessionCompat) o0).h(o1);
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).mediaSession = o0;
        return;
    }

    /** o0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;ZFF)V */
    public static void o0(Object self, Object title, Object artist, Object albumArt, int playing, float currentTime, float duration) throws Throwable {
        int bits5 = Float.floatToRawIntBits(currentTime);
        int bits6 = Float.floatToRawIntBits(duration);
        Object o0 = null, o1 = null, o2 = null, oA5 = null;
        int iA2 = 0, iA3 = 0;
        long l1 = 0L, lA2 = 0L, lA4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).mediaSession;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.android.support.v4.media.MediaMetadataCompat$b.$allocate();
                    ((api.android.support.v4.media.MediaMetadataCompat$b) o1).$init();
                    o2 = "android.media.metadata.TITLE";
                    title = ((api.android.support.v4.media.MediaMetadataCompat$b) o1).d(o2, title);
                    o1 = "android.media.metadata.ARTIST";
                    title = ((api.android.support.v4.media.MediaMetadataCompat$b) title).d(o1, artist);
                    artist = "android.media.metadata.ALBUM_ART";
                    title = ((api.android.support.v4.media.MediaMetadataCompat$b) title).b(artist, albumArt);
                    iA2 = 1000;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    bits6 = Float.floatToRawIntBits(Float.intBitsToFloat(bits6) * Float.intBitsToFloat(iA2));
                    l1 = (long) Float.intBitsToFloat(bits6);
                    albumArt = "android.media.metadata.DURATION";
                    title = ((api.android.support.v4.media.MediaMetadataCompat$b) title).c(albumArt, l1);
                    title = ((api.android.support.v4.media.MediaMetadataCompat$b) title).a();
                    ((api.android.support.v4.media.session.MediaSessionCompat) o0).j(title);
                    title = api.android.support.v4.media.session.PlaybackStateCompat$b.$allocate();
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) title).$init();
                    if (playing == 0) { block = 4; continue; }
                case 3:
                    iA3 = 3;
                    block = 5; continue;
                case 4:
                    iA3 = 2;
                case 5:
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) * Float.intBitsToFloat(iA2));
                    lA4 = (long) Float.intBitsToFloat(bits5);
                    iA2 = 0x3f800000;
                    title = ((api.android.support.v4.media.session.PlaybackStateCompat$b) title).d(iA3, lA4, Float.intBitsToFloat(iA2));
                    lA2 = 775L;
                    title = ((api.android.support.v4.media.session.PlaybackStateCompat$b) title).c(lA2);
                    artist = api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$b.$allocate();
                    iA3 = api.e.l.GF;
                    albumArt = ((api.android.content.Context) self).getString(iA3);
                    playing = api.e.e.t3;
                    oA5 = "com.adguard.youtube.STOP_PLAYBACK";
                    ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$b) artist).$init(oA5, albumArt, playing);
                    artist = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$b) artist).a();
                    title = ((api.android.support.v4.media.session.PlaybackStateCompat$b) title).a(artist);
                    title = ((api.android.support.v4.media.session.PlaybackStateCompat$b) title).b();
                    ((api.android.support.v4.media.session.MediaSessionCompat) o0).k(title);
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        ((api.g3.BaseYoutubeActivity) self).onCreate(savedInstanceState);
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).n0();
        return;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g3.BaseYoutubeActivity) self).onDestroy();
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).mediaSession;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.support.v4.media.session.MediaSessionCompat) o0).f();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.activity.YoutubeActivity) self).mediaSession = o0;
                    return;
            }
        }
    }
}
