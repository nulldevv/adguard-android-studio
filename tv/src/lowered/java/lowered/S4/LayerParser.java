package lowered.S4;

/** LayerParser.java (S4.v) */
public final class LayerParser {
    /** LT4/c$a; */
    public static Object a;
    /** LT4/c$a; */
    public static Object b;
    /** LT4/c$a; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        o21 = "cl";
        o22 = "hd";
        o0 = "nm";
        o1 = "ind";
        o2 = "refId";
        o3 = "ty";
        o4 = "parent";
        o5 = "sw";
        o6 = "sh";
        o7 = "sc";
        o8 = "ks";
        o9 = "tt";
        o10 = "masksProperties";
        o11 = "shapes";
        o12 = "t";
        o13 = "ef";
        o14 = "sr";
        o15 = "st";
        o16 = "w";
        o17 = "h";
        o18 = "ip";
        o19 = "op";
        o20 = "tm";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20, (api.java.lang.String) o21, (api.java.lang.String) o22};
        o0 = api.T4.JsonReader$a.a(o0);
        api.S4.LayerParser.a = o0;
        o0 = "d";
        o1 = "a";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.T4.JsonReader$a.a(o0);
        api.S4.LayerParser.b = o0;
        o0 = "ty";
        o1 = "nm";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.T4.JsonReader$a.a(o0);
        api.S4.LayerParser.c = o0;
        return;
    }

    /** a(LT4/c;Lcom/airbnb/lottie/h;)LQ4/e; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o25 = null, o26 = null, o30 = null, o31 = null, o32 = null, o33 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i34 = 0, i37 = 0, i39 = 0;
        long l1 = 0L, l4 = 0L, l7 = 0L, l11 = 0L, l16 = 0L, l19 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o7 = arg2;
                    o1 = api.Q4.Layer$b.NONE;
                    o10 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o10).$init();
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                    ((api.T4.JsonReader) arg1).l();
                    o2 = "UNSET";
                    i3 = 0;
                    o3 = null;
                    l4 = 0L;
                    i6 = 0;
                    o6 = null;
                    l11 = -1L;
                    i9 = 0x3f800000;
                    o13 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i9));
                    i14 = 0;
                    o14 = null;
                    o15 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i14));
                    o32 = o1;
                    o18 = o3;
                    o21 = o18;
                    o22 = o21;
                    o30 = o22;
                    o31 = o30;
                    o33 = o31;
                    o35 = o33;
                    o36 = o35;
                    l16 = l4;
                    i23 = i6;
                    i24 = i23;
                    i25 = i24;
                    i28 = i25;
                    i29 = i28;
                    i34 = i29;
                    i26 = i9;
                    l19 = l11;
                    i12 = i14;
                    i27 = i12;
                    i37 = i27;
                    o9 = o2;
                    o11 = o36;
                case 1:
                    i1 = ((api.T4.JsonReader) arg1).o();
                    if (i1 == 0) { block = 66; continue; }
                case 2:
                    o1 = api.S4.LayerParser.a;
                    i1 = ((api.T4.JsonReader) o0).S(o1);
                    i2 = 1;
                    switch (i1) {
                        case 0: block = 65; continue;
                        case 1: block = 64; continue;
                        case 2: block = 63; continue;
                        case 3: block = 61; continue;
                        case 4: block = 60; continue;
                        case 5: block = 59; continue;
                        case 6: block = 58; continue;
                        case 7: block = 57; continue;
                        case 8: block = 56; continue;
                        case 9: block = 48; continue;
                        case 10: block = 44; continue;
                        case 11: block = 39; continue;
                        case 12: block = 27; continue;
                        case 13: block = 13; continue;
                        case 14: block = 12; continue;
                        case 15: block = 11; continue;
                        case 16: block = 10; continue;
                        case 17: block = 9; continue;
                        case 18: block = 8; continue;
                        case 19: block = 7; continue;
                        case 20: block = 6; continue;
                        case 21: block = 5; continue;
                        case 22: block = 4; continue;
                    }
                case 3:
                    ((api.T4.JsonReader) arg1).T();
                    ((api.T4.JsonReader) arg1).w();
                    block = 1; continue;
                case 4:
                    i34 = ((api.T4.JsonReader) arg1).u();
                    block = 1; continue;
                case 5:
                    o11 = ((api.T4.JsonReader) arg1).q();
                    block = 1; continue;
                case 6:
                    o33 = api.S4.AnimatableValueParser.f(o0, o7, i6);
                    block = 1; continue;
                case 7:
                    l1 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg1).O());
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i37 = i1;
                    block = 1; continue;
                case 8:
                    l1 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg1).O());
                    i12 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    block = 1; continue;
                case 9:
                    i1 = ((api.T4.JsonReader) arg1).e0();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(api.U4.Utils.e());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i29 = i1;
                    block = 1; continue;
                case 10:
                    i1 = ((api.T4.JsonReader) arg1).e0();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(api.U4.Utils.e());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i28 = i1;
                    block = 1; continue;
                case 11:
                    l1 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg1).O());
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i27 = i1;
                    block = 1; continue;
                case 12:
                    l1 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg1).O());
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i26 = i1;
                    block = 1; continue;
                case 13:
                    ((api.T4.JsonReader) arg1).i();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                case 14:
                    i3 = ((api.T4.JsonReader) arg1).o();
                    if (i3 == 0) { block = 26; continue; }
                case 15:
                    ((api.T4.JsonReader) arg1).l();
                case 16:
                    i3 = ((api.T4.JsonReader) arg1).o();
                    if (i3 == 0) { block = 25; continue; }
                case 17:
                    o3 = api.S4.LayerParser.c;
                    i3 = ((api.T4.JsonReader) o0).S(o3);
                    if (i3 == 0) { block = 21; continue; }
                case 18:
                    if (i3 == i2) { block = 20; continue; }
                case 19:
                    ((api.T4.JsonReader) arg1).T();
                    ((api.T4.JsonReader) arg1).w();
                    block = 16; continue;
                case 20:
                    o3 = ((api.T4.JsonReader) arg1).q();
                    ((api.java.util.List) o1).add(o3);
                    block = 16; continue;
                case 21:
                    i3 = ((api.T4.JsonReader) arg1).e0();
                    i4 = 29;
                    if (i3 != i4) { block = 23; continue; }
                case 22:
                    o35 = api.S4.BlurEffectParser.b(arg1, arg2);
                    block = 16; continue;
                case 23:
                    i4 = 25;
                    if (i3 != i4) { block = 16; continue; }
                case 24:
                    o3 = api.S4.DropShadowEffectParser.$allocate();
                    ((api.S4.DropShadowEffectParser) o3).$init();
                    o36 = ((api.S4.DropShadowEffectParser) o3).b(o0, o7);
                    block = 16; continue;
                case 25:
                    ((api.T4.JsonReader) arg1).j();
                    block = 14; continue;
                case 26:
                    ((api.T4.JsonReader) arg1).m();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Lottie doesn\'t support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.com.airbnb.lottie.LottieComposition) o7).a(o1);
                    block = 1; continue;
                case 27:
                    ((api.T4.JsonReader) arg1).l();
                case 28:
                    i1 = ((api.T4.JsonReader) arg1).o();
                    if (i1 == 0) { block = 38; continue; }
                case 29:
                    o1 = api.S4.LayerParser.b;
                    i1 = ((api.T4.JsonReader) o0).S(o1);
                    if (i1 == 0) { block = 37; continue; }
                case 30:
                    if (i1 == i2) { block = 32; continue; }
                case 31:
                    ((api.T4.JsonReader) arg1).T();
                    ((api.T4.JsonReader) arg1).w();
                    block = 28; continue;
                case 32:
                    ((api.T4.JsonReader) arg1).i();
                    i1 = ((api.T4.JsonReader) arg1).o();
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    o1 = api.S4.AnimatableTextPropertiesParser.a(arg1, arg2);
                    o31 = o1;
                case 34:
                    i1 = ((api.T4.JsonReader) arg1).o();
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    ((api.T4.JsonReader) arg1).w();
                    block = 34; continue;
                case 36:
                    ((api.T4.JsonReader) arg1).m();
                    block = 28; continue;
                case 37:
                    o30 = api.S4.AnimatableValueParser.d(arg1, arg2);
                    block = 28; continue;
                case 38:
                    ((api.T4.JsonReader) arg1).j();
                    block = 1; continue;
                case 39:
                    ((api.T4.JsonReader) arg1).i();
                case 40:
                    i1 = ((api.T4.JsonReader) arg1).o();
                    if (i1 == 0) { block = 43; continue; }
                case 41:
                    o1 = api.S4.ContentModelParser.a(arg1, arg2);
                    if (o1 == null) { block = 40; continue; }
                case 42:
                    ((api.java.util.List) o8).add(o1);
                    block = 40; continue;
                case 43:
                    ((api.T4.JsonReader) arg1).m();
                    block = 1; continue;
                case 44:
                    ((api.T4.JsonReader) arg1).i();
                case 45:
                    i1 = ((api.T4.JsonReader) arg1).o();
                    if (i1 == 0) { block = 47; continue; }
                case 46:
                    o1 = api.S4.MaskParser.a(arg1, arg2);
                    ((api.java.util.List) o10).add(o1);
                    block = 45; continue;
                case 47:
                    i1 = ((api.java.util.List) o10).size();
                    ((api.com.airbnb.lottie.LottieComposition) o7).r(i1);
                    ((api.T4.JsonReader) arg1).m();
                    block = 1; continue;
                case 48:
                    i1 = ((api.T4.JsonReader) arg1).e0();
                    o3 = api.Q4.Layer$b.values();
                    i3 = java.lang.reflect.Array.getLength(o3);
                    if (i1 < i3) { block = 50; continue; }
                case 49:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Unsupported matte type: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.com.airbnb.lottie.LottieComposition) o7).a(o1);
                    block = 1; continue;
                case 50:
                    o3 = api.Q4.Layer$b.values();
                    o32 = ((Object[]) o3)[i1];
                    o1 = api.S4.LayerParser$a.a;
                    i3 = ((api.java.lang.Enum) o32).ordinal();
                    i1 = ((int[]) o1)[i3];
                    if (i1 == i2) { block = 54; continue; }
                case 51:
                    i3 = 2;
                    if (i1 == i3) { block = 53; continue; }
                case 52:
                    block = 55; continue;
                case 53:
                    o1 = "Unsupported matte type: Luma Inverted";
                    ((api.com.airbnb.lottie.LottieComposition) o7).a(o1);
                    block = 55; continue;
                case 54:
                    o1 = "Unsupported matte type: Luma";
                    ((api.com.airbnb.lottie.LottieComposition) o7).a(o1);
                case 55:
                    ((api.com.airbnb.lottie.LottieComposition) o7).r(i2);
                    block = 1; continue;
                case 56:
                    o22 = api.S4.AnimatableTransformParser.g(arg1, arg2);
                    block = 1; continue;
                case 57:
                    o1 = ((api.T4.JsonReader) arg1).q();
                    i25 = api.android.graphics.Color.parseColor(o1);
                    block = 1; continue;
                case 58:
                    i1 = ((api.T4.JsonReader) arg1).e0();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(api.U4.Utils.e());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i24 = i1;
                    block = 1; continue;
                case 59:
                    i1 = ((api.T4.JsonReader) arg1).e0();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(api.U4.Utils.e());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i23 = i1;
                    block = 1; continue;
                case 60:
                    i1 = ((api.T4.JsonReader) arg1).e0();
                    l1 = (long) i1;
                    l19 = l1;
                    block = 1; continue;
                case 61:
                    i1 = ((api.T4.JsonReader) arg1).e0();
                    o18 = api.Q4.Layer$a.UNKNOWN;
                    i2 = ((api.java.lang.Enum) o18).ordinal();
                    if (i1 >= i2) { block = 1; continue; }
                case 62:
                    o2 = api.Q4.Layer$a.values();
                    o18 = ((Object[]) o2)[i1];
                    block = 1; continue;
                case 63:
                    o21 = ((api.T4.JsonReader) arg1).q();
                    block = 1; continue;
                case 64:
                    i1 = ((api.T4.JsonReader) arg1).e0();
                    l1 = (long) i1;
                    l16 = l1;
                    block = 1; continue;
                case 65:
                    o9 = ((api.T4.JsonReader) arg1).q();
                    block = 1; continue;
                case 66:
                    ((api.T4.JsonReader) arg1).j();
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i14));
                    if (i0 <= 0) { block = 68; continue; }
                case 67:
                    o5 = api.V4.Keyframe.$allocate();
                    o38 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i12));
                    i4 = 0;
                    o4 = null;
                    i39 = 0;
                    o39 = null;
                    o0 = o5;
                    o1 = arg2;
                    o2 = o15;
                    o3 = o15;
                    o14 = o5;
                    i5 = i39;
                    o39 = o10;
                    o10 = o6;
                    o6 = o38;
                    ((api.V4.Keyframe) o0).$init(o1, o2, o3, o4, Float.intBitsToFloat(i5), o6);
                    ((api.java.util.List) o10).add(o14);
                    i0 = 0;
                    o0 = null;
                    block = 69; continue;
                case 68:
                    o39 = o10;
                    o10 = o6;
                    i0 = i14;
                case 69:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i37), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 71; continue; }
                case 70:
                    block = 72; continue;
                case 71:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) arg2).f());
                    i37 = i0;
                case 72:
                    o14 = api.V4.Keyframe.$allocate();
                    o6 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i37));
                    i4 = 0;
                    o4 = null;
                    o0 = o14;
                    o1 = arg2;
                    o2 = o13;
                    o3 = o13;
                    i5 = i12;
                    ((api.V4.Keyframe) o0).$init(o1, o2, o3, o4, Float.intBitsToFloat(i5), o6);
                    ((api.java.util.List) o10).add(o14);
                    o12 = api.V4.Keyframe.$allocate();
                    i0 = 0x7f7fffff;
                    o6 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    o0 = o12;
                    o2 = o15;
                    o3 = o15;
                    i5 = i37;
                    ((api.V4.Keyframe) o0).$init(o1, o2, o3, o4, Float.intBitsToFloat(i5), o6);
                    ((api.java.util.List) o10).add(o12);
                    o0 = ".ai";
                    i0 = ((api.java.lang.String) o9).endsWith(o0);
                    if (i0 != 0) { block = 74; continue; }
                case 73:
                    o0 = "ai";
                    i0 = ((api.java.lang.String) o0).$equals(o11);
                    if (i0 == 0) { block = 75; continue; }
                case 74:
                    o0 = "Convert your Illustrator layers to shape layers.";
                    ((api.com.airbnb.lottie.LottieComposition) o7).a(o0);
                case 75:
                    o37 = api.Q4.Layer.$allocate();
                    o0 = o37;
                    o1 = o8;
                    o2 = arg2;
                    o3 = o9;
                    l4 = l16;
                    o6 = o18;
                    l7 = l19;
                    o9 = o21;
                    o21 = o10;
                    o10 = o39;
                    o11 = o22;
                    i12 = i23;
                    i13 = i24;
                    i14 = i25;
                    i15 = i26;
                    i16 = i27;
                    i17 = i28;
                    i18 = i29;
                    o19 = o30;
                    o20 = o31;
                    o22 = o32;
                    o23 = o33;
                    i24 = i34;
                    o25 = o35;
                    o26 = o36;
                    ((api.Q4.Layer) o0).$init(o1, o2, o3, l4, o6, l7, o9, o10, o11, i12, i13, i14, Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), i17, i18, o19, o20, o21, o22, o23, i24, o25, o26);
                    return o37;
            }
        }
    }

    /** b(Lcom/airbnb/lottie/h;)LQ4/e; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null;
        int i9 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0;
        long l4 = 0L, l7 = 0L;
        o2 = arg1;
        o3 = ((api.com.airbnb.lottie.LottieComposition) arg1).b();
        o27 = api.Q4.Layer.$allocate();
        o0 = o27;
        o1 = api.java.util.Collections.emptyList();
        o6 = api.Q4.Layer$a.PRE_COMP;
        o10 = api.java.util.Collections.emptyList();
        o4 = api.O4.AnimatableTransform.$allocate();
        o11 = o4;
        ((api.O4.AnimatableTransform) o4).$init();
        i17 = ((api.android.graphics.Rect) o3).width();
        i18 = ((api.android.graphics.Rect) o3).height();
        o21 = api.java.util.Collections.emptyList();
        o22 = api.Q4.Layer$b.NONE;
        i25 = 0;
        o25 = null;
        i26 = 0;
        o26 = null;
        o3 = "__container";
        l4 = -1L;
        l7 = -1L;
        i9 = 0;
        o9 = null;
        i12 = 0;
        o12 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        i15 = 0;
        o15 = null;
        i16 = 0;
        o16 = null;
        i19 = 0;
        o19 = null;
        i20 = 0;
        o20 = null;
        i23 = 0;
        o23 = null;
        i24 = 0;
        o24 = null;
        ((api.Q4.Layer) o0).$init(o1, o2, o3, l4, o6, l7, o9, o10, o11, i12, i13, i14, Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), i17, i18, o19, o20, o21, o22, o23, i24, o25, o26);
        return o27;
    }
}
