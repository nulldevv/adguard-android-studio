package lowered.W5;

/** ShapeTrimPathParser.java (W5.M) */
public final class ShapeTrimPathParser {
    /** LX5/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o4 = "m";
        o5 = "hd";
        o0 = "s";
        o1 = "e";
        o2 = "o";
        o3 = "nm";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.ShapeTrimPathParser.a = o0;
        return;
    }

    /** a(LX5/c;Lcom/airbnb/lottie/h;)LT5/s; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i8 = 0;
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
                    o7 = o6;
                    i8 = i1;
                case 1:
                    i0 = ((api.X5.JsonReader) arg1).p();
                    if (i0 == 0) { block = 15; continue; }
                case 2:
                    o0 = api.W5.ShapeTrimPathParser.a;
                    i0 = ((api.X5.JsonReader) arg1).R(o0);
                    if (i0 == 0) { block = 14; continue; }
                case 3:
                    i2 = 1;
                    if (i0 == i2) { block = 13; continue; }
                case 4:
                    i2 = 2;
                    if (i0 == i2) { block = 12; continue; }
                case 5:
                    i2 = 3;
                    if (i0 == i2) { block = 11; continue; }
                case 6:
                    i2 = 4;
                    if (i0 == i2) { block = 10; continue; }
                case 7:
                    i2 = 5;
                    if (i0 == i2) { block = 9; continue; }
                case 8:
                    ((api.X5.JsonReader) arg1).x();
                    block = 1; continue;
                case 9:
                    i8 = ((api.X5.JsonReader) arg1).v();
                    block = 1; continue;
                case 10:
                    i0 = ((api.X5.JsonReader) arg1).e0();
                    o4 = api.T5.ShapeTrimPath$a.forId(i0);
                    block = 1; continue;
                case 11:
                    o3 = ((api.X5.JsonReader) arg1).s();
                    block = 1; continue;
                case 12:
                    o7 = api.W5.AnimatableValueParser.f(arg1, arg2, i1);
                    block = 1; continue;
                case 13:
                    o6 = api.W5.AnimatableValueParser.f(arg1, arg2, i1);
                    block = 1; continue;
                case 14:
                    o5 = api.W5.AnimatableValueParser.f(arg1, arg2, i1);
                    block = 1; continue;
                case 15:
                    arg1 = api.T5.ShapeTrimPath.$allocate();
                    o2 = arg1;
                    ((api.T5.ShapeTrimPath) o2).$init(o3, o4, o5, o6, o7, i8);
                    return arg1;
            }
        }
    }
}
