package lowered.W5;

/** FontCharacterParser.java (W5.m) */
public final class FontCharacterParser {
    /** LX5/c$a; */
    public static Object a;
    /** LX5/c$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o4 = "fFamily";
        o5 = "data";
        o0 = "ch";
        o1 = "size";
        o2 = "w";
        o3 = "style";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.FontCharacterParser.a = o0;
        o0 = "shapes";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.FontCharacterParser.b = o0;
        return;
    }

    /** a(LX5/c;Lcom/airbnb/lottie/h;)LR5/d; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i2 = 0, i4 = 0, i9 = 0, i10 = 0;
        long l2 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.X5.JsonReader) arg1).m();
                    i0 = 0;
                    o0 = null;
                    l2 = 0L;
                    i4 = 0;
                    o4 = null;
                    l5 = l2;
                    o7 = o4;
                    o8 = o7;
                    i2 = i0;
                    l3 = l5;
                case 1:
                    i9 = ((api.X5.JsonReader) arg1).p();
                    if (i9 == 0) { block = 23; continue; }
                case 2:
                    o9 = api.W5.FontCharacterParser.a;
                    i9 = ((api.X5.JsonReader) arg1).R(o9);
                    if (i9 == 0) { block = 22; continue; }
                case 3:
                    i10 = 1;
                    if (i9 == i10) { block = 21; continue; }
                case 4:
                    i10 = 2;
                    if (i9 == i10) { block = 20; continue; }
                case 5:
                    i10 = 3;
                    if (i9 == i10) { block = 19; continue; }
                case 6:
                    i10 = 4;
                    if (i9 == i10) { block = 18; continue; }
                case 7:
                    i10 = 5;
                    if (i9 == i10) { block = 9; continue; }
                case 8:
                    ((api.X5.JsonReader) arg1).X();
                    ((api.X5.JsonReader) arg1).x();
                    block = 1; continue;
                case 9:
                    ((api.X5.JsonReader) arg1).m();
                case 10:
                    i9 = ((api.X5.JsonReader) arg1).p();
                    if (i9 == 0) { block = 17; continue; }
                case 11:
                    o9 = api.W5.FontCharacterParser.b;
                    i9 = ((api.X5.JsonReader) arg1).R(o9);
                    if (i9 == 0) { block = 13; continue; }
                case 12:
                    ((api.X5.JsonReader) arg1).X();
                    ((api.X5.JsonReader) arg1).x();
                    block = 10; continue;
                case 13:
                    ((api.X5.JsonReader) arg1).i();
                case 14:
                    i9 = ((api.X5.JsonReader) arg1).p();
                    if (i9 == 0) { block = 16; continue; }
                case 15:
                    o9 = api.W5.ContentModelParser.a(arg1, arg2);
                    o9 = bridge.Runtime.cast(o9, api.T5.ShapeGroup.class);
                    ((api.java.util.List) o1).add(o9);
                    block = 14; continue;
                case 16:
                    ((api.X5.JsonReader) arg1).n();
                    block = 10; continue;
                case 17:
                    ((api.X5.JsonReader) arg1).k();
                    block = 1; continue;
                case 18:
                    o8 = ((api.X5.JsonReader) arg1).s();
                    block = 1; continue;
                case 19:
                    o7 = ((api.X5.JsonReader) arg1).s();
                    block = 1; continue;
                case 20:
                    l5 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    block = 1; continue;
                case 21:
                    l3 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    block = 1; continue;
                case 22:
                    o2 = ((api.X5.JsonReader) arg1).s();
                    i2 = ((api.java.lang.String) o2).charAt(i0);
                    block = 1; continue;
                case 23:
                    ((api.X5.JsonReader) arg1).k();
                    arg1 = api.R5.FontCharacter.$allocate();
                    o0 = arg1;
                    ((api.R5.FontCharacter) o0).$init(o1, i2, Double.longBitsToDouble(l3), Double.longBitsToDouble(l5), o7, o8);
                    return arg1;
            }
        }
    }
}
