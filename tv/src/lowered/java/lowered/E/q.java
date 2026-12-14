package lowered.E;

/** E.q */
public final class q {

    /** a(LE/p;)LE/p; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.E.p) arg1).b();
                    o2 = api.E.p.m;
                    o2 = ((api.E.p$a) o2).c();
                    i1 = ((api.arrays.byte$1) o1).$equals(o2);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    i1 = ((api.E.p) arg1).f();
                    i2 = -1;
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    o1 = ((api.E.p) arg1).c();
                    o2 = "";
                    i1 = api.kotlin.jvm.internal.p.a(o1, o2);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return o0;
                case 8:
                    o0 = api.E.p.$allocate();
                    o3 = ((api.E.p) arg1).b();
                    i4 = ((api.E.p) arg1).f();
                    o5 = ((api.E.p) arg1).c();
                    i6 = ((api.E.p) arg1).d();
                    i7 = ((api.E.p) arg1).e();
                    o2 = o0;
                    ((api.E.p) o2).$init(o3, i4, o5, i6, i7);
                    return o0;
            }
        }
    }
}
