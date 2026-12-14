package lowered.e8;

/** e8.f */
public final class f {
    public int i;
    public int j;
    public long k;
    public String l;
    /** Le8/a; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l3 = 0L;
        i6 = 15;
        i7 = 0;
        o7 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        l3 = 0L;
        i5 = 0;
        o5 = null;
        o0 = self;
        ((api.e8.f) o0).$init(i1, i2, l3, o5, i6, o7);
        return;
    }

    /** <init>(IIJLjava/lang/String;)V */
    public static void initialize$2(Object self, int arg1, int arg2, long arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        ((api.X7.d0) self).$init();
        ((api.e8.f) self).i = arg1;
        ((api.e8.f) self).j = arg2;
        ((api.e8.f) self).k = arg3;
        ((api.e8.f) self).l = arg4;
        oA1 = ((api.e8.f) self).N();
        ((api.e8.f) self).m = oA1;
        return;
    }

    /** <init>(IIJLjava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, int arg2, long arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o2 = null, oA2 = null;
        int iA3 = 0, iA4 = 0, iA7 = 0;
        long l0 = 0L, lA5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg5 & 1;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.e8.l.c;
                case 2:
                    iA7 = arg5 & 2;
                    if (iA7 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.e8.l.d;
                case 4:
                    iA7 = arg2;
                    arg2 = arg5 & 4;
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    arg3 = api.e8.l.e;
                case 6:
                    l0 = arg3;
                    arg2 = arg5 & 8;
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    arg4 = "CoroutineScheduler";
                case 8:
                    o2 = arg4;
                    oA2 = self;
                    iA3 = arg1;
                    iA4 = iA7;
                    lA5 = l0;
                    arg6 = o2;
                    ((api.e8.f) oA2).$init(iA3, iA4, lA5, arg6);
                    return;
            }
        }
    }

    /** A0(Ljava/lang/Runnable;Le8/i;Z)V */
    public static void A0(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.e8.f) self).m;
        ((api.e8.a) o0).B(arg1, arg2, arg3);
        return;
    }

    /** N()Le8/a; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0;
        long l3 = 0L;
        o6 = api.e8.a.$allocate();
        i1 = ((api.e8.f) self).i;
        i2 = ((api.e8.f) self).j;
        l3 = ((api.e8.f) self).k;
        o5 = ((api.e8.f) self).l;
        o0 = o6;
        ((api.e8.a) o0).$init(i1, i2, l3, o5);
        return o6;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e8.f) self).m;
        ((api.e8.a) o0).close();
        return;
    }

    /** dispatch(Lr6/g;Ljava/lang/Runnable;)V */
    public static void dispatch(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = ((api.e8.f) self).m;
        i4 = 6;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o1 = arg2;
        api.e8.a.J(o0, o1, o2, i3, i4, o5);
        return;
    }

    /** dispatchYield(Lr6/g;Ljava/lang/Runnable;)V */
    public static void dispatchYield(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = ((api.e8.f) self).m;
        i4 = 2;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        i3 = 1;
        o1 = arg2;
        api.e8.a.J(o0, o1, o2, i3, i4, o5);
        return;
    }
}
