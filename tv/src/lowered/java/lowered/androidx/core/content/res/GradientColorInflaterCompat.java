package lowered.androidx.core.content.res;

/** GradientColorInflaterCompat.java (androidx.core.content.res.GradientColorInflaterCompat) */
public final class GradientColorInflaterCompat {
    public static final int TILE_MODE_CLAMP = 0;
    public static final int TILE_MODE_MIRROR = 2;
    public static final int TILE_MODE_REPEAT = 1;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** checkColors(Landroidx/core/content/res/GradientColorInflaterCompat$ColorStops;IIZI)Landroidx/core/content/res/GradientColorInflaterCompat$ColorStops; */
    public static Object checkColors(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops.$allocate();
                    ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) arg1).$init(arg2, arg5, arg3);
                    return arg1;
                case 4:
                    arg1 = api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops.$allocate();
                    ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) arg1).$init(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** createFromXml(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;)Landroid/graphics/Shader; */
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
                    arg1 = api.androidx.core.content.res.GradientColorInflaterCompat.createFromXmlInner(arg1, arg2, o0, arg3);
                    return arg1;
                case 6:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg2 = "No start tag found";
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/Shader; */
    public static Object createFromXmlInner(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o13 = null, o14 = null, o15 = null, o17 = null, o18 = null, o19 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o1 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                    o2 = "gradient";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 8; continue; }
                case 1:
                    o1 = api.androidx.core.R$styleable.GradientColor;
                    o2 = arg1;
                    o3 = arg3;
                    o4 = arg4;
                    o1 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(o2, o4, o3, o1);
                    o5 = "startX";
                    i6 = api.androidx.core.R$styleable.GradientColor_android_startX;
                    i7 = 0;
                    o7 = null;
                    i9 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(o1, o0, o5, i6, Float.intBitsToFloat(i7)));
                    o5 = "startY";
                    i6 = api.androidx.core.R$styleable.GradientColor_android_startY;
                    i10 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(o1, o0, o5, i6, Float.intBitsToFloat(i7)));
                    o5 = "endX";
                    i6 = api.androidx.core.R$styleable.GradientColor_android_endX;
                    i11 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(o1, o0, o5, i6, Float.intBitsToFloat(i7)));
                    o5 = "endY";
                    i6 = api.androidx.core.R$styleable.GradientColor_android_endY;
                    i12 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(o1, o0, o5, i6, Float.intBitsToFloat(i7)));
                    o5 = "centerX";
                    i6 = api.androidx.core.R$styleable.GradientColor_android_centerX;
                    i14 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(o1, o0, o5, i6, Float.intBitsToFloat(i7)));
                    o5 = "centerY";
                    i6 = api.androidx.core.R$styleable.GradientColor_android_centerY;
                    i15 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(o1, o0, o5, i6, Float.intBitsToFloat(i7)));
                    o5 = "type";
                    i6 = api.androidx.core.R$styleable.GradientColor_android_type;
                    i8 = 0;
                    o8 = null;
                    i5 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(o1, o0, o5, i6, i8);
                    o6 = "startColor";
                    i13 = api.androidx.core.R$styleable.GradientColor_android_startColor;
                    i6 = api.androidx.core.content.res.TypedArrayUtils.getNamedColor(o1, o0, o6, i13, i8);
                    o13 = "centerColor";
                    i7 = api.androidx.core.content.res.TypedArrayUtils.hasAttribute(o0, o13);
                    i2 = api.androidx.core.R$styleable.GradientColor_android_centerColor;
                    i2 = api.androidx.core.content.res.TypedArrayUtils.getNamedColor(o1, o0, o13, i2, i8);
                    o13 = "endColor";
                    i3 = api.androidx.core.R$styleable.GradientColor_android_endColor;
                    i3 = api.androidx.core.content.res.TypedArrayUtils.getNamedColor(o1, o0, o13, i3, i8);
                    o13 = "tileMode";
                    i4 = api.androidx.core.R$styleable.GradientColor_android_tileMode;
                    i4 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(o1, o0, o13, i4, i8);
                    o8 = "gradientRadius";
                    i13 = api.androidx.core.R$styleable.GradientColor_android_gradientRadius;
                    i17 = i14;
                    i14 = 0;
                    o14 = null;
                    i8 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(o1, o0, o8, i13, Float.intBitsToFloat(i14)));
                    ((api.android.content.res.TypedArray) o1).recycle();
                    o0 = api.androidx.core.content.res.GradientColorInflaterCompat.inflateChildElements(arg1, arg2, arg3, arg4);
                    o0 = api.androidx.core.content.res.GradientColorInflaterCompat.checkColors(o0, i6, i3, i7, i2);
                    i1 = 1;
                    if (i5 == i1) { block = 5; continue; }
                case 2:
                    i1 = 2;
                    if (i5 == i1) { block = 4; continue; }
                case 3:
                    o1 = api.android.graphics.LinearGradient.$allocate();
                    o13 = ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) o0).mColors;
                    o14 = ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) o0).mOffsets;
                    o15 = api.androidx.core.content.res.GradientColorInflaterCompat.parseTileMode(i4);
                    o8 = o1;
                    ((api.android.graphics.LinearGradient) o8).$init(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), o13, o14, o15);
                    return o1;
                case 4:
                    o1 = api.android.graphics.SweepGradient.$allocate();
                    o2 = ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) o0).mColors;
                    o0 = ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) o0).mOffsets;
                    i3 = i17;
                    ((api.android.graphics.SweepGradient) o1).$init(Float.intBitsToFloat(i3), Float.intBitsToFloat(i15), o2, o0);
                    return o1;
                case 5:
                    i3 = i17;
                    i1 = 0;
                    o1 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i8), Float.intBitsToFloat(i1));
                    if (i1 <= 0) { block = 7; continue; }
                case 6:
                    o1 = api.android.graphics.RadialGradient.$allocate();
                    o2 = ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) o0).mColors;
                    o0 = ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) o0).mOffsets;
                    o19 = api.androidx.core.content.res.GradientColorInflaterCompat.parseTileMode(i4);
                    o13 = o1;
                    i14 = i3;
                    i16 = i8;
                    o17 = o2;
                    o18 = o0;
                    ((api.android.graphics.RadialGradient) o13).$init(Float.intBitsToFloat(i14), Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), o17, o18, o19);
                    return o1;
                case 7:
                    o0 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    o1 = "<gradient> tag requires \'gradientRadius\' attribute with radial type";
                    ((api.org.xmlpull.v1.XmlPullParserException) o0).$init(o1);
                    throw (Throwable) o0;
                case 8:
                    o2 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getPositionDescription();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ": invalid gradient color tag ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) o2).$init(o0);
                    throw (Throwable) o2;
            }
        }
    }

    /** inflateChildElements(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroidx/core/content/res/GradientColorInflaterCompat$ColorStops; */
    public static Object inflateChildElements(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getDepth();
                    i1 = 1;
                    i0 = i0 + i1;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 20;
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init(i3);
                case 1:
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                    if (i3 == i1) { block = 13; continue; }
                case 2:
                    i5 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getDepth();
                    if (i5 >= i0) { block = 4; continue; }
                case 3:
                    i6 = 3;
                    if (i3 == i6) { block = 13; continue; }
                case 4:
                    i6 = 2;
                    if (i3 == i6) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    if (i5 > i0) { block = 1; continue; }
                case 7:
                    o3 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                    o5 = "item";
                    i3 = ((api.java.lang.String) o3).$equals(o5);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    block = 1; continue;
                case 9:
                    o3 = api.androidx.core.R$styleable.GradientColorItem;
                    o3 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg1, arg4, arg3, o3);
                    i5 = api.androidx.core.R$styleable.GradientColorItem_android_color;
                    i5 = ((api.android.content.res.TypedArray) o3).hasValue(i5);
                    i6 = api.androidx.core.R$styleable.GradientColorItem_android_offset;
                    i6 = ((api.android.content.res.TypedArray) o3).hasValue(i6);
                    if (i5 == 0) { block = 12; continue; }
                case 10:
                    if (i6 == 0) { block = 12; continue; }
                case 11:
                    i5 = api.androidx.core.R$styleable.GradientColorItem_android_color;
                    i6 = 0;
                    o6 = null;
                    i5 = ((api.android.content.res.TypedArray) o3).getColor(i5, i6);
                    i6 = api.androidx.core.R$styleable.GradientColorItem_android_offset;
                    i7 = 0;
                    o7 = null;
                    i6 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o3).getFloat(i6, Float.intBitsToFloat(i7)));
                    ((api.android.content.res.TypedArray) o3).recycle();
                    o3 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.List) o4).add(o3);
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i6));
                    ((api.java.util.List) o2).add(o3);
                    block = 1; continue;
                case 12:
                    arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg2 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getPositionDescription();
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ": <item> tag requires a \'color\' attribute and a \'offset\' attribute!";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 13:
                    iA0 = ((api.java.util.List) o4).size();
                    if (iA0 <= 0) { block = 15; continue; }
                case 14:
                    arg1 = api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops.$allocate();
                    ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) arg1).$init(o4, o2);
                    return arg1;
                case 15:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** parseTileMode(I)Landroid/graphics/Shader$TileMode; */
    public static Object parseTileMode(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    oA0 = api.android.graphics.Shader$TileMode.CLAMP;
                    return oA0;
                case 3:
                    oA0 = api.android.graphics.Shader$TileMode.MIRROR;
                    return oA0;
                case 4:
                    oA0 = api.android.graphics.Shader$TileMode.REPEAT;
                    return oA0;
            }
        }
    }
}
