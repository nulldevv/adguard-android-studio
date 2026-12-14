package lowered.U8;

/** U8.w */
public final class w {
    /** Ljava/lang/Throwable; */
    public Object e;
    public String i;

    /** I0(Lj7/g;Ljava/lang/Runnable;)Ljava/lang/Void; */
    public static Object I0(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.U8.w) self).P0();
        arg1 = api.e7.d.$allocate();
        ((api.e7.d) arg1).$init();
        throw (Throwable) arg1;
    }

    /** N()LP8/x0; */
    public static Object N(Object self) throws Throwable {
        return self;
    }

    /** P0()Ljava/lang/Void; */
    public static Object P0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U8.w) self).e;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Module with the Main dispatcher had failed to initialize";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.U8.w) self).i;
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
                    o2 = ((api.U8.w) self).e;
                    ((api.java.lang.IllegalStateException) o1).$init(o0, o2);
                    throw (Throwable) o1;
                case 5:
                    api.U8.v.d();
                    o0 = api.e7.d.$allocate();
                    ((api.e7.d) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** dispatch(Lj7/g;Ljava/lang/Runnable;)V */
    public static void dispatch(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.U8.w) self).I0(arg1, arg2);
        return;
    }

    /** isDispatchNeeded(Lj7/g;)Z */
    public static int isDispatchNeeded(Object self, Object arg1) throws Throwable {
        ((api.U8.w) self).P0();
        arg1 = api.e7.d.$allocate();
        ((api.e7.d) arg1).$init();
        throw (Throwable) arg1;
    }

    /** limitedParallelism(I)LP8/D; */
    public static Object limitedParallelism(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.U8.w) self).P0();
        oA1 = api.e7.d.$allocate();
        ((api.e7.d) oA1).$init();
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
                    o1 = ((api.U8.w) self).e;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ", cause=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.U8.w) self).e;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    block = 3; continue;
                case 2:
                    o1 = "";
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 93;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
