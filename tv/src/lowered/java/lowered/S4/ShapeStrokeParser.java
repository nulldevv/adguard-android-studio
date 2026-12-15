package lowered.S4;

/** ShapeStrokeParser.java (S4.L) */
public final class ShapeStrokeParser {
    /** LT4/c$a; */
    public static Object a;
    /** LT4/c$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o7 = "hd";
        o8 = "d";
        o0 = "nm";
        o1 = "c";
        o2 = "w";
        o3 = "o";
        o4 = "lc";
        o5 = "lj";
        o6 = "ml";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8};
        o0 = api.T4.JsonReader$a.a(o0);
        api.S4.ShapeStrokeParser.a = o0;
        o0 = "n";
        o1 = "v";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.T4.JsonReader$a.a(o0);
        api.S4.ShapeStrokeParser.b = o0;
        return;
    }

    /** a(LT4/c;Lcom/airbnb/lottie/h;)LP4/r; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o13 = null, o15 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        long l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    i2 = 0;
                    o2 = null;
                    i4 = 0;
                    o4 = null;
                    i10 = i2;
                    i11 = i4;
                    i2 = 0;
                    o2 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i12 = 0;
                    o12 = null;
                case 1:
                    i13 = ((api.T4.JsonReader) arg1).o();
                    if (i13 == 0) { block = 38; continue; }
                case 2:
                    o13 = api.S4.ShapeStrokeParser.a;
                    i13 = ((api.T4.JsonReader) o0).S(o13);
                    i14 = 1;
                    switch (i13) {
                        case 0: block = 37; continue;
                        case 1: block = 36; continue;
                        case 2: block = 35; continue;
                        case 3: block = 34; continue;
                        case 4: block = 33; continue;
                        case 5: block = 32; continue;
                        case 6: block = 31; continue;
                        case 7: block = 30; continue;
                        case 8: block = 4; continue;
                    }
                case 3:
                    ((api.T4.JsonReader) arg1).w();
                    block = 1; continue;
                case 4:
                    ((api.T4.JsonReader) arg1).i();
                case 5:
                    i13 = ((api.T4.JsonReader) arg1).o();
                    if (i13 == 0) { block = 28; continue; }
                case 6:
                    ((api.T4.JsonReader) arg1).l();
                    i13 = 0;
                    o13 = null;
                    i15 = 0;
                    o15 = null;
                case 7:
                    i16 = ((api.T4.JsonReader) arg1).o();
                    if (i16 == 0) { block = 13; continue; }
                case 8:
                    o1 = api.S4.ShapeStrokeParser.b;
                    i1 = ((api.T4.JsonReader) o0).S(o1);
                    if (i1 == 0) { block = 12; continue; }
                case 9:
                    if (i1 == i14) { block = 11; continue; }
                case 10:
                    ((api.T4.JsonReader) arg1).T();
                    ((api.T4.JsonReader) arg1).w();
                    block = 7; continue;
                case 11:
                    o15 = api.S4.AnimatableValueParser.e(arg1, arg2);
                    block = 7; continue;
                case 12:
                    o13 = ((api.T4.JsonReader) arg1).q();
                    block = 7; continue;
                case 13:
                    ((api.T4.JsonReader) arg1).j();
                    ((api.java.lang.String) o13).$hashCode();
                    i1 = ((api.java.lang.String) o13).$hashCode();
                    i17 = -1;
                    switch (i1) {
                        case 100: block = 21; continue;
                        case 103: block = 18; continue;
                        case 111: block = 15; continue;
                    }
                case 14:
                    block = 24; continue;
                case 15:
                    o1 = "o";
                    i1 = ((api.java.lang.String) o13).$equals(o1);
                    if (i1 != 0) { block = 17; continue; }
                case 16:
                    block = 24; continue;
                case 17:
                    i17 = 2;
                    block = 24; continue;
                case 18:
                    o1 = "g";
                    i1 = ((api.java.lang.String) o13).$equals(o1);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    block = 24; continue;
                case 20:
                    i17 = i14;
                    block = 24; continue;
                case 21:
                    o1 = "d";
                    i1 = ((api.java.lang.String) o13).$equals(o1);
                    if (i1 != 0) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    i17 = i4;
                case 24:
                    switch (i17) {
                        case 0: block = 27; continue;
                        case 1: block = 27; continue;
                        case 2: block = 26; continue;
                    }
                case 25:
                    o1 = arg2;
                    block = 5; continue;
                case 26:
                    o1 = arg2;
                    o5 = o15;
                    block = 5; continue;
                case 27:
                    o1 = arg2;
                    ((api.com.airbnb.lottie.LottieComposition) o1).u(i14);
                    ((api.java.util.List) o3).add(o15);
                    block = 5; continue;
                case 28:
                    o1 = arg2;
                    ((api.T4.JsonReader) arg1).m();
                    i13 = ((api.java.util.List) o3).size();
                    if (i13 != i14) { block = 1; continue; }
                case 29:
                    o13 = ((api.java.util.List) o3).get(i4);
                    o13 = bridge.Runtime.cast(o13, api.O4.AnimatableFloatValue.class);
                    ((api.java.util.List) o3).add(o13);
                    block = 1; continue;
                case 30:
                    o1 = arg2;
                    i11 = ((api.T4.JsonReader) arg1).u();
                    block = 1; continue;
                case 31:
                    o1 = arg2;
                    l13 = Double.doubleToRawLongBits(((api.T4.JsonReader) arg1).O());
                    i10 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l13));
                    block = 1; continue;
                case 32:
                    o1 = arg2;
                    o9 = api.P4.ShapeStroke$c.values();
                    i13 = ((api.T4.JsonReader) arg1).e0();
                    i13 = i13 - i14;
                    o9 = ((Object[]) o9)[i13];
                    block = 1; continue;
                case 33:
                    o1 = arg2;
                    o8 = api.P4.ShapeStroke$b.values();
                    i13 = ((api.T4.JsonReader) arg1).e0();
                    i13 = i13 - i14;
                    o8 = ((Object[]) o8)[i13];
                    block = 1; continue;
                case 34:
                    o1 = arg2;
                    o12 = api.S4.AnimatableValueParser.h(arg1, arg2);
                    block = 1; continue;
                case 35:
                    o1 = arg2;
                    o7 = api.S4.AnimatableValueParser.e(arg1, arg2);
                    block = 1; continue;
                case 36:
                    o1 = arg2;
                    o6 = api.S4.AnimatableValueParser.c(arg1, arg2);
                    block = 1; continue;
                case 37:
                    o1 = arg2;
                    o2 = ((api.T4.JsonReader) arg1).q();
                    block = 1; continue;
                case 38:
                    if (o12 != null) { block = 40; continue; }
                case 39:
                    o0 = api.O4.AnimatableIntegerValue.$allocate();
                    o1 = api.V4.Keyframe.$allocate();
                    i4 = 100;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.V4.Keyframe) o1).$init(o4);
                    o1 = api.java.util.Collections.singletonList(o1);
                    ((api.O4.AnimatableIntegerValue) o0).$init(o1);
                    o12 = o0;
                case 40:
                    o13 = api.P4.ShapeStroke.$allocate();
                    o0 = o13;
                    o1 = o2;
                    o2 = o5;
                    o4 = o6;
                    o5 = o12;
                    o6 = o7;
                    o7 = o8;
                    o8 = o9;
                    i9 = i10;
                    i10 = i11;
                    ((api.P4.ShapeStroke) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, Float.intBitsToFloat(i9), i10);
                    return o13;
            }
        }
    }
}
