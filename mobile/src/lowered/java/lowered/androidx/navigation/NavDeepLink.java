package lowered.androidx.navigation;

/** NavDeepLink.kt (androidx.navigation.NavDeepLink) */
public final class NavDeepLink {
    /** Landroidx/navigation/NavDeepLink$Companion; */
    public static Object Companion;
    /** Ljava/util/regex/Pattern; */
    public static Object FILL_IN_PATTERN;
    /** Ljava/util/regex/Pattern; */
    public static Object SCHEME_PATTERN;
    public String action;
    /** Le7/g; */
    public Object fragArgs;
    /** Le7/g; */
    public Object fragArgsAndRegex;
    /** Le7/g; */
    public Object fragPattern;
    /** Le7/g; */
    public Object fragRegex;
    public boolean isExactDeepLink;
    /** Le7/g; */
    public Object isParameterizedQuery;
    public boolean isSingleQueryParamValueOnly;
    public String mimeType;
    /** Le7/g; */
    public Object mimeTypePattern;
    public String mimeTypeRegex;
    /** Ljava/util/List; */
    public Object pathArgs;
    /** Le7/g; */
    public Object pathPattern;
    public String pathRegex;
    /** Le7/g; */
    public Object queryArgsMap;
    public String uriPattern;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.NavDeepLink$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavDeepLink$Companion) o0).$init(o1);
        api.androidx.navigation.NavDeepLink.Companion = o0;
        o0 = "^[a-zA-Z]+[+\\w\\-.]*:";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.androidx.navigation.NavDeepLink.SCHEME_PATTERN = o0;
        o0 = "\\{(.+?)\\}";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.androidx.navigation.NavDeepLink.FILL_IN_PATTERN = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object uri) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
        i0 = 0;
        o0 = null;
        ((api.androidx.navigation.NavDeepLink) self).$init(uri, o0, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object uriPattern, Object action, Object mimeType) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.navigation.NavDeepLink) self).uriPattern = uriPattern;
        ((api.androidx.navigation.NavDeepLink) self).action = action;
        ((api.androidx.navigation.NavDeepLink) self).mimeType = mimeType;
        uriPattern = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) uriPattern).$init();
        ((api.androidx.navigation.NavDeepLink) self).pathArgs = uriPattern;
        uriPattern = api.androidx.navigation.NavDeepLink$pathPattern$2.$allocate();
        ((api.androidx.navigation.NavDeepLink$pathPattern$2) uriPattern).$init(self);
        uriPattern = api.e7.h.b(uriPattern);
        ((api.androidx.navigation.NavDeepLink) self).pathPattern = uriPattern;
        uriPattern = api.androidx.navigation.NavDeepLink$isParameterizedQuery$2.$allocate();
        ((api.androidx.navigation.NavDeepLink$isParameterizedQuery$2) uriPattern).$init(self);
        uriPattern = api.e7.h.b(uriPattern);
        ((api.androidx.navigation.NavDeepLink) self).isParameterizedQuery2 = uriPattern;
        uriPattern = api.e7.Lazy$k.NONE;
        action = api.androidx.navigation.NavDeepLink$queryArgsMap$2.$allocate();
        ((api.androidx.navigation.NavDeepLink$queryArgsMap$2) action).$init(self);
        action = api.e7.h.a(uriPattern, action);
        ((api.androidx.navigation.NavDeepLink) self).queryArgsMap = action;
        action = api.androidx.navigation.NavDeepLink$fragArgsAndRegex$2.$allocate();
        ((api.androidx.navigation.NavDeepLink$fragArgsAndRegex$2) action).$init(self);
        action = api.e7.h.a(uriPattern, action);
        ((api.androidx.navigation.NavDeepLink) self).fragArgsAndRegex = action;
        action = api.androidx.navigation.NavDeepLink$fragArgs$2.$allocate();
        ((api.androidx.navigation.NavDeepLink$fragArgs$2) action).$init(self);
        action = api.e7.h.a(uriPattern, action);
        ((api.androidx.navigation.NavDeepLink) self).fragArgs = action;
        action = api.androidx.navigation.NavDeepLink$fragRegex$2.$allocate();
        ((api.androidx.navigation.NavDeepLink$fragRegex$2) action).$init(self);
        uriPattern = api.e7.h.a(uriPattern, action);
        ((api.androidx.navigation.NavDeepLink) self).fragRegex = uriPattern;
        uriPattern = api.androidx.navigation.NavDeepLink$fragPattern$2.$allocate();
        ((api.androidx.navigation.NavDeepLink$fragPattern$2) uriPattern).$init(self);
        uriPattern = api.e7.h.b(uriPattern);
        ((api.androidx.navigation.NavDeepLink) self).fragPattern = uriPattern;
        uriPattern = api.androidx.navigation.NavDeepLink$mimeTypePattern$2.$allocate();
        ((api.androidx.navigation.NavDeepLink$mimeTypePattern$2) uriPattern).$init(self);
        uriPattern = api.e7.h.b(uriPattern);
        ((api.androidx.navigation.NavDeepLink) self).mimeTypePattern = uriPattern;
        ((api.androidx.navigation.NavDeepLink) self).parsePath();
        ((api.androidx.navigation.NavDeepLink) self).parseMime();
        return;
    }

    /** access$getFragArgsAndRegex(Landroidx/navigation/NavDeepLink;)Le7/n; */
    public static Object access$getFragArgsAndRegex(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavDeepLink) arg1).getFragArgsAndRegex();
        return arg1;
    }

    /** access$getFragRegex(Landroidx/navigation/NavDeepLink;)Ljava/lang/String; */
    public static Object access$getFragRegex(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavDeepLink) arg1).getFragRegex();
        return arg1;
    }

    /** access$getMimeTypeRegex$p(Landroidx/navigation/NavDeepLink;)Ljava/lang/String; */
    public static Object access$getMimeTypeRegex$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavDeepLink) arg1).mimeTypeRegex;
        return arg1;
    }

    /** access$getPathRegex$p(Landroidx/navigation/NavDeepLink;)Ljava/lang/String; */
    public static Object access$getPathRegex$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavDeepLink) arg1).pathRegex;
        return arg1;
    }

    /** access$parseFragment(Landroidx/navigation/NavDeepLink;)Le7/n; */
    public static Object access$parseFragment(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavDeepLink) arg1).parseFragment();
        return arg1;
    }

    /** access$parseQuery(Landroidx/navigation/NavDeepLink;)Ljava/util/Map; */
    public static Object access$parseQuery(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavDeepLink) arg1).parseQuery();
        return arg1;
    }

    /** buildRegex(Ljava/lang/String;Ljava/util/List;Ljava/lang/StringBuilder;)V */
    public static void buildRegex(Object self, Object uri, Object args, Object uriRegex) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.navigation.NavDeepLink.FILL_IN_PATTERN;
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(uri);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.regex.Matcher) o0).find();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    i2 = 1;
                    o2 = ((api.java.util.regex.Matcher) o0).group(i2);
                    o3 = "null cannot be cast to non-null type kotlin.String";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    ((api.java.util.List) args).add(o2);
                    i2 = ((api.java.util.regex.Matcher) o0).start();
                    if (i2 <= i1) { block = 4; continue; }
                case 3:
                    i2 = ((api.java.util.regex.Matcher) o0).start();
                    o1 = ((api.java.lang.String) uri).substring(i1, i2);
                    o2 = "this as java.lang.String\u2026ing(startIndex, endIndex)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = api.java.util.regex.Pattern.quote(o1);
                    ((api.java.lang.StringBuilder) uriRegex).append(o1);
                case 4:
                    o1 = "([^/]+?)";
                    ((api.java.lang.StringBuilder) uriRegex).append(o1);
                    i1 = ((api.java.util.regex.Matcher) o0).end();
                    block = 1; continue;
                case 5:
                    iA2 = ((api.java.lang.String) uri).length();
                    if (i1 >= iA2) { block = 7; continue; }
                case 6:
                    uri = ((api.java.lang.String) uri).substring(i1);
                    args = "this as java.lang.String).substring(startIndex)";
                    api.kotlin.jvm.internal.Intrinsics.f(uri, args);
                    uri = api.java.util.regex.Pattern.quote(uri);
                    ((api.java.lang.StringBuilder) uriRegex).append(uri);
                case 7:
                    return;
            }
        }
    }

    /** getFragArgs()Ljava/util/List; */
    public static Object getFragArgs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLink) self).fragArgs;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** getFragArgsAndRegex()Le7/n; */
    public static Object getFragArgsAndRegex(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLink) self).fragArgsAndRegex;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.e7.Tuples$n.class);
        return o0;
    }

    /** getFragPattern()Ljava/util/regex/Pattern; */
    public static Object getFragPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLink) self).fragPattern;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.regex.Pattern.class);
        return o0;
    }

    /** getFragRegex()Ljava/lang/String; */
    public static Object getFragRegex(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLink) self).fragRegex;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
        return o0;
    }

    /** getMatchingPathArguments(Ljava/util/regex/Matcher;Landroid/os/Bundle;Ljava/util/Map;)Z */
    public static int getMatchingPathArguments(Object self, Object matcher, Object bundle, Object arguments) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDeepLink) self).pathArgs;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 10; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    i5 = i3 + 1;
                    if (i3 >= 0) { block = 4; continue; }
                case 3:
                    api.f7.q.w();
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.java.util.regex.Matcher) matcher).group(i5);
                    o3 = api.android.net.Uri.decode(o3);
                    o6 = ((api.java.util.Map) arguments).get(o4);
                    o6 = bridge.Runtime.cast(o6, api.androidx.navigation.NavArgument.class);
                case 5:
                    try {
                        o7 = "value";
                        api.kotlin.jvm.internal.Intrinsics.f(o3, o7);
                        i3 = ((api.androidx.navigation.NavDeepLink) self).parseArgument(bundle, o4, o3, o6);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o3 = api.e7.Unit.a;
                    ((api.java.util.Collection) o1).add(o3);
                    i3 = i5;
                    block = 1; continue;
                case 9:
                    return i2;
                case 10:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** getMatchingQueryArguments(Landroid/net/Uri;Landroid/os/Bundle;Ljava/util/Map;)Z */
    public static int getMatchingQueryArguments(Object self, Object deepLink, Object bundle, Object arguments) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDeepLink) self).getQueryArgsMap();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavDeepLink$ParamQuery.class);
                    o2 = ((api.android.net.Uri) deepLink).getQueryParameters(o2);
                    i3 = ((api.androidx.navigation.NavDeepLink) self).isSingleQueryParamValueOnly;
                    if (i3 == 0) { block = 6; continue; }
                case 3:
                    o3 = ((api.android.net.Uri) deepLink).getQuery();
                    if (o3 == null) { block = 6; continue; }
                case 4:
                    o4 = ((api.android.net.Uri) deepLink).$toString();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    o2 = api.f7.q.e(o3);
                case 6:
                    i1 = ((api.androidx.navigation.NavDeepLink) self).parseInputParams(o2, o1, bundle, arguments);
                    if (i1 != 0) { block = 1; continue; }
                case 7:
                    iA1 = 0;
                    deepLink = null;
                    return iA1;
                case 8:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** getMatchingUriFragment(Ljava/lang/String;Landroid/os/Bundle;Ljava/util/Map;)V */
    public static void getMatchingUriFragment(Object self, Object fragment, Object bundle, Object arguments) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDeepLink) self).getFragPattern();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    fragment = api.java.lang.String.valueOf(fragment);
                    fragment = ((api.java.util.regex.Pattern) o0).matcher(fragment);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    fragment = null;
                case 3:
                    if (fragment != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i0 = ((api.java.util.regex.Matcher) fragment).matches();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    o0 = ((api.androidx.navigation.NavDeepLink) self).getFragArgs();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i2 = 0;
                    o2 = null;
                case 8:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 16; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o0).next();
                    i4 = i2 + 1;
                    if (i2 >= 0) { block = 11; continue; }
                case 10:
                    api.f7.q.w();
                case 11:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.regex.Matcher) fragment).group(i4);
                    o2 = api.android.net.Uri.decode(o2);
                    o5 = ((api.java.util.Map) arguments).get(o3);
                    o5 = bridge.Runtime.cast(o5, api.androidx.navigation.NavArgument.class);
                case 12:
                    try {
                        o6 = "value";
                        api.kotlin.jvm.internal.Intrinsics.f(o2, o6);
                        i2 = ((api.androidx.navigation.NavDeepLink) self).parseArgument(bundle, o3, o2, o5);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 13:
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    o2 = api.e7.Unit.a;
                    ((api.java.util.Collection) o1).add(o2);
                    i2 = i4;
                    block = 8; continue;
                case 16:
                    return;
            }
        }
    }

    /** getMimeTypePattern()Ljava/util/regex/Pattern; */
    public static Object getMimeTypePattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLink) self).mimeTypePattern;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.regex.Pattern.class);
        return o0;
    }

    /** getPathPattern()Ljava/util/regex/Pattern; */
    public static Object getPathPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLink) self).pathPattern;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.regex.Pattern.class);
        return o0;
    }

    /** getQueryArgsMap()Ljava/util/Map; */
    public static Object getQueryArgsMap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLink) self).queryArgsMap;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** isParameterizedQuery()Z */
    public static int isParameterizedQuery(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.navigation.NavDeepLink) self).isParameterizedQuery2;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** matchAction(Ljava/lang/String;)Z */
    public static int matchAction(Object self, Object action) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (action != null) { block = 2; continue; }
                case 1:
                    i2 = i0;
                    block = 3; continue;
                case 2:
                    i2 = i1;
                case 3:
                    o3 = ((api.androidx.navigation.NavDeepLink) self).action;
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    i4 = i0;
                    block = 6; continue;
                case 5:
                    i4 = i1;
                case 6:
                    if (i2 != i4) { block = 8; continue; }
                case 7:
                    i0 = i1;
                    block = 10; continue;
                case 8:
                    if (action == null) { block = 10; continue; }
                case 9:
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o3, action);
                    if (iA1 == 0) { block = 7; continue; }
                case 10:
                    return i0;
            }
        }
    }

    /** matchMimeType(Ljava/lang/String;)Z */
    public static int matchMimeType(Object self, Object mimeType) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (mimeType != null) { block = 2; continue; }
                case 1:
                    i2 = i0;
                    block = 3; continue;
                case 2:
                    i2 = i1;
                case 3:
                    o3 = ((api.androidx.navigation.NavDeepLink) self).mimeType;
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    i3 = i0;
                    block = 6; continue;
                case 5:
                    i3 = i1;
                case 6:
                    if (i2 != i3) { block = 8; continue; }
                case 7:
                    i0 = i1;
                    block = 10; continue;
                case 8:
                    if (mimeType == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.navigation.NavDeepLink) self).getMimeTypePattern();
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    mimeType = ((api.java.util.regex.Pattern) o2).matcher(mimeType);
                    iA1 = ((api.java.util.regex.Matcher) mimeType).matches();
                    if (iA1 == 0) { block = 7; continue; }
                case 10:
                    return i0;
            }
        }
    }

    /** matchUri(Landroid/net/Uri;)Z */
    public static int matchUri(Object self, Object uri) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (uri != null) { block = 2; continue; }
                case 1:
                    i2 = i0;
                    block = 3; continue;
                case 2:
                    i2 = i1;
                case 3:
                    o3 = ((api.androidx.navigation.NavDeepLink) self).getPathPattern();
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    i3 = i0;
                    block = 6; continue;
                case 5:
                    i3 = i1;
                case 6:
                    if (i2 != i3) { block = 8; continue; }
                case 7:
                    i0 = i1;
                    block = 10; continue;
                case 8:
                    if (uri == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.navigation.NavDeepLink) self).getPathPattern();
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    uri = ((api.android.net.Uri) uri).$toString();
                    uri = ((api.java.util.regex.Pattern) o2).matcher(uri);
                    iA1 = ((api.java.util.regex.Matcher) uri).matches();
                    if (iA1 == 0) { block = 7; continue; }
                case 10:
                    return i0;
            }
        }
    }

    /** parseArgument(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Landroidx/navigation/NavArgument;)Z */
    public static int parseArgument(Object self, Object bundle, Object name, Object value, Object argument) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (argument == null) { block = 2; continue; }
                case 1:
                    argument = ((api.androidx.navigation.NavArgument) argument).getType();
                    ((api.androidx.navigation.NavType) argument).parseAndPut(bundle, name, value);
                    block = 3; continue;
                case 2:
                    ((api.android.os.BaseBundle) bundle).putString(name, value);
                case 3:
                    iA1 = 0;
                    bundle = null;
                    return iA1;
            }
        }
    }

    /** parseArgumentForRepeatedParam(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Landroidx/navigation/NavArgument;)Z */
    public static int parseArgumentForRepeatedParam(Object self, Object bundle, Object name, Object value, Object argument) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.os.BaseBundle) bundle).containsKey(name);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    if (argument == null) { block = 4; continue; }
                case 3:
                    argument = ((api.androidx.navigation.NavArgument) argument).getType();
                    o0 = ((api.androidx.navigation.NavType) argument).get(bundle, name);
                    ((api.androidx.navigation.NavType) argument).parseAndPut(bundle, name, value, o0);
                case 4:
                    iA1 = 0;
                    bundle = null;
                    return iA1;
            }
        }
    }

    /** parseFragment()Le7/n; */
    public static Object parseFragment(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDeepLink) self).uriPattern;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = api.android.net.Uri.parse(o0);
                    o0 = ((api.android.net.Uri) o0).getFragment();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.navigation.NavDeepLink) self).uriPattern;
                    o1 = api.android.net.Uri.parse(o1);
                    o1 = ((api.android.net.Uri) o1).getFragment();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    ((api.androidx.navigation.NavDeepLink) self).buildRegex(o1, o0, o2);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = "fragRegex.toString()";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o0 = api.e7.Tuples$t.a(o0, o1);
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** parseInputParams(Ljava/util/List;Landroidx/navigation/NavDeepLink$ParamQuery;Landroid/os/Bundle;Ljava/util/Map;)Z */
    public static int parseInputParams(Object self, Object inputParams, Object storedParam, Object bundle, Object arguments) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (inputParams == null) { block = 25; continue; }
                case 1:
                    inputParams = ((api.java.lang.Iterable) inputParams).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) inputParams).hasNext();
                    if (i0 == 0) { block = 25; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) inputParams).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.androidx.navigation.NavDeepLink$ParamQuery) storedParam).getParamRegex();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i2 = 32;
                    o1 = api.java.util.regex.Pattern.compile(o1, i2);
                    o0 = ((api.java.util.regex.Pattern) o1).matcher(o0);
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 24; continue; }
                case 7:
                    i2 = ((api.java.util.regex.Matcher) o0).matches();
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    block = 24; continue;
                case 9:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                case 10:
                    try {
                        o3 = ((api.androidx.navigation.NavDeepLink$ParamQuery) storedParam).getArguments();
                        o4 = api.java.util.ArrayList.$allocate();
                        i5 = 10;
                        i5 = api.f7.q.x(o3, i5);
                        ((api.java.util.ArrayList) o4).$init(i5);
                        o3 = ((api.java.lang.Iterable) o3).iterator();
                        i5 = i1;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 11:
                    try {
                        i6 = ((api.java.util.Iterator) o3).hasNext();
                        if (i6 == 0) { block = 22; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 12:
                    try {
                        o6 = ((api.java.util.Iterator) o3).next();
                        i7 = i5 + 1;
                        if (i5 >= 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 13:
                    try {
                        api.f7.q.w();
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 14:
                    try {
                        o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                        o5 = ((api.java.util.regex.Matcher) o0).group(i7);
                        if (o5 != null) { block = 16; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 15:
                    try {
                        o5 = "";
                        block = 17; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 16:
                    try {
                        o8 = "argMatcher.group(index + 1) ?: \"\"";
                        api.kotlin.jvm.internal.Intrinsics.f(o5, o8);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 17:
                    try {
                        o8 = ((api.java.util.Map) arguments).get(o6);
                        o8 = bridge.Runtime.cast(o8, api.androidx.navigation.NavArgument.class);
                        i9 = ((api.androidx.navigation.NavDeepLink) self).parseArgumentForRepeatedParam(bundle, o6, o5, o8);
                        if (i9 == 0) { block = 21; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 18:
                    try {
                        o9 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o9).$init();
                        i10 = 123;
                        ((api.java.lang.StringBuilder) o9).append$3(i10);
                        ((api.java.lang.StringBuilder) o9).append(o6);
                        i10 = 125;
                        ((api.java.lang.StringBuilder) o9).append$3(i10);
                        o9 = ((api.java.lang.StringBuilder) o9).$toString();
                        i9 = api.kotlin.jvm.internal.Intrinsics.b(o5, o9);
                        if (i9 != 0) { block = 21; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 19:
                    try {
                        i5 = ((api.androidx.navigation.NavDeepLink) self).parseArgument(o2, o6, o5, o8);
                        if (i5 == 0) { block = 21; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 20:
                    try {
                        return i1;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 21:
                    try {
                        o5 = api.e7.Unit.a;
                        ((api.java.util.Collection) o4).add(o5);
                        i5 = i7;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 22:
                    try {
                        ((api.android.os.Bundle) bundle).putAll(o2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 23:
                    block = 2; continue;
                case 24:
                    return i1;
                case 25:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** parseMime()V */
    public static void parseMime(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDeepLink) self).mimeType;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = "^[\\s\\S]+/[\\s\\S]+$";
                    o0 = api.java.util.regex.Pattern.compile(o0);
                    o1 = ((api.androidx.navigation.NavDeepLink) self).mimeType;
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(o1);
                    i0 = ((api.java.util.regex.Matcher) o0).matches();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.navigation.NavDeepLink$MimeType.$allocate();
                    o1 = ((api.androidx.navigation.NavDeepLink) self).mimeType;
                    ((api.androidx.navigation.NavDeepLink$MimeType) o0).$init(o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "^(";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.navigation.NavDeepLink$MimeType) o0).getType();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "|[*]+)/(";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.androidx.navigation.NavDeepLink$MimeType) o0).getSubType();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "|[*]+)$";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = ((api.java.lang.StringBuilder) o1).$toString();
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    o3 = "*|[*]";
                    o4 = "[\\s\\S]";
                    i5 = 0;
                    o5 = null;
                    o0 = api.N8.o.E(o2, o3, o4, i5, i6, o7);
                    ((api.androidx.navigation.NavDeepLink) self).mimeTypeRegex = o0;
                    return;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The given mimeType ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavDeepLink) self).mimeType;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " does not match to required \"type/subtype\" format";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** parsePath()V */
    public static void parsePath(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDeepLink) self).uriPattern;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    o1 = "^";
                    ((api.java.lang.StringBuilder) o0).$init$2(o1);
                    o1 = api.androidx.navigation.NavDeepLink.SCHEME_PATTERN;
                    o2 = ((api.androidx.navigation.NavDeepLink) self).uriPattern;
                    o1 = ((api.java.util.regex.Pattern) o1).matcher(o2);
                    i1 = ((api.java.util.regex.Matcher) o1).find();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = "http[s]?://";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 4:
                    o1 = "(\\?|\\#|$)";
                    o1 = api.java.util.regex.Pattern.compile(o1);
                    o2 = ((api.androidx.navigation.NavDeepLink) self).uriPattern;
                    o1 = ((api.java.util.regex.Pattern) o1).matcher(o2);
                    ((api.java.util.regex.Matcher) o1).find();
                    o2 = ((api.androidx.navigation.NavDeepLink) self).uriPattern;
                    i1 = ((api.java.util.regex.Matcher) o1).start();
                    i3 = 0;
                    o3 = null;
                    o1 = ((api.java.lang.String) o2).substring(i3, i1);
                    o2 = "this as java.lang.String\u2026ing(startIndex, endIndex)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.androidx.navigation.NavDeepLink) self).pathArgs;
                    ((api.androidx.navigation.NavDeepLink) self).buildRegex(o1, o2, o0);
                    o1 = ".*";
                    i2 = 2;
                    i4 = 0;
                    o4 = null;
                    i1 = api.N8.o.P(o0, o1, i3, i2, o4);
                    if (i1 != 0) { block = 7; continue; }
                case 5:
                    o1 = "([^/]+?)";
                    i1 = api.N8.o.P(o0, o1, i3, i2, o4);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    i3 = 1;
                case 7:
                    ((api.androidx.navigation.NavDeepLink) self).isExactDeepLink = i3;
                    o1 = "($|(\\?(.)*)|(\\#(.)*))";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o2 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "uriRegex.toString()";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    o3 = ".*";
                    o4 = "\\E.*\\Q";
                    i5 = 0;
                    o5 = null;
                    o0 = api.N8.o.E(o2, o3, o4, i5, i6, o7);
                    ((api.androidx.navigation.NavDeepLink) self).pathRegex = o0;
                    return;
            }
        }
    }

    /** parseQuery()Ljava/util/Map; */
    public static Object parseQuery(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    i1 = ((api.androidx.navigation.NavDeepLink) self).isParameterizedQuery();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.androidx.navigation.NavDeepLink) self).uriPattern;
                    o1 = api.android.net.Uri.parse(o1);
                    o2 = ((api.android.net.Uri) o1).getQueryParameterNames();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = ((api.android.net.Uri) o1).getQueryParameters(o3);
                    i6 = ((api.java.util.List) o5).size();
                    i7 = 1;
                    if (i6 > i7) { block = 13; continue; }
                case 5:
                    o6 = "queryParams";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    o5 = api.f7.q.n0(o5);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    if (o5 != null) { block = 7; continue; }
                case 6:
                    ((api.androidx.navigation.NavDeepLink) self).isSingleQueryParamValueOnly = i7;
                    o5 = o3;
                case 7:
                    o6 = api.androidx.navigation.NavDeepLink.FILL_IN_PATTERN;
                    o6 = ((api.java.util.regex.Pattern) o6).matcher(o5);
                    o8 = api.androidx.navigation.NavDeepLink$ParamQuery.$allocate();
                    ((api.androidx.navigation.NavDeepLink$ParamQuery) o8).$init();
                    i9 = 0;
                    o9 = null;
                case 8:
                    i10 = ((api.java.util.regex.Matcher) o6).find();
                    o11 = "queryParam";
                    if (i10 == 0) { block = 10; continue; }
                case 9:
                    o10 = ((api.java.util.regex.Matcher) o6).group(i7);
                    o12 = "null cannot be cast to non-null type kotlin.String";
                    api.kotlin.jvm.internal.Intrinsics.e(o10, o12);
                    ((api.androidx.navigation.NavDeepLink$ParamQuery) o8).addArgumentName(o10);
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o11);
                    i10 = ((api.java.util.regex.Matcher) o6).start();
                    o9 = ((api.java.lang.String) o5).substring(i9, i10);
                    o10 = "this as java.lang.String\u2026ing(startIndex, endIndex)";
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o10);
                    o9 = api.java.util.regex.Pattern.quote(o9);
                    ((api.java.lang.StringBuilder) o4).append(o9);
                    o9 = "(.+?)?";
                    ((api.java.lang.StringBuilder) o4).append(o9);
                    i9 = ((api.java.util.regex.Matcher) o6).end();
                    block = 8; continue;
                case 10:
                    i6 = ((api.java.lang.String) o5).length();
                    if (i9 >= i6) { block = 12; continue; }
                case 11:
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o11);
                    o5 = ((api.java.lang.String) o5).substring(i9);
                    o6 = "this as java.lang.String).substring(startIndex)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    o5 = api.java.util.regex.Pattern.quote(o5);
                    ((api.java.lang.StringBuilder) o4).append(o5);
                case 12:
                    o9 = ((api.java.lang.StringBuilder) o4).$toString();
                    o4 = "argRegex.toString()";
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o4);
                    i13 = 4;
                    i14 = 0;
                    o14 = null;
                    o10 = ".*";
                    o11 = "\\E.*\\Q";
                    i12 = 0;
                    o12 = null;
                    o4 = api.N8.o.E(o9, o10, o11, i12, i13, o14);
                    ((api.androidx.navigation.NavDeepLink$ParamQuery) o8).setParamRegex(o4);
                    o4 = "paramName";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    ((api.java.util.Map) o0).put(o3, o8);
                    block = 3; continue;
                case 13:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Query parameter ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o1 = " must only be present once in ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavDeepLink) self).uriPattern;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    throw (Throwable) o1;
                case 14:
                    return o0;
            }
        }
    }

    /** calculateMatchingPathSegments$navigation_common_release(Landroid/net/Uri;)I */
    public static int calculateMatchingPathSegments(Object self, Object requestedLink) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (requestedLink == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavDeepLink) self).uriPattern;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    requestedLink = ((api.android.net.Uri) requestedLink).getPathSegments();
                    o0 = ((api.androidx.navigation.NavDeepLink) self).uriPattern;
                    o0 = api.android.net.Uri.parse(o0);
                    o0 = ((api.android.net.Uri) o0).getPathSegments();
                    o1 = "requestedPathSegments";
                    api.kotlin.jvm.internal.Intrinsics.f(requestedLink, o1);
                    o1 = "uriPathSegments";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    requestedLink = api.f7.q.q0(requestedLink, o0);
                    iA1 = ((api.java.util.Set) requestedLink).size();
                    return iA1;
                case 4:
                    iA1 = 0;
                    requestedLink = null;
                    return iA1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (other == null) { block = 7; continue; }
                case 1:
                    i1 = (other instanceof api.androidx.navigation.NavDeepLink ? 1 : 0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o1 = ((api.androidx.navigation.NavDeepLink) self).uriPattern;
                    other = bridge.Runtime.cast(other, api.androidx.navigation.NavDeepLink.class);
                    o2 = ((api.androidx.navigation.NavDeepLink) other).uriPattern;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.navigation.NavDeepLink) self).action;
                    o2 = ((api.androidx.navigation.NavDeepLink) other).action;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.androidx.navigation.NavDeepLink) self).mimeType;
                    other = ((api.androidx.navigation.NavDeepLink) other).mimeType;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** getAction()Ljava/lang/String; */
    public static Object getAction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLink) self).action;
        return o0;
    }

    /** getArgumentsNames$navigation_common_release()Ljava/util/List; */
    public static Object getArgumentsNames(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDeepLink) self).pathArgs;
                    o1 = ((api.androidx.navigation.NavDeepLink) self).getQueryArgsMap();
                    o1 = ((api.java.util.Map) o1).values();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavDeepLink$ParamQuery.class);
                    o3 = ((api.androidx.navigation.NavDeepLink$ParamQuery) o3).getArguments();
                    api.f7.q.C(o2, o3);
                    block = 1; continue;
                case 3:
                    o0 = api.f7.q.H0(o0, o2);
                    o1 = ((api.androidx.navigation.NavDeepLink) self).getFragArgs();
                    o0 = api.f7.q.H0(o0, o1);
                    return o0;
            }
        }
    }

    /** getMatchingArguments(Landroid/net/Uri;Ljava/util/Map;)Landroid/os/Bundle; */
    public static Object getMatchingArguments(Object self, Object deepLink, Object arguments) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "deepLink";
                    api.kotlin.jvm.internal.Intrinsics.g(deepLink, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.g(arguments, o0);
                    o0 = ((api.androidx.navigation.NavDeepLink) self).getPathPattern();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.android.net.Uri) deepLink).$toString();
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(o2);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    i2 = ((api.java.util.regex.Matcher) o0).matches();
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    i0 = ((api.androidx.navigation.NavDeepLink) self).getMatchingPathArguments(o0, o2, arguments);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    return o1;
                case 9:
                    i0 = ((api.androidx.navigation.NavDeepLink) self).isParameterizedQuery();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    i0 = ((api.androidx.navigation.NavDeepLink) self).getMatchingQueryArguments(deepLink, o2, arguments);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    return o1;
                case 12:
                    deepLink = ((api.android.net.Uri) deepLink).getFragment();
                    ((api.androidx.navigation.NavDeepLink) self).getMatchingUriFragment(deepLink, o2, arguments);
                    deepLink = api.androidx.navigation.NavDeepLink$getMatchingArguments$missingRequiredArguments$1.$allocate();
                    ((api.androidx.navigation.NavDeepLink$getMatchingArguments$missingRequiredArguments$1) deepLink).$init(o2);
                    deepLink = api.androidx.navigation.NavArgumentKt.missingRequiredArguments(arguments, deepLink);
                    iA1 = ((api.java.util.Collection) deepLink).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    return o1;
                case 14:
                    return o2;
            }
        }
    }

    /** getMatchingPathAndQueryArgs$navigation_common_release(Landroid/net/Uri;Ljava/util/Map;)Landroid/os/Bundle; */
    public static Object getMatchingPathAndQueryArgs(Object self, Object deepLink, Object arguments) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.g(arguments, o0);
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    if (deepLink != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.androidx.navigation.NavDeepLink) self).getPathPattern();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.android.net.Uri) deepLink).$toString();
                    o1 = ((api.java.util.regex.Pattern) o1).matcher(o2);
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    return o0;
                case 7:
                    i2 = ((api.java.util.regex.Matcher) o1).matches();
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    return o0;
                case 9:
                    ((api.androidx.navigation.NavDeepLink) self).getMatchingPathArguments(o1, o0, arguments);
                    i1 = ((api.androidx.navigation.NavDeepLink) self).isParameterizedQuery();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    ((api.androidx.navigation.NavDeepLink) self).getMatchingQueryArguments(deepLink, o0, arguments);
                case 11:
                    return o0;
            }
        }
    }

    /** getMimeType()Ljava/lang/String; */
    public static Object getMimeType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLink) self).mimeType;
        return o0;
    }

    /** getMimeTypeMatchRating(Ljava/lang/String;)I */
    public static int getMimeTypeMatchRating(Object self, Object mimeType) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mimeType";
                    api.kotlin.jvm.internal.Intrinsics.g(mimeType, o0);
                    o0 = ((api.androidx.navigation.NavDeepLink) self).mimeType;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavDeepLink) self).getMimeTypePattern();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(mimeType);
                    i0 = ((api.java.util.regex.Matcher) o0).matches();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.androidx.navigation.NavDeepLink$MimeType.$allocate();
                    o1 = ((api.androidx.navigation.NavDeepLink) self).mimeType;
                    ((api.androidx.navigation.NavDeepLink$MimeType) o0).$init(o1);
                    o1 = api.androidx.navigation.NavDeepLink$MimeType.$allocate();
                    ((api.androidx.navigation.NavDeepLink$MimeType) o1).$init(mimeType);
                    iA1 = ((api.androidx.navigation.NavDeepLink$MimeType) o0).compareTo(o1);
                    block = 5; continue;
                case 4:
                    iA1 = -1;
                case 5:
                    return iA1;
            }
        }
    }

    /** getUriPattern()Ljava/lang/String; */
    public static Object getUriPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLink) self).uriPattern;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDeepLink) self).uriPattern;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.androidx.navigation.NavDeepLink) self).action;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.androidx.navigation.NavDeepLink) self).mimeType;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 8:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** isExactDeepLink()Z */
    public static int isExactDeepLink(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavDeepLink) self).isExactDeepLink;
        return i0;
    }

    /** matches$navigation_common_release(Landroid/net/Uri;)Z */
    public static int matches(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
        o0 = api.androidx.navigation.NavDeepLinkRequest.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavDeepLinkRequest) o0).$init(uri, o1, o1);
        iA1 = ((api.androidx.navigation.NavDeepLink) self).matches(o0);
        return iA1;
    }

    /** matches$navigation_common_release(Landroidx/navigation/NavDeepLinkRequest;)Z */
    public static int matches2(Object self, Object deepLinkRequest) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "deepLinkRequest";
                    api.kotlin.jvm.internal.Intrinsics.g(deepLinkRequest, o0);
                    o0 = ((api.androidx.navigation.NavDeepLinkRequest) deepLinkRequest).getUri();
                    i0 = ((api.androidx.navigation.NavDeepLink) self).matchUri(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.navigation.NavDeepLinkRequest) deepLinkRequest).getAction();
                    i0 = ((api.androidx.navigation.NavDeepLink) self).matchAction(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    deepLinkRequest = ((api.androidx.navigation.NavDeepLinkRequest) deepLinkRequest).getMimeType();
                    i1 = ((api.androidx.navigation.NavDeepLink) self).matchMimeType(deepLinkRequest);
                case 5:
                    return i1;
            }
        }
    }

    /** setExactDeepLink$navigation_common_release(Z)V */
    public static void setIsExactDeepLink(Object self, int arg1) throws Throwable {
        ((api.androidx.navigation.NavDeepLink) self).isExactDeepLink = arg1;
        return;
    }
}
