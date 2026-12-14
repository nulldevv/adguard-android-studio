package lowered.androidx.window.embedding;

/** androidx.window.embedding.SplitRuleParser */
public final class SplitRuleParser {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** buildClassName(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/ComponentName; */
    public static Object buildClassName(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 10; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg2).length();
                    if (i0 == 0) { block = 10; continue; }
                case 2:
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.java.lang.String) arg2).charAt(i0);
                    i7 = 46;
                    if (i1 != i7) { block = 4; continue; }
                case 3:
                    o0 = api.android.content.ComponentName.$allocate();
                    arg2 = api.kotlin.jvm.internal.p.o(arg1, arg2);
                    ((api.android.content.ComponentName) o0).$init$3(arg1, arg2);
                    return o0;
                case 4:
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i2 = 47;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg2;
                    i1 = api.V7.o.b0(o1, i2, i3, i4, i5, o6);
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.java.lang.String) arg2).substring(i0, i1);
                    o0 = "this as java.lang.String\u2026ing(startIndex, endIndex)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    i1 = i1 + 1;
                    arg2 = ((api.java.lang.String) arg2).substring(i1);
                    o0 = "this as java.lang.String).substring(startIndex)";
                    api.kotlin.jvm.internal.p.e(arg2, o0);
                case 6:
                    o0 = "*";
                    i0 = api.kotlin.jvm.internal.p.a(arg2, o0);
                    if (i0 != 0) { block = 9; continue; }
                case 7:
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i1 = 46;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = arg2;
                    i0 = api.V7.o.b0(o0, i1, i2, i3, i4, o5);
                    if (i0 >= 0) { block = 9; continue; }
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init$2(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(i7);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = api.android.content.ComponentName.$allocate();
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.android.content.ComponentName) arg2).$init$3(arg1, o0);
                    return arg2;
                case 9:
                    o0 = api.android.content.ComponentName.$allocate();
                    ((api.android.content.ComponentName) o0).$init$3(arg1, arg2);
                    return o0;
                case 10:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Activity name must not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** parseActivityFilter(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)Landroidx/window/embedding/ActivityFilter; */
    public static Object parseActivityFilter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = ((api.android.content.Context) arg1).getTheme();
        o1 = api.androidx.window.R$styleable.ActivityFilter;
        i2 = 0;
        o2 = null;
        arg2 = ((api.android.content.res.Resources$Theme) o0).obtainStyledAttributes(arg2, o1, i2, i2);
        i0 = api.androidx.window.R$styleable.ActivityFilter_activityName;
        o0 = ((api.android.content.res.TypedArray) arg2).getString(i0);
        i1 = api.androidx.window.R$styleable.ActivityFilter_activityAction;
        arg2 = ((api.android.content.res.TypedArray) arg2).getString(i1);
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        arg1 = ((api.android.content.Context) arg1).getPackageName();
        o1 = api.androidx.window.embedding.ActivityFilter.$allocate();
        o2 = "packageName";
        api.kotlin.jvm.internal.p.e(arg1, o2);
        arg1 = ((api.androidx.window.embedding.SplitRuleParser) self).buildClassName(arg1, o0);
        ((api.androidx.window.embedding.ActivityFilter) o1).$init(arg1, arg2);
        return o1;
    }

    /** parseSplitActivityRule(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)Landroidx/window/embedding/ActivityRule; */
    public static Object parseSplitActivityRule(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        arg1 = ((api.android.content.Context) arg1).getTheme();
        o0 = api.androidx.window.R$styleable.ActivityRule;
        i1 = 0;
        o1 = null;
        arg1 = ((api.android.content.res.Resources$Theme) arg1).obtainStyledAttributes(arg2, o0, i1, i1);
        iA2 = api.androidx.window.R$styleable.ActivityRule_alwaysExpand;
        iA1 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, i1);
        arg2 = api.androidx.window.embedding.ActivityRule.$allocate();
        o0 = api.n6.V.d();
        ((api.androidx.window.embedding.ActivityRule) arg2).$init(o0, iA1);
        return arg2;
    }

    /** parseSplitPairFilter(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)Landroidx/window/embedding/SplitPairFilter; */
    public static Object parseSplitPairFilter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = ((api.android.content.Context) arg1).getTheme();
        o1 = api.androidx.window.R$styleable.SplitPairFilter;
        i2 = 0;
        o2 = null;
        arg2 = ((api.android.content.res.Resources$Theme) o0).obtainStyledAttributes(arg2, o1, i2, i2);
        i0 = api.androidx.window.R$styleable.SplitPairFilter_primaryActivityName;
        o0 = ((api.android.content.res.TypedArray) arg2).getString(i0);
        i1 = api.androidx.window.R$styleable.SplitPairFilter_secondaryActivityName;
        o1 = ((api.android.content.res.TypedArray) arg2).getString(i1);
        i2 = api.androidx.window.R$styleable.SplitPairFilter_secondaryActivityAction;
        arg2 = ((api.android.content.res.TypedArray) arg2).getString(i2);
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        arg1 = ((api.android.content.Context) arg1).getPackageName();
        o2 = "packageName";
        api.kotlin.jvm.internal.p.e(arg1, o2);
        o0 = ((api.androidx.window.embedding.SplitRuleParser) self).buildClassName(arg1, o0);
        arg1 = ((api.androidx.window.embedding.SplitRuleParser) self).buildClassName(arg1, o1);
        o1 = api.androidx.window.embedding.SplitPairFilter.$allocate();
        ((api.androidx.window.embedding.SplitPairFilter) o1).$init(o0, arg1, arg2);
        return o1;
    }

    /** parseSplitPairRule(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)Landroidx/window/embedding/SplitPairRule; */
    public static Object parseSplitPairRule(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA2 = 0;
        arg1 = ((api.android.content.Context) arg1).getTheme();
        o0 = api.androidx.window.R$styleable.SplitPairRule;
        i1 = 0;
        o1 = null;
        arg1 = ((api.android.content.res.Resources$Theme) arg1).obtainStyledAttributes(arg2, o0, i1, i1);
        iA2 = api.androidx.window.R$styleable.SplitPairRule_splitRatio;
        i0 = 0;
        o0 = null;
        i9 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(iA2, Float.intBitsToFloat(i0)));
        iA2 = api.androidx.window.R$styleable.SplitPairRule_splitMinWidth;
        iA2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(iA2, Float.intBitsToFloat(i0)));
        i7 = (int) Float.intBitsToFloat(iA2);
        iA2 = api.androidx.window.R$styleable.SplitPairRule_splitMinSmallestWidth;
        iA2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(iA2, Float.intBitsToFloat(i0)));
        i8 = (int) Float.intBitsToFloat(iA2);
        iA2 = api.androidx.window.R$styleable.SplitPairRule_splitLayoutDirection;
        i0 = 3;
        i10 = ((api.android.content.res.TypedArray) arg1).getInt(iA2, i0);
        iA2 = api.androidx.window.R$styleable.SplitPairRule_finishPrimaryWithSecondary;
        i4 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, i1);
        iA2 = api.androidx.window.R$styleable.SplitPairRule_finishSecondaryWithPrimary;
        i0 = 1;
        i5 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, i0);
        iA2 = api.androidx.window.R$styleable.SplitPairRule_clearTop;
        i6 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, i1);
        arg1 = api.androidx.window.embedding.SplitPairRule.$allocate();
        o3 = api.n6.V.d();
        o2 = arg1;
        ((api.androidx.window.embedding.SplitPairRule) o2).$init(o3, i4, i5, i6, i7, i8, Float.intBitsToFloat(i9), i10);
        return arg1;
    }

    /** parseSplitPlaceholderRule(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)Landroidx/window/embedding/SplitPlaceholderRule; */
    public static Object parseSplitPlaceholderRule(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = ((api.android.content.Context) arg1).getTheme();
        o1 = api.androidx.window.R$styleable.SplitPlaceholderRule;
        i2 = 0;
        o2 = null;
        arg2 = ((api.android.content.res.Resources$Theme) o0).obtainStyledAttributes(arg2, o1, i2, i2);
        i0 = api.androidx.window.R$styleable.SplitPlaceholderRule_placeholderActivityName;
        o0 = ((api.android.content.res.TypedArray) arg2).getString(i0);
        i1 = api.androidx.window.R$styleable.SplitPlaceholderRule_splitRatio;
        i2 = 0;
        o2 = null;
        i8 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getFloat(i1, Float.intBitsToFloat(i2)));
        i1 = api.androidx.window.R$styleable.SplitPlaceholderRule_splitMinWidth;
        i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(i1, Float.intBitsToFloat(i2)));
        i6 = (int) Float.intBitsToFloat(i1);
        i1 = api.androidx.window.R$styleable.SplitPlaceholderRule_splitMinSmallestWidth;
        i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(i1, Float.intBitsToFloat(i2)));
        i7 = (int) Float.intBitsToFloat(i1);
        i1 = api.androidx.window.R$styleable.SplitPlaceholderRule_splitLayoutDirection;
        i2 = 3;
        i9 = ((api.android.content.res.TypedArray) arg2).getInt(i1, i2);
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        arg1 = ((api.android.content.Context) arg1).getPackageName();
        arg2 = "packageName";
        api.kotlin.jvm.internal.p.e(arg1, arg2);
        arg1 = ((api.androidx.window.embedding.SplitRuleParser) self).buildClassName(arg1, o0);
        arg2 = api.androidx.window.embedding.SplitPlaceholderRule.$allocate();
        o4 = api.n6.V.d();
        o0 = api.android.content.Intent.$allocate();
        ((api.android.content.Intent) o0).$init();
        o5 = ((api.android.content.Intent) o0).setComponent(arg1);
        arg1 = "Intent().setComponent(pl\u2026eholderActivityClassName)";
        api.kotlin.jvm.internal.p.e(o5, arg1);
        o3 = arg2;
        ((api.androidx.window.embedding.SplitPlaceholderRule) o3).$init(o4, o5, i6, i7, Float.intBitsToFloat(i8), i9);
        return arg2;
    }

    /** parseSplitXml(Landroid/content/Context;I)Ljava/util/Set; */
    public static Object parseSplitXml(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getResources();
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        oA2 = ((api.android.content.res.Resources) o0).getXml(arg2);
                        o0 = "resources.getXml(splitResourceId)";
                        api.kotlin.jvm.internal.p.e(oA2, o0);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 42; continue;
                    }
                case 2:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    i2 = ((api.org.xmlpull.v1.XmlPullParser) oA2).getDepth();
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) oA2).next();
                    o4 = o1;
                    o5 = o4;
                    o6 = o5;
                case 3:
                    i7 = 1;
                    if (i3 == i7) { block = 41; continue; }
                case 4:
                    i7 = 3;
                    if (i3 != i7) { block = 6; continue; }
                case 5:
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) oA2).getDepth();
                    if (i3 <= i2) { block = 41; continue; }
                case 6:
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) oA2).getEventType();
                    i7 = 2;
                    if (i3 != i7) { block = 40; continue; }
                case 7:
                    o3 = "split-config";
                    o7 = ((api.org.xmlpull.v1.XmlPullParser) oA2).getName();
                    i3 = api.kotlin.jvm.internal.p.a(o3, o7);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    block = 40; continue;
                case 9:
                    o3 = ((api.org.xmlpull.v1.XmlPullParser) oA2).getName();
                    if (o3 == null) { block = 39; continue; }
                case 10:
                    i7 = ((api.java.lang.String) o3).$hashCode();
                    switch (i7) {
                        case 511422343: block = 29; continue;
                        case 520447504: block = 26; continue;
                        case 1579230604: block = 20; continue;
                        case 1793077963: block = 16; continue;
                        case 2050988213: block = 12; continue;
                    }
                case 11:
                    block = 39; continue;
                case 12:
                    o7 = "SplitPlaceholderRule";
                    i3 = ((api.java.lang.String) o3).$equals(o7);
                    if (i3 != 0) { block = 14; continue; }
                case 13:
                    block = 39; continue;
                case 14:
                    o3 = ((api.androidx.window.embedding.SplitRuleParser) self).parseSplitPlaceholderRule(arg1, oA2);
                    ((api.java.util.HashSet) o0).add(o3);
                    o4 = o1;
                    o5 = o4;
                case 15:
                    o6 = o3;
                    block = 39; continue;
                case 16:
                    o7 = "ActivityRule";
                    i3 = ((api.java.lang.String) o3).$equals(o7);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    block = 39; continue;
                case 18:
                    o3 = ((api.androidx.window.embedding.SplitRuleParser) self).parseSplitActivityRule(arg1, oA2);
                    ((api.java.util.HashSet) o0).add(o3);
                    o5 = o1;
                    o6 = o5;
                case 19:
                    o4 = o3;
                    block = 39; continue;
                case 20:
                    o7 = "SplitPairFilter";
                    i3 = ((api.java.lang.String) o3).$equals(o7);
                    if (i3 != 0) { block = 22; continue; }
                case 21:
                    block = 39; continue;
                case 22:
                    if (o5 == null) { block = 25; continue; }
                case 23:
                    o3 = ((api.androidx.window.embedding.SplitRuleParser) self).parseSplitPairFilter(arg1, oA2);
                    ((api.java.util.HashSet) o0).remove(o5);
                    o3 = ((api.androidx.window.embedding.SplitPairRule) o5).plus$window_release(o3);
                    ((api.java.util.HashSet) o0).add(o3);
                case 24:
                    o5 = o3;
                    block = 39; continue;
                case 25:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Found orphaned SplitPairFilter outside of SplitPairRule";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 26:
                    o7 = "SplitPairRule";
                    i3 = ((api.java.lang.String) o3).$equals(o7);
                    if (i3 != 0) { block = 28; continue; }
                case 27:
                    block = 39; continue;
                case 28:
                    o3 = ((api.androidx.window.embedding.SplitRuleParser) self).parseSplitPairRule(arg1, oA2);
                    ((api.java.util.HashSet) o0).add(o3);
                    o4 = o1;
                    o6 = o4;
                    block = 24; continue;
                case 29:
                    o7 = "ActivityFilter";
                    i3 = ((api.java.lang.String) o3).$equals(o7);
                    if (i3 != 0) { block = 31; continue; }
                case 30:
                    block = 39; continue;
                case 31:
                    if (o4 != null) { block = 35; continue; }
                case 32:
                    if (o6 == null) { block = 34; continue; }
                case 33:
                    block = 35; continue;
                case 34:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Found orphaned ActivityFilter";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 35:
                    o3 = ((api.androidx.window.embedding.SplitRuleParser) self).parseActivityFilter(arg1, oA2);
                    if (o4 == null) { block = 37; continue; }
                case 36:
                    ((api.java.util.HashSet) o0).remove(o4);
                    o3 = ((api.androidx.window.embedding.ActivityRule) o4).plus$window_release(o3);
                    ((api.java.util.HashSet) o0).add(o3);
                    block = 19; continue;
                case 37:
                    if (o6 == null) { block = 39; continue; }
                case 38:
                    ((api.java.util.HashSet) o0).remove(o6);
                    o3 = ((api.androidx.window.embedding.SplitPlaceholderRule) o6).plus$window_release(o3);
                    ((api.java.util.HashSet) o0).add(o3);
                    block = 15; continue;
                case 39:
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) oA2).next();
                    block = 3; continue;
                case 40:
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) oA2).next();
                    block = 3; continue;
                case 41:
                    return o0;
                case 42:
                    return o1;
            }
        }
    }

    /** parseSplitRules$window_release(Landroid/content/Context;I)Ljava/util/Set; */
    public static Object parseSplitRules$window_release(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.androidx.window.embedding.SplitRuleParser) self).parseSplitXml(arg1, arg2);
        return arg1;
    }
}
