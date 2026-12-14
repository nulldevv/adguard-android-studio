package lowered.P8;

/** P8.h */
public final class h {

    /** a(Lj7/g;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Thread.currentThread();
                    o1 = api.j7.e.h;
                    o1 = ((api.j7.g) arg1).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.j7.e.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.P8.I0.a;
                    o1 = ((api.P8.I0) o1).b();
                    o2 = api.P8.g0.e;
                    arg1 = ((api.j7.g) arg1).plus(o1);
                    arg1 = api.P8.C.d(o2, arg1);
                    block = 13; continue;
                case 2:
                    i2 = (o1 instanceof api.P8.X ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.P8.X.class);
                    block = 5; continue;
                case 4:
                    o1 = o3;
                case 5:
                    if (o1 == null) { block = 11; continue; }
                case 6:
                    i2 = ((api.P8.X) o1).X0();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o3 = o1;
                case 8:
                    if (o3 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o1 = o3;
                    block = 12; continue;
                case 11:
                    o1 = api.P8.I0.a;
                    o1 = ((api.P8.I0) o1).a();
                case 12:
                    o2 = api.P8.g0.e;
                    arg1 = api.P8.C.d(o2, arg1);
                case 13:
                    o2 = api.P8.e.$allocate();
                    ((api.P8.e) o2).$init(arg1, o0, o1);
                    arg1 = api.P8.I.DEFAULT;
                    ((api.P8.a) o2).I0(arg1, o2, arg2);
                    arg1 = ((api.P8.e) o2).J0();
                    return arg1;
            }
        }
    }

    /** b(Lj7/g;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object b(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.j7.h.e;
                case 2:
                    arg1 = api.P8.g.c(arg1, arg2);
                    return arg1;
            }
        }
    }
}
