package lowered.S4;

/** CircleShapeParser.java (S4.f) */
public final class CircleShapeParser {
    /** LT4/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "hd";
        o1 = "d";
        o2 = "nm";
        o3 = "p";
        o4 = "s";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.T4.JsonReader$a.a(o0);
        api.S4.CircleShapeParser.a = o0;
        return;
    }

    /** a(LT4/c;Lcom/airbnb/lottie/h;I)LP4/b; */
    public static Object a(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    i2 = 3;
                    if (arg3 != i2) { block = 2; continue; }
                case 1:
                    arg3 = i1;
                    block = 3; continue;
                case 2:
                    arg3 = i0;
                case 3:
                    i3 = 0;
                    o3 = null;
                    i8 = arg3;
                    i9 = i0;
                    o5 = o3;
                    o6 = o5;
                    o7 = o6;
                case 4:
                    arg3 = ((api.T4.JsonReader) arg1).o();
                    if (arg3 == 0) { block = 18; continue; }
                case 5:
                    oA2 = api.S4.CircleShapeParser.a;
                    arg3 = ((api.T4.JsonReader) arg1).S(oA2);
                    if (arg3 == 0) { block = 17; continue; }
                case 6:
                    if (arg3 == i1) { block = 16; continue; }
                case 7:
                    i3 = 2;
                    if (arg3 == i3) { block = 15; continue; }
                case 8:
                    if (arg3 == i2) { block = 14; continue; }
                case 9:
                    i3 = 4;
                    if (arg3 == i3) { block = 11; continue; }
                case 10:
                    ((api.T4.JsonReader) arg1).T();
                    ((api.T4.JsonReader) arg1).w();
                    block = 4; continue;
                case 11:
                    arg3 = ((api.T4.JsonReader) arg1).e0();
                    if (arg3 != i2) { block = 13; continue; }
                case 12:
                    i8 = i1;
                    block = 4; continue;
                case 13:
                    i8 = i0;
                    block = 4; continue;
                case 14:
                    i9 = ((api.T4.JsonReader) arg1).u();
                    block = 4; continue;
                case 15:
                    o7 = api.S4.AnimatableValueParser.i(arg1, arg2);
                    block = 4; continue;
                case 16:
                    o6 = api.S4.AnimatablePathValueParser.b(arg1, arg2);
                    block = 4; continue;
                case 17:
                    o5 = ((api.T4.JsonReader) arg1).q();
                    block = 4; continue;
                case 18:
                    arg1 = api.P4.CircleShape.$allocate();
                    o4 = arg1;
                    ((api.P4.CircleShape) o4).$init(o5, o6, o7, i8, i9);
                    return arg1;
            }
        }
    }
}
