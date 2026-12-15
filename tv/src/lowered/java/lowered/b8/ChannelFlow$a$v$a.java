package lowered.b8;

/** ChannelFlow.kt (b8.v$a) */
public final class ChannelFlow$a$v$a {
    public int e;
    /** Ljava/lang/Object; */
    public Object i;
    /** La8/f; */
    public Object j;

    /** <init>(La8/f;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.b8.ChannelFlow$a$v$a) self).j = arg1;
        iA1 = 2;
        ((api.t6.ContinuationImpl$l) self).$init(iA1, arg2);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.b8.ChannelFlow$a$v$a.$allocate();
        o1 = ((api.b8.ChannelFlow$a$v$a) self).j;
        ((api.b8.ChannelFlow$a$v$a) o0).$init(o1, arg2);
        ((api.b8.ChannelFlow$a$v$a) o0).i = arg1;
        return o0;
    }

    /** d(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.b8.ChannelFlow$a$v$a) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.b8.ChannelFlow$a$v$a.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.b8.ChannelFlow$a$v$a) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.b8.ChannelFlow$a$v$a) self).d(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s6.b.d();
                    i1 = ((api.b8.ChannelFlow$a$v$a) self).e;
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    api.m6.Result$p.b(arg1);
                    block = 6; continue;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    api.m6.Result$p.b(arg1);
                    arg1 = ((api.b8.ChannelFlow$a$v$a) self).i;
                    o1 = ((api.b8.ChannelFlow$a$v$a) self).j;
                    ((api.b8.ChannelFlow$a$v$a) self).e = i2;
                    arg1 = ((api.a8.FlowCollector) o1).emit(arg1, self);
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }
}
