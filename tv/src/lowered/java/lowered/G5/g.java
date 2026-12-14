package lowered.G5;

/** G5.g */
public final class g {
    /** LG5/g; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.G5.g.$allocate();
        ((api.G5.g) o0).$init();
        api.G5.g.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)LG5/g$a; */
    public static Object a(Object self, Object arg1) throws Throwable {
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
                    iA1 = api.V7.o.P(arg1, o2, i3, i0, o1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.G5.g$a.ChooserIntent;
                    block = 3; continue;
                case 2:
                    arg1 = api.G5.g$a.CopyToClipboard;
                case 3:
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.java.util.regex.Pattern.quote(arg2);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "(?<=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "/)[^?&/]+";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg2 = api.java.util.regex.Pattern.compile(arg2);
                    o0 = "compile(...)";
                    api.kotlin.jvm.internal.p.e(arg2, o0);
                    arg1 = ((api.java.util.regex.Pattern) arg2).matcher(arg1);
                    arg2 = "matcher(...)";
                    api.kotlin.jvm.internal.p.e(arg1, arg2);
                    iA2 = ((api.java.util.regex.Matcher) arg1).find();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                    arg1 = ((api.java.util.regex.Matcher) arg1).group(iA2);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/String;Landroid/webkit/WebView$HitTestResult;)LG5/g$b; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.G5.g$b$a.a;
                    return arg1;
                case 2:
                    o0 = api.android.net.Uri.parse(arg1);
                    i1 = ((api.android.net.Uri) o0).isHierarchical();
                    if (i1 == 0) { block = 64; continue; }
                case 3:
                    o1 = "mailto:";
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i1 = api.V7.o.P(arg1, o1, i2, i3, o4);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 64; continue;
                case 5:
                    o1 = "source_ve_path";
                    o5 = ((api.android.net.Uri) o0).getQueryParameter(o1);
                    o6 = "NzY3NTg";
                    i5 = api.kotlin.jvm.internal.p.a(o5, o6);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    arg2 = api.G5.g$b$b.$allocate();
                    o0 = api.G5.g$a.OpenInBrowser;
                    ((api.G5.g$b$b) arg2).$init(arg1, o0);
                    return arg2;
                case 7:
                    o1 = ((api.android.net.Uri) o0).getQueryParameter(o1);
                    o5 = "MjM4NTE";
                    i1 = api.kotlin.jvm.internal.p.a(o1, o5);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    arg2 = api.G5.g$b$b.$allocate();
                    o0 = api.G5.g$a.OpenInBrowser;
                    ((api.G5.g$b$b) arg2).$init(arg1, o0);
                    return arg2;
                case 9:
                    if (arg2 == null) { block = 18; continue; }
                case 10:
                    o1 = ((api.android.webkit.WebView$HitTestResult) arg2).getExtra();
                    if (o1 == null) { block = 18; continue; }
                case 11:
                    i5 = ((api.android.webkit.WebView$HitTestResult) arg2).getType();
                    i6 = 7;
                    if (i5 == i6) { block = 15; continue; }
                case 12:
                    iA2 = ((api.android.webkit.WebView$HitTestResult) arg2).getType();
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
                    arg2 = "shorts";
                    if (o1 == null) { block = 26; continue; }
                case 20:
                    o5 = api.android.net.Uri.parse(o1);
                    o6 = "feature";
                    o5 = ((api.android.net.Uri) o5).getQueryParameter(o6);
                    o6 = "endscreen";
                    i5 = api.kotlin.jvm.internal.p.a(o5, o6);
                    if (i5 != 0) { block = 26; continue; }
                case 21:
                    i5 = api.V7.o.P(arg1, o1, i2, i3, o4);
                    if (i5 != 0) { block = 25; continue; }
                case 22:
                    o5 = "/watch?v=";
                    i1 = api.V7.o.P(o1, o5, i2, i3, o4);
                    if (i1 == 0) { block = 26; continue; }
                case 23:
                    i1 = api.V7.o.P(arg1, arg2, i2, i3, o4);
                    if (i1 == 0) { block = 26; continue; }
                case 24:
                    o1 = api.G5.g.a;
                    o1 = ((api.G5.g) o1).b(arg1, arg2);
                    o5 = "v";
                    o5 = ((api.android.net.Uri) o0).getQueryParameter(o5);
                    i1 = api.kotlin.jvm.internal.p.a(o1, o5);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    arg2 = api.G5.g$b$b.$allocate();
                    o0 = api.G5.g$a.OpenInBrowser;
                    ((api.G5.g$b$b) arg2).$init(arg1, o0);
                    return arg2;
                case 26:
                    o1 = "twitter.com";
                    i1 = api.V7.o.P(arg1, o1, i2, i3, o4);
                    if (i1 != 0) { block = 63; continue; }
                case 27:
                    o1 = "facebook.com";
                    i1 = api.V7.o.P(arg1, o1, i2, i3, o4);
                    if (i1 != 0) { block = 63; continue; }
                case 28:
                    o1 = "report_playback";
                    i1 = api.V7.o.P(arg1, o1, i2, i3, o4);
                    if (i1 != 0) { block = 63; continue; }
                case 29:
                    o1 = "channel";
                    i1 = api.V7.o.P(arg1, o1, i2, i3, o4);
                    if (i1 != 0) { block = 63; continue; }
                case 30:
                    o1 = "wa.me";
                    i1 = api.V7.o.P(arg1, o1, i2, i3, o4);
                    if (i1 != 0) { block = 63; continue; }
                case 31:
                    o1 = "sharer.kakao.com";
                    i1 = api.V7.o.P(arg1, o1, i2, i3, o4);
                    if (i1 != 0) { block = 63; continue; }
                case 32:
                    o1 = "feature=emb_logo";
                    i1 = api.V7.o.P(arg1, o1, i2, i3, o4);
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    block = 63; continue;
                case 34:
                    o1 = "feature=emb_share";
                    i1 = api.V7.o.P(arg1, o1, i2, i3, o4);
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    arg2 = api.G5.g$b$b.$allocate();
                    o0 = api.G5.g.a;
                    o0 = ((api.G5.g) o0).a(arg1);
                    ((api.G5.g$b$b) arg2).$init(arg1, o0);
                    return arg2;
                case 36:
                    o1 = "https://youtube.com/watch?v=";
                    i1 = api.V7.o.K(arg1, o1, i2, i3, o4);
                    o5 = "?";
                    o6 = "substring(...)";
                    if (i1 == 0) { block = 38; continue; }
                case 37:
                    iA2 = 28;
                    arg1 = ((api.java.lang.String) arg1).substring(iA2);
                    api.kotlin.jvm.internal.p.e(arg1, o6);
                    block = 57; continue;
                case 38:
                    o1 = "https://www.youtube.com/watch?v=";
                    i1 = api.V7.o.K(arg1, o1, i2, i3, o4);
                    if (i1 == 0) { block = 40; continue; }
                case 39:
                    iA2 = 32;
                    arg1 = ((api.java.lang.String) arg1).substring(iA2);
                    api.kotlin.jvm.internal.p.e(arg1, o6);
                    block = 57; continue;
                case 40:
                    o1 = "https://m.youtube.com/watch?v=";
                    i1 = api.V7.o.K(arg1, o1, i2, i3, o4);
                    if (i1 == 0) { block = 42; continue; }
                case 41:
                    iA2 = 30;
                    arg1 = ((api.java.lang.String) arg1).substring(iA2);
                    api.kotlin.jvm.internal.p.e(arg1, o6);
                    block = 57; continue;
                case 42:
                    o1 = "https://youtu.be/";
                    i6 = api.V7.o.K(arg1, o1, i2, i3, o4);
                    if (i6 == 0) { block = 44; continue; }
                case 43:
                    arg1 = api.V7.o.s0(arg1, o1);
                    arg1 = api.V7.o.Y0(arg1, o5, o4, i3, o4);
                    block = 57; continue;
                case 44:
                    o1 = "https://youtube.com/shorts/";
                    i1 = api.V7.o.K(arg1, o1, i2, i3, o4);
                    if (i1 == 0) { block = 46; continue; }
                case 45:
                    o1 = api.G5.g.a;
                    arg1 = ((api.G5.g) o1).b(arg1, arg2);
                    block = 57; continue;
                case 46:
                    o1 = "https://www.youtube.com/shorts/";
                    i1 = api.V7.o.K(arg1, o1, i2, i3, o4);
                    if (i1 == 0) { block = 48; continue; }
                case 47:
                    o1 = api.G5.g.a;
                    arg1 = ((api.G5.g) o1).b(arg1, arg2);
                    block = 57; continue;
                case 48:
                    o1 = "https://m.youtube.com/shorts/";
                    i1 = api.V7.o.K(arg1, o1, i2, i3, o4);
                    if (i1 == 0) { block = 50; continue; }
                case 49:
                    o1 = api.G5.g.a;
                    arg1 = ((api.G5.g) o1).b(arg1, arg2);
                    block = 57; continue;
                case 50:
                    arg2 = "https://youtube.com/live/";
                    iA2 = api.V7.o.K(arg1, arg2, i2, i3, o4);
                    o1 = "live";
                    if (iA2 == 0) { block = 52; continue; }
                case 51:
                    arg2 = api.G5.g.a;
                    arg1 = ((api.G5.g) arg2).b(arg1, o1);
                    block = 57; continue;
                case 52:
                    arg2 = "https://www.youtube.com/live/";
                    iA2 = api.V7.o.K(arg1, arg2, i2, i3, o4);
                    if (iA2 == 0) { block = 54; continue; }
                case 53:
                    arg2 = api.G5.g.a;
                    arg1 = ((api.G5.g) arg2).b(arg1, o1);
                    block = 57; continue;
                case 54:
                    arg2 = "https://m.youtube.com/live/";
                    iA2 = api.V7.o.K(arg1, arg2, i2, i3, o4);
                    if (iA2 == 0) { block = 56; continue; }
                case 55:
                    arg2 = api.G5.g.a;
                    arg1 = ((api.G5.g) arg2).b(arg1, o1);
                    block = 57; continue;
                case 56:
                    arg1 = o4;
                case 57:
                    if (arg1 == null) { block = 61; continue; }
                case 58:
                    arg2 = "&";
                    arg1 = api.V7.o.Y0(arg1, arg2, o4, i3, o4);
                    if (arg1 == null) { block = 61; continue; }
                case 59:
                    arg1 = api.V7.o.Y0(arg1, o5, o4, i3, o4);
                    if (arg1 == null) { block = 61; continue; }
                case 60:
                    arg2 = api.G5.g$b$c.$allocate();
                    o1 = api.G5.f.a;
                    o2 = "t";
                    o0 = ((api.android.net.Uri) o0).getQueryParameter(o2);
                    i0 = Float.floatToRawIntBits(((api.G5.f) o1).a(o0));
                    ((api.G5.g$b$c) arg2).$init(arg1, Float.intBitsToFloat(i0));
                    block = 62; continue;
                case 61:
                    arg2 = api.G5.g$b$a.a;
                case 62:
                    return arg2;
                case 63:
                    arg2 = api.G5.g$b$b.$allocate();
                    o0 = api.G5.g$a.OpenInBrowser;
                    ((api.G5.g$b$b) arg2).$init(arg1, o0);
                    return arg2;
                case 64:
                    arg2 = api.G5.g$b$b.$allocate();
                    o0 = api.G5.g$a.OpenInBrowser;
                    ((api.G5.g$b$b) arg2).$init(arg1, o0);
                    return arg2;
            }
        }
    }
}
