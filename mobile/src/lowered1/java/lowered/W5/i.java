package lowered.W5;

/** W5.i */
public final class i {
    /** LW5/i; */
    public static Object a;
    /** LX5/c$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        o0 = api.W5.i.$allocate();
        ((api.W5.i) o0).$init();
        api.W5.i.a = o0;
        o10 = "sw";
        o11 = "of";
        o1 = "t";
        o2 = "f";
        o3 = "s";
        o4 = "j";
        o5 = "tr";
        o6 = "lh";
        o7 = "ls";
        o8 = "fc";
        o9 = "sc";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11};
        o0 = api.X5.c$a.a(o0);
        api.W5.i.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LX5/c;F)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        arg1 = ((api.W5.i) self).b(arg1, Float.intBitsToFloat(bits2));
        return arg1;
    }

    /** b(LX5/c;F)LR5/b; */
    public static Object b(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.R5.b$a.CENTER;
                    ((api.X5.c) arg1).m();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    o9 = o0;
                    o6 = o1;
                    o7 = o6;
                    i8 = i2;
                    i11 = i8;
                    i12 = i11;
                    i15 = i12;
                    i10 = i3;
                    i13 = i10;
                    i14 = i13;
                    i16 = i4;
                case 1:
                    i0 = ((api.X5.c) arg1).p();
                    if (i0 == 0) { block = 18; continue; }
                case 2:
                    o0 = api.W5.i.b;
                    o1 = arg1;
                    i0 = ((api.X5.c) o1).R(o0);
                    switch (i0) {
                        case 0: block = 17; continue;
                        case 1: block = 16; continue;
                        case 2: block = 15; continue;
                        case 3: block = 11; continue;
                        case 4: block = 10; continue;
                        case 5: block = 9; continue;
                        case 6: block = 8; continue;
                        case 7: block = 7; continue;
                        case 8: block = 6; continue;
                        case 9: block = 5; continue;
                        case 10: block = 4; continue;
                    }
                case 3:
                    ((api.X5.c) arg1).X();
                    ((api.X5.c) arg1).x();
                    block = 1; continue;
                case 4:
                    i16 = ((api.X5.c) arg1).v();
                    block = 1; continue;
                case 5:
                    l2 = Double.doubleToRawLongBits(((api.X5.c) arg1).O());
                    i15 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    block = 1; continue;
                case 6:
                    i14 = api.W5.s.d(arg1);
                    block = 1; continue;
                case 7:
                    i13 = api.W5.s.d(arg1);
                    block = 1; continue;
                case 8:
                    l2 = Double.doubleToRawLongBits(((api.X5.c) arg1).O());
                    i12 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    block = 1; continue;
                case 9:
                    l2 = Double.doubleToRawLongBits(((api.X5.c) arg1).O());
                    i11 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    block = 1; continue;
                case 10:
                    i10 = ((api.X5.c) arg1).e0();
                    block = 1; continue;
                case 11:
                    i0 = ((api.X5.c) arg1).e0();
                    o9 = api.R5.b$a.CENTER;
                    i2 = ((api.java.lang.Enum) o9).ordinal();
                    if (i0 > i2) { block = 1; continue; }
                case 12:
                    if (i0 >= 0) { block = 14; continue; }
                case 13:
                    block = 1; continue;
                case 14:
                    o2 = api.R5.b$a.values();
                    o9 = ((Object[]) o2)[i0];
                    block = 1; continue;
                case 15:
                    l2 = Double.doubleToRawLongBits(((api.X5.c) arg1).O());
                    i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    block = 1; continue;
                case 16:
                    o7 = ((api.X5.c) arg1).s();
                    block = 1; continue;
                case 17:
                    o6 = ((api.X5.c) arg1).s();
                    block = 1; continue;
                case 18:
                    o1 = arg1;
                    ((api.X5.c) arg1).k();
                    o0 = api.R5.b.$allocate();
                    o5 = o0;
                    ((api.R5.b) o5).$init(o6, o7, Float.intBitsToFloat(i8), o9, i10, Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), i13, i14, Float.intBitsToFloat(i15), i16);
                    return o0;
            }
        }
    }
}
