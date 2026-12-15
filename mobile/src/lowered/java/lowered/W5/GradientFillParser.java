package lowered.W5;

/** GradientFillParser.java (W5.p) */
public final class GradientFillParser {
    /** LX5/c$a; */
    public static Object a;
    /** LX5/c$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o6 = "r";
        o7 = "hd";
        o0 = "nm";
        o1 = "g";
        o2 = "o";
        o3 = "t";
        o4 = "s";
        o5 = "e";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.GradientFillParser.a = o0;
        o0 = "p";
        o1 = "k";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.GradientFillParser.b = o0;
        return;
    }

    /** a(LX5/c;Lcom/airbnb/lottie/h;)LT5/e; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.Path$FillType.WINDING;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o6 = o0;
                    o4 = o1;
                    o5 = o4;
                    o7 = o5;
                    o9 = o7;
                    o10 = o9;
                    i13 = i2;
                case 1:
                    i0 = ((api.X5.JsonReader) arg1).p();
                    if (i0 == 0) { block = 25; continue; }
                case 2:
                    o0 = api.W5.GradientFillParser.a;
                    i0 = ((api.X5.JsonReader) arg1).R(o0);
                    i2 = 1;
                    switch (i0) {
                        case 0: block = 24; continue;
                        case 1: block = 16; continue;
                        case 2: block = 15; continue;
                        case 3: block = 11; continue;
                        case 4: block = 10; continue;
                        case 5: block = 9; continue;
                        case 6: block = 5; continue;
                        case 7: block = 4; continue;
                    }
                case 3:
                    ((api.X5.JsonReader) arg1).X();
                    ((api.X5.JsonReader) arg1).x();
                    block = 1; continue;
                case 4:
                    i13 = ((api.X5.JsonReader) arg1).v();
                    block = 1; continue;
                case 5:
                    i0 = ((api.X5.JsonReader) arg1).e0();
                    if (i0 != i2) { block = 8; continue; }
                case 6:
                    o0 = api.android.graphics.Path$FillType.WINDING;
                case 7:
                    o6 = o0;
                    block = 1; continue;
                case 8:
                    o0 = api.android.graphics.Path$FillType.EVEN_ODD;
                    block = 7; continue;
                case 9:
                    o10 = api.W5.AnimatableValueParser.i(arg1, arg2);
                    block = 1; continue;
                case 10:
                    o9 = api.W5.AnimatableValueParser.i(arg1, arg2);
                    block = 1; continue;
                case 11:
                    i0 = ((api.X5.JsonReader) arg1).e0();
                    if (i0 != i2) { block = 14; continue; }
                case 12:
                    o0 = api.T5.GradientType.LINEAR;
                case 13:
                    o5 = o0;
                    block = 1; continue;
                case 14:
                    o0 = api.T5.GradientType.RADIAL;
                    block = 13; continue;
                case 15:
                    o1 = api.W5.AnimatableValueParser.h(arg1, arg2);
                    block = 1; continue;
                case 16:
                    ((api.X5.JsonReader) arg1).m();
                    i0 = -1;
                case 17:
                    i3 = ((api.X5.JsonReader) arg1).p();
                    if (i3 == 0) { block = 23; continue; }
                case 18:
                    o3 = api.W5.GradientFillParser.b;
                    i3 = ((api.X5.JsonReader) arg1).R(o3);
                    if (i3 == 0) { block = 22; continue; }
                case 19:
                    if (i3 == i2) { block = 21; continue; }
                case 20:
                    ((api.X5.JsonReader) arg1).X();
                    ((api.X5.JsonReader) arg1).x();
                    block = 17; continue;
                case 21:
                    o7 = api.W5.AnimatableValueParser.g(arg1, arg2, i0);
                    block = 17; continue;
                case 22:
                    i0 = ((api.X5.JsonReader) arg1).e0();
                    block = 17; continue;
                case 23:
                    ((api.X5.JsonReader) arg1).k();
                    block = 1; continue;
                case 24:
                    o4 = ((api.X5.JsonReader) arg1).s();
                    block = 1; continue;
                case 25:
                    if (o1 != null) { block = 27; continue; }
                case 26:
                    arg1 = api.S5.AnimatableIntegerValue.$allocate();
                    arg2 = api.Z5.Keyframe.$allocate();
                    i0 = 100;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.Z5.Keyframe) arg2).$init(o0);
                    arg2 = api.java.util.Collections.singletonList(arg2);
                    ((api.S5.AnimatableIntegerValue) arg1).$init(arg2);
                    o8 = arg1;
                    block = 28; continue;
                case 27:
                    o8 = o1;
                case 28:
                    arg1 = api.T5.GradientFill.$allocate();
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    o3 = arg1;
                    ((api.T5.GradientFill) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, o12, i13);
                    return arg1;
            }
        }
    }
}
