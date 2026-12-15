package lowered.androidx.core.content.res;

/** ColorStateListInflaterCompat.java (androidx.core.content.res.ColorStateListInflaterCompat) */
public final class ColorStateListInflaterCompat {
    /** Ljava/lang/ThreadLocal; */
    public static Object sTempTypedValue;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        api.androidx.core.content.res.ColorStateListInflaterCompat.sTempTypedValue = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createFromXml(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;)Landroid/content/res/ColorStateList; */
    public static Object createFromXml(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.Xml.asAttributeSet(arg2);
                case 1:
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                    i2 = 2;
                    if (i1 == i2) { block = 4; continue; }
                case 2:
                    i3 = 1;
                    if (i1 == i3) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    arg1 = api.androidx.core.content.res.ColorStateListInflaterCompat.createFromXmlInner(arg1, arg2, o0, arg3);
                    return arg1;
                case 6:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg2 = "No start tag found";
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/content/res/ColorStateList; */
    public static Object createFromXmlInner(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                    o1 = "selector";
                    i1 = ((api.java.lang.String) o0).$equals(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.content.res.ColorStateListInflaterCompat.inflate(arg1, arg2, arg3, arg4);
                    return arg1;
                case 2:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ": invalid color state list tag ";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getTypedValue()Landroid/util/TypedValue; */
    public static Object getTypedValue() throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.res.ColorStateListInflaterCompat.sTempTypedValue;
                    o1 = ((api.java.lang.ThreadLocal) o0).get();
                    o1 = bridge.Runtime.cast(o1, api.android.util.TypedValue.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o1).$init();
                    ((api.java.lang.ThreadLocal) o0).set(o1);
                case 2:
                    return o1;
            }
        }
    }

    /** inflate(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroid/content/res/ColorStateList; */
    public static Object inflate(Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        oA1 = ((api.android.content.res.Resources) arg1).getXml(arg2);
                        arg1 = api.androidx.core.content.res.ColorStateListInflaterCompat.createFromXml(arg1, oA1, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    oA1 = "CSLCompat";
                    arg3 = "Failed to inflate ColorStateList.";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(oA1, arg3, arg1);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** inflate(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/content/res/ColorStateList; */
    public static Object inflate$2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg3;
                    o2 = arg4;
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getDepth();
                    i4 = 1;
                    i3 = i3 + i4;
                    i5 = 20;
                    o6 = new int[i5][];
                    o5 = new int[i5];
                    i8 = 0;
                    o8 = null;
                case 1:
                    i9 = ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                    if (i9 == i4) { block = 35; continue; }
                case 2:
                    i10 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getDepth();
                    if (i10 >= i3) { block = 4; continue; }
                case 3:
                    i11 = 3;
                    if (i9 == i11) { block = 35; continue; }
                case 4:
                    i11 = 2;
                    if (i9 != i11) { block = 34; continue; }
                case 5:
                    if (i10 > i3) { block = 34; continue; }
                case 6:
                    o9 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                    o10 = "item";
                    i9 = ((api.java.lang.String) o9).$equals(o10);
                    if (i9 != 0) { block = 8; continue; }
                case 7:
                    block = 34; continue;
                case 8:
                    o9 = api.androidx.core.R$styleable.ColorStateListItem;
                    o9 = api.androidx.core.content.res.ColorStateListInflaterCompat.obtainAttributes(o0, o2, o1, o9);
                    i10 = api.androidx.core.R$styleable.ColorStateListItem_android_color;
                    i11 = -1;
                    i10 = ((api.android.content.res.TypedArray) o9).getResourceId(i10, i11);
                    i12 = -65281;
                    if (i10 == i11) { block = 13; continue; }
                case 9:
                    i11 = api.androidx.core.content.res.ColorStateListInflaterCompat.isColorInt(o0, i10);
                    if (i11 != 0) { block = 13; continue; }
                case 10:
                    try {
                        o10 = ((api.android.content.res.Resources) o0).getXml(i10);
                        o10 = api.androidx.core.content.res.ColorStateListInflaterCompat.createFromXml(o0, o10, o2);
                        i10 = ((api.android.content.res.ColorStateList) o10).getDefaultColor();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 14; continue;
                case 12:
                    i10 = api.androidx.core.R$styleable.ColorStateListItem_android_color;
                    i10 = ((api.android.content.res.TypedArray) o9).getColor(i10, i12);
                    block = 14; continue;
                case 13:
                    i10 = api.androidx.core.R$styleable.ColorStateListItem_android_color;
                    i10 = ((api.android.content.res.TypedArray) o9).getColor(i10, i12);
                case 14:
                    i11 = api.androidx.core.R$styleable.ColorStateListItem_android_alpha;
                    i11 = ((api.android.content.res.TypedArray) o9).hasValue(i11);
                    i12 = 0x3f800000;
                    if (i11 == 0) { block = 16; continue; }
                case 15:
                    i11 = api.androidx.core.R$styleable.ColorStateListItem_android_alpha;
                    i12 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o9).getFloat(i11, Float.intBitsToFloat(i12)));
                    block = 18; continue;
                case 16:
                    i11 = api.androidx.core.R$styleable.ColorStateListItem_alpha;
                    i11 = ((api.android.content.res.TypedArray) o9).hasValue(i11);
                    if (i11 == 0) { block = 18; continue; }
                case 17:
                    i11 = api.androidx.core.R$styleable.ColorStateListItem_alpha;
                    i12 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o9).getFloat(i11, Float.intBitsToFloat(i12)));
                case 18:
                    i11 = api.android.os.Build$VERSION.SDK_INT;
                    i13 = 31;
                    i14 = -1082130432;
                    if (i11 < i13) { block = 21; continue; }
                case 19:
                    i11 = api.androidx.core.R$styleable.ColorStateListItem_android_lStar;
                    i11 = ((api.android.content.res.TypedArray) o9).hasValue(i11);
                    if (i11 == 0) { block = 21; continue; }
                case 20:
                    i11 = api.androidx.core.R$styleable.ColorStateListItem_android_lStar;
                    i11 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o9).getFloat(i11, Float.intBitsToFloat(i14)));
                    block = 22; continue;
                case 21:
                    i11 = api.androidx.core.R$styleable.ColorStateListItem_lStar;
                    i11 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o9).getFloat(i11, Float.intBitsToFloat(i14)));
                case 22:
                    ((api.android.content.res.TypedArray) o9).recycle();
                    i9 = ((api.android.util.AttributeSet) arg3).getAttributeCount();
                    o13 = new int[i9];
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                case 23:
                    if (i14 >= i9) { block = 33; continue; }
                case 24:
                    i4 = ((api.android.util.AttributeSet) o1).getAttributeNameResource(i14);
                    i7 = 0x10101a5;
                    if (i4 == i7) { block = 32; continue; }
                case 25:
                    i7 = 0x101031f;
                    if (i4 == i7) { block = 32; continue; }
                case 26:
                    i7 = api.androidx.core.R$attr.alpha;
                    if (i4 == i7) { block = 32; continue; }
                case 27:
                    i7 = api.androidx.core.R$attr.lStar;
                    if (i4 == i7) { block = 32; continue; }
                case 28:
                    i7 = i15 + 1;
                    i0 = 0;
                    o0 = null;
                    i16 = ((api.android.util.AttributeSet) o1).getAttributeBooleanValue(i14, i0);
                    if (i16 == 0) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    i4 = -i4;
                case 31:
                    ((int[]) o13)[i15] = i4;
                    i15 = i7;
                case 32:
                    i14 = i14 + 1;
                    i4 = 1;
                    o0 = arg1;
                    block = 23; continue;
                case 33:
                    o0 = api.android.util.StateSet.trimStateSet(o13, i15);
                    i4 = api.androidx.core.content.res.ColorStateListInflaterCompat.modulateColorAlpha(i10, Float.intBitsToFloat(i12), Float.intBitsToFloat(i11));
                    o5 = api.androidx.core.content.res.GrowingArrayUtils.append(o5, i8, i4);
                    o0 = api.androidx.core.content.res.GrowingArrayUtils.append(o6, i8, o0);
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, int[][].class);
                    i8 = i8 + 1;
                case 34:
                    i4 = 1;
                    o0 = arg1;
                    block = 1; continue;
                case 35:
                    o0 = new int[i8];
                    o1 = new int[i8][];
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(o5, i2, o0, i2, i8);
                    api.java.lang.System.arraycopy(o6, i2, o1, i2, i8);
                    o2 = api.android.content.res.ColorStateList.$allocate();
                    ((api.android.content.res.ColorStateList) o2).$init(o1, o0);
                    return o2;
            }
        }
    }

    /** isColorInt(Landroid/content/res/Resources;I)Z */
    public static int isColorInt(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.res.ColorStateListInflaterCompat.getTypedValue();
                    i1 = 1;
                    ((api.android.content.res.Resources) arg1).getValue(arg2, o0, i1);
                    iA0 = ((api.android.util.TypedValue) o0).type;
                    arg2 = 28;
                    if (iA0 < arg2) { block = 3; continue; }
                case 1:
                    arg2 = 31;
                    if (iA0 > arg2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** modulateColorAlpha(IFF)I */
    public static int modulateColorAlpha(int arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    i1 = 0;
                    o1 = null;
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    i0 = 0x42c80000;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = i1;
                case 4:
                    i2 = 0x3f800000;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i2));
                    if (i2 != 0) { block = 7; continue; }
                case 5:
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    return arg1;
                case 7:
                    i2 = api.android.graphics.Color.alpha(arg1);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(bits1));
                    bits1 = 0x3f000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(bits1));
                    bits1 = (int) Float.intBitsToFloat(i2);
                    i2 = 255;
                    bits1 = api.androidx.core.math.MathUtils.clamp(bits1, i1, i2);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    oA0 = api.androidx.core.content.res.CamColor.fromColor(arg1);
                    i0 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) oA0).getHue());
                    arg1 = Float.floatToRawIntBits(((api.androidx.core.content.res.CamColor) oA0).getChroma());
                    arg1 = api.androidx.core.content.res.CamColor.toColor(Float.intBitsToFloat(i0), Float.intBitsToFloat(arg1), Float.intBitsToFloat(bits2));
                case 9:
                    bits2 = 0xffffff;
                    arg1 = arg1 & bits2;
                    bits1 = bits1 << 24;
                    arg1 = arg1 | bits1;
                    return arg1;
            }
        }
    }

    /** obtainAttributes(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray; */
    public static Object obtainAttributes(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.content.res.Resources) arg1).obtainAttributes(arg3, arg4);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    arg1 = ((api.android.content.res.Resources$Theme) arg2).obtainStyledAttributes(arg3, arg4, iA0, iA0);
                case 3:
                    return arg1;
            }
        }
    }
}
