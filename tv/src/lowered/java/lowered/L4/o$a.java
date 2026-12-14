package lowered.L4;

/** L4.o$a */
public final class o$a {
    /** LV4/b; */
    public Object d;
    /** LV4/c; */
    public Object e;
    /** LN4/b; */
    public Object f;
    /** LL4/o; */
    public Object g;

    /** <init>(LL4/o;LV4/b;LV4/c;LN4/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.L4.o$a) self).g = arg1;
        ((api.L4.o$a) self).d = arg2;
        ((api.L4.o$a) self).e = arg3;
        ((api.L4.o$a) self).f = arg4;
        ((api.V4.c) self).$init();
        return;
    }

    /** a(LV4/b;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.L4.o$a) self).d(arg1);
        return arg1;
    }

    /** d(LV4/b;)LN4/b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L4.o$a) self).d;
                    i1 = Float.floatToRawIntBits(((api.V4.b) arg1).f());
                    i2 = Float.floatToRawIntBits(((api.V4.b) arg1).a());
                    o3 = ((api.V4.b) arg1).g();
                    o3 = bridge.Runtime.cast(o3, api.N4.b.class);
                    o3 = ((api.N4.b) o3).a;
                    o4 = ((api.V4.b) arg1).b();
                    o4 = bridge.Runtime.cast(o4, api.N4.b.class);
                    o4 = ((api.N4.b) o4).a;
                    i5 = Float.floatToRawIntBits(((api.V4.b) arg1).d());
                    i6 = Float.floatToRawIntBits(((api.V4.b) arg1).c());
                    i7 = Float.floatToRawIntBits(((api.V4.b) arg1).e());
                    ((api.V4.b) o0).h(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), o3, o4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    o0 = ((api.L4.o$a) self).e;
                    o1 = ((api.L4.o$a) self).d;
                    o0 = ((api.V4.c) o0).a(o1);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i0 = Float.floatToRawIntBits(((api.V4.b) arg1).c());
                    i1 = 0x3f800000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.V4.b) arg1).b();
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.N4.b.class);
                    block = 4; continue;
                case 3:
                    arg1 = ((api.V4.b) arg1).g();
                    block = 2; continue;
                case 4:
                    o1 = ((api.L4.o$a) self).f;
                    o3 = ((api.N4.b) arg1).b;
                    i4 = Float.floatToRawIntBits(((api.N4.b) arg1).c);
                    o5 = ((api.N4.b) arg1).d;
                    i6 = ((api.N4.b) arg1).e;
                    i7 = Float.floatToRawIntBits(((api.N4.b) arg1).f);
                    i8 = Float.floatToRawIntBits(((api.N4.b) arg1).g);
                    i9 = ((api.N4.b) arg1).h;
                    i10 = ((api.N4.b) arg1).i;
                    i11 = Float.floatToRawIntBits(((api.N4.b) arg1).j);
                    i12 = ((api.N4.b) arg1).k;
                    ((api.N4.b) o1).a(o2, o3, Float.intBitsToFloat(i4), o5, i6, Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), i9, i10, Float.intBitsToFloat(i11), i12);
                    arg1 = ((api.L4.o$a) self).f;
                    return arg1;
            }
        }
    }
}
