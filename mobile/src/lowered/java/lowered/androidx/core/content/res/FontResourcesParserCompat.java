package lowered.androidx.core.content.res;

/** FontResourcesParserCompat.java (androidx.core.content.res.FontResourcesParserCompat) */
public final class FontResourcesParserCompat {
    public static final int DEFAULT_TIMEOUT_MILLIS = 500;
    public static final int FETCH_STRATEGY_ASYNC = 1;
    public static final int FETCH_STRATEGY_BLOCKING = 0;
    public static final int INFINITE_TIMEOUT_VALUE = -1;
    public static final int ITALIC = 1;
    public static final int NORMAL_WEIGHT = 400;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getType(Landroid/content/res/TypedArray;I)I */
    public static int getType(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.content.res.FontResourcesParserCompat$Api21Impl.getType(arg1, arg2);
        return iA0;
    }

    /** parse(Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources;)Landroidx/core/content/res/FontResourcesParserCompat$FamilyResourceEntry; */
    public static Object parse(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                    i1 = 2;
                    if (i0 == i1) { block = 3; continue; }
                case 1:
                    i2 = 1;
                    if (i0 == i2) { block = 3; continue; }
                case 2:
                    block = 0; continue;
                case 3:
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    arg1 = api.androidx.core.content.res.FontResourcesParserCompat.readFamilies(arg1, arg2);
                    return arg1;
                case 5:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg2 = "No start tag found";
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** readCerts(Landroid/content/res/Resources;I)Ljava/util/List; */
    public static Object readCerts(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.Collections.emptyList();
                    return arg1;
                case 2:
                    o0 = ((api.android.content.res.Resources) arg1).obtainTypedArray(arg2);
                case 3:
                    try {
                        i1 = ((api.android.content.res.TypedArray) o0).length();
                        if (i1 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg1 = api.java.util.Collections.emptyList();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    block = 15; continue;
                case 7:
                    try {
                        o1 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o1).$init();
                        i2 = 0;
                        o2 = null;
                        i3 = api.androidx.core.content.res.FontResourcesParserCompat.getType(o0, i2);
                        i4 = 1;
                        if (i3 != i4) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        arg2 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        i3 = ((api.android.content.res.TypedArray) o0).length();
                        if (arg2 >= i3) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        i3 = ((api.android.content.res.TypedArray) o0).getResourceId(arg2, i2);
                        if (i3 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o3 = ((api.android.content.res.Resources) arg1).getStringArray(i3);
                        o3 = api.androidx.core.content.res.FontResourcesParserCompat.toByteArrayList(o3);
                        ((api.java.util.List) o1).add(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        arg2 = arg2 + 1;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        arg1 = ((api.android.content.res.Resources) arg1).getStringArray(arg2);
                        arg1 = api.androidx.core.content.res.FontResourcesParserCompat.toByteArrayList(arg1);
                        ((api.java.util.List) o1).add(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    return o1;
                case 15:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** readFamilies(Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources;)Landroidx/core/content/res/FontResourcesParserCompat$FamilyResourceEntry; */
    public static Object readFamilies(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    o2 = "font-family";
                    ((api.org.xmlpull.v1.XmlPullParser) arg1).require(i0, o1, o2);
                    o0 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                    i0 = ((api.java.lang.String) o0).$equals(o2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.content.res.FontResourcesParserCompat.readFamily(arg1, arg2);
                    return arg1;
                case 2:
                    api.androidx.core.content.res.FontResourcesParserCompat.skip(arg1);
                    return o1;
            }
        }
    }

    /** readFamily(Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources;)Landroidx/core/content/res/FontResourcesParserCompat$FamilyResourceEntry; */
    public static Object readFamily(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.Xml.asAttributeSet(arg1);
                    o1 = api.androidx.core.R$styleable.FontFamily;
                    o0 = ((api.android.content.res.Resources) arg2).obtainAttributes(o0, o1);
                    i1 = api.androidx.core.R$styleable.FontFamily_fontProviderAuthority;
                    o1 = ((api.android.content.res.TypedArray) o0).getString(i1);
                    i2 = api.androidx.core.R$styleable.FontFamily_fontProviderPackage;
                    o2 = ((api.android.content.res.TypedArray) o0).getString(i2);
                    i3 = api.androidx.core.R$styleable.FontFamily_fontProviderQuery;
                    o3 = ((api.android.content.res.TypedArray) o0).getString(i3);
                    i4 = api.androidx.core.R$styleable.FontFamily_fontProviderCerts;
                    i5 = 0;
                    o5 = null;
                    i4 = ((api.android.content.res.TypedArray) o0).getResourceId(i4, i5);
                    i6 = api.androidx.core.R$styleable.FontFamily_fontProviderFetchStrategy;
                    i7 = 1;
                    i6 = ((api.android.content.res.TypedArray) o0).getInteger(i6, i7);
                    i7 = api.androidx.core.R$styleable.FontFamily_fontProviderFetchTimeout;
                    i8 = 500;
                    i7 = ((api.android.content.res.TypedArray) o0).getInteger(i7, i8);
                    i8 = api.androidx.core.R$styleable.FontFamily_fontProviderSystemFontFamily;
                    o8 = ((api.android.content.res.TypedArray) o0).getString(i8);
                    ((api.android.content.res.TypedArray) o0).recycle();
                    i0 = 3;
                    if (o1 == null) { block = 6; continue; }
                case 1:
                    if (o2 == null) { block = 6; continue; }
                case 2:
                    if (o3 == null) { block = 6; continue; }
                case 3:
                    i5 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                    if (i5 == i0) { block = 5; continue; }
                case 4:
                    api.androidx.core.content.res.FontResourcesParserCompat.skip(arg1);
                    block = 3; continue;
                case 5:
                    arg1 = api.androidx.core.content.res.FontResourcesParserCompat.readCerts(arg2, i4);
                    arg2 = api.androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry.$allocate();
                    o0 = api.androidx.core.provider.FontRequest.$allocate();
                    ((api.androidx.core.provider.FontRequest) o0).$init(o1, o2, o3, arg1);
                    ((api.androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry) arg2).$init(o0, i6, i7, o8);
                    return arg2;
                case 6:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                case 7:
                    i2 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                    if (i2 == i0) { block = 13; continue; }
                case 8:
                    i2 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getEventType();
                    i3 = 2;
                    if (i2 == i3) { block = 10; continue; }
                case 9:
                    block = 7; continue;
                case 10:
                    o2 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                    o3 = "font";
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = api.androidx.core.content.res.FontResourcesParserCompat.readFont(arg1, arg2);
                    ((api.java.util.List) o1).add(o2);
                    block = 7; continue;
                case 12:
                    api.androidx.core.content.res.FontResourcesParserCompat.skip(arg1);
                    block = 7; continue;
                case 13:
                    iA0 = ((api.java.util.List) o1).isEmpty();
                    if (iA0 == 0) { block = 15; continue; }
                case 14:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 15:
                    arg1 = api.androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry.$allocate();
                    arg2 = new api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[i5];
                    arg2 = ((api.java.util.List) o1).toArray(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[].class);
                    ((api.androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry) arg1).$init(arg2);
                    return arg1;
            }
        }
    }

    /** readFont(Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources;)Landroidx/core/content/res/FontResourcesParserCompat$FontFileResourceEntry; */
    public static Object readFont(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.Xml.asAttributeSet(arg1);
                    o1 = api.androidx.core.R$styleable.FontFamilyFont;
                    arg2 = ((api.android.content.res.Resources) arg2).obtainAttributes(o0, o1);
                    i0 = api.androidx.core.R$styleable.FontFamilyFont_fontWeight;
                    i0 = ((api.android.content.res.TypedArray) arg2).hasValue(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.core.R$styleable.FontFamilyFont_fontWeight;
                    block = 3; continue;
                case 2:
                    i0 = api.androidx.core.R$styleable.FontFamilyFont_android_fontWeight;
                case 3:
                    i1 = 400;
                    i4 = ((api.android.content.res.TypedArray) arg2).getInt(i0, i1);
                    i0 = api.androidx.core.R$styleable.FontFamilyFont_fontStyle;
                    i0 = ((api.android.content.res.TypedArray) arg2).hasValue(i0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = api.androidx.core.R$styleable.FontFamilyFont_fontStyle;
                    block = 6; continue;
                case 5:
                    i0 = api.androidx.core.R$styleable.FontFamilyFont_android_fontStyle;
                case 6:
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.android.content.res.TypedArray) arg2).getInt(i0, i1);
                    i2 = 1;
                    if (i2 != i0) { block = 8; continue; }
                case 7:
                    i5 = i2;
                    block = 9; continue;
                case 8:
                    i5 = i1;
                case 9:
                    i0 = api.androidx.core.R$styleable.FontFamilyFont_ttcIndex;
                    i0 = ((api.android.content.res.TypedArray) arg2).hasValue(i0);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    i0 = api.androidx.core.R$styleable.FontFamilyFont_ttcIndex;
                    block = 12; continue;
                case 11:
                    i0 = api.androidx.core.R$styleable.FontFamilyFont_android_ttcIndex;
                case 12:
                    i2 = api.androidx.core.R$styleable.FontFamilyFont_fontVariationSettings;
                    i2 = ((api.android.content.res.TypedArray) arg2).hasValue(i2);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    i2 = api.androidx.core.R$styleable.FontFamilyFont_fontVariationSettings;
                    block = 15; continue;
                case 14:
                    i2 = api.androidx.core.R$styleable.FontFamilyFont_android_fontVariationSettings;
                case 15:
                    o6 = ((api.android.content.res.TypedArray) arg2).getString(i2);
                    i7 = ((api.android.content.res.TypedArray) arg2).getInt(i0, i1);
                    i0 = api.androidx.core.R$styleable.FontFamilyFont_font;
                    i0 = ((api.android.content.res.TypedArray) arg2).hasValue(i0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    i0 = api.androidx.core.R$styleable.FontFamilyFont_font;
                    block = 18; continue;
                case 17:
                    i0 = api.androidx.core.R$styleable.FontFamilyFont_android_font;
                case 18:
                    i8 = ((api.android.content.res.TypedArray) arg2).getResourceId(i0, i1);
                    o3 = ((api.android.content.res.TypedArray) arg2).getString(i0);
                    ((api.android.content.res.TypedArray) arg2).recycle();
                case 19:
                    iA1 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                    i0 = 3;
                    if (iA1 == i0) { block = 21; continue; }
                case 20:
                    api.androidx.core.content.res.FontResourcesParserCompat.skip(arg1);
                    block = 19; continue;
                case 21:
                    arg1 = api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.$allocate();
                    o2 = arg1;
                    ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o2).$init(o3, i4, i5, o6, i7, i8);
                    return arg1;
            }
        }
    }

    /** skip(Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void skip(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                case 1:
                    if (i0 <= 0) { block = 7; continue; }
                case 2:
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                    i2 = 2;
                    if (i1 == i2) { block = 6; continue; }
                case 3:
                    i2 = 3;
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 6:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** toByteArrayList([Ljava/lang/String;)Ljava/util/List; */
    public static Object toByteArrayList(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i3];
                    o4 = api.android.util.Base64.decode(o4, i2);
                    ((api.java.util.List) o0).add(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
