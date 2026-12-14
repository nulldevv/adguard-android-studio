package lowered.b8;

/** b8.f */
public abstract class f {
    /** La8/e; */
    public Object k;

    /** m(La8/f;Lr6/d;)Ljava/lang/Object; */
    public abstract Object m(Object arg1, Object arg2);

    /** <init>(La8/e;Lr6/g;ILZ7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.b8.d) self).$init(arg2, arg3, arg4);
        ((api.b8.f) self).k = arg1;
        return;
    }

    /** j(Lb8/f;La8/f;Lr6/d;)Ljava/lang/Object; */
    public static Object j(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b8.d) arg1).i;
                    i1 = -3;
                    if (i0 != i1) { block = 9; continue; }
                case 1:
                    o0 = ((api.r6.d) arg3).getContext();
                    o1 = ((api.b8.d) arg1).e;
                    o1 = ((api.r6.g) o0).plus(o1);
                    i2 = api.kotlin.jvm.internal.p.a(o1, o0);
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.b8.f) arg1).m(arg2, arg3);
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    arg1 = api.m6.E.a;
                    return arg1;
                case 5:
                    o2 = api.r6.e.h;
                    o3 = ((api.r6.g) o1).get(o2);
                    o0 = ((api.r6.g) o0).get(o2);
                    i0 = api.kotlin.jvm.internal.p.a(o3, o0);
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    arg1 = ((api.b8.f) arg1).l(arg2, o1, arg3);
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 8; continue; }
                case 7:
                    return arg1;
                case 8:
                    arg1 = api.m6.E.a;
                    return arg1;
                case 9:
                    arg1 = ((api.b8.d) arg1).$parent$collect(arg2, arg3);
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 11; continue; }
                case 10:
                    return arg1;
                case 11:
                    arg1 = api.m6.E.a;
                    return arg1;
            }
        }
    }

    /** k(Lb8/f;LZ7/r;Lr6/d;)Ljava/lang/Object; */
    public static Object k(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b8.s.$allocate();
                    ((api.b8.s) o0).$init(arg2);
                    arg1 = ((api.b8.f) arg1).m(o0, arg3);
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.m6.E.a;
                    return arg1;
            }
        }
    }

    /** collect(La8/f;Lr6/d;)Ljava/lang/Object; */
    public static Object collect(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.b8.f.j(self, arg1, arg2);
        return arg1;
    }

    /** e(LZ7/r;Lr6/d;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.b8.f.k(self, arg1, arg2);
        return arg1;
    }

    /** l(La8/f;Lr6/g;Lr6/d;)Ljava/lang/Object; */
    public static Object l(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r6.d) arg3).getContext();
                    o2 = api.b8.e.a(arg1, o0);
                    o4 = api.b8.f$a.$allocate();
                    iA1 = 0;
                    arg1 = null;
                    ((api.b8.f$a) o4).$init(self, arg1);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    o1 = arg2;
                    o5 = arg3;
                    arg1 = api.b8.e.c(o1, o2, o3, o4, o5, i6, o7);
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.m6.E.a;
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.b8.f) self).k;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = " -> ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.b8.d) self).$parent$$toString();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
