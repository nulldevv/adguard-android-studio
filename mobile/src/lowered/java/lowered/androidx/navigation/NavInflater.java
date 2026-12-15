package lowered.androidx.navigation;

/** NavInflater.kt (androidx.navigation.NavInflater) */
public final class NavInflater {
    public static final String APPLICATION_ID_PLACEHOLDER = "${applicationId}";
    /** Landroidx/navigation/NavInflater$Companion; */
    public static Object Companion;
    public static final String TAG_ACTION = "action";
    public static final String TAG_ARGUMENT = "argument";
    public static final String TAG_DEEP_LINK = "deepLink";
    public static final String TAG_INCLUDE = "include";
    /** Ljava/lang/ThreadLocal; */
    public static Object sTmpValue;
    /** Landroid/content/Context; */
    public Object context;
    /** Landroidx/navigation/NavigatorProvider; */
    public Object navigatorProvider;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.NavInflater$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavInflater$Companion) o0).$init(o1);
        api.androidx.navigation.NavInflater.Companion = o0;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        api.androidx.navigation.NavInflater.sTmpValue = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/navigation/NavigatorProvider;)V */
    public static void initialize(Object self, Object context, Object navigatorProvider) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "navigatorProvider";
        api.kotlin.jvm.internal.Intrinsics.g(navigatorProvider, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.navigation.NavInflater) self).context = context;
        ((api.androidx.navigation.NavInflater) self).navigatorProvider = navigatorProvider;
        return;
    }

    /** inflate(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)Landroidx/navigation/NavDestination; */
    public static Object inflate(Object self, Object arg1, Object arg2, Object attrs, int graphResId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavInflater) self).navigatorProvider;
                    o1 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                    o2 = "parser.name";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o0 = ((api.androidx.navigation.NavigatorProvider) o0).getNavigator2(o1);
                    o0 = ((api.androidx.navigation.Navigator) o0).createDestination();
                    o1 = ((api.androidx.navigation.NavInflater) self).context;
                    ((api.androidx.navigation.NavDestination) o0).onInflate(o1, attrs);
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getDepth();
                    i7 = 1;
                    i8 = i1 + 1;
                case 1:
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                    if (i1 == i7) { block = 19; continue; }
                case 2:
                    i2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getDepth();
                    if (i2 >= i8) { block = 4; continue; }
                case 3:
                    i3 = 3;
                    if (i1 == i3) { block = 19; continue; }
                case 4:
                    i3 = 2;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    if (i2 <= i8) { block = 8; continue; }
                case 7:
                    block = 1; continue;
                case 8:
                    o1 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                    o2 = "argument";
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o1);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.navigation.NavInflater) self).inflateArgumentForDestination(arg1, o0, attrs, graphResId);
                    block = 1; continue;
                case 10:
                    o2 = "deepLink";
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o1);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.navigation.NavInflater) self).inflateDeepLink(arg1, o0, attrs);
                    block = 1; continue;
                case 12:
                    o2 = "action";
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o1);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o1 = self;
                    o2 = arg1;
                    o3 = o0;
                    o4 = attrs;
                    o5 = arg2;
                    i6 = graphResId;
                    ((api.androidx.navigation.NavInflater) o1).inflateAction(o2, o3, o4, o5, i6);
                    block = 1; continue;
                case 14:
                    o2 = "include";
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o2, o1);
                    if (i1 == 0) { block = 17; continue; }
                case 15:
                    i1 = (o0 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    o1 = api.androidx.navigation.R$styleable.NavInclude;
                    o1 = ((api.android.content.res.Resources) arg1).obtainAttributes(attrs, o1);
                    o2 = "res.obtainAttributes(att\u2026n.R.styleable.NavInclude)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = api.androidx.navigation.R$styleable.NavInclude_graph;
                    i3 = 0;
                    o3 = null;
                    i2 = ((api.android.content.res.TypedArray) o1).getResourceId(i2, i3);
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavGraph.class);
                    o2 = ((api.androidx.navigation.NavInflater) self).inflate(i2);
                    ((api.androidx.navigation.NavGraph) o3).addDestination(o2);
                    o2 = api.e7.Unit.a;
                    ((api.android.content.res.TypedArray) o1).recycle();
                    block = 1; continue;
                case 17:
                    i1 = (o0 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i1 == 0) { block = 1; continue; }
                case 18:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavGraph.class);
                    o2 = ((api.androidx.navigation.NavInflater) self).inflate(arg1, arg2, attrs, graphResId);
                    ((api.androidx.navigation.NavGraph) o1).addDestination(o2);
                    block = 1; continue;
                case 19:
                    return o0;
            }
        }
    }

    /** inflateAction(Landroid/content/res/Resources;Landroidx/navigation/NavDestination;Landroid/util/AttributeSet;Landroid/content/res/XmlResourceParser;I)V */
    public static void inflateAction(Object self, Object res, Object dest, Object attrs, Object parser, int graphResId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavInflater) self).context;
                    o1 = api.androidx.navigation.common.R$styleable.NavAction;
                    o2 = "NavAction";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.content.Context) o0).obtainStyledAttributes(attrs, o1, i2, i2);
                    i1 = api.androidx.navigation.common.R$styleable.NavAction_android_id;
                    i1 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
                    i3 = api.androidx.navigation.common.R$styleable.NavAction_destination;
                    i5 = ((api.android.content.res.TypedArray) o0).getResourceId(i3, i2);
                    o3 = api.androidx.navigation.NavAction.$allocate();
                    i8 = 6;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = o3;
                    ((api.androidx.navigation.NavAction) o4).$init(i5, o6, o7, i8, o9);
                    o4 = api.androidx.navigation.NavOptions$Builder.$allocate();
                    ((api.androidx.navigation.NavOptions$Builder) o4).$init();
                    i5 = api.androidx.navigation.common.R$styleable.NavAction_launchSingleTop;
                    i5 = ((api.android.content.res.TypedArray) o0).getBoolean(i5, i2);
                    ((api.androidx.navigation.NavOptions$Builder) o4).setLaunchSingleTop(i5);
                    i5 = api.androidx.navigation.common.R$styleable.NavAction_restoreState;
                    i5 = ((api.android.content.res.TypedArray) o0).getBoolean(i5, i2);
                    ((api.androidx.navigation.NavOptions$Builder) o4).setRestoreState(i5);
                    i5 = api.androidx.navigation.common.R$styleable.NavAction_popUpTo;
                    i6 = -1;
                    i5 = ((api.android.content.res.TypedArray) o0).getResourceId(i5, i6);
                    i7 = api.androidx.navigation.common.R$styleable.NavAction_popUpToInclusive;
                    i7 = ((api.android.content.res.TypedArray) o0).getBoolean(i7, i2);
                    i8 = api.androidx.navigation.common.R$styleable.NavAction_popUpToSaveState;
                    i2 = ((api.android.content.res.TypedArray) o0).getBoolean(i8, i2);
                    ((api.androidx.navigation.NavOptions$Builder) o4).setPopUpTo(i5, i7, i2);
                    i2 = api.androidx.navigation.common.R$styleable.NavAction_enterAnim;
                    i2 = ((api.android.content.res.TypedArray) o0).getResourceId(i2, i6);
                    ((api.androidx.navigation.NavOptions$Builder) o4).setEnterAnim(i2);
                    i2 = api.androidx.navigation.common.R$styleable.NavAction_exitAnim;
                    i2 = ((api.android.content.res.TypedArray) o0).getResourceId(i2, i6);
                    ((api.androidx.navigation.NavOptions$Builder) o4).setExitAnim(i2);
                    i2 = api.androidx.navigation.common.R$styleable.NavAction_popEnterAnim;
                    i2 = ((api.android.content.res.TypedArray) o0).getResourceId(i2, i6);
                    ((api.androidx.navigation.NavOptions$Builder) o4).setPopEnterAnim(i2);
                    i2 = api.androidx.navigation.common.R$styleable.NavAction_popExitAnim;
                    i2 = ((api.android.content.res.TypedArray) o0).getResourceId(i2, i6);
                    ((api.androidx.navigation.NavOptions$Builder) o4).setPopExitAnim(i2);
                    o2 = ((api.androidx.navigation.NavOptions$Builder) o4).build();
                    ((api.androidx.navigation.NavAction) o3).setNavOptions(o2);
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    i4 = ((api.org.xmlpull.v1.XmlPullParser) parser).getDepth();
                    i5 = 1;
                    i4 = i4 + i5;
                case 1:
                    i6 = ((api.org.xmlpull.v1.XmlPullParser) parser).next();
                    if (i6 == i5) { block = 10; continue; }
                case 2:
                    i7 = ((api.org.xmlpull.v1.XmlPullParser) parser).getDepth();
                    if (i7 >= i4) { block = 4; continue; }
                case 3:
                    i8 = 3;
                    if (i6 == i8) { block = 10; continue; }
                case 4:
                    i8 = 2;
                    if (i6 == i8) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    if (i7 <= i4) { block = 8; continue; }
                case 7:
                    block = 1; continue;
                case 8:
                    o6 = ((api.org.xmlpull.v1.XmlPullParser) parser).getName();
                    o7 = "argument";
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o7, o6);
                    if (i6 == 0) { block = 1; continue; }
                case 9:
                    ((api.androidx.navigation.NavInflater) self).inflateArgumentForBundle(res, o2, attrs, graphResId);
                    block = 1; continue;
                case 10:
                    iA1 = ((api.android.os.BaseBundle) o2).isEmpty();
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.navigation.NavAction) o3).setDefaultArguments(o2);
                case 12:
                    ((api.androidx.navigation.NavDestination) dest).putAction(i1, o3);
                    ((api.android.content.res.TypedArray) o0).recycle();
                    return;
            }
        }
    }

    /** inflateArgument(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)Landroidx/navigation/NavArgument; */
    public static Object inflateArgument(Object self, Object arg1, Object res, int graphResId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA3 = null;
        int i1 = 0, i2 = 0, i5 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.navigation.NavArgument$Builder.$allocate();
                    ((api.androidx.navigation.NavArgument$Builder) o0).$init();
                    i1 = api.androidx.navigation.common.R$styleable.NavArgument_nullable;
                    i2 = 0;
                    o2 = null;
                    i1 = ((api.android.content.res.TypedArray) arg1).getBoolean(i1, i2);
                    ((api.androidx.navigation.NavArgument$Builder) o0).setIsNullable(i1);
                    o1 = api.androidx.navigation.NavInflater.sTmpValue;
                    o3 = ((api.java.lang.ThreadLocal) o1).get();
                    o3 = bridge.Runtime.cast(o3, api.android.util.TypedValue.class);
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    o3 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o3).$init();
                    ((api.java.lang.ThreadLocal) o1).set(o3);
                case 2:
                    i1 = api.androidx.navigation.common.R$styleable.NavArgument_argType;
                    o8 = ((api.android.content.res.TypedArray) arg1).getString(i1);
                    i1 = 0;
                    o1 = null;
                    if (o8 == null) { block = 4; continue; }
                case 3:
                    o4 = api.androidx.navigation.NavType.Companion;
                    oA3 = ((api.android.content.res.Resources) res).getResourcePackageName(graphResId);
                    oA3 = ((api.androidx.navigation.NavType$Companion) o4).fromArgType(o8, oA3);
                    o6 = oA3;
                    block = 5; continue;
                case 4:
                    o6 = o1;
                case 5:
                    graphResId = api.androidx.navigation.common.R$styleable.NavArgument_android_defaultValue;
                    graphResId = ((api.android.content.res.TypedArray) arg1).getValue(graphResId, o3);
                    if (graphResId == 0) { block = 37; continue; }
                case 6:
                    oA3 = api.androidx.navigation.NavType.ReferenceType;
                    o1 = "\' for ";
                    o4 = "unsupported value \'";
                    i5 = 16;
                    if (o6 != oA3) { block = 13; continue; }
                case 7:
                    iA1 = ((api.android.util.TypedValue) o3).resourceId;
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    i2 = iA1;
                    block = 11; continue;
                case 9:
                    iA1 = ((api.android.util.TypedValue) o3).type;
                    if (iA1 != i5) { block = 12; continue; }
                case 10:
                    iA1 = ((api.android.util.TypedValue) o3).data;
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    o1 = api.java.lang.Integer.valueOf(i2);
                    block = 37; continue;
                case 12:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    res = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) res).$init();
                    ((api.java.lang.StringBuilder) res).append(o4);
                    oA3 = ((api.android.util.TypedValue) o3).string;
                    ((api.java.lang.StringBuilder) res).append$2(oA3);
                    ((api.java.lang.StringBuilder) res).append(o1);
                    oA3 = ((api.androidx.navigation.NavType) o6).getName();
                    ((api.java.lang.StringBuilder) res).append(oA3);
                    oA3 = ". Must be a reference to a resource.";
                    ((api.java.lang.StringBuilder) res).append(oA3);
                    res = ((api.java.lang.StringBuilder) res).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(res);
                    throw (Throwable) arg1;
                case 13:
                    i7 = ((api.android.util.TypedValue) o3).resourceId;
                    if (i7 == 0) { block = 17; continue; }
                case 14:
                    if (o6 != null) { block = 16; continue; }
                case 15:
                    o1 = api.java.lang.Integer.valueOf(i7);
                    o6 = oA3;
                    block = 37; continue;
                case 16:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    res = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) res).$init();
                    ((api.java.lang.StringBuilder) res).append(o4);
                    o0 = ((api.android.util.TypedValue) o3).string;
                    ((api.java.lang.StringBuilder) res).append$2(o0);
                    ((api.java.lang.StringBuilder) res).append(o1);
                    o0 = ((api.androidx.navigation.NavType) o6).getName();
                    ((api.java.lang.StringBuilder) res).append(o0);
                    o0 = ". You must use a \"";
                    ((api.java.lang.StringBuilder) res).append(o0);
                    oA3 = ((api.androidx.navigation.NavType) oA3).getName();
                    ((api.java.lang.StringBuilder) res).append(oA3);
                    oA3 = "\" type to reference other resources.";
                    ((api.java.lang.StringBuilder) res).append(oA3);
                    res = ((api.java.lang.StringBuilder) res).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(res);
                    throw (Throwable) arg1;
                case 17:
                    oA3 = api.androidx.navigation.NavType.StringType;
                    if (o6 != oA3) { block = 19; continue; }
                case 18:
                    iA2 = api.androidx.navigation.common.R$styleable.NavArgument_android_defaultValue;
                    o1 = ((api.android.content.res.TypedArray) arg1).getString(iA2);
                    block = 37; continue;
                case 19:
                    iA1 = ((api.android.util.TypedValue) o3).type;
                    graphResId = 3;
                    if (iA1 == graphResId) { block = 34; continue; }
                case 20:
                    graphResId = 4;
                    if (iA1 == graphResId) { block = 33; continue; }
                case 21:
                    graphResId = 5;
                    if (iA1 == graphResId) { block = 32; continue; }
                case 22:
                    iA2 = 18;
                    if (iA1 == iA2) { block = 29; continue; }
                case 23:
                    if (iA1 < i5) { block = 28; continue; }
                case 24:
                    iA2 = 31;
                    if (iA1 > iA2) { block = 28; continue; }
                case 25:
                    o7 = api.androidx.navigation.NavType.FloatType;
                    if (o6 != o7) { block = 27; continue; }
                case 26:
                    o4 = api.androidx.navigation.NavInflater.Companion;
                    o9 = "float";
                    o5 = o3;
                    o6 = ((api.androidx.navigation.NavInflater$Companion) o4).checkNavType(o5, o6, o7, o8, o9);
                    iA1 = ((api.android.util.TypedValue) o3).data;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    block = 37; continue;
                case 27:
                    o4 = api.androidx.navigation.NavInflater.Companion;
                    o7 = api.androidx.navigation.NavType.IntType;
                    o9 = "integer";
                    o5 = o3;
                    o6 = ((api.androidx.navigation.NavInflater$Companion) o4).checkNavType(o5, o6, o7, o8, o9);
                    iA1 = ((api.android.util.TypedValue) o3).data;
                    o1 = api.java.lang.Integer.valueOf(iA1);
                    block = 37; continue;
                case 28:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    res = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) res).$init();
                    oA3 = "unsupported argument type ";
                    ((api.java.lang.StringBuilder) res).append(oA3);
                    graphResId = ((api.android.util.TypedValue) o3).type;
                    ((api.java.lang.StringBuilder) res).append(graphResId);
                    res = ((api.java.lang.StringBuilder) res).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(res);
                    throw (Throwable) arg1;
                case 29:
                    o4 = api.androidx.navigation.NavInflater.Companion;
                    o7 = api.androidx.navigation.NavType.BoolType;
                    o9 = "boolean";
                    o5 = o3;
                    o6 = ((api.androidx.navigation.NavInflater$Companion) o4).checkNavType(o5, o6, o7, o8, o9);
                    iA1 = ((api.android.util.TypedValue) o3).data;
                    if (iA1 == 0) { block = 31; continue; }
                case 30:
                    i2 = 1;
                case 31:
                    o1 = api.java.lang.Boolean.valueOf(i2);
                    block = 37; continue;
                case 32:
                    o4 = api.androidx.navigation.NavInflater.Companion;
                    o7 = api.androidx.navigation.NavType.IntType;
                    o9 = "dimension";
                    o5 = o3;
                    o6 = ((api.androidx.navigation.NavInflater$Companion) o4).checkNavType(o5, o6, o7, o8, o9);
                    arg1 = ((api.android.content.res.Resources) res).getDisplayMetrics();
                    iA1 = Float.floatToRawIntBits(((api.android.util.TypedValue) o3).getDimension(arg1));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    o1 = api.java.lang.Integer.valueOf(iA1);
                    block = 37; continue;
                case 33:
                    o4 = api.androidx.navigation.NavInflater.Companion;
                    o7 = api.androidx.navigation.NavType.FloatType;
                    o9 = "float";
                    o5 = o3;
                    o6 = ((api.androidx.navigation.NavInflater$Companion) o4).checkNavType(o5, o6, o7, o8, o9);
                    iA1 = Float.floatToRawIntBits(((api.android.util.TypedValue) o3).getFloat());
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    block = 37; continue;
                case 34:
                    arg1 = ((api.android.util.TypedValue) o3).string;
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    if (o6 != null) { block = 36; continue; }
                case 35:
                    res = api.androidx.navigation.NavType.Companion;
                    o6 = ((api.androidx.navigation.NavType$Companion) res).inferFromValue(arg1);
                case 36:
                    o1 = ((api.androidx.navigation.NavType) o6).parseValue(arg1);
                case 37:
                    if (o1 == null) { block = 39; continue; }
                case 38:
                    ((api.androidx.navigation.NavArgument$Builder) o0).setDefaultValue(o1);
                case 39:
                    if (o6 == null) { block = 41; continue; }
                case 40:
                    ((api.androidx.navigation.NavArgument$Builder) o0).setType(o6);
                case 41:
                    arg1 = ((api.androidx.navigation.NavArgument$Builder) o0).build();
                    return arg1;
            }
        }
    }

    /** inflateArgumentForBundle(Landroid/content/res/Resources;Landroid/os/Bundle;Landroid/util/AttributeSet;I)V */
    public static void inflateArgumentForBundle(Object self, Object arg1, Object bundle, Object attrs, int graphResId) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.navigation.common.R$styleable.NavArgument;
                    attrs = ((api.android.content.res.Resources) arg1).obtainAttributes(attrs, o0);
                    o0 = "res.obtainAttributes(att\u2026 R.styleable.NavArgument)";
                    api.kotlin.jvm.internal.Intrinsics.f(attrs, o0);
                    i0 = api.androidx.navigation.common.R$styleable.NavArgument_android_name;
                    o0 = ((api.android.content.res.TypedArray) attrs).getString(i0);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = "array.getString(R.stylea\u2026uments must have a name\")";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    arg1 = ((api.androidx.navigation.NavInflater) self).inflateArgument(attrs, arg1, graphResId);
                    graphResId = ((api.androidx.navigation.NavArgument) arg1).isDefaultValuePresent();
                    if (graphResId == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.navigation.NavArgument) arg1).putDefaultValue(o0, bundle);
                case 3:
                    arg1 = api.e7.Unit.a;
                    ((api.android.content.res.TypedArray) attrs).recycle();
                    return;
                case 4:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    bundle = "Arguments must have a name";
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(bundle);
                    throw (Throwable) arg1;
            }
        }
    }

    /** inflateArgumentForDestination(Landroid/content/res/Resources;Landroidx/navigation/NavDestination;Landroid/util/AttributeSet;I)V */
    public static void inflateArgumentForDestination(Object self, Object arg1, Object dest, Object attrs, int graphResId) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.navigation.common.R$styleable.NavArgument;
                    attrs = ((api.android.content.res.Resources) arg1).obtainAttributes(attrs, o0);
                    o0 = "res.obtainAttributes(att\u2026 R.styleable.NavArgument)";
                    api.kotlin.jvm.internal.Intrinsics.f(attrs, o0);
                    i0 = api.androidx.navigation.common.R$styleable.NavArgument_android_name;
                    o0 = ((api.android.content.res.TypedArray) attrs).getString(i0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "array.getString(R.stylea\u2026uments must have a name\")";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    arg1 = ((api.androidx.navigation.NavInflater) self).inflateArgument(attrs, arg1, graphResId);
                    ((api.androidx.navigation.NavDestination) dest).addArgument(o0, arg1);
                    arg1 = api.e7.Unit.a;
                    ((api.android.content.res.TypedArray) attrs).recycle();
                    return;
                case 2:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    dest = "Arguments must have a name";
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(dest);
                    throw (Throwable) arg1;
            }
        }
    }

    /** inflateDeepLink(Landroid/content/res/Resources;Landroidx/navigation/NavDestination;Landroid/util/AttributeSet;)V */
    public static void inflateDeepLink(Object self, Object arg1, Object dest, Object attrs) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.navigation.common.R$styleable.NavDeepLink;
                    arg1 = ((api.android.content.res.Resources) arg1).obtainAttributes(attrs, o0);
                    attrs = "res.obtainAttributes(att\u2026 R.styleable.NavDeepLink)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, attrs);
                    iA3 = api.androidx.navigation.common.R$styleable.NavDeepLink_uri;
                    o0 = ((api.android.content.res.TypedArray) arg1).getString(iA3);
                    iA3 = api.androidx.navigation.common.R$styleable.NavDeepLink_action;
                    attrs = ((api.android.content.res.TypedArray) arg1).getString(iA3);
                    i1 = api.androidx.navigation.common.R$styleable.NavDeepLink_mimeType;
                    o7 = ((api.android.content.res.TypedArray) arg1).getString(i1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 != 0) { block = 6; continue; }
                case 2:
                    if (attrs == null) { block = 4; continue; }
                case 3:
                    i1 = ((api.java.lang.CharSequence) attrs).length();
                    if (i1 != 0) { block = 6; continue; }
                case 4:
                    if (o7 == null) { block = 15; continue; }
                case 5:
                    i1 = ((api.java.lang.CharSequence) o7).length();
                    if (i1 == 0) { block = 15; continue; }
                case 6:
                    o8 = api.androidx.navigation.NavDeepLink$Builder.$allocate();
                    ((api.androidx.navigation.NavDeepLink$Builder) o8).$init();
                    o9 = "context.packageName";
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.androidx.navigation.NavInflater) self).context;
                    o2 = ((api.android.content.Context) o1).getPackageName();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o9);
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    o1 = "${applicationId}";
                    i3 = 0;
                    o3 = null;
                    o0 = api.N8.o.E(o0, o1, o2, i3, i4, o5);
                    ((api.androidx.navigation.NavDeepLink$Builder) o8).setUriPattern(o0);
                case 8:
                    if (attrs == null) { block = 12; continue; }
                case 9:
                    i0 = ((api.java.lang.CharSequence) attrs).length();
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = ((api.androidx.navigation.NavInflater) self).context;
                    o3 = ((api.android.content.Context) o0).getPackageName();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o9);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o2 = "${applicationId}";
                    i4 = 0;
                    o4 = null;
                    o1 = attrs;
                    attrs = api.N8.o.E(o1, o2, o3, i4, i5, o6);
                    ((api.androidx.navigation.NavDeepLink$Builder) o8).setAction(attrs);
                case 12:
                    if (o7 == null) { block = 14; continue; }
                case 13:
                    attrs = ((api.androidx.navigation.NavInflater) self).context;
                    o4 = ((api.android.content.Context) attrs).getPackageName();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o9);
                    i6 = 4;
                    iA3 = 0;
                    attrs = null;
                    o3 = "${applicationId}";
                    i5 = 0;
                    o5 = null;
                    o2 = o7;
                    o7 = attrs;
                    attrs = api.N8.o.E(o2, o3, o4, i5, i6, o7);
                    ((api.androidx.navigation.NavDeepLink$Builder) o8).setMimeType(attrs);
                case 14:
                    attrs = ((api.androidx.navigation.NavDeepLink$Builder) o8).build();
                    ((api.androidx.navigation.NavDestination) dest).addDeepLink(attrs);
                    dest = api.e7.Unit.a;
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
                case 15:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    dest = "Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType";
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(dest);
                    throw (Throwable) arg1;
            }
        }
    }

    /** inflate(I)Landroidx/navigation/NavGraph; */
    public static Object inflate2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavInflater) self).context;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o1 = ((api.android.content.res.Resources) o0).getXml(arg1);
                    o2 = "res.getXml(graphResId)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = api.android.util.Xml.asAttributeSet(o1);
                case 1:
                    try {
                        i3 = ((api.org.xmlpull.v1.XmlPullParser) o1).next();
                        i4 = 2;
                        if (i3 == i4) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i5 = 1;
                        if (i3 != i5) { block = 1; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        if (i3 != i4) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.org.xmlpull.v1.XmlPullParser) o1).getName();
                        o4 = "res";
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                        o4 = "attrs";
                        api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                        o2 = ((api.androidx.navigation.NavInflater) self).inflate(o0, o1, o2, arg1);
                        i4 = (o2 instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                        if (i4 == 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavGraph.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    ((api.android.content.res.XmlResourceParser) o1).close();
                    return o2;
                case 7:
                    oA1 = caughtError;
                    block = 12; continue;
                case 8:
                    o2 = caughtError;
                    block = 11; continue;
                case 9:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o4 = "Root element <";
                        ((api.java.lang.StringBuilder) o2).append(o4);
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o3 = "> did not inflate into a NavGraph";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        o3 = api.java.lang.IllegalArgumentException.$allocate();
                        o2 = ((api.java.lang.Object) o2).$toString();
                        ((api.java.lang.IllegalArgumentException) o3).$init(o2);
                        throw (Throwable) o3;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        o2 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                        o3 = "No start tag found";
                        ((api.org.xmlpull.v1.XmlPullParserException) o2).$init(o3);
                        throw (Throwable) o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        o3 = api.java.lang.RuntimeException.$allocate();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Exception inflating ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        oA1 = ((api.android.content.res.Resources) o0).getResourceName(arg1);
                        ((api.java.lang.StringBuilder) o4).append(oA1);
                        oA1 = " line ";
                        ((api.java.lang.StringBuilder) o4).append(oA1);
                        arg1 = ((api.org.xmlpull.v1.XmlPullParser) o1).getLineNumber();
                        ((api.java.lang.StringBuilder) o4).append(arg1);
                        oA1 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.java.lang.RuntimeException) o3).$init(oA1, o2);
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    ((api.android.content.res.XmlResourceParser) o1).close();
                    throw (Throwable) oA1;
            }
        }
    }
}
