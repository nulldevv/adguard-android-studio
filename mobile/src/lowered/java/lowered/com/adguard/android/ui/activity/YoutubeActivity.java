package lowered.com.adguard.android.ui.activity;

/** com.adguard.android.ui.activity.YoutubeActivity */
public final class YoutubeActivity {
    /** Le7/g; */
    public Object G;
    /** LS4/e; */
    public Object H;
    /** Landroid/support/v4/media/session/MediaSessionCompat; */
    public Object I;
    /** Le7/g; */
    public Object J;
    /** Le7/g; */
    public Object K;
    /** Le7/g; */
    public Object L;
    /** Le7/g; */
    public Object M;
    /** Le7/g; */
    public Object N;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.g3.d) self).$init();
        o0 = api.com.adguard.android.ui.activity.YoutubeActivity$a.$allocate();
        ((api.com.adguard.android.ui.activity.YoutubeActivity$a) o0).$init(self);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).G = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.activity.YoutubeActivity$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.YoutubeActivity$d) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).J = o0;
        o0 = api.com.adguard.android.ui.activity.YoutubeActivity$e.$allocate();
        ((api.com.adguard.android.ui.activity.YoutubeActivity$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).K = o0;
        o0 = api.com.adguard.android.ui.activity.YoutubeActivity$f.$allocate();
        ((api.com.adguard.android.ui.activity.YoutubeActivity$f) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).L = o0;
        o0 = api.com.adguard.android.ui.activity.YoutubeActivity$g.$allocate();
        ((api.com.adguard.android.ui.activity.YoutubeActivity$g) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).M = o0;
        o0 = api.com.adguard.android.ui.activity.YoutubeActivity$h.$allocate();
        ((api.com.adguard.android.ui.activity.YoutubeActivity$h) o0).$init(o1);
        o2 = api.androidx.lifecycle.ViewModelLazy.$allocate();
        o3 = api.I2.f0.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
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
        arg1 = ((api.com.adguard.android.ui.activity.YoutubeActivity) arg1).j0();
        return arg1;
    }

    /** e0(Lcom/adguard/android/ui/activity/YoutubeActivity;)Landroid/support/v4/media/session/MediaSessionCompat; */
    public static Object e0(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.YoutubeActivity) arg1).I;
        return arg1;
    }

    /** f0(Lcom/adguard/android/ui/activity/YoutubeActivity;F)V */
    public static void f0(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.g3.d) arg1).Y(Float.intBitsToFloat(bits1));
        return;
    }

    /** g0()Lm3/e; */
    public static Object g0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).J;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.e.class);
        return o0;
    }

    /** k0()LG0/c; */
    public static Object k0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).K;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.G0.c.class);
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
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).H;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).k0();
                    ((api.S4.b) o1).k(o0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.activity.YoutubeActivity) self).H = o0;
                    return;
            }
        }
    }

    /** N()Lg3/d$d; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).G;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.g3.d$d.class);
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
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).i0();
                    i0 = ((api.x.a) o0).e();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.g5.k.a;
                    o4 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o4).$init();
                    o0 = "open disabled youtube player dialog";
                    i2 = 1;
                    ((api.android.os.BaseBundle) o4).putBoolean(o0, i2);
                    o0 = api.e7.E.a;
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
                    api.g5.k.x(o1, o2, o3, o4, o5, o6, i7, i8, o9);
                    ((api.android.app.Activity) self).finish();
                    return;
                case 2:
                    o0 = ((api.g3.d) self).P();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = api.z.e.YoutubePlayerScreen;
                    block = 5; continue;
                case 4:
                    o0 = api.z.e.YoutubePlayerFailedScreen;
                case 5:
                    o1 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).g0();
                    ((api.com.adguard.android.ui.activity.YoutubeActivity) self).b(self, o1, o0);
                    o1 = ((api.g3.d) self).P();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).l0();
                    ((api.com.adguard.android.ui.activity.YoutubeActivity) self).i(o1, o0);
                case 7:
                    ((api.g3.d) self).$parent$U();
                    return;
            }
        }
    }

    /** a0()V */
    public static void a0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.g3.d) self).$parent$a0();
        o0 = api.z.e.YoutubePlayerFailedScreen;
        o1 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).g0();
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).b(self, o1, o0);
        o1 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).l0();
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).i(o1, o0);
        return;
    }

    /** b(Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.d(self, arg1, arg2, arg3);
        return;
    }

    /** b0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;ZFF)V */
    public static void b0(Object self, Object arg1, Object arg2, Object arg3, int arg4, float arg5, float arg6) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA4 = null, oA6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    ((api.com.adguard.android.ui.activity.YoutubeActivity) self).o0(arg1, arg2, arg3, arg4, Float.intBitsToFloat(bits5), Float.intBitsToFloat(bits6));
                    o7 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).H;
                    if (o7 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).k0();
                    o1 = api.G0.a.Media;
                    o3 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).m0(arg1, arg2, arg3, arg4);
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = o7;
                    api.S4.f$a.c(o0, o1, o2, o3, o4, i5, o6);
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).k0();
                    o1 = api.G0.a.Media;
                    o2 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).m0(arg1, arg2, arg3, arg4);
                    i3 = 4;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    arg1 = o0;
                    arg2 = o1;
                    arg3 = o2;
                    oA4 = o5;
                    bits5 = i3;
                    oA6 = o4;
                    o7 = api.S4.f$a.b(arg1, arg2, arg3, oA4, bits5, oA6);
                case 6:
                    ((api.com.adguard.android.ui.activity.YoutubeActivity) self).H = o7;
                    return;
                case 7:
                    o0 = api.g3.d.O();
                    o1 = "Some meta info is null, not showing notification";
                    ((api.C3.a) o0).warn(o1);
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
        o0 = api.z.e.OtherActivityScreen;
        return o0;
    }

    /** i(LM5/a;LJ3/k;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.b(self, arg1, arg2);
        return;
    }

    /** i0()Lx/a; */
    public static Object i0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).L;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x.a.class);
        return o0;
    }

    /** j0()LF5/f; */
    public static Object j0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).M;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.f.class);
        return o0;
    }

    /** l0()LI2/f0; */
    public static Object l0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).N;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.f0.class);
        return o0;
    }

    /** m0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Z)Lkotlin/jvm/functions/Function2; */
    public static Object m0(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA4 = null;
        int i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == 0) { block = 3; continue; }
                case 1:
                    arg4 = api.e.e.u3;
                case 2:
                    i5 = arg4;
                    block = 4; continue;
                case 3:
                    arg4 = api.e.e.v3;
                    block = 2; continue;
                case 4:
                    oA4 = api.com.adguard.android.ui.activity.YoutubeActivity$b.$allocate();
                    o0 = oA4;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = self;
                    o4 = arg3;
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
        ((api.com.adguard.android.ui.activity.YoutubeActivity) self).I = o0;
        return;
    }

    /** o0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;ZFF)V */
    public static void o0(Object self, Object arg1, Object arg2, Object arg3, int arg4, float arg5, float arg6) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        Object o0 = null, o1 = null, o2 = null, oA5 = null;
        int iA2 = 0, iA3 = 0;
        long l1 = 0L, lA2 = 0L, lA4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).I;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.android.support.v4.media.MediaMetadataCompat$b.$allocate();
                    ((api.android.support.v4.media.MediaMetadataCompat$b) o1).$init();
                    o2 = "android.media.metadata.TITLE";
                    arg1 = ((api.android.support.v4.media.MediaMetadataCompat$b) o1).d(o2, arg1);
                    o1 = "android.media.metadata.ARTIST";
                    arg1 = ((api.android.support.v4.media.MediaMetadataCompat$b) arg1).d(o1, arg2);
                    arg2 = "android.media.metadata.ALBUM_ART";
                    arg1 = ((api.android.support.v4.media.MediaMetadataCompat$b) arg1).b(arg2, arg3);
                    iA2 = 1000;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    bits6 = Float.floatToRawIntBits(Float.intBitsToFloat(bits6) * Float.intBitsToFloat(iA2));
                    l1 = (long) Float.intBitsToFloat(bits6);
                    arg3 = "android.media.metadata.DURATION";
                    arg1 = ((api.android.support.v4.media.MediaMetadataCompat$b) arg1).c(arg3, l1);
                    arg1 = ((api.android.support.v4.media.MediaMetadataCompat$b) arg1).a();
                    ((api.android.support.v4.media.session.MediaSessionCompat) o0).j(arg1);
                    arg1 = api.android.support.v4.media.session.PlaybackStateCompat$b.$allocate();
                    ((api.android.support.v4.media.session.PlaybackStateCompat$b) arg1).$init();
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    iA3 = 3;
                    block = 5; continue;
                case 4:
                    iA3 = 2;
                case 5:
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) * Float.intBitsToFloat(iA2));
                    lA4 = (long) Float.intBitsToFloat(bits5);
                    iA2 = 0x3f800000;
                    arg1 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) arg1).d(iA3, lA4, Float.intBitsToFloat(iA2));
                    lA2 = 775L;
                    arg1 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) arg1).c(lA2);
                    arg2 = api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$b.$allocate();
                    iA3 = api.e.l.GF;
                    arg3 = ((api.android.content.Context) self).getString(iA3);
                    arg4 = api.e.e.t3;
                    oA5 = "com.adguard.youtube.STOP_PLAYBACK";
                    ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$b) arg2).$init(oA5, arg3, arg4);
                    arg2 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$b) arg2).a();
                    arg1 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) arg1).a(arg2);
                    arg1 = ((api.android.support.v4.media.session.PlaybackStateCompat$b) arg1).b();
                    ((api.android.support.v4.media.session.MediaSessionCompat) o0).k(arg1);
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        ((api.g3.d) self).$parent$onCreate(arg1);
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
                    ((api.g3.d) self).$parent$onDestroy();
                    o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity) self).I;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.support.v4.media.session.MediaSessionCompat) o0).f();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.activity.YoutubeActivity) self).I = o0;
                    return;
            }
        }
    }
}
