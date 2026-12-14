package lowered.S4;

/** S4.z */
public final class z {

    /** a(LT4/c;Lcom/airbnb/lottie/h;)LL4/i; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i0 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T4.c) arg1).J();
                    o1 = api.T4.c$b.BEGIN_OBJECT;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    i5 = i0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    i3 = Float.floatToRawIntBits(api.U4.h.e());
                    o4 = api.S4.A.a;
                    i6 = 0;
                    o6 = null;
                    o1 = arg1;
                    o2 = arg2;
                    arg1 = api.S4.t.c(o1, o2, Float.intBitsToFloat(i3), o4, i5, i6);
                    o0 = api.L4.i.$allocate();
                    ((api.L4.i) o0).$init(arg2, arg1);
                    return o0;
            }
        }
    }
}
