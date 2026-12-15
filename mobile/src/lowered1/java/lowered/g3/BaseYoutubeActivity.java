package lowered.g3;

/** BaseYoutubeActivity.kt (g3.d) */
public final class BaseYoutubeActivity {
    /** Lg3/d$a; */
    public static Object D;
    /** LC3/a; */
    public static Object E;
    /** Ljava/util/Set; */
    public static Object F;
    /** Landroid/widget/TextView; */
    public Object errorButton;
    /** Lg3/d$c; */
    public Object youTubePlayerListener;
    /** Lg3/d$b; */
    public Object youTubeFullScreenListener;
    /** Lg3/d$d; */
    public Object configuration;
    public String videoId;
    /** Lu6/e; */
    public Object youTubePlayer;
    public String savedVideoId;
    public String videoTitle;
    public String videoChannel;
    /** Landroid/graphics/Bitmap; */
    public Object videoThumbnail;
    /** Lg3/d$e; */
    public Object fullscreenBackCallback;
    public boolean isFullscreen;
    /** Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView; */
    public Object youTubePlayerView;
    /** Landroid/widget/FrameLayout; */
    public Object fullScreenViewContainer;
    /** Landroid/view/View; */
    public Object playerUiContainer;
    /** Lg3/f; */
    public Object playbackReceiver;
    /** Lg3/e; */
    public Object fullScreenHelper;
    /** Lu6/d; */
    public Object currentState;
    public float currentVideoTime;
    public float videoDuration;
    /** Landroid/widget/ImageView; */
    public Object errorIcon;
    /** Landroid/widget/TextView; */
    public Object errorSummary;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.g3.BaseYoutubeActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g3.BaseYoutubeActivity$a) o0).$init(o1);
        api.g3.BaseYoutubeActivity.D = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.g3.BaseYoutubeActivity.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.g3.BaseYoutubeActivity.E = o0;
        o0 = "youtube.com";
        o1 = "youtu.be";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.f7.V.i(o0);
        api.g3.BaseYoutubeActivity.F = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        ((api.androidx.appcompat.app.AppCompatActivity) self).$init();
        o6 = api.g3.BaseYoutubeActivity$d.$allocate();
        i4 = 7;
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o6;
        ((api.g3.BaseYoutubeActivity$d) o0).$init(i1, o2, i3, i4, o5);
        ((api.g3.BaseYoutubeActivity) self).configuration = o6;
        o0 = api.g3.BaseYoutubeActivity$e.$allocate();
        ((api.g3.BaseYoutubeActivity$e) o0).$init(self);
        ((api.g3.BaseYoutubeActivity) self).fullscreenBackCallback = o0;
        o0 = api.g3.FullScreenHelper.$allocate();
        o1 = new api.android.view.View[i1];
        ((api.g3.FullScreenHelper) o0).$init(self, o1);
        ((api.g3.BaseYoutubeActivity) self).fullScreenHelper = o0;
        o0 = api.u6.PlayerConstants$d.UNKNOWN;
        ((api.g3.BaseYoutubeActivity) self).currentState = o0;
        o0 = api.g3.BaseYoutubeActivity$c.$allocate();
        ((api.g3.BaseYoutubeActivity$c) o0).$init(self);
        ((api.g3.BaseYoutubeActivity) self).youTubePlayerListener = o0;
        o0 = api.g3.BaseYoutubeActivity$b.$allocate();
        ((api.g3.BaseYoutubeActivity$b) o0).$init(self);
        ((api.g3.BaseYoutubeActivity) self).youTubeFullScreenListener = o0;
        return;
    }

    /** A(Lg3/d;)F */
    public static float A(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.g3.BaseYoutubeActivity) arg1).videoDuration);
        return Float.intBitsToFloat(iA0);
    }

    /** B(Lg3/d;)Landroid/graphics/Bitmap; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.g3.BaseYoutubeActivity) arg1).videoThumbnail;
        return arg1;
    }

    /** C(Lg3/d;)Ljava/lang/String; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.g3.BaseYoutubeActivity) arg1).videoTitle;
        return arg1;
    }

    /** D(Lg3/d;)Lu6/e; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.g3.BaseYoutubeActivity) arg1).youTubePlayer;
        return arg1;
    }

    /** E(Lg3/d;Lu6/d;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.g3.BaseYoutubeActivity) arg1).currentState = arg2;
        return;
    }

    /** F(Lg3/d;F)V */
    public static void F(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.g3.BaseYoutubeActivity) arg1).currentVideoTime = Float.intBitsToFloat(bits1);
        return;
    }

    /** G(Lg3/d;Z)V */
    public static void G(Object arg1, int arg2) throws Throwable {
        ((api.g3.BaseYoutubeActivity) arg1).setIsFullscreen(arg2);
        return;
    }

    /** H(Lg3/d;F)V */
    public static void H(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.g3.BaseYoutubeActivity) arg1).videoDuration = Float.intBitsToFloat(bits1);
        return;
    }

    /** I(Lg3/d;Lu6/e;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.g3.BaseYoutubeActivity) arg1).youTubePlayer = arg2;
        return;
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidVOrNewer();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0x1020002;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = api.g3.a.$allocate();
                    ((api.g3.a) o1).$init();
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o0, o1);
                    return;
            }
        }
    }

    /** L(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object L(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "windowInsets";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        i0 = api.androidx.core.view.WindowInsetsCompat$Type.systemBars();
        i1 = api.androidx.core.view.WindowInsetsCompat$Type.displayCutout();
        i0 = i0 | i1;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getInsets(i0);
        o1 = "getInsets(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        i1 = ((api.androidx.core.graphics.Insets) o0).left;
        i2 = ((api.androidx.core.graphics.Insets) o0).top;
        i3 = ((api.androidx.core.graphics.Insets) o0).right;
        i0 = ((api.androidx.core.graphics.Insets) o0).bottom;
        ((api.android.view.View) arg1).setPadding(i1, i2, i3, i0);
        return arg2;
    }

    /** O()LC3/a; */
    public static Object O() throws Throwable {
        Object o0 = null;
        o0 = api.g3.BaseYoutubeActivity.D;
        o0 = ((api.g3.BaseYoutubeActivity$a) o0).a();
        return o0;
    }

    /** T(Lg3/d;Ljava/lang/String;)V */
    public static void T(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.androidx.appcompat.app.AppCompatActivity) arg1).getSupportActionBar();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.app.ActionBar) arg1).setTitle(arg2);
                case 3:
                    return;
            }
        }
    }

    /** W(Ljava/lang/String;Lg3/d;Landroid/view/View;)V */
    public static void W(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.g5.Navigation.a;
                    o1 = ((api.android.content.Context) arg2).getApplicationContext();
                    arg2 = "getApplicationContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, arg2);
                    i5 = 12;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = arg1;
                    api.g5.Navigation.F(o0, o1, o2, o3, i4, i5, o6);
                case 2:
                    return;
            }
        }
    }

    /** q(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object q(Object arg1, Object arg2) throws Throwable {
        arg1 = api.g3.BaseYoutubeActivity.L(arg1, arg2);
        return arg1;
    }

    /** r(Ljava/lang/String;Lg3/d;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.g3.BaseYoutubeActivity.W(arg1, arg2, arg3);
        return;
    }

    /** s(Lg3/d;Ljava/lang/String;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        api.g3.BaseYoutubeActivity.T(arg1, arg2);
        return;
    }

    /** t(Lg3/d;)Lu6/d; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.g3.BaseYoutubeActivity) arg1).currentState;
        return arg1;
    }

    /** u(Lg3/d;)F */
    public static float u(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.g3.BaseYoutubeActivity) arg1).currentVideoTime);
        return Float.intBitsToFloat(iA0);
    }

    /** v(Lg3/d;)Lg3/e; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.g3.BaseYoutubeActivity) arg1).fullScreenHelper;
        return arg1;
    }

    /** w(Lg3/d;)Landroid/widget/FrameLayout; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.g3.BaseYoutubeActivity) arg1).fullScreenViewContainer;
        return arg1;
    }

    /** x()LC3/a; */
    public static Object x() throws Throwable {
        Object o0 = null;
        o0 = api.g3.BaseYoutubeActivity.E;
        return o0;
    }

    /** y(Lg3/d;)Landroid/view/View; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.g3.BaseYoutubeActivity) arg1).playerUiContainer;
        return arg1;
    }

    /** z(Lg3/d;)Ljava/lang/String; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.g3.BaseYoutubeActivity) arg1).videoChannel;
        return arg1;
    }

    /** J(Landroid/content/Intent;)V */
    public static void J(Object self, Object intent) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Intent) intent).getData();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = Float.floatToRawIntBits(((api.g3.BaseYoutubeActivity) self).currentVideoTime);
                    i1 = (int) Float.intBitsToFloat(i1);
                    if (i1 > 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = ((api.android.net.Uri) o0).getQueryParameterNames();
                    o3 = "getQueryParameterNames(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o3 = "start";
                    o4 = "t";
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o3};
                    o3 = api.f7.V.i(o3);
                    o2 = api.f7.V.j(o2, o3);
                    o3 = ((api.android.net.Uri) o0).buildUpon();
                    o3 = ((api.android.net.Uri$Builder) o3).clearQuery();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 5:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = ((api.android.net.Uri) o0).getQueryParameter(o5);
                    ((api.android.net.Uri$Builder) o3).appendQueryParameter(o5, o6);
                    block = 5; continue;
                case 7:
                    o0 = api.java.lang.String.valueOf(i1);
                    ((api.android.net.Uri$Builder) o3).appendQueryParameter(o4, o0);
                    o0 = ((api.android.net.Uri$Builder) o3).build();
                    ((api.android.content.Intent) intent).setData(o0);
                    return;
            }
        }
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        return;
    }

    /** N()Lg3/d$d; */
    public static Object getConfiguration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g3.BaseYoutubeActivity) self).configuration;
        return o0;
    }

    /** P()Ljava/lang/String; */
    public static Object getVideoId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g3.BaseYoutubeActivity) self).videoId;
        return o0;
    }

    /** Q()V */
    public static void Q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g3.BaseYoutubeActivity) self).youTubePlayerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.W4.VisibilityExtensions.c(o0);
                case 2:
                    o0 = ((api.g3.BaseYoutubeActivity) self).errorIcon;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    api.W4.VisibilityExtensions.b(o0, i3, i2, o1);
                case 4:
                    o0 = ((api.g3.BaseYoutubeActivity) self).errorSummary;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    api.W4.VisibilityExtensions.b(o0, i3, i2, o1);
                case 6:
                    o0 = ((api.g3.BaseYoutubeActivity) self).errorButton;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    api.W4.VisibilityExtensions.b(o0, i3, i2, o1);
                case 8:
                    return;
            }
        }
    }

    /** R(Landroid/content/Intent;)Z */
    public static int R(Object self, Object intent) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    intent = ((api.android.content.Intent) intent).getData();
                    if (intent == null) { block = 2; continue; }
                case 1:
                    o0 = "v";
                    intent = ((api.android.net.Uri) intent).getQueryParameter(o0);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    intent = null;
                case 3:
                    o0 = ((api.g3.BaseYoutubeActivity) self).videoId;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(intent, o0);
                    return iA1;
            }
        }
    }

    /** S(Landroid/content/Intent;)Z */
    public static int S(Object self, Object intent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g3.BaseYoutubeActivity) self).videoId;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 18; continue; }
                case 1:
                    i0 = ((api.android.app.Activity) self).isFinishing();
                    if (i0 != 0) { block = 18; continue; }
                case 2:
                    o0 = ((api.android.content.Intent) intent).getAction();
                    o2 = "android.intent.action.VIEW";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 18; continue;
                case 4:
                    intent = ((api.android.content.Intent) intent).getData();
                    if (intent != null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.android.net.Uri) intent).getHost();
                    if (o0 == null) { block = 18; continue; }
                case 7:
                    o2 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toLowerCase(o2);
                    o2 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    block = 18; continue;
                case 9:
                    o2 = api.g3.BaseYoutubeActivity.F;
                    i3 = (o2 instanceof api.java.util.Collection ? 1 : 0);
                    if (i3 == 0) { block = 12; continue; }
                case 10:
                    i3 = ((api.java.util.Collection) o2).isEmpty();
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    block = 18; continue;
                case 12:
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 13:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 18; continue; }
                case 14:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o0, o3);
                    if (i4 != 0) { block = 16; continue; }
                case 15:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = ".";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i3 = api.N8.o.w(o0, o3, i1, i4, o5);
                    if (i3 == 0) { block = 13; continue; }
                case 16:
                    o0 = "v";
                    intent = ((api.android.net.Uri) intent).getQueryParameter(o0);
                    if (intent == null) { block = 18; continue; }
                case 17:
                    i1 = 1;
                case 18:
                    return i1;
            }
        }
    }

    /** U()V */
    public static void U(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g3.BaseYoutubeActivity) self).youTubePlayerView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.g3.BaseYoutubeActivity) self).videoId;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = api.g3.BaseYoutubeActivity.E;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Opened video: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o2).info(o3);
                    o2 = api.g3.YouTubeMetaParser.a;
                    o3 = ((api.g3.BaseYoutubeActivity) self).getConfiguration();
                    o3 = ((api.g3.BaseYoutubeActivity$d) o3).getGetLocale();
                    o3 = ((api.t7.Functions$a) o3).invoke();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    ((api.g3.YouTubeMetaParser) o2).e(o1, o3, self);
                    block = 5; continue;
                case 4:
                    ((api.g3.BaseYoutubeActivity) self).a0();
                case 5:
                    o1 = api.g3.BaseYoutubeActivity$f.$allocate();
                    ((api.g3.BaseYoutubeActivity$f) o1).$init(self);
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) o0).f(o1);
                    i1 = 1;
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) o0).e(i1);
                    o1 = ((api.g3.BaseYoutubeActivity) self).youTubePlayerListener;
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) o0).d(o1);
                    o1 = ((api.g3.BaseYoutubeActivity) self).youTubeFullScreenListener;
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) o0).c(o1);
                    o1 = ((api.androidx.activity.ComponentActivity) self).getLifecycle();
                    ((api.androidx.lifecycle.Lifecycle) o1).addObserver(o0);
                    return;
            }
        }
    }

    /** V(Landroid/content/Intent;)Z */
    public static int V(Object self, Object intent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "youtube_url";
                    o0 = ((api.android.content.Intent) intent).getStringExtra(o0);
                    o1 = api.g3.BaseYoutubeActivity.E;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Video url is ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                    o1 = "youtube_new_video";
                    i2 = 0;
                    o2 = null;
                    iA1 = ((api.android.content.Intent) intent).getBooleanExtra(o1, i2);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    intent = api.x6.VideoIdParser.a;
                    i1 = 2;
                    i3 = 0;
                    o3 = null;
                    intent = api.x6.VideoIdParser.d(intent, o0, o3, i1, o3);
                    i1 = (intent instanceof api.x6.VideoIdParser$b$c ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    intent = bridge.Runtime.cast(intent, api.x6.VideoIdParser$b$c.class);
                    o1 = ((api.x6.VideoIdParser$b$c) intent).a();
                    ((api.g3.BaseYoutubeActivity) self).videoId = o1;
                    iA1 = Float.floatToRawIntBits(((api.x6.VideoIdParser$b$c) intent).b());
                    ((api.g3.BaseYoutubeActivity) self).currentVideoTime = Float.intBitsToFloat(iA1);
                    block = 7; continue;
                case 4:
                    i1 = (intent instanceof api.x6.VideoIdParser$b$a ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    intent = null;
                    ((api.g3.BaseYoutubeActivity) self).currentVideoTime = Float.intBitsToFloat(iA1);
                    ((api.g3.BaseYoutubeActivity) self).videoId = o3;
                    block = 7; continue;
                case 6:
                    iA1 = (intent instanceof api.x6.VideoIdParser$b$b ? 1 : 0);
                case 7:
                    intent = ((api.g3.BaseYoutubeActivity) self).errorButton;
                    if (intent == null) { block = 9; continue; }
                case 8:
                    o1 = api.g3.b.$allocate();
                    ((api.g3.b) o1).$init(o0, self);
                    ((api.android.view.View) intent).setOnClickListener(o1);
                case 9:
                    return i2;
            }
        }
    }

    /** X()V */
    public static void X(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u6.PlayerConstants$d.PAUSED;
                    ((api.g3.BaseYoutubeActivity) self).currentState = o0;
                    o0 = ((api.g3.BaseYoutubeActivity) self).youTubePlayer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u6.YouTubePlayer) o0).a();
                case 2:
                    return;
            }
        }
    }

    /** Y(F)V */
    public static void Y(Object self, float time) throws Throwable {
        int bits1 = Float.floatToRawIntBits(time);
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g3.BaseYoutubeActivity) self).youTubePlayer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    i2 = Float.floatToRawIntBits(((api.g3.BaseYoutubeActivity) self).videoDuration);
                    bits1 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2)));
                    ((api.u6.YouTubePlayer) o0).f(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** Z(Z)V */
    public static void setIsFullscreen(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.g3.BaseYoutubeActivity) self).isFullscreen = arg1;
        o0 = ((api.g3.BaseYoutubeActivity) self).fullscreenBackCallback;
        ((api.androidx.activity.OnBackPressedCallback) o0).setIsEnabled(arg1);
        return;
    }

    /** a0()V */
    public static void a0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g3.BaseYoutubeActivity) self).youTubePlayerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    api.W4.VisibilityExtensions.a(o0, i1);
                case 2:
                    o0 = ((api.g3.BaseYoutubeActivity) self).errorIcon;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    api.W4.VisibilityExtensions.c(o0);
                case 4:
                    o0 = ((api.g3.BaseYoutubeActivity) self).errorSummary;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    api.W4.VisibilityExtensions.c(o0);
                case 6:
                    o0 = ((api.g3.BaseYoutubeActivity) self).errorButton;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    api.W4.VisibilityExtensions.c(o0);
                case 8:
                    return;
            }
        }
    }

    /** b0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;ZFF)V */
    public static void b0(Object self, Object videoTitle, Object channel, Object thumbnail, int playing, float currentTime, float duration) throws Throwable {
        int bits5 = Float.floatToRawIntBits(currentTime);
        int bits6 = Float.floatToRawIntBits(duration);
        return;
    }

    /** c0()V */
    public static void c0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g3.BaseYoutubeActivity) self).currentState;
                    o1 = api.u6.PlayerConstants$d.PLAYING;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    ((api.g3.BaseYoutubeActivity) self).X();
                    o3 = ((api.g3.BaseYoutubeActivity) self).videoTitle;
                    o4 = ((api.g3.BaseYoutubeActivity) self).videoChannel;
                    o5 = ((api.g3.BaseYoutubeActivity) self).videoThumbnail;
                    i7 = Float.floatToRawIntBits(((api.g3.BaseYoutubeActivity) self).currentVideoTime);
                    i8 = Float.floatToRawIntBits(((api.g3.BaseYoutubeActivity) self).videoDuration);
                    i6 = 0;
                    o6 = null;
                    o2 = self;
                    ((api.g3.BaseYoutubeActivity) o2).b0(o3, o4, o5, i6, Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    block = 5; continue;
                case 2:
                    o0 = ((api.g3.BaseYoutubeActivity) self).youTubePlayer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.u6.YouTubePlayer) o0).c();
                case 4:
                    o2 = ((api.g3.BaseYoutubeActivity) self).videoTitle;
                    o3 = ((api.g3.BaseYoutubeActivity) self).videoChannel;
                    o4 = ((api.g3.BaseYoutubeActivity) self).videoThumbnail;
                    i6 = Float.floatToRawIntBits(((api.g3.BaseYoutubeActivity) self).currentVideoTime);
                    i7 = Float.floatToRawIntBits(((api.g3.BaseYoutubeActivity) self).videoDuration);
                    i5 = 1;
                    o1 = self;
                    ((api.g3.BaseYoutubeActivity) o1).b0(o2, o3, o4, i5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                case 5:
                    return;
            }
        }
    }

    /** f(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V */
    public static void f(Object self, Object title, Object channel, Object thumbnail) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (title == null) { block = 8; continue; }
                case 1:
                    if (channel != null) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    ((api.g3.BaseYoutubeActivity) self).videoTitle = title;
                    ((api.g3.BaseYoutubeActivity) self).videoChannel = channel;
                    ((api.g3.BaseYoutubeActivity) self).videoThumbnail = thumbnail;
                    o0 = api.g3.c.$allocate();
                    ((api.g3.c) o0).$init(self, title);
                    ((api.android.app.Activity) self).runOnUiThread(o0);
                    o0 = ((api.g3.BaseYoutubeActivity) self).currentState;
                    o1 = api.u6.PlayerConstants$d.PLAYING;
                    if (o0 != o1) { block = 6; continue; }
                case 4:
                    i0 = 1;
                case 5:
                    i5 = i0;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 7:
                    i6 = Float.floatToRawIntBits(((api.g3.BaseYoutubeActivity) self).currentVideoTime);
                    i7 = Float.floatToRawIntBits(((api.g3.BaseYoutubeActivity) self).videoDuration);
                    o1 = self;
                    o2 = title;
                    o3 = channel;
                    o4 = thumbnail;
                    ((api.g3.BaseYoutubeActivity) o1).b0(o2, o3, o4, i5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    return;
                case 8:
                    title = api.g3.BaseYoutubeActivity.E;
                    channel = "Some meta info is null";
                    ((api.C3.AsyncLoggerDecorator) title).warn(channel);
                    return;
            }
        }
    }

    /** finishAndRemoveTask()V */
    public static void finishAndRemoveTask(Object self) throws Throwable {
        ((api.g3.BaseYoutubeActivity) self).X();
        ((api.android.app.Activity) self).$parent$finishAndRemoveTask();
        return;
    }

    /** g(Ljava/lang/Throwable;)V */
    public static void g(Object self, Object th) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "th";
        api.kotlin.jvm.internal.Intrinsics.g(th, o0);
        o0 = api.g3.BaseYoutubeActivity.E;
        o1 = "Unable to load video meta info\n";
        ((api.C3.AsyncLoggerDecorator) o0).warn(o1, th);
        return;
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object newConfig) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newConfig";
                    api.kotlin.jvm.internal.Intrinsics.g(newConfig, o0);
                    ((api.androidx.appcompat.app.AppCompatActivity) self).$parent$onConfigurationChanged(newConfig);
                    iA1 = ((api.android.content.res.Configuration) newConfig).orientation;
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 1:
                    newConfig = ((api.androidx.appcompat.app.AppCompatActivity) self).getSupportActionBar();
                    if (newConfig == null) { block = 6; continue; }
                case 2:
                    ((api.androidx.appcompat.app.ActionBar) newConfig).hide();
                    block = 6; continue;
                case 3:
                    i0 = 1;
                    if (iA1 != i0) { block = 6; continue; }
                case 4:
                    newConfig = ((api.androidx.appcompat.app.AppCompatActivity) self).getSupportActionBar();
                    if (newConfig == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.app.ActionBar) newConfig).show();
                case 6:
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentActivity) self).$parent$onCreate(savedInstanceState);
                    o0 = ((api.androidx.activity.ComponentActivity) self).getOnBackPressedDispatcher();
                    o1 = ((api.g3.BaseYoutubeActivity) self).fullscreenBackCallback;
                    ((api.androidx.activity.OnBackPressedDispatcher) o0).addCallback(self, o1);
                    i0 = api.h3.c.a;
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setContentView(i0);
                    ((api.g3.BaseYoutubeActivity) self).K();
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = "current_video_time";
                    i0 = Float.floatToRawIntBits(((api.android.os.Bundle) savedInstanceState).getFloat(o0));
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.g3.BaseYoutubeActivity) self).currentVideoTime = Float.intBitsToFloat(i0);
                    i0 = 0;
                    o0 = null;
                    if (savedInstanceState == null) { block = 5; continue; }
                case 4:
                    o1 = "current_video_id";
                    savedInstanceState = ((api.android.os.BaseBundle) savedInstanceState).getString(o1);
                    block = 6; continue;
                case 5:
                    savedInstanceState = o0;
                case 6:
                    ((api.g3.BaseYoutubeActivity) self).savedVideoId = savedInstanceState;
                    savedInstanceState = ((api.android.app.Activity) self).getWindow();
                    if (savedInstanceState == null) { block = 8; continue; }
                case 7:
                    i1 = -2147483648;
                    ((api.android.view.Window) savedInstanceState).addFlags(i1);
                    i1 = 0x4000000;
                    ((api.android.view.Window) savedInstanceState).clearFlags(i1);
                    i1 = api.h3.a.d;
                    i1 = api.y3.ColorExtensions.a(self, i1);
                    ((api.android.view.Window) savedInstanceState).setStatusBarColor(i1);
                    i1 = api.h3.a.b;
                    i1 = api.y3.ColorExtensions.a(self, i1);
                    ((api.android.view.Window) savedInstanceState).setNavigationBarColor(i1);
                    i1 = api.h3.a.b;
                    i1 = api.y3.ColorExtensions.a(self, i1);
                    o2 = api.android.graphics.drawable.ColorDrawable.$allocate();
                    ((api.android.graphics.drawable.ColorDrawable) o2).$init(i1);
                    ((api.android.view.Window) savedInstanceState).setBackgroundDrawable(o2);
                case 8:
                    iA1 = api.h3.b.e;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.google.android.material.appbar.MaterialToolbar.class);
                    i1 = api.h3.a.c;
                    i2 = 0;
                    o2 = null;
                    i1 = api.y3.BooleanExtensions.a(self, i1, i2);
                    ((api.com.google.android.material.appbar.MaterialToolbar) savedInstanceState).setTitleCentered(i1);
                    i1 = api.h3.a.e;
                    i1 = api.y3.ResourceExtensions.a(self, i1);
                    o1 = ((api.android.content.Context) self).getString(i1);
                    ((api.androidx.appcompat.widget.Toolbar) savedInstanceState).setTitle(o1);
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setSupportActionBar(savedInstanceState);
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).getSupportActionBar();
                    i1 = 1;
                    if (savedInstanceState == null) { block = 10; continue; }
                case 9:
                    ((api.androidx.appcompat.app.ActionBar) savedInstanceState).setDisplayHomeAsUpEnabled(i1);
                    o2 = ((api.g3.BaseYoutubeActivity) self).getConfiguration();
                    i2 = ((api.g3.BaseYoutubeActivity$d) o2).getHomeAsUpIndicator();
                    ((api.androidx.appcompat.app.ActionBar) savedInstanceState).setHomeAsUpIndicator(i2);
                case 10:
                    iA1 = api.h3.b.g;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView.class);
                    ((api.g3.BaseYoutubeActivity) self).youTubePlayerView = savedInstanceState;
                    iA1 = api.h3.b.d;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.FrameLayout.class);
                    ((api.g3.BaseYoutubeActivity) self).fullScreenViewContainer = savedInstanceState;
                    iA1 = api.h3.b.f;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    ((api.g3.BaseYoutubeActivity) self).playerUiContainer = savedInstanceState;
                    savedInstanceState = api.g3.PlaybackReceiver.$allocate();
                    ((api.g3.PlaybackReceiver) savedInstanceState).$init(self);
                    ((api.g3.PlaybackReceiver) savedInstanceState).a();
                    ((api.g3.BaseYoutubeActivity) self).playbackReceiver = savedInstanceState;
                    iA1 = api.h3.b.b;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ImageView.class);
                    ((api.g3.BaseYoutubeActivity) self).errorIcon = savedInstanceState;
                    iA1 = api.h3.b.c;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
                    if (savedInstanceState == null) { block = 15; continue; }
                case 11:
                    i2 = api.h3.a.a;
                    i2 = api.y3.ResourceExtensions.a(self, i2);
                    o3 = "showSupportScreen";
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    if (i2 != 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o0 = api.java.util.Arrays.copyOf(o3, i1);
                    o0 = ((api.android.content.Context) self).getString(i2, o0);
                    i1 = 63;
                    o0 = api.androidx.core.text.HtmlCompat.fromHtml(o0, i1);
                case 14:
                    ((api.android.widget.TextView) savedInstanceState).setText(o0);
                    o0 = savedInstanceState;
                case 15:
                    ((api.g3.BaseYoutubeActivity) self).errorSummary = o0;
                    savedInstanceState = ((api.g3.BaseYoutubeActivity) self).getConfiguration();
                    iA1 = ((api.g3.BaseYoutubeActivity$d) savedInstanceState).getErrorButtonAvailable();
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    iA1 = api.h3.b.a;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
                    ((api.g3.BaseYoutubeActivity) self).errorButton = savedInstanceState;
                case 17:
                    savedInstanceState = ((api.g3.BaseYoutubeActivity) self).savedVideoId;
                    if (savedInstanceState != null) { block = 19; continue; }
                case 18:
                    savedInstanceState = ((api.android.app.Activity) self).getIntent();
                    o0 = "getIntent(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
                    ((api.g3.BaseYoutubeActivity) self).V(savedInstanceState);
                    block = 20; continue;
                case 19:
                    ((api.g3.BaseYoutubeActivity) self).videoId = savedInstanceState;
                case 20:
                    ((api.g3.BaseYoutubeActivity) self).U();
                    return;
            }
        }
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AppCompatActivity) self).$parent$onDestroy();
                    o0 = ((api.g3.BaseYoutubeActivity) self).playbackReceiver;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.g3.PlaybackReceiver) o0).b();
                case 2:
                    o0 = ((api.g3.BaseYoutubeActivity) self).youTubePlayerView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.activity.ComponentActivity) self).getLifecycle();
                    ((api.androidx.lifecycle.Lifecycle) o1).removeObserver(o0);
                    ((api.com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView) o0).i();
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.g3.BaseYoutubeActivity) self).youTubePlayerView = o0;
                    ((api.g3.BaseYoutubeActivity) self).M();
                    return;
            }
        }
    }

    /** onNewIntent(Landroid/content/Intent;)V */
    public static void onNewIntent(Object self, Object intent) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "intent";
                    api.kotlin.jvm.internal.Intrinsics.g(intent, o0);
                    ((api.androidx.activity.ComponentActivity) self).$parent$onNewIntent(intent);
                    iA1 = ((api.g3.BaseYoutubeActivity) self).V(intent);
                    ((api.g3.BaseYoutubeActivity) self).Q();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    ((api.g3.BaseYoutubeActivity) self).U();
                case 2:
                    return;
            }
        }
    }

    /** onOptionsItemSelected(Landroid/view/MenuItem;)Z */
    public static int onOptionsItemSelected(Object self, Object item) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "item";
                    api.kotlin.jvm.internal.Intrinsics.g(item, o0);
                    i0 = ((api.android.view.MenuItem) item).getItemId();
                    i1 = 0x102002c;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.g3.BaseYoutubeActivity) self).finishAndRemoveTask();
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = ((api.android.app.Activity) self).$parent$onOptionsItemSelected(item);
                case 3:
                    return iA1;
            }
        }
    }

    /** onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V */
    public static void onPictureInPictureModeChanged(Object self, int isInPictureInPictureMode, Object newConfig) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newConfig";
                    api.kotlin.jvm.internal.Intrinsics.g(newConfig, o0);
                    ((api.androidx.activity.ComponentActivity) self).$parent$onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig);
                    if (isInPictureInPictureMode == 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.app.AppCompatActivity) self).getSupportActionBar();
                    if (oA1 == null) { block = 5; continue; }
                case 2:
                    ((api.androidx.appcompat.app.ActionBar) oA1).hide();
                    block = 5; continue;
                case 3:
                    oA1 = ((api.androidx.appcompat.app.AppCompatActivity) self).getSupportActionBar();
                    if (oA1 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.app.ActionBar) oA1).show();
                case 5:
                    return;
            }
        }
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object outState) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "outState";
        api.kotlin.jvm.internal.Intrinsics.g(outState, o0);
        ((api.androidx.activity.ComponentActivity) self).$parent$onSaveInstanceState(outState);
        o0 = "current_video_time";
        i1 = Float.floatToRawIntBits(((api.g3.BaseYoutubeActivity) self).currentVideoTime);
        ((api.android.os.Bundle) outState).putFloat(o0, Float.intBitsToFloat(i1));
        o0 = "current_video_id";
        o1 = ((api.g3.BaseYoutubeActivity) self).videoId;
        ((api.android.os.BaseBundle) outState).putString(o0, o1);
        return;
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AppCompatActivity) self).$parent$onStart();
                    o0 = ((api.g3.BaseYoutubeActivity) self).youTubePlayerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.activity.ComponentActivity) self).getLifecycle();
                    ((api.androidx.lifecycle.Lifecycle) o1).addObserver(o0);
                case 2:
                    return;
            }
        }
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g3.BaseYoutubeActivity) self).youTubePlayerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.activity.ComponentActivity) self).getLifecycle();
                    ((api.androidx.lifecycle.Lifecycle) o1).removeObserver(o0);
                case 2:
                    ((api.androidx.appcompat.app.AppCompatActivity) self).$parent$onStop();
                    return;
            }
        }
    }

    /** onUserLeaveHint()V */
    public static void onUserLeaveHint(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Activity) self).$parent$onUserLeaveHint();
                    o0 = ((api.android.content.Context) self).getPackageManager();
                    o1 = "android.software.picture_in_picture";
                    i0 = ((api.android.content.pm.PackageManager) o0).hasSystemFeature(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).enterPictureInPictureMode();
                case 2:
                    return;
            }
        }
    }

    /** startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V */
    public static void startActivity(Object self, Object intent, Object options) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "intent";
                    api.kotlin.jvm.internal.Intrinsics.g(intent, o0);
                    i0 = ((api.g3.BaseYoutubeActivity) self).S(intent);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = ((api.g3.BaseYoutubeActivity) self).R(intent);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    ((api.g3.BaseYoutubeActivity) self).J(intent);
                case 3:
                    ((api.g3.BaseYoutubeActivity) self).X();
                case 4:
                    ((api.android.content.ContextWrapper) self).$parent$startActivity(intent, options);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.g3.BaseYoutubeActivity) self).finishAndRemoveTask();
                case 6:
                    return;
            }
        }
    }
}
