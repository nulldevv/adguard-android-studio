package lowered.S4;

/** RectangleShapeParser.java (S4.D) */
public final class RectangleShapeParser {
    /** LT4/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "r";
        o1 = "hd";
        o2 = "nm";
        o3 = "p";
        o4 = "s";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.T4.JsonReader$a.a(o0);
        api.S4.RectangleShapeParser.a = o0;
        return;
    }

    /** a(LT4/c;Lcom/airbnb/lottie/h;)LP4/k; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o3 = o0;
                    o4 = o3;
                    o5 = o4;
                    o6 = o5;
                    i7 = i1;
                case 1:
                    i0 = ((api.T4.JsonReader) arg1).o();
                    if (i0 == 0) { block = 13; continue; }
                case 2:
                    o0 = api.S4.RectangleShapeParser.a;
                    i0 = ((api.T4.JsonReader) arg1).S(o0);
                    if (i0 == 0) { block = 12; continue; }
                case 3:
                    i1 = 1;
                    if (i0 == i1) { block = 11; continue; }
                case 4:
                    i1 = 2;
                    if (i0 == i1) { block = 10; continue; }
                case 5:
                    i1 = 3;
                    if (i0 == i1) { block = 9; continue; }
                case 6:
                    i1 = 4;
                    if (i0 == i1) { block = 8; continue; }
                case 7:
                    ((api.T4.JsonReader) arg1).w();
                    block = 1; continue;
                case 8:
                    i7 = ((api.T4.JsonReader) arg1).u();
                    block = 1; continue;
                case 9:
                    o6 = api.S4.AnimatableValueParser.e(arg1, arg2);
                    block = 1; continue;
                case 10:
                    o5 = api.S4.AnimatableValueParser.i(arg1, arg2);
                    block = 1; continue;
                case 11:
                    o4 = api.S4.AnimatablePathValueParser.b(arg1, arg2);
                    block = 1; continue;
                case 12:
                    o3 = ((api.T4.JsonReader) arg1).q();
                    block = 1; continue;
                case 13:
                    arg1 = api.P4.RectangleShape.$allocate();
                    o2 = arg1;
                    ((api.P4.RectangleShape) o2).$init(o3, o4, o5, o6, i7);
                    return arg1;
            }
        }
    }
}
