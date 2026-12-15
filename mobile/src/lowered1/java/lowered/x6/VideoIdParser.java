package lowered.x6;

/** VideoIdParser.kt (x6.g) */
public final class VideoIdParser {
    /** Lx6/g; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.x6.VideoIdParser.$allocate();
        ((api.x6.VideoIdParser) o0).$init();
        api.x6.VideoIdParser.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** d(Lx6/g;Ljava/lang/String;Landroid/webkit/WebView$HitTestResult;ILjava/lang/Object;)Lx6/g$b; */
    public static Object d(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = ((api.x6.VideoIdParser) arg1).c(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/String;)Lx6/g$a; */
    public static Object a(Object self, Object url) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    o2 = "?si=";
                    i3 = 0;
                    o3 = null;
                    iA1 = api.N8.o.P(url, o2, i3, i0, o1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    url = api.x6.VideoIdParser$a.ChooserIntent;
                    block = 3; continue;
                case 2:
                    url = api.x6.VideoIdParser$a.CopyToClipboard;
                case 3:
                    return url;
            }
        }
    }

    /** b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object self, Object url, Object type) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    type = api.java.util.regex.Pattern.quote(type);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "(?<=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(type);
                    type = "/)[^?&/]+";
                    ((api.java.lang.StringBuilder) o0).append(type);
                    type = ((api.java.lang.StringBuilder) o0).$toString();
                    type = api.java.util.regex.Pattern.compile(type);
                    o0 = "compile(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(type, o0);
                    url = ((api.java.util.regex.Pattern) type).matcher(url);
                    type = "matcher(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(url, type);
                    iA2 = ((api.java.util.regex.Matcher) url).find();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    type = null;
                    url = ((api.java.util.regex.Matcher) url).group(iA2);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    url = null;
                case 3:
                    return url;
            }
        }
    }

    /** c(Ljava/lang/String;Landroid/webkit/WebView$HitTestResult;)Lx6/g$b; */
    public static Object c(Object self, Object url, Object hitResult) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (url != null) { block = 2; continue; }
                case 1:
                    url = api.x6.VideoIdParser$b$a.a;
                    return url;
                case 2:
                    o0 = api.android.net.Uri.parse(url);
                    i1 = ((api.android.net.Uri) o0).isHierarchical();
                    if (i1 == 0) { block = 64; continue; }
                case 3:
                    o1 = "mailto:";
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i1 = api.N8.o.P(url, o1, i2, i3, o4);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 64; continue;
                case 5:
                    o1 = "source_ve_path";
                    o5 = ((api.android.net.Uri) o0).getQueryParameter(o1);
                    o6 = "NzY3NTg";
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    hitResult = api.x6.VideoIdParser$b$b.$allocate();
                    o0 = api.x6.VideoIdParser$a.OpenInBrowser;
                    ((api.x6.VideoIdParser$b$b) hitResult).$init(url, o0);
                    return hitResult;
                case 7:
                    o1 = ((api.android.net.Uri) o0).getQueryParameter(o1);
                    o5 = "MjM4NTE";
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o5);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    hitResult = api.x6.VideoIdParser$b$b.$allocate();
                    o0 = api.x6.VideoIdParser$a.OpenInBrowser;
                    ((api.x6.VideoIdParser$b$b) hitResult).$init(url, o0);
                    return hitResult;
                case 9:
                    if (hitResult == null) { block = 18; continue; }
                case 10:
                    o1 = ((api.android.webkit.WebView$HitTestResult) hitResult).getExtra();
                    if (o1 == null) { block = 18; continue; }
                case 11:
                    i5 = ((api.android.webkit.WebView$HitTestResult) hitResult).getType();
                    i6 = 7;
                    if (i5 == i6) { block = 15; continue; }
                case 12:
                    iA2 = ((api.android.webkit.WebView$HitTestResult) hitResult).getType();
                    i5 = 8;
                    if (iA2 != i5) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o1 = o4;
                case 15:
                    if (o1 == null) { block = 18; continue; }
                case 16:
                    iA2 = api.android.webkit.URLUtil.isValidUrl(o1);
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o1 = o4;
                case 19:
                    hitResult = "shorts";
                    if (o1 == null) { block = 26; continue; }
                case 20:
                    o5 = api.android.net.Uri.parse(o1);
                    o6 = "feature";
                    o5 = ((api.android.net.Uri) o5).getQueryParameter(o6);
                    o6 = "endscreen";
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 26; continue; }
                case 21:
                    i5 = api.N8.o.P(url, o1, i2, i3, o4);
                    if (i5 != 0) { block = 25; continue; }
                case 22:
                    o5 = "/watch?v=";
                    i1 = api.N8.o.P(o1, o5, i2, i3, o4);
                    if (i1 == 0) { block = 26; continue; }
                case 23:
                    i1 = api.N8.o.P(url, hitResult, i2, i3, o4);
                    if (i1 == 0) { block = 26; continue; }
                case 24:
                    o1 = api.x6.VideoIdParser.a;
                    o1 = ((api.x6.VideoIdParser) o1).b(url, hitResult);
                    o5 = "v";
                    o5 = ((api.android.net.Uri) o0).getQueryParameter(o5);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o5);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    hitResult = api.x6.VideoIdParser$b$b.$allocate();
                    o0 = api.x6.VideoIdParser$a.OpenInBrowser;
                    ((api.x6.VideoIdParser$b$b) hitResult).$init(url, o0);
                    return hitResult;
                case 26:
                    o1 = "twitter.com";
                    i1 = api.N8.o.P(url, o1, i2, i3, o4);
                    if (i1 != 0) { block = 63; continue; }
                case 27:
                    o1 = "facebook.com";
                    i1 = api.N8.o.P(url, o1, i2, i3, o4);
                    if (i1 != 0) { block = 63; continue; }
                case 28:
                    o1 = "report_playback";
                    i1 = api.N8.o.P(url, o1, i2, i3, o4);
                    if (i1 != 0) { block = 63; continue; }
                case 29:
                    o1 = "channel";
                    i1 = api.N8.o.P(url, o1, i2, i3, o4);
                    if (i1 != 0) { block = 63; continue; }
                case 30:
                    o1 = "wa.me";
                    i1 = api.N8.o.P(url, o1, i2, i3, o4);
                    if (i1 != 0) { block = 63; continue; }
                case 31:
                    o1 = "sharer.kakao.com";
                    i1 = api.N8.o.P(url, o1, i2, i3, o4);
                    if (i1 != 0) { block = 63; continue; }
                case 32:
                    o1 = "feature=emb_logo";
                    i1 = api.N8.o.P(url, o1, i2, i3, o4);
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    block = 63; continue;
                case 34:
                    o1 = "feature=emb_share";
                    i1 = api.N8.o.P(url, o1, i2, i3, o4);
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    hitResult = api.x6.VideoIdParser$b$b.$allocate();
                    o0 = api.x6.VideoIdParser.a;
                    o0 = ((api.x6.VideoIdParser) o0).a(url);
                    ((api.x6.VideoIdParser$b$b) hitResult).$init(url, o0);
                    return hitResult;
                case 36:
                    o1 = "https://youtube.com/watch?v=";
                    i1 = api.N8.o.K(url, o1, i2, i3, o4);
                    o5 = "?";
                    o6 = "substring(...)";
                    if (i1 == 0) { block = 38; continue; }
                case 37:
                    iA2 = 28;
                    url = ((api.java.lang.String) url).substring(iA2);
                    api.kotlin.jvm.internal.Intrinsics.f(url, o6);
                    block = 57; continue;
                case 38:
                    o1 = "https://www.youtube.com/watch?v=";
                    i1 = api.N8.o.K(url, o1, i2, i3, o4);
                    if (i1 == 0) { block = 40; continue; }
                case 39:
                    iA2 = 32;
                    url = ((api.java.lang.String) url).substring(iA2);
                    api.kotlin.jvm.internal.Intrinsics.f(url, o6);
                    block = 57; continue;
                case 40:
                    o1 = "https://m.youtube.com/watch?v=";
                    i1 = api.N8.o.K(url, o1, i2, i3, o4);
                    if (i1 == 0) { block = 42; continue; }
                case 41:
                    iA2 = 30;
                    url = ((api.java.lang.String) url).substring(iA2);
                    api.kotlin.jvm.internal.Intrinsics.f(url, o6);
                    block = 57; continue;
                case 42:
                    o1 = "https://youtu.be/";
                    i6 = api.N8.o.K(url, o1, i2, i3, o4);
                    if (i6 == 0) { block = 44; continue; }
                case 43:
                    url = api.N8.o.s0(url, o1);
                    url = api.N8.o.Y0(url, o5, o4, i3, o4);
                    block = 57; continue;
                case 44:
                    o1 = "https://youtube.com/shorts/";
                    i1 = api.N8.o.K(url, o1, i2, i3, o4);
                    if (i1 == 0) { block = 46; continue; }
                case 45:
                    o1 = api.x6.VideoIdParser.a;
                    url = ((api.x6.VideoIdParser) o1).b(url, hitResult);
                    block = 57; continue;
                case 46:
                    o1 = "https://www.youtube.com/shorts/";
                    i1 = api.N8.o.K(url, o1, i2, i3, o4);
                    if (i1 == 0) { block = 48; continue; }
                case 47:
                    o1 = api.x6.VideoIdParser.a;
                    url = ((api.x6.VideoIdParser) o1).b(url, hitResult);
                    block = 57; continue;
                case 48:
                    o1 = "https://m.youtube.com/shorts/";
                    i1 = api.N8.o.K(url, o1, i2, i3, o4);
                    if (i1 == 0) { block = 50; continue; }
                case 49:
                    o1 = api.x6.VideoIdParser.a;
                    url = ((api.x6.VideoIdParser) o1).b(url, hitResult);
                    block = 57; continue;
                case 50:
                    hitResult = "https://youtube.com/live/";
                    iA2 = api.N8.o.K(url, hitResult, i2, i3, o4);
                    o1 = "live";
                    if (iA2 == 0) { block = 52; continue; }
                case 51:
                    hitResult = api.x6.VideoIdParser.a;
                    url = ((api.x6.VideoIdParser) hitResult).b(url, o1);
                    block = 57; continue;
                case 52:
                    hitResult = "https://www.youtube.com/live/";
                    iA2 = api.N8.o.K(url, hitResult, i2, i3, o4);
                    if (iA2 == 0) { block = 54; continue; }
                case 53:
                    hitResult = api.x6.VideoIdParser.a;
                    url = ((api.x6.VideoIdParser) hitResult).b(url, o1);
                    block = 57; continue;
                case 54:
                    hitResult = "https://m.youtube.com/live/";
                    iA2 = api.N8.o.K(url, hitResult, i2, i3, o4);
                    if (iA2 == 0) { block = 56; continue; }
                case 55:
                    hitResult = api.x6.VideoIdParser.a;
                    url = ((api.x6.VideoIdParser) hitResult).b(url, o1);
                    block = 57; continue;
                case 56:
                    url = o4;
                case 57:
                    if (url == null) { block = 61; continue; }
                case 58:
                    hitResult = "&";
                    url = api.N8.o.Y0(url, hitResult, o4, i3, o4);
                    if (url == null) { block = 61; continue; }
                case 59:
                    url = api.N8.o.Y0(url, o5, o4, i3, o4);
                    if (url == null) { block = 61; continue; }
                case 60:
                    hitResult = api.x6.VideoIdParser$b$c.$allocate();
                    o1 = api.x6.TimeCodeParser.a;
                    o2 = "t";
                    o0 = ((api.android.net.Uri) o0).getQueryParameter(o2);
                    i0 = Float.floatToRawIntBits(((api.x6.TimeCodeParser) o1).a(o0));
                    ((api.x6.VideoIdParser$b$c) hitResult).$init(url, Float.intBitsToFloat(i0));
                    block = 62; continue;
                case 61:
                    hitResult = api.x6.VideoIdParser$b$a.a;
                case 62:
                    return hitResult;
                case 63:
                    hitResult = api.x6.VideoIdParser$b$b.$allocate();
                    o0 = api.x6.VideoIdParser$a.OpenInBrowser;
                    ((api.x6.VideoIdParser$b$b) hitResult).$init(url, o0);
                    return hitResult;
                case 64:
                    hitResult = api.x6.VideoIdParser$b$b.$allocate();
                    o0 = api.x6.VideoIdParser$a.OpenInBrowser;
                    ((api.x6.VideoIdParser$b$b) hitResult).$init(url, o0);
                    return hitResult;
            }
        }
    }
}
