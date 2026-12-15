package lowered.androidx.core.text.util;

/** LinkifyCompat.java (androidx.core.text.util.LinkifyCompat) */
public final class LinkifyCompat {
    /** Ljava/util/Comparator; */
    public static Object COMPARATOR;
    /** [Ljava/lang/String; */
    public static String[] EMPTY_STRING;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.String[i0];
        api.androidx.core.text.util.LinkifyCompat.EMPTY_STRING = o0;
        o0 = api.androidx.core.text.util.a.$allocate();
        ((api.androidx.core.text.util.a) o0).$init();
        api.androidx.core.text.util.LinkifyCompat.COMPARATOR = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroidx/core/text/util/LinkifyCompat$LinkSpec;Landroidx/core/text/util/LinkifyCompat$LinkSpec;)I */
    public static int a(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.text.util.LinkifyCompat.lambda$static$0(arg1, arg2);
        return iA0;
    }

    /** addLinkMovementMethod(Landroid/widget/TextView;)V */
    public static void addLinkMovementMethod(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.TextView) arg1).getMovementMethod();
                    i0 = (o0 instanceof api.android.text.method.LinkMovementMethod ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.widget.TextView) arg1).getLinksClickable();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.android.text.method.LinkMovementMethod.getInstance();
                    ((api.android.widget.TextView) arg1).setMovementMethod(o0);
                case 3:
                    return;
            }
        }
    }

    /** addLinks(Landroid/widget/TextView;Ljava/util/regex/Pattern;Ljava/lang/String;)V */
    public static void addLinks(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.android.text.util.Linkify.addLinks(arg1, arg2, arg3);
                    return;
                case 2:
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    api.androidx.core.text.util.LinkifyCompat.addLinks(o1, o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** addLinks(Landroid/widget/TextView;Ljava/util/regex/Pattern;Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)V */
    public static void addLinks$2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.android.text.util.Linkify.addLinks(arg1, arg2, arg3, arg4, arg5);
                    return;
                case 2:
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    api.androidx.core.text.util.LinkifyCompat.addLinks(o1, o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** addLinks(Landroid/widget/TextView;Ljava/util/regex/Pattern;Ljava/lang/String;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)V */
    public static void addLinks$3(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.androidx.core.text.util.LinkifyCompat$Api24Impl.addLinks(arg1, arg2, arg3, arg4, arg5, arg6);
                    return;
                case 2:
                    o0 = ((api.android.widget.TextView) arg1).getText();
                    o0 = api.android.text.SpannableString.valueOf(o0);
                    o1 = o0;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    iA1 = api.androidx.core.text.util.LinkifyCompat.addLinks$2(o1, o2, o3, o4, o5, o6);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.widget.TextView) arg1).setText(o0);
                    api.androidx.core.text.util.LinkifyCompat.addLinkMovementMethod(arg1);
                case 4:
                    return;
            }
        }
    }

    /** addLinks(Landroid/text/Spannable;I)Z */
    public static int addLinks$4(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i8 = 0, i9 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = api.android.text.util.Linkify.addLinks(arg1, arg2);
                    return iA0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    o2 = api.android.text.style.URLSpan.class;
                    o1 = ((api.android.text.Spanned) arg1).getSpans(i0, i1, o2);
                    o1 = bridge.Runtime.cast(o1, api.android.text.style.URLSpan[].class);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 1;
                    i2 = i2 - i3;
                case 5:
                    if (i2 < 0) { block = 7; continue; }
                case 6:
                    o4 = ((Object[]) o1)[i2];
                    ((api.android.text.Spannable) arg1).removeSpan(o4);
                    i2 = i2 + -1;
                    block = 5; continue;
                case 7:
                    i1 = arg2 & 4;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    i1 = 4;
                    api.android.text.util.Linkify.addLinks(arg1, i1);
                case 9:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = arg2 & 1;
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o6 = api.androidx.core.util.PatternsCompat.AUTOLINK_WEB_URL;
                    o2 = "https://";
                    o4 = "rtsp://";
                    o5 = "http://";
                    o7 = new api.java.lang.String[] {(api.java.lang.String) o5, (api.java.lang.String) o2, (api.java.lang.String) o4};
                    o8 = api.android.text.util.Linkify.sUrlMatchFilter;
                    i9 = 0;
                    o9 = null;
                    o4 = o1;
                    o5 = arg1;
                    api.androidx.core.text.util.LinkifyCompat.gatherLinks(o4, o5, o6, o7, o8, o9);
                case 11:
                    i2 = arg2 & 2;
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    o6 = api.androidx.core.util.PatternsCompat.AUTOLINK_EMAIL_ADDRESS;
                    o2 = "mailto:";
                    o7 = new api.java.lang.String[] {(api.java.lang.String) o2};
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o4 = o1;
                    o5 = arg1;
                    api.androidx.core.text.util.LinkifyCompat.gatherLinks(o4, o5, o6, o7, o8, o9);
                case 13:
                    arg2 = arg2 & 8;
                    if (arg2 == 0) { block = 15; continue; }
                case 14:
                    api.androidx.core.text.util.LinkifyCompat.gatherMapLinks(o1, arg1);
                case 15:
                    api.androidx.core.text.util.LinkifyCompat.pruneOverlaps(o1, arg1);
                    arg2 = ((api.java.util.ArrayList) o1).size();
                    if (arg2 != 0) { block = 17; continue; }
                case 16:
                    return i0;
                case 17:
                    oA1 = ((api.java.util.ArrayList) o1).iterator();
                case 18:
                    i0 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i0 == 0) { block = 21; continue; }
                case 19:
                    o0 = ((api.java.util.Iterator) oA1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.text.util.LinkifyCompat$LinkSpec.class);
                    o1 = ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o0).frameworkAddedSpan;
                    if (o1 != null) { block = 18; continue; }
                case 20:
                    o1 = ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o0).url;
                    i2 = ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o0).start;
                    i0 = ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o0).end;
                    api.androidx.core.text.util.LinkifyCompat.applyLink(o1, i2, i0, arg1);
                    block = 18; continue;
                case 21:
                    return i3;
            }
        }
    }

    /** addLinks(Landroid/text/Spannable;Ljava/util/regex/Pattern;Ljava/lang/String;)Z */
    public static int addLinks$5(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = api.android.text.util.Linkify.addLinks$2(arg1, arg2, arg3);
                    return iA0;
                case 2:
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    iA0 = api.androidx.core.text.util.LinkifyCompat.addLinks$2(o0, o1, o2, o3, o4, o5);
                    return iA0;
            }
        }
    }

    /** addLinks(Landroid/text/Spannable;Ljava/util/regex/Pattern;Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)Z */
    public static int addLinks$6(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = api.android.text.util.Linkify.addLinks$2(arg1, arg2, arg3, arg4, arg5);
                    return iA0;
                case 2:
                    i3 = 0;
                    o3 = null;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    iA0 = api.androidx.core.text.util.LinkifyCompat.addLinks$2(o0, o1, o2, o3, o4, o5);
                    return iA0;
            }
        }
    }

    /** addLinks(Landroid/text/Spannable;Ljava/util/regex/Pattern;Ljava/lang/String;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)Z */
    public static int addLinks$7(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.text.util.LinkifyCompat$Api24Impl.addLinks$2(arg1, arg2, arg3, arg4, arg5, arg6);
                    return iA0;
                case 2:
                    o0 = "";
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    i1 = 1;
                    if (arg4 == null) { block = 6; continue; }
                case 5:
                    i2 = java.lang.reflect.Array.getLength(arg4);
                    if (i2 >= i1) { block = 7; continue; }
                case 6:
                    arg4 = api.androidx.core.text.util.LinkifyCompat.EMPTY_STRING;
                case 7:
                    i2 = java.lang.reflect.Array.getLength(arg4);
                    i2 = i2 + i1;
                    o2 = new api.java.lang.String[i2];
                    o3 = api.java.util.Locale.ROOT;
                    arg3 = ((api.java.lang.String) arg3).toLowerCase(o3);
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o2)[i3] = arg3;
                    iA2 = i3;
                case 8:
                    i4 = java.lang.reflect.Array.getLength(arg4);
                    if (iA2 >= i4) { block = 13; continue; }
                case 9:
                    o4 = ((Object[]) arg4)[iA2];
                    iA2 = iA2 + 1;
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    o4 = o0;
                    block = 12; continue;
                case 11:
                    o5 = api.java.util.Locale.ROOT;
                    o4 = ((api.java.lang.String) o4).toLowerCase(o5);
                case 12:
                    ((Object[]) o2)[iA2] = o4;
                    block = 8; continue;
                case 13:
                    arg2 = ((api.java.util.regex.Pattern) arg2).matcher(arg1);
                    iA2 = i3;
                case 14:
                    iA3 = ((api.java.util.regex.Matcher) arg2).find();
                    if (iA3 == 0) { block = 19; continue; }
                case 15:
                    iA3 = ((api.java.util.regex.Matcher) arg2).start();
                    i0 = ((api.java.util.regex.Matcher) arg2).end();
                    o4 = ((api.java.util.regex.Matcher) arg2).group(i3);
                    if (arg5 == null) { block = 17; continue; }
                case 16:
                    i5 = ((api.android.text.util.Linkify$MatchFilter) arg5).acceptMatch(arg1, iA3, i0);
                    if (i5 == 0) { block = 14; continue; }
                case 17:
                    if (o4 == null) { block = 14; continue; }
                case 18:
                    arg3 = api.androidx.core.text.util.LinkifyCompat.makeUrl(o4, o2, arg2, arg6);
                    api.androidx.core.text.util.LinkifyCompat.applyLink(arg3, iA3, i0, arg1);
                    iA2 = i1;
                    block = 14; continue;
                case 19:
                    return iA2;
            }
        }
    }

    /** addLinks(Landroid/widget/TextView;I)Z */
    public static int addLinks$8(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.text.util.LinkifyCompat.shouldAddLinksFallbackToFramework();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = api.android.text.util.Linkify.addLinks$2(arg1, arg2);
                    return iA0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    o1 = ((api.android.widget.TextView) arg1).getText();
                    i2 = (o1 instanceof api.android.text.Spannable ? 1 : 0);
                    i3 = 1;
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.android.text.Spannable.class);
                    arg2 = api.androidx.core.text.util.LinkifyCompat.addLinks(o1, arg2);
                    if (arg2 == 0) { block = 9; continue; }
                case 6:
                    api.androidx.core.text.util.LinkifyCompat.addLinkMovementMethod(arg1);
                    return i3;
                case 7:
                    o1 = api.android.text.SpannableString.valueOf(o1);
                    arg2 = api.androidx.core.text.util.LinkifyCompat.addLinks(o1, arg2);
                    if (arg2 == 0) { block = 9; continue; }
                case 8:
                    api.androidx.core.text.util.LinkifyCompat.addLinkMovementMethod(arg1);
                    ((api.android.widget.TextView) arg1).setText(o1);
                    return i3;
                case 9:
                    return i0;
            }
        }
    }

    /** applyLink(Ljava/lang/String;IILandroid/text/Spannable;)V */
    public static void applyLink(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.android.text.style.URLSpan.$allocate();
        ((api.android.text.style.URLSpan) o0).$init(arg1);
        iA0 = 33;
        ((api.android.text.Spannable) arg4).setSpan(o0, arg2, arg3, iA0);
        return;
    }

    /** findAddress(Ljava/lang/String;)Ljava/lang/String; */
    public static Object findAddress(Object arg1) throws Throwable {
        arg1 = api.android.webkit.WebView.findAddress(arg1);
        return arg1;
    }

    /** gatherLinks(Ljava/util/ArrayList;Landroid/text/Spannable;Ljava/util/regex/Pattern;[Ljava/lang/String;Landroid/text/util/Linkify$MatchFilter;Landroid/text/util/Linkify$TransformFilter;)V */
    public static void gatherLinks(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.java.util.regex.Pattern) arg3).matcher(arg2);
                case 1:
                    i0 = ((api.java.util.regex.Matcher) arg3).find();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    i0 = ((api.java.util.regex.Matcher) arg3).start();
                    i1 = ((api.java.util.regex.Matcher) arg3).end();
                    i2 = 0;
                    o2 = null;
                    o2 = ((api.java.util.regex.Matcher) arg3).group(i2);
                    if (arg5 == null) { block = 4; continue; }
                case 3:
                    i3 = ((api.android.text.util.Linkify$MatchFilter) arg5).acceptMatch(arg2, i0, i1);
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    if (o2 == null) { block = 1; continue; }
                case 5:
                    o3 = api.androidx.core.text.util.LinkifyCompat$LinkSpec.$allocate();
                    ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o3).$init();
                    o2 = api.androidx.core.text.util.LinkifyCompat.makeUrl(o2, arg4, arg3, arg6);
                    ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o3).url = o2;
                    ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o3).start = i0;
                    ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o3).end = i1;
                    ((api.java.util.ArrayList) arg1).add(o3);
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** gatherMapLinks(Ljava/util/ArrayList;Landroid/text/Spannable;)V */
    public static void gatherMapLinks(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.androidx.core.text.util.LinkifyCompat.findAddress(arg2);
                        if (o1 == null) { block = 8; continue; }
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.lang.String) arg2).indexOf(o1);
                        if (i2 >= 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        block = 8; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o3 = api.androidx.core.text.util.LinkifyCompat$LinkSpec.$allocate();
                        ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o3).$init();
                        i4 = ((api.java.lang.String) o1).length();
                        i4 = i4 + i2;
                        i2 = i2 + i0;
                        ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o3).start = i2;
                        i0 = i0 + i4;
                        ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o3).end = i0;
                        arg2 = ((api.java.lang.String) arg2).substring(i4);
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        o2 = "UTF-8";
                        o1 = api.java.net.URLEncoder.encode(o1, o2);
                    } catch (caught.api.java.io.UnsupportedEncodingException error) {
                        caughtError = error;
                        block = 1; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o4 = "geo:0,0?q=";
                        ((api.java.lang.StringBuilder) o2).append(o4);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o3).url = o1;
                        ((api.java.util.ArrayList) arg1).add(o3);
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** lambda$static$0(Landroidx/core/text/util/LinkifyCompat$LinkSpec;Landroidx/core/text/util/LinkifyCompat$LinkSpec;)I */
    public static int lambda$static$0(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) arg1).start;
                    i1 = ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) arg2).start;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    iA0 = -1;
                    return iA0;
                case 2:
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    iA1 = ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) arg2).end;
                    iA0 = ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) arg1).end;
                    iA0 = api.java.lang.Integer.compare(iA1, iA0);
                    return iA0;
            }
        }
    }

    /** makeUrl(Ljava/lang/String;[Ljava/lang/String;Ljava/util/regex/Matcher;Landroid/text/util/Linkify$TransformFilter;)Ljava/lang/String; */
    public static Object makeUrl(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.text.util.Linkify$TransformFilter) arg4).transformUrl(arg3, arg1);
                case 2:
                    iA2 = java.lang.reflect.Array.getLength(arg2);
                    iA3 = 0;
                    arg4 = null;
                    i6 = iA3;
                case 3:
                    if (i6 >= iA2) { block = 8; continue; }
                case 4:
                    o7 = ((Object[]) arg2)[i6];
                    i5 = ((api.java.lang.String) o7).length();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = arg1;
                    o3 = o7;
                    i0 = ((api.java.lang.String) o0).regionMatches(i1, i2, o3, i4, i5);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    i4 = 0;
                    o4 = null;
                    i5 = ((api.java.lang.String) o7).length();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o0 = arg1;
                    o3 = o7;
                    iA2 = ((api.java.lang.String) o0).regionMatches(i1, i2, o3, i4, i5);
                    i0 = 1;
                    if (iA2 != 0) { block = 9; continue; }
                case 6:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(o7);
                    i1 = ((api.java.lang.String) o7).length();
                    arg1 = ((api.java.lang.String) arg1).substring(i1);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    block = 9; continue;
                case 7:
                    i6 = i6 + 1;
                    block = 3; continue;
                case 8:
                    i0 = iA3;
                case 9:
                    if (i0 != 0) { block = 12; continue; }
                case 10:
                    iA2 = java.lang.reflect.Array.getLength(arg2);
                    if (iA2 <= 0) { block = 12; continue; }
                case 11:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg2 = ((Object[]) arg2)[iA3];
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                case 12:
                    return arg1;
            }
        }
    }

    /** pruneOverlaps(Ljava/util/ArrayList;Landroid/text/Spannable;)V */
    public static void pruneOverlaps(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg2).length();
                    o1 = api.android.text.style.URLSpan.class;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.text.Spanned) arg2).getSpans(i2, i0, o1);
                    o0 = bridge.Runtime.cast(o0, api.android.text.style.URLSpan[].class);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o5 = api.androidx.core.text.util.LinkifyCompat$LinkSpec.$allocate();
                    ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o5).$init();
                    ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o5).frameworkAddedSpan = o4;
                    i6 = ((api.android.text.Spanned) arg2).getSpanStart(o4);
                    ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o5).start = i6;
                    i4 = ((api.android.text.Spanned) arg2).getSpanEnd(o4);
                    ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o5).end = i4;
                    ((api.java.util.ArrayList) arg1).add(o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    o0 = api.androidx.core.text.util.LinkifyCompat.COMPARATOR;
                    api.java.util.Collections.sort(arg1, o0);
                    i0 = ((api.java.util.ArrayList) arg1).size();
                case 4:
                    i1 = i0 + -1;
                    if (i2 >= i1) { block = 19; continue; }
                case 5:
                    o1 = ((api.java.util.ArrayList) arg1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.text.util.LinkifyCompat$LinkSpec.class);
                    i3 = i2 + 1;
                    o4 = ((api.java.util.ArrayList) arg1).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.core.text.util.LinkifyCompat$LinkSpec.class);
                    i5 = ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o1).start;
                    i6 = ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o4).start;
                    if (i5 > i6) { block = 18; continue; }
                case 6:
                    i1 = ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o1).end;
                    if (i1 <= i6) { block = 18; continue; }
                case 7:
                    i4 = ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o4).end;
                    i7 = -1;
                    if (i4 > i1) { block = 9; continue; }
                case 8:
                    i1 = i3;
                    block = 14; continue;
                case 9:
                    i8 = i1 - i5;
                    i9 = i4 - i6;
                    if (i8 <= i9) { block = 11; continue; }
                case 10:
                    block = 8; continue;
                case 11:
                    i1 = i1 - i5;
                    i4 = i4 - i6;
                    if (i1 >= i4) { block = 13; continue; }
                case 12:
                    i1 = i2;
                    block = 14; continue;
                case 13:
                    i1 = i7;
                case 14:
                    if (i1 == i7) { block = 18; continue; }
                case 15:
                    o3 = ((api.java.util.ArrayList) arg1).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.androidx.core.text.util.LinkifyCompat$LinkSpec.class);
                    o3 = ((api.androidx.core.text.util.LinkifyCompat$LinkSpec) o3).frameworkAddedSpan;
                    if (o3 == null) { block = 17; continue; }
                case 16:
                    ((api.android.text.Spannable) arg2).removeSpan(o3);
                case 17:
                    ((api.java.util.ArrayList) arg1).remove(i1);
                    i0 = i0 + -1;
                    block = 4; continue;
                case 18:
                    i2 = i3;
                    block = 4; continue;
                case 19:
                    return;
            }
        }
    }

    /** shouldAddLinksFallbackToFramework()Z */
    public static int shouldAddLinksFallbackToFramework() throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
