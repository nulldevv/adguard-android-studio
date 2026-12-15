package lowered.X7;

/** CoroutineStart.kt (X7.I) */
public final class CoroutineStart {
    /** [LX7/I; */
    public static Object[] $VALUES;
    /** LX7/I; */
    public static Object ATOMIC;
    /** LX7/I; */
    public static Object DEFAULT;
    /** LX7/I; */
    public static Object LAZY;
    /** LX7/I; */
    public static Object UNDISPATCHED;

    /** $values()[LX7/I; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.X7.CoroutineStart.DEFAULT;
        o1 = api.X7.CoroutineStart.LAZY;
        o2 = api.X7.CoroutineStart.ATOMIC;
        o3 = api.X7.CoroutineStart.UNDISPATCHED;
        o0 = new api.X7.CoroutineStart[] {(api.X7.CoroutineStart) o0, (api.X7.CoroutineStart) o1, (api.X7.CoroutineStart) o2, (api.X7.CoroutineStart) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.X7.CoroutineStart.$allocate();
        o1 = "DEFAULT";
        i2 = 0;
        o2 = null;
        ((api.X7.CoroutineStart) o0).$init(o1, i2);
        api.X7.CoroutineStart.DEFAULT = o0;
        o0 = api.X7.CoroutineStart.$allocate();
        o1 = "LAZY";
        i2 = 1;
        ((api.X7.CoroutineStart) o0).$init(o1, i2);
        api.X7.CoroutineStart.LAZY = o0;
        o0 = api.X7.CoroutineStart.$allocate();
        o1 = "ATOMIC";
        i2 = 2;
        ((api.X7.CoroutineStart) o0).$init(o1, i2);
        api.X7.CoroutineStart.ATOMIC = o0;
        o0 = api.X7.CoroutineStart.$allocate();
        o1 = "UNDISPATCHED";
        i2 = 3;
        ((api.X7.CoroutineStart) o0).$init(o1, i2);
        api.X7.CoroutineStart.UNDISPATCHED = o0;
        o0 = api.X7.CoroutineStart.$values();
        api.X7.CoroutineStart.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** isLazy$annotations()V */
    public static void isLazy$annotations() throws Throwable {
        return;
    }

    /** valueOf(Ljava/lang/String;)LX7/I; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.X7.CoroutineStart.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.X7.CoroutineStart.class);
        return arg1;
    }

    /** values()[LX7/I; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.X7.CoroutineStart.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.X7.CoroutineStart[].class);
        return o0;
    }

    /** invoke(Lkotlin/jvm/functions/Function1;Lr6/d;)V */
    public static void invoke(Object self, Object arg1, Object completion) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.CoroutineStart$a.a;
                    i1 = ((api.java.lang.Enum) self).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    iA1 = 4;
                    if (i0 != iA1) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    api.d8.Undispatched.a(arg1, completion);
                    block = 9; continue;
                case 7:
                    api.r6.Continuation$f.a(arg1, completion);
                    block = 9; continue;
                case 8:
                    api.d8.Cancellable.b(arg1, completion);
                case 9:
                    return;
            }
        }
    }

    /** invoke(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lr6/d;)V */
    public static void invoke2(Object self, Object arg1, Object receiver, Object completion) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.CoroutineStart$a.a;
                    i1 = ((api.java.lang.Enum) self).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    iA1 = 4;
                    if (i0 != iA1) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    api.d8.Undispatched.b(arg1, receiver, completion);
                    block = 9; continue;
                case 7:
                    api.r6.Continuation$f.b(arg1, receiver, completion);
                    block = 9; continue;
                case 8:
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = arg1;
                    o1 = receiver;
                    o2 = completion;
                    api.d8.Cancellable.e(o0, o1, o2, o3, i4, o5);
                case 9:
                    return;
            }
        }
    }

    /** isLazy()Z */
    public static int isLazy(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.CoroutineStart.LAZY;
                    if (self != o0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }
}
