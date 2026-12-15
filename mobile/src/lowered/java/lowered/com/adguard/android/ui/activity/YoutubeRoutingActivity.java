package lowered.com.adguard.android.ui.activity;

/** YoutubeRoutingActivity.kt (com.adguard.android.ui.activity.YoutubeRoutingActivity) */
public final class YoutubeRoutingActivity {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = "youtube-routing-activity";
        ((api.N1.RoutingActivity) self).$init(o0);
        return;
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        o0 = api.g3.YoutubeUrlExtractor.a;
        o1 = ((api.android.app.Activity) self).getIntent();
        o2 = "getIntent(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o6 = ((api.g3.YoutubeUrlExtractor) o0).a(o1);
        o0 = "youtube_url";
        o1 = ((api.android.os.BaseBundle) o6).getString(o0);
        o1 = ((api.com.adguard.android.ui.activity.YoutubeRoutingActivity) self).O(o1);
        ((api.android.os.BaseBundle) o6).putString(o0, o1);
        o3 = api.g5.Navigation.a;
        i10 = 56;
        i11 = 0;
        o11 = null;
        o5 = api.com.adguard.android.ui.activity.YoutubeActivity.class;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        o4 = self;
        api.g5.Navigation.x(o3, o4, o5, o6, o7, o8, i9, i10, o11);
        ((api.android.app.Activity) self).finish();
        return;
    }

    /** O(Ljava/lang/String;)Ljava/lang/String; */
    public static Object O(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (url != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    url = null;
                    return url;
                case 2:
                    url = api.android.net.Uri.parse(url);
                    o0 = ((api.android.net.Uri) url).getHost();
                    o1 = "music.youtube.com";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = "www.youtube.com";
                    block = 5; continue;
                case 4:
                    o0 = ((api.android.net.Uri) url).getHost();
                case 5:
                    o1 = ((api.android.net.Uri) url).getQueryParameterNames();
                    o2 = "getQueryParameterNames(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = "feature";
                    o3 = "si";
                    o2 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3};
                    o2 = api.f7.V.i(o2);
                    o1 = api.f7.V.j(o1, o2);
                    o2 = ((api.android.net.Uri) url).buildUpon();
                    o0 = ((api.android.net.Uri$Builder) o2).authority(o0);
                    o0 = ((api.android.net.Uri$Builder) o0).clearQuery();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = ((api.android.net.Uri) url).getQueryParameter(o2);
                    ((api.android.net.Uri$Builder) o0).appendQueryParameter(o2, o3);
                    block = 6; continue;
                case 8:
                    url = ((api.android.net.Uri$Builder) o0).build();
                    url = ((api.android.net.Uri) url).$toString();
                    return url;
            }
        }
    }
}
