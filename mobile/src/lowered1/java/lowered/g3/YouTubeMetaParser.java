package lowered.g3;

/** YouTubeMetaParser.kt (g3.h) */
public final class YouTubeMetaParser {
    /** Lg3/h; */
    public static Object a;
    /** LC3/n; */
    public static Object LOG;
    /** Le7/g; */
    public static Object serial;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.g3.YouTubeMetaParser.$allocate();
        ((api.g3.YouTubeMetaParser) o0).$init();
        api.g3.YouTubeMetaParser.a = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.g3.YouTubeMetaParser.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.g3.YouTubeMetaParser.LOG = o0;
        o0 = api.g3.YouTubeMetaParser$b.e;
        o0 = api.e7.h.b(o0);
        api.g3.YouTubeMetaParser.serial = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lg3/h;Ljava/lang/String;Ljava/lang/String;Lg3/g;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.g3.YouTubeMetaParser) arg1).d(arg2, arg3, arg4);
        return;
    }

    /** b(Ljava/lang/String;)Landroid/graphics/Bitmap; */
    public static Object b(Object self, Object src) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.java.net.URL.$allocate();
                        ((api.java.net.URL) o1).$init(src);
                        o1 = ((api.java.net.URL) o1).openConnection();
                        o2 = "null cannot be cast to non-null type java.net.HttpURLConnection";
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                        o1 = bridge.Runtime.cast(o1, api.java.net.HttpURLConnection.class);
                        i2 = 1;
                        ((api.java.net.URLConnection) o1).setDoInput(i2);
                        ((api.java.net.URLConnection) o1).connect();
                        o1 = ((api.java.net.URLConnection) o1).getInputStream();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o2 = api.android.graphics.BitmapFactory.decodeStream(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        api.q7.Closeable.a(o1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o0 = o2;
                    block = 11; continue;
                case 5:
                    o1 = caughtError;
                    block = 10; continue;
                case 6:
                    o2 = caughtError;
                case 7:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o3 = caughtError;
                case 9:
                    try {
                        api.q7.Closeable.a(o1, o2);
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    o2 = api.g3.YouTubeMetaParser.LOG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Error loading bitmap from ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(src);
                    src = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o2).warn(src, o1);
                case 11:
                    return o0;
            }
        }
    }

    /** c()Lm3/L; */
    public static Object getSerial(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g3.YouTubeMetaParser.serial;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.SerialWorkExecutor$L.class);
        return o0;
    }

    /** d(Ljava/lang/String;Ljava/lang/String;Lg3/g;)V */
    public static void d(Object self, Object videoId, Object locale, Object listener) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i5 = 0, i7 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "itemprop";
                    o1 = "property";
                case 1:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "https://www.youtube.com/watch?v=";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(videoId);
                        videoId = "&hl=";
                        ((api.java.lang.StringBuilder) o2).append(videoId);
                        ((api.java.lang.StringBuilder) o2).append(locale);
                        videoId = ((api.java.lang.StringBuilder) o2).$toString();
                        videoId = api.i9.Jsoup.a(videoId);
                        locale = "Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/85.0.4183.121 Safari/537.36";
                        videoId = ((api.i9.Connection) videoId).a(locale);
                        videoId = ((api.i9.Connection) videoId).get();
                        locale = api.g3.YouTubeMetaParser.LOG;
                        o2 = ((api.l9.Document) videoId).W0();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Video page title: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.Logger) locale).info(o2);
                        locale = "meta";
                        locale = ((api.l9.Element) videoId).l0(locale);
                        locale = ((api.java.util.AbstractCollection) locale).iterator();
                        i2 = 0;
                        o2 = null;
                        o3 = o2;
                        o4 = o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i5 = ((api.java.util.Iterator) locale).hasNext();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    o6 = "content";
                    if (i5 == 0) { block = 10; continue; }
                case 4:
                    try {
                        o5 = ((api.java.util.Iterator) locale).next();
                        o5 = bridge.Runtime.cast(o5, api.l9.Element.class);
                        o7 = ((api.l9.Node) o5).c(o1);
                        o8 = "og:title";
                        i7 = api.kotlin.jvm.internal.Intrinsics.b(o7, o8);
                        if (i7 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o3 = ((api.l9.Node) o5).c(o6);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        videoId = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o7 = ((api.l9.Node) o5).c(o1);
                        o8 = "og:image";
                        i7 = api.kotlin.jvm.internal.Intrinsics.b(o7, o8);
                        if (i7 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o5 = ((api.l9.Node) o5).c(o6);
                        if (o5 == null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o4 = ((api.g3.YouTubeMetaParser) self).b(o5);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        locale = "author";
                        videoId = ((api.l9.Element) videoId).k0(o0, locale);
                        videoId = ((api.java.util.AbstractCollection) videoId).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        iA2 = ((api.java.util.Iterator) videoId).hasNext();
                        if (iA2 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        locale = ((api.java.util.Iterator) videoId).next();
                        locale = bridge.Runtime.cast(locale, api.l9.Element.class);
                        o1 = "name";
                        locale = ((api.l9.Element) locale).k0(o0, o1);
                        api.kotlin.jvm.internal.Intrinsics.d(locale);
                        i1 = ((api.java.util.Collection) locale).isEmpty();
                        i1 = i1 ^ 1;
                        if (i1 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        i1 = 0;
                        o1 = null;
                        locale = ((api.java.util.AbstractList) locale).get(i1);
                        locale = bridge.Runtime.cast(locale, api.l9.Element.class);
                        o2 = ((api.l9.Node) locale).c(o6);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        ((api.g3.VideoMetaListener) listener).f(o3, o2, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    block = 17; continue;
                case 16:
                    locale = api.g3.YouTubeMetaParser.LOG;
                    o0 = "Error fetching video page!";
                    ((api.C3.Logger) locale).warn(o0, videoId);
                    ((api.g3.VideoMetaListener) listener).g(videoId);
                case 17:
                    return;
            }
        }
    }

    /** e(Ljava/lang/String;Ljava/lang/String;Lg3/g;)V */
    public static void e(Object self, Object videoId, Object locale, Object listener) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "videoId";
        api.kotlin.jvm.internal.Intrinsics.g(videoId, o0);
        o0 = "locale";
        api.kotlin.jvm.internal.Intrinsics.g(locale, o0);
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        o0 = ((api.g3.YouTubeMetaParser) self).getSerial();
        o1 = api.g3.YouTubeMetaParser$a.$allocate();
        ((api.g3.YouTubeMetaParser$a) o1).$init(videoId, locale, listener);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
