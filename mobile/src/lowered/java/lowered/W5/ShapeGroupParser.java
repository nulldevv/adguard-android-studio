package lowered.W5;

/** ShapeGroupParser.java (W5.J) */
public final class ShapeGroupParser {
    /** LX5/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "hd";
        o1 = "it";
        o2 = "nm";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.ShapeGroupParser.a = o0;
        return;
    }

    /** a(LX5/c;Lcom/airbnb/lottie/h;)LT5/p; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.X5.JsonReader) arg1).p();
                    if (i3 == 0) { block = 13; continue; }
                case 2:
                    o3 = api.W5.ShapeGroupParser.a;
                    i3 = ((api.X5.JsonReader) arg1).R(o3);
                    if (i3 == 0) { block = 12; continue; }
                case 3:
                    i4 = 1;
                    if (i3 == i4) { block = 11; continue; }
                case 4:
                    i4 = 2;
                    if (i3 == i4) { block = 6; continue; }
                case 5:
                    ((api.X5.JsonReader) arg1).x();
                    block = 1; continue;
                case 6:
                    ((api.X5.JsonReader) arg1).i();
                case 7:
                    i3 = ((api.X5.JsonReader) arg1).p();
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    o3 = api.W5.ContentModelParser.a(arg1, arg2);
                    if (o3 == null) { block = 7; continue; }
                case 9:
                    ((api.java.util.List) o0).add(o3);
                    block = 7; continue;
                case 10:
                    ((api.X5.JsonReader) arg1).n();
                    block = 1; continue;
                case 11:
                    i2 = ((api.X5.JsonReader) arg1).v();
                    block = 1; continue;
                case 12:
                    o1 = ((api.X5.JsonReader) arg1).s();
                    block = 1; continue;
                case 13:
                    arg1 = api.T5.ShapeGroup.$allocate();
                    ((api.T5.ShapeGroup) arg1).$init(o1, o0, i2);
                    return arg1;
            }
        }
    }
}
