package lowered.c8;

/** MainDispatchers.kt (c8.w) */
public final class MainDispatchers$w {
    /** Ljava/lang/Throwable; */
    public Object cause;
    public String errorHint;

    /** D0(Lr6/g;Ljava/lang/Runnable;)Ljava/lang/Void; */
    public static Object D0(Object self, Object context, Object arg2) throws Throwable {
        ((api.c8.MainDispatchers$w) self).H0();
        context = api.m6.ExceptionsH.$allocate();
        ((api.m6.ExceptionsH) context).$init();
        throw (Throwable) context;
    }

    /** H0()Ljava/lang/Void; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.MainDispatchers$w) self).cause;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Module with the Main dispatcher had failed to initialize";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.c8.MainDispatchers$w) self).errorHint;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = ". ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = "";
                case 4:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = ((api.c8.MainDispatchers$w) self).cause;
                    ((api.java.lang.IllegalStateException) o1).$init(o0, o2);
                    throw (Throwable) o1;
                case 5:
                    api.c8.MainDispatchers$v.d();
                    o0 = api.m6.ExceptionsH.$allocate();
                    ((api.m6.ExceptionsH) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** N()LX7/x0; */
    public static Object getImmediate(Object self) throws Throwable {
        return self;
    }

    /** dispatch(Lr6/g;Ljava/lang/Runnable;)V */
    public static void dispatch(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.c8.MainDispatchers$w) self).D0(arg1, arg2);
        return;
    }

    /** isDispatchNeeded(Lr6/g;)Z */
    public static int isDispatchNeeded(Object self, Object context) throws Throwable {
        ((api.c8.MainDispatchers$w) self).H0();
        context = api.m6.ExceptionsH.$allocate();
        ((api.m6.ExceptionsH) context).$init();
        throw (Throwable) context;
    }

    /** limitedParallelism(I)LX7/D; */
    public static Object limitedParallelism(Object self, int parallelism) throws Throwable {
        Object oA1 = null;
        ((api.c8.MainDispatchers$w) self).H0();
        oA1 = api.m6.ExceptionsH.$allocate();
        ((api.m6.ExceptionsH) oA1).$init();
        throw (Throwable) oA1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Dispatchers.Main[missing";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.c8.MainDispatchers$w) self).cause;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ", cause=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.c8.MainDispatchers$w) self).cause;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    block = 3; continue;
                case 2:
                    o1 = "";
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 93;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
