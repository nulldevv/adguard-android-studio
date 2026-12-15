package lowered.androidx.navigation;

/** NavDestination.kt (androidx.navigation.NavDestination) */
public final class NavDestination {
    /** Landroidx/navigation/NavDestination$Companion; */
    public static Object Companion;
    /** Ljava/util/Map; */
    public static Object classes;
    /** Ljava/util/Map; */
    public Object _arguments;
    /** Landroidx/collection/SparseArrayCompat; */
    public Object actions;
    /** Ljava/util/List; */
    public Object deepLinks;
    public int id;
    public String idName;
    /** Ljava/lang/CharSequence; */
    public Object label;
    public String navigatorName;
    /** Landroidx/navigation/NavGraph; */
    public Object parent;
    public String route;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.NavDestination$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavDestination$Companion) o0).$init(o1);
        api.androidx.navigation.NavDestination.Companion = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        api.androidx.navigation.NavDestination.classes = o0;
        return;
    }

    /** <init>(Landroidx/navigation/Navigator;)V */
    public static void initialize(Object self, Object navigator) throws Throwable {
        Object o0 = null;
        o0 = "navigator";
        api.kotlin.jvm.internal.Intrinsics.f(navigator, o0);
        o0 = api.androidx.navigation.NavigatorProvider.Companion;
        navigator = ((api.java.lang.Object) navigator).$getClass();
        navigator = ((api.androidx.navigation.NavigatorProvider$Companion) o0).getNameForNavigator(navigator);
        ((api.androidx.navigation.NavDestination) self).$init$2(navigator);
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object navigatorName) throws Throwable {
        Object o0 = null;
        o0 = "navigatorName";
        api.kotlin.jvm.internal.Intrinsics.f(navigatorName, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.navigation.NavDestination) self).navigatorName = navigatorName;
        navigatorName = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) navigatorName).$init();
        ((api.androidx.navigation.NavDestination) self).deepLinks = navigatorName;
        navigatorName = api.androidx.collection.SparseArrayCompat.$allocate();
        ((api.androidx.collection.SparseArrayCompat) navigatorName).$init();
        ((api.androidx.navigation.NavDestination) self).actions = navigatorName;
        navigatorName = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) navigatorName).$init();
        ((api.androidx.navigation.NavDestination) self)._arguments = navigatorName;
        return;
    }

    /** access$getClasses$cp()Ljava/util/Map; */
    public static Object access$getClasses$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavDestination.classes;
        return o0;
    }

    /** access$get_arguments$p(Landroidx/navigation/NavDestination;)Ljava/util/Map; */
    public static Object access$get_arguments$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.navigation.NavDestination) arg1)._arguments;
        return arg1;
    }

    /** buildDeepLinkIds$default(Landroidx/navigation/NavDestination;Landroidx/navigation/NavDestination;ILjava/lang/Object;)[I */
    public static Object buildDeepLinkIds$default(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 != null) { block = 4; continue; }
                case 1:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg2 = null;
                case 3:
                    arg1 = ((api.androidx.navigation.NavDestination) arg1).buildDeepLinkIds(arg2);
                    return arg1;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: buildDeepLinkIds";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getDisplayName(Landroid/content/Context;I)Ljava/lang/String; */
    public static Object getDisplayName(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavDestination.Companion;
        arg1 = ((api.androidx.navigation.NavDestination$Companion) o0).getDisplayName(arg1, arg2);
        return arg1;
    }

    /** getHierarchy(Landroidx/navigation/NavDestination;)LU7/h; */
    public static Object getHierarchy(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavDestination.Companion;
        arg1 = ((api.androidx.navigation.NavDestination$Companion) o0).getHierarchy(arg1);
        return arg1;
    }

    /** hasRequiredArguments(Landroidx/navigation/NavDeepLink;Landroid/net/Uri;Ljava/util/Map;)Z */
    public static int hasRequiredArguments(Object self, Object deepLink, Object uri, Object arguments) throws Throwable {
        int iA1 = 0;
        deepLink = ((api.androidx.navigation.NavDeepLink) deepLink).getMatchingPathAndQueryArgs(uri, arguments);
        uri = api.androidx.navigation.NavDestination$hasRequiredArguments$missingRequiredArguments$1.$allocate();
        ((api.androidx.navigation.NavDestination$hasRequiredArguments$missingRequiredArguments$1) uri).$init(deepLink);
        deepLink = api.androidx.navigation.NavArgumentKt.missingRequiredArguments(arguments, uri);
        iA1 = ((api.java.util.List) deepLink).isEmpty();
        return iA1;
    }

    /** parseClassFromName(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object parseClassFromName(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavDestination.Companion;
        arg1 = ((api.androidx.navigation.NavDestination$Companion) o0).parseClassFromName(arg1, arg2, arg3);
        return arg1;
    }

    /** parseClassFromNameInternal(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object parseClassFromNameInternal(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavDestination.Companion;
        arg1 = ((api.androidx.navigation.NavDestination$Companion) o0).parseClassFromNameInternal(arg1, arg2, arg3);
        return arg1;
    }

    /** addArgument(Ljava/lang/String;Landroidx/navigation/NavArgument;)V */
    public static void addArgument(Object self, Object argumentName, Object argument) throws Throwable {
        Object o0 = null;
        o0 = "argumentName";
        api.kotlin.jvm.internal.Intrinsics.f(argumentName, o0);
        o0 = "argument";
        api.kotlin.jvm.internal.Intrinsics.f(argument, o0);
        o0 = ((api.androidx.navigation.NavDestination) self)._arguments;
        ((api.java.util.Map) o0).put(argumentName, argument);
        return;
    }

    /** addDeepLink(Landroidx/navigation/NavDeepLink;)V */
    public static void addDeepLink(Object self, Object navDeepLink) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "navDeepLink";
                    api.kotlin.jvm.internal.Intrinsics.f(navDeepLink, o0);
                    o0 = ((api.androidx.navigation.NavDestination) self)._arguments;
                    o1 = api.androidx.navigation.NavDestination$addDeepLink$missingRequiredArguments$1.$allocate();
                    ((api.androidx.navigation.NavDestination$addDeepLink$missingRequiredArguments$1) o1).$init(navDeepLink);
                    o0 = api.androidx.navigation.NavArgumentKt.missingRequiredArguments(o0, o1);
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavDestination) self).deepLinks;
                    ((api.java.util.List) o0).add(navDeepLink);
                    return;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Deep link ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    navDeepLink = ((api.androidx.navigation.NavDeepLink) navDeepLink).getUriPattern();
                    ((api.java.lang.StringBuilder) o1).append(navDeepLink);
                    navDeepLink = " can\'t be used to open destination ";
                    ((api.java.lang.StringBuilder) o1).append(navDeepLink);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    navDeepLink = ".\nFollowing required arguments are missing: ";
                    ((api.java.lang.StringBuilder) o1).append(navDeepLink);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    navDeepLink = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    navDeepLink = ((api.java.lang.Object) navDeepLink).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(navDeepLink);
                    throw (Throwable) o0;
            }
        }
    }

    /** addDeepLink(Ljava/lang/String;)V */
    public static void addDeepLink2(Object self, Object uriPattern) throws Throwable {
        Object o0 = null;
        o0 = "uriPattern";
        api.kotlin.jvm.internal.Intrinsics.f(uriPattern, o0);
        o0 = api.androidx.navigation.NavDeepLink$Builder.$allocate();
        ((api.androidx.navigation.NavDeepLink$Builder) o0).$init();
        uriPattern = ((api.androidx.navigation.NavDeepLink$Builder) o0).setUriPattern(uriPattern);
        uriPattern = ((api.androidx.navigation.NavDeepLink$Builder) uriPattern).build();
        ((api.androidx.navigation.NavDestination) self).addDeepLink(uriPattern);
        return;
    }

    /** addInDefaultArgs(Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object addInDefaultArgs(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (args != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavDestination) self)._arguments;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    args = null;
                    return args;
                case 4:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.androidx.navigation.NavDestination) self)._arguments;
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavArgument.class);
                    ((api.androidx.navigation.NavArgument) o2).putDefaultValue(o3, o0);
                    block = 5; continue;
                case 7:
                    if (args == null) { block = 13; continue; }
                case 8:
                    ((api.android.os.Bundle) o0).putAll(args);
                    args = ((api.androidx.navigation.NavDestination) self)._arguments;
                    args = ((api.java.util.Map) args).entrySet();
                    args = ((api.java.util.Set) args).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) args).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) args).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavArgument.class);
                    i3 = ((api.androidx.navigation.NavArgument) o1).verify(o2, o0);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    block = 9; continue;
                case 12:
                    args = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) args).$init();
                    o0 = "Wrong argument type for \'";
                    ((api.java.lang.StringBuilder) args).append(o0);
                    ((api.java.lang.StringBuilder) args).append(o2);
                    o0 = "\' in argument bundle. ";
                    ((api.java.lang.StringBuilder) args).append(o0);
                    o0 = ((api.androidx.navigation.NavArgument) o1).getType();
                    o0 = ((api.androidx.navigation.NavType) o0).getName();
                    ((api.java.lang.StringBuilder) args).append(o0);
                    o0 = " expected.";
                    ((api.java.lang.StringBuilder) args).append(o0);
                    args = ((api.java.lang.StringBuilder) args).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    args = ((api.java.lang.Object) args).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(args);
                    throw (Throwable) o0;
                case 13:
                    return o0;
            }
        }
    }

    /** buildDeepLinkIds()[I */
    public static Object buildDeepLinkIds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        o0 = api.androidx.navigation.NavDestination.buildDeepLinkIds$default(self, o0, i1, o0);
        return o0;
    }

    /** buildDeepLinkIds(Landroidx/navigation/NavDestination;)[I */
    public static Object buildDeepLinkIds2(Object self, Object previousDestination) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n6.ArrayDeque.$allocate();
                    ((api.n6.ArrayDeque) o0).$init();
                    o1 = self;
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    o2 = ((api.androidx.navigation.NavDestination) o1).parent;
                    if (previousDestination == null) { block = 3; continue; }
                case 2:
                    o3 = ((api.androidx.navigation.NavDestination) previousDestination).parent;
                    block = 4; continue;
                case 3:
                    i3 = 0;
                    o3 = null;
                case 4:
                    if (o3 == null) { block = 7; continue; }
                case 5:
                    o3 = ((api.androidx.navigation.NavDestination) previousDestination).parent;
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    i4 = ((api.androidx.navigation.NavDestination) o1).id;
                    o3 = ((api.androidx.navigation.NavGraph) o3).findNode(i4);
                    if (o3 != o1) { block = 7; continue; }
                case 6:
                    ((api.n6.ArrayDeque) o0).addFirst(o1);
                    block = 13; continue;
                case 7:
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    i3 = ((api.androidx.navigation.NavGraph) o2).getStartDestinationId();
                    i4 = ((api.androidx.navigation.NavDestination) o1).id;
                    if (i3 == i4) { block = 10; continue; }
                case 9:
                    ((api.n6.ArrayDeque) o0).addFirst(o1);
                case 10:
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o2, previousDestination);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    if (o2 != null) { block = 17; continue; }
                case 13:
                    previousDestination = api.n6.q.Z0(o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(previousDestination, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    previousDestination = ((api.java.lang.Iterable) previousDestination).iterator();
                case 14:
                    i1 = ((api.java.util.Iterator) previousDestination).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o1 = ((api.java.util.Iterator) previousDestination).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavDestination.class);
                    i1 = ((api.androidx.navigation.NavDestination) o1).id;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 14; continue;
                case 16:
                    previousDestination = api.n6.q.Y0(o0);
                    return previousDestination;
                case 17:
                    o1 = o2;
                    block = 1; continue;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (other == null) { block = 28; continue; }
                case 3:
                    i2 = (other instanceof api.androidx.navigation.NavDestination ? 1 : 0);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 28; continue;
                case 5:
                    o2 = ((api.androidx.navigation.NavDestination) self).deepLinks;
                    other = bridge.Runtime.cast(other, api.androidx.navigation.NavDestination.class);
                    o3 = ((api.androidx.navigation.NavDestination) other).deepLinks;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    o3 = ((api.androidx.navigation.NavDestination) self).actions;
                    i3 = ((api.androidx.collection.SparseArrayCompat) o3).size();
                    o4 = ((api.androidx.navigation.NavDestination) other).actions;
                    i4 = ((api.androidx.collection.SparseArrayCompat) o4).size();
                    if (i3 != i4) { block = 11; continue; }
                case 6:
                    o3 = ((api.androidx.navigation.NavDestination) self).actions;
                    o3 = api.androidx.collection.SparseArrayKt.keyIterator(o3);
                    o3 = api.U7.k.c(o3);
                    o3 = ((api.U7.Sequence) o3).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 10; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o5 = ((api.androidx.navigation.NavDestination) self).actions;
                    o5 = ((api.androidx.collection.SparseArrayCompat) o5).get(i4);
                    o6 = ((api.androidx.navigation.NavDestination) other).actions;
                    o4 = ((api.androidx.collection.SparseArrayCompat) o6).get(i4);
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o5, o4);
                    if (i4 != 0) { block = 7; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i3 = i0;
                    block = 12; continue;
                case 11:
                    i3 = i1;
                case 12:
                    o4 = ((api.androidx.navigation.NavDestination) self)._arguments;
                    i4 = ((api.java.util.Map) o4).size();
                    o5 = ((api.androidx.navigation.NavDestination) other)._arguments;
                    i5 = ((api.java.util.Map) o5).size();
                    if (i4 != i5) { block = 19; continue; }
                case 13:
                    o4 = ((api.androidx.navigation.NavDestination) self)._arguments;
                    o4 = api.n6.L.x(o4);
                    o4 = ((api.U7.Sequence) o4).iterator();
                case 14:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 18; continue; }
                case 15:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o6 = ((api.androidx.navigation.NavDestination) other)._arguments;
                    o7 = ((api.java.util.Map$Entry) o5).getKey();
                    i6 = ((api.java.util.Map) o6).containsKey(o7);
                    if (i6 == 0) { block = 19; continue; }
                case 16:
                    o6 = ((api.androidx.navigation.NavDestination) other)._arguments;
                    o7 = ((api.java.util.Map$Entry) o5).getKey();
                    o6 = ((api.java.util.Map) o6).get(o7);
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    i5 = api.kotlin.jvm.internal.Intrinsics.a(o6, o5);
                    if (i5 == 0) { block = 19; continue; }
                case 17:
                    block = 14; continue;
                case 18:
                    i4 = i0;
                    block = 20; continue;
                case 19:
                    i4 = i1;
                case 20:
                    i5 = ((api.androidx.navigation.NavDestination) self).id;
                    i6 = ((api.androidx.navigation.NavDestination) other).id;
                    if (i5 != i6) { block = 26; continue; }
                case 21:
                    o5 = ((api.androidx.navigation.NavDestination) self).route;
                    other = ((api.androidx.navigation.NavDestination) other).route;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o5, other);
                    if (iA1 == 0) { block = 26; continue; }
                case 22:
                    if (i2 == 0) { block = 26; continue; }
                case 23:
                    if (i3 == 0) { block = 26; continue; }
                case 24:
                    if (i4 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i0 = i1;
                case 27:
                    return i0;
                case 28:
                    return i1;
            }
        }
    }

    /** fillInLabel(Landroid/content/Context;Landroid/os/Bundle;)Ljava/lang/String; */
    public static Object fillInLabel(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.androidx.navigation.NavDestination) self).label;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = "\\{(.+?)\\}";
                    o2 = api.java.util.regex.Pattern.compile(o2);
                    o2 = ((api.java.util.regex.Pattern) o2).matcher(o0);
                    o3 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o3).$init();
                case 3:
                    i4 = ((api.java.util.regex.Matcher) o2).find();
                    if (i4 == 0) { block = 14; continue; }
                case 4:
                    i4 = 1;
                    o4 = ((api.java.util.regex.Matcher) o2).group(i4);
                    if (arg2 == null) { block = 13; continue; }
                case 5:
                    i5 = ((api.android.os.BaseBundle) arg2).containsKey(o4);
                    if (i5 == 0) { block = 13; continue; }
                case 6:
                    o5 = "";
                    ((api.java.util.regex.Matcher) o2).appendReplacement(o3, o5);
                    if (o4 == null) { block = 9; continue; }
                case 7:
                    o5 = ((api.androidx.navigation.NavDestination) self)._arguments;
                    o5 = ((api.java.util.Map) o5).get(o4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.navigation.NavArgument.class);
                    if (o5 == null) { block = 9; continue; }
                case 8:
                    o5 = ((api.androidx.navigation.NavArgument) o5).getType();
                    block = 10; continue;
                case 9:
                    o5 = o1;
                case 10:
                    o6 = api.androidx.navigation.NavType.ReferenceType;
                    i5 = api.kotlin.jvm.internal.Intrinsics.a(o5, o6);
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    i4 = ((api.android.os.BaseBundle) arg2).getInt(o4);
                    o4 = ((api.android.content.Context) arg1).getString(i4);
                    o5 = "context.getString(bundle.getInt(argName))";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    ((api.java.lang.StringBuffer) o3).append(o4);
                    block = 3; continue;
                case 12:
                    o4 = ((api.android.os.BaseBundle) arg2).get(o4);
                    o4 = api.java.lang.String.valueOf(o4);
                    ((api.java.lang.StringBuffer) o3).append(o4);
                    block = 3; continue;
                case 13:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not find \"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o2 = "\" in ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    arg2 = " to fill label \"";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    iA2 = 34;
                    ((api.java.lang.StringBuilder) o1).append$2(iA2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 14:
                    ((api.java.util.regex.Matcher) o2).appendTail(o3);
                    arg1 = ((api.java.lang.StringBuffer) o3).$toString();
                    return arg1;
            }
        }
    }

    /** getAction(I)Landroidx/navigation/NavAction; */
    public static Object getAction(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDestination) self).actions;
                    i0 = ((api.androidx.collection.SparseArrayCompat) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = o1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.navigation.NavDestination) self).actions;
                    o0 = ((api.androidx.collection.SparseArrayCompat) o0).get(id);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavAction.class);
                case 3:
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.navigation.NavDestination) self).parent;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o1 = ((api.androidx.navigation.NavDestination) o0).getAction(id);
                    block = 7; continue;
                case 6:
                    o1 = o0;
                case 7:
                    return o1;
            }
        }
    }

    /** getArguments()Ljava/util/Map; */
    public static Object getArguments(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDestination) self)._arguments;
        o0 = api.n6.L.u(o0);
        return o0;
    }

    /** getDisplayName()Ljava/lang/String; */
    public static Object getDisplayName2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDestination) self).idName;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.navigation.NavDestination) self).id;
                    o0 = api.java.lang.String.valueOf$2(i0);
                case 2:
                    return o0;
            }
        }
    }

    /** getId()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavDestination) self).id;
        return i0;
    }

    /** getLabel()Ljava/lang/CharSequence; */
    public static Object getLabel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDestination) self).label;
        return o0;
    }

    /** getNavigatorName()Ljava/lang/String; */
    public static Object getNavigatorName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDestination) self).navigatorName;
        return o0;
    }

    /** getParent()Landroidx/navigation/NavGraph; */
    public static Object getParent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDestination) self).parent;
        return o0;
    }

    /** getRoute()Ljava/lang/String; */
    public static Object getRoute(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDestination) self).route;
        return o0;
    }

    /** hasDeepLink(Landroid/net/Uri;)Z */
    public static int hasDeepLink(Object self, Object deepLink) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = "deepLink";
        api.kotlin.jvm.internal.Intrinsics.f(deepLink, o0);
        o0 = api.androidx.navigation.NavDeepLinkRequest.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavDeepLinkRequest) o0).$init(deepLink, o1, o1);
        iA1 = ((api.androidx.navigation.NavDestination) self).hasDeepLink(o0);
        return iA1;
    }

    /** hasDeepLink(Landroidx/navigation/NavDeepLinkRequest;)Z */
    public static int hasDeepLink2(Object self, Object deepLinkRequest) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "deepLinkRequest";
                    api.kotlin.jvm.internal.Intrinsics.f(deepLinkRequest, o0);
                    deepLinkRequest = ((api.androidx.navigation.NavDestination) self).matchDeepLink2(deepLinkRequest);
                    if (deepLinkRequest == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    deepLinkRequest = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** hasRoute(Ljava/lang/String;Landroid/os/Bundle;)Z */
    public static int hasRoute(Object self, Object route, Object arguments) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "route";
                    api.kotlin.jvm.internal.Intrinsics.f(route, o0);
                    o0 = ((api.androidx.navigation.NavDestination) self).route;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, route);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    route = ((api.androidx.navigation.NavDestination) self).matchDeepLink(route);
                    if (route == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) route).getDestination();
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(self, o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    iA1 = 0;
                    route = null;
                    return iA1;
                case 7:
                    iA1 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) route).hasMatchingArgs(arguments);
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.navigation.NavDestination) self).id;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.navigation.NavDestination) self).route;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    i0 = i0 + i1;
                    o1 = ((api.androidx.navigation.NavDestination) self).deepLinks;
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavDeepLink.class);
                    i0 = i0 * 31;
                    o4 = ((api.androidx.navigation.NavDeepLink) o3).getUriPattern();
                    if (o4 == null) { block = 7; continue; }
                case 6:
                    i4 = ((api.java.lang.Object) o4).$hashCode();
                    block = 8; continue;
                case 7:
                    i4 = i2;
                case 8:
                    i0 = i0 + i4;
                    i0 = i0 * 31;
                    o4 = ((api.androidx.navigation.NavDeepLink) o3).getAction();
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    i4 = ((api.java.lang.Object) o4).$hashCode();
                    block = 11; continue;
                case 10:
                    i4 = i2;
                case 11:
                    i0 = i0 + i4;
                    i0 = i0 * 31;
                    o3 = ((api.androidx.navigation.NavDeepLink) o3).getMimeType();
                    if (o3 == null) { block = 13; continue; }
                case 12:
                    i3 = ((api.java.lang.Object) o3).$hashCode();
                    block = 14; continue;
                case 13:
                    i3 = i2;
                case 14:
                    i0 = i0 + i3;
                    block = 4; continue;
                case 15:
                    o1 = ((api.androidx.navigation.NavDestination) self).actions;
                    o1 = api.androidx.collection.SparseArrayKt.valueIterator(o1);
                case 16:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 28; continue; }
                case 17:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavAction.class);
                    i0 = i0 * 31;
                    i4 = ((api.androidx.navigation.NavAction) o3).getDestinationId();
                    i0 = i0 + i4;
                    i0 = i0 * 31;
                    o4 = ((api.androidx.navigation.NavAction) o3).getNavOptions();
                    if (o4 == null) { block = 19; continue; }
                case 18:
                    i4 = ((api.java.lang.Object) o4).$hashCode();
                    block = 20; continue;
                case 19:
                    i4 = i2;
                case 20:
                    i0 = i0 + i4;
                    o4 = ((api.androidx.navigation.NavAction) o3).getDefaultArguments();
                    if (o4 == null) { block = 16; continue; }
                case 21:
                    o4 = ((api.android.os.BaseBundle) o4).keySet();
                    if (o4 == null) { block = 16; continue; }
                case 22:
                    o5 = "keySet()";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 23:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 16; continue; }
                case 24:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    i0 = i0 * 31;
                    o6 = ((api.androidx.navigation.NavAction) o3).getDefaultArguments();
                    api.kotlin.jvm.internal.Intrinsics.c(o6);
                    o5 = ((api.android.os.BaseBundle) o6).get(o5);
                    if (o5 == null) { block = 26; continue; }
                case 25:
                    i5 = ((api.java.lang.Object) o5).$hashCode();
                    block = 27; continue;
                case 26:
                    i5 = i2;
                case 27:
                    i0 = i0 + i5;
                    block = 23; continue;
                case 28:
                    o1 = ((api.androidx.navigation.NavDestination) self)._arguments;
                    o1 = ((api.java.util.Map) o1).keySet();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 29:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 34; continue; }
                case 30:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i0 = i0 * 31;
                    i4 = ((api.java.lang.String) o3).$hashCode();
                    i0 = i0 + i4;
                    i0 = i0 * 31;
                    o4 = ((api.androidx.navigation.NavDestination) self)._arguments;
                    o3 = ((api.java.util.Map) o4).get(o3);
                    if (o3 == null) { block = 32; continue; }
                case 31:
                    i3 = ((api.java.lang.Object) o3).$hashCode();
                    block = 33; continue;
                case 32:
                    i3 = i2;
                case 33:
                    i0 = i0 + i3;
                    block = 29; continue;
                case 34:
                    return i0;
            }
        }
    }

    /** matchDeepLink(Landroidx/navigation/NavDeepLinkRequest;)Landroidx/navigation/NavDestination$DeepLinkMatch; */
    public static Object matchDeepLink(Object self, Object navDeepLinkRequest) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "navDeepLinkRequest";
                    api.kotlin.jvm.internal.Intrinsics.f(navDeepLinkRequest, o0);
                    o0 = ((api.androidx.navigation.NavDestination) self).deepLinks;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.androidx.navigation.NavDestination) self).deepLinks;
                    o0 = ((api.java.util.List) o0).iterator();
                    o2 = o1;
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 22; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavDeepLink.class);
                    o4 = ((api.androidx.navigation.NavDeepLinkRequest) navDeepLinkRequest).getUri();
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    o5 = ((api.androidx.navigation.NavDestination) self)._arguments;
                    o5 = ((api.androidx.navigation.NavDeepLink) o3).getMatchingArguments(o4, o5);
                    o8 = o5;
                    block = 7; continue;
                case 6:
                    o8 = o1;
                case 7:
                    i10 = ((api.androidx.navigation.NavDeepLink) o3).calculateMatchingPathSegments(o4);
                    o5 = ((api.androidx.navigation.NavDeepLinkRequest) navDeepLinkRequest).getAction();
                    if (o5 == null) { block = 11; continue; }
                case 8:
                    o6 = ((api.androidx.navigation.NavDeepLink) o3).getAction();
                    i5 = api.kotlin.jvm.internal.Intrinsics.a(o5, o6);
                    if (i5 == 0) { block = 11; continue; }
                case 9:
                    i5 = 1;
                case 10:
                    i11 = i5;
                    block = 12; continue;
                case 11:
                    i5 = 0;
                    o5 = null;
                    block = 10; continue;
                case 12:
                    o5 = ((api.androidx.navigation.NavDeepLinkRequest) navDeepLinkRequest).getMimeType();
                    i6 = -1;
                    if (o5 == null) { block = 14; continue; }
                case 13:
                    i5 = ((api.androidx.navigation.NavDeepLink) o3).getMimeTypeMatchRating(o5);
                    i12 = i5;
                    block = 15; continue;
                case 14:
                    i12 = i6;
                case 15:
                    if (o8 != null) { block = 19; continue; }
                case 16:
                    if (i11 != 0) { block = 18; continue; }
                case 17:
                    if (i12 <= i6) { block = 3; continue; }
                case 18:
                    o5 = ((api.androidx.navigation.NavDestination) self)._arguments;
                    i4 = ((api.androidx.navigation.NavDestination) self).hasRequiredArguments(o3, o4, o5);
                    if (i4 == 0) { block = 3; continue; }
                case 19:
                    o4 = api.androidx.navigation.NavDestination$DeepLinkMatch.$allocate();
                    i9 = ((api.androidx.navigation.NavDeepLink) o3).isExactDeepLink();
                    o6 = o4;
                    o7 = self;
                    ((api.androidx.navigation.NavDestination$DeepLinkMatch) o6).$init(o7, o8, i9, i10, i11, i12);
                    if (o2 == null) { block = 21; continue; }
                case 20:
                    i3 = ((api.androidx.navigation.NavDestination$DeepLinkMatch) o4).compareTo(o2);
                    if (i3 <= 0) { block = 3; continue; }
                case 21:
                    o2 = o4;
                    block = 3; continue;
                case 22:
                    return o2;
            }
        }
    }

    /** matchDeepLink(Ljava/lang/String;)Landroidx/navigation/NavDestination$DeepLinkMatch; */
    public static Object matchDeepLink2(Object self, Object route) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "route";
                    api.kotlin.jvm.internal.Intrinsics.f(route, o0);
                    o0 = api.androidx.navigation.NavDeepLinkRequest$Builder.Companion;
                    o1 = api.androidx.navigation.NavDestination.Companion;
                    route = ((api.androidx.navigation.NavDestination$Companion) o1).createRoute(route);
                    route = api.android.net.Uri.parse(route);
                    o1 = "Uri.parse(this)";
                    api.kotlin.jvm.internal.Intrinsics.b(route, o1);
                    route = ((api.androidx.navigation.NavDeepLinkRequest$Builder$Companion) o0).fromUri(route);
                    route = ((api.androidx.navigation.NavDeepLinkRequest$Builder) route).build();
                    i0 = (self instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavGraph.class);
                    route = ((api.androidx.navigation.NavGraph) o0).matchDeepLinkExcludingChildren(route);
                    block = 3; continue;
                case 2:
                    route = ((api.androidx.navigation.NavDestination) self).matchDeepLink2(route);
                case 3:
                    return route;
            }
        }
    }

    /** onInflate(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void onInflate(Object self, Object arg1, Object attrs) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "attrs";
                    api.kotlin.jvm.internal.Intrinsics.f(attrs, o0);
                    o0 = ((api.android.content.Context) arg1).getResources();
                    o1 = api.androidx.navigation.common.R$styleable.Navigator;
                    attrs = ((api.android.content.res.Resources) o0).obtainAttributes(attrs, o1);
                    o0 = "context.resources.obtain\u2026s, R.styleable.Navigator)";
                    api.kotlin.jvm.internal.Intrinsics.e(attrs, o0);
                    i0 = api.androidx.navigation.common.R$styleable.Navigator_route;
                    o0 = ((api.android.content.res.TypedArray) attrs).getString(i0);
                    ((api.androidx.navigation.NavDestination) self).setRoute(o0);
                    i0 = api.androidx.navigation.common.R$styleable.Navigator_android_id;
                    i0 = ((api.android.content.res.TypedArray) attrs).hasValue(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.navigation.common.R$styleable.Navigator_android_id;
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.android.content.res.TypedArray) attrs).getResourceId(i0, i1);
                    ((api.androidx.navigation.NavDestination) self).setId(i0);
                    o0 = api.androidx.navigation.NavDestination.Companion;
                    i1 = ((api.androidx.navigation.NavDestination) self).id;
                    arg1 = ((api.androidx.navigation.NavDestination$Companion) o0).getDisplayName(arg1, i1);
                    ((api.androidx.navigation.NavDestination) self).idName = arg1;
                case 2:
                    iA1 = api.androidx.navigation.common.R$styleable.Navigator_android_label;
                    arg1 = ((api.android.content.res.TypedArray) attrs).getText(iA1);
                    ((api.androidx.navigation.NavDestination) self).label = arg1;
                    arg1 = api.m6.Unit.a;
                    ((api.android.content.res.TypedArray) attrs).recycle();
                    return;
            }
        }
    }

    /** putAction(II)V */
    public static void putAction(Object self, int actionId, int destId) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o6 = api.androidx.navigation.NavAction.$allocate();
        i4 = 6;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o6;
        i1 = destId;
        ((api.androidx.navigation.NavAction) o0).$init(i1, o2, o3, i4, o5);
        ((api.androidx.navigation.NavDestination) self).putAction(actionId, o6);
        return;
    }

    /** putAction(ILandroidx/navigation/NavAction;)V */
    public static void putAction2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "action";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.androidx.navigation.NavDestination) self).supportsActions();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavDestination) self).actions;
                    ((api.androidx.collection.SparseArrayCompat) o0).put(arg1, arg2);
                    return;
                case 3:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Cannot have an action with actionId 0";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg2);
                    throw (Throwable) oA1;
                case 4:
                    arg2 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot add action ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = " to ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    oA1 = " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.UnsupportedOperationException) arg2).$init(oA1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** removeAction(I)V */
    public static void removeAction(Object self, int actionId) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDestination) self).actions;
        ((api.androidx.collection.SparseArrayCompat) o0).remove(actionId);
        return;
    }

    /** removeArgument(Ljava/lang/String;)V */
    public static void removeArgument(Object self, Object argumentName) throws Throwable {
        Object o0 = null;
        o0 = "argumentName";
        api.kotlin.jvm.internal.Intrinsics.f(argumentName, o0);
        o0 = ((api.androidx.navigation.NavDestination) self)._arguments;
        ((api.java.util.Map) o0).remove(argumentName);
        return;
    }

    /** setId(I)V */
    public static void setId(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.androidx.navigation.NavDestination) self).id = arg1;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.navigation.NavDestination) self).idName = oA1;
        return;
    }

    /** setLabel(Ljava/lang/CharSequence;)V */
    public static void setLabel(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavDestination) self).label = arg1;
        return;
    }

    /** setParent(Landroidx/navigation/NavGraph;)V */
    public static void setParent(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavDestination) self).parent = arg1;
        return;
    }

    /** setRoute(Ljava/lang/String;)V */
    public static void setRoute(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.navigation.NavDestination) self).setId(i0);
                    block = 4; continue;
                case 2:
                    i0 = api.V7.o.y(arg1);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o0 = api.androidx.navigation.NavDestination.Companion;
                    o0 = ((api.androidx.navigation.NavDestination$Companion) o0).createRoute(arg1);
                    i1 = ((api.java.lang.String) o0).$hashCode();
                    ((api.androidx.navigation.NavDestination) self).setId(i1);
                    ((api.androidx.navigation.NavDestination) self).addDeepLink2(o0);
                case 4:
                    o0 = ((api.androidx.navigation.NavDestination) self).deepLinks;
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavDeepLink.class);
                    o3 = ((api.androidx.navigation.NavDeepLink) o3).getUriPattern();
                    o4 = api.androidx.navigation.NavDestination.Companion;
                    o5 = ((api.androidx.navigation.NavDestination) self).route;
                    o4 = ((api.androidx.navigation.NavDestination$Companion) o4).createRoute(o5);
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, o4);
                    if (i3 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = 0;
                    o2 = null;
                case 9:
                    o0 = api.kotlin.jvm.internal.TypeIntrinsics.a(o0);
                    ((api.java.util.Collection) o0).remove(o2);
                    ((api.androidx.navigation.NavDestination) self).route = arg1;
                    return;
                case 10:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot have an empty route";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** supportsActions()Z */
    public static int supportsActions(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavDestination) self).idName;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = "0x";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.navigation.NavDestination) self).id;
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 3; continue;
                case 2:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 3:
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavDestination) self).route;
                    if (o1 == null) { block = 7; continue; }
                case 4:
                    i1 = api.V7.o.y(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = " route=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavDestination) self).route;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 7:
                    o1 = ((api.androidx.navigation.NavDestination) self).label;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o1 = " label=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavDestination) self).label;
                    ((api.java.lang.StringBuilder) o0).append$3(o1);
                case 9:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "sb.toString()";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    return o0;
            }
        }
    }
}
