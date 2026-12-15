package lowered.S4;

/** PolystarShapeParser.java (S4.C) */
public final class PolystarShapeParser {
    /** LT4/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        o9 = "hd";
        o10 = "d";
        o0 = "nm";
        o1 = "sy";
        o2 = "pt";
        o3 = "p";
        o4 = "r";
        o5 = "or";
        o6 = "os";
        o7 = "ir";
        o8 = "is";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10};
        o0 = api.T4.JsonReader$a.a(o0);
        api.S4.PolystarShapeParser.a = o0;
        return;
    }

    /** a(LT4/c;Lcom/airbnb/lottie/h;I)LP4/j; */
    public static Object a(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 3;
                    i5 = arg3;
                    if (i5 != i4) { block = 2; continue; }
                case 1:
                    i5 = i2;
                    block = 3; continue;
                case 2:
                    i5 = i3;
                case 3:
                    i6 = 0;
                    o6 = null;
                    i17 = i3;
                    i18 = i5;
                    o8 = o6;
                    o9 = o8;
                    o10 = o9;
                    o11 = o10;
                    o12 = o11;
                    o13 = o12;
                    o14 = o13;
                    o15 = o14;
                    o16 = o15;
                case 4:
                    i5 = ((api.T4.JsonReader) arg1).o();
                    if (i5 == 0) { block = 20; continue; }
                case 5:
                    o5 = api.S4.PolystarShapeParser.a;
                    i5 = ((api.T4.JsonReader) o0).S(o5);
                    switch (i5) {
                        case 0: block = 19; continue;
                        case 1: block = 18; continue;
                        case 2: block = 17; continue;
                        case 3: block = 16; continue;
                        case 4: block = 15; continue;
                        case 5: block = 14; continue;
                        case 6: block = 13; continue;
                        case 7: block = 12; continue;
                        case 8: block = 11; continue;
                        case 9: block = 10; continue;
                        case 10: block = 7; continue;
                    }
                case 6:
                    ((api.T4.JsonReader) arg1).T();
                    ((api.T4.JsonReader) arg1).w();
                    block = 4; continue;
                case 7:
                    i5 = ((api.T4.JsonReader) arg1).e0();
                    if (i5 != i4) { block = 9; continue; }
                case 8:
                    i18 = i2;
                    block = 4; continue;
                case 9:
                    i18 = i3;
                    block = 4; continue;
                case 10:
                    i17 = ((api.T4.JsonReader) arg1).u();
                    block = 4; continue;
                case 11:
                    o15 = api.S4.AnimatableValueParser.f(o0, o1, i3);
                    block = 4; continue;
                case 12:
                    o13 = api.S4.AnimatableValueParser.e(arg1, arg2);
                    block = 4; continue;
                case 13:
                    o16 = api.S4.AnimatableValueParser.f(o0, o1, i3);
                    block = 4; continue;
                case 14:
                    o14 = api.S4.AnimatableValueParser.e(arg1, arg2);
                    block = 4; continue;
                case 15:
                    o12 = api.S4.AnimatableValueParser.f(o0, o1, i3);
                    block = 4; continue;
                case 16:
                    o11 = api.S4.AnimatablePathValueParser.b(arg1, arg2);
                    block = 4; continue;
                case 17:
                    o10 = api.S4.AnimatableValueParser.f(o0, o1, i3);
                    block = 4; continue;
                case 18:
                    i5 = ((api.T4.JsonReader) arg1).e0();
                    o9 = api.P4.PolystarShape$a.forValue(i5);
                    block = 4; continue;
                case 19:
                    o8 = ((api.T4.JsonReader) arg1).q();
                    block = 4; continue;
                case 20:
                    o0 = api.P4.PolystarShape.$allocate();
                    o7 = o0;
                    ((api.P4.PolystarShape) o7).$init(o8, o9, o10, o11, o12, o13, o14, o15, o16, i17, i18);
                    return o0;
            }
        }
    }
}
