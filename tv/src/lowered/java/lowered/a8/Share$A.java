package lowered.a8;

/** Share.kt (a8.A) */
public final class Share$A {
    /** La8/f; */
    public Object collector;
    /** Lkotlin/jvm/functions/Function2; */
    public Object action;

    /** b(Lr6/d;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.a8.Share$a ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.a8.Share$a.class);
                    i1 = ((api.a8.Share$a) o0).l;
                    i2 = -2147483648;
                    i3 = i1 & i2;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i1 = i1 - i2;
                    ((api.a8.Share$a) o0).l = i1;
                    block = 4; continue;
                case 3:
                    o0 = api.a8.Share$a.$allocate();
                    ((api.a8.Share$a) o0).$init(self, arg1);
                case 4:
                    arg1 = ((api.a8.Share$a) o0).j;
                    o1 = api.s6.b.d();
                    i2 = ((api.a8.Share$a) o0).l;
                    i3 = 2;
                    i4 = 1;
                    if (i2 == 0) { block = 13; continue; }
                case 5:
                    if (i2 == i4) { block = 9; continue; }
                case 6:
                    if (i2 != i3) { block = 8; continue; }
                case 7:
                    api.m6.Result$p.b(arg1);
                    block = 21; continue;
                case 8:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 9:
                    o2 = ((api.a8.Share$a) o0).i;
                    o2 = bridge.Runtime.cast(o2, api.b8.SafeCollector$p.class);
                    o4 = ((api.a8.Share$a) o0).e;
                    o4 = bridge.Runtime.cast(o4, api.a8.Share$A.class);
                case 10:
                    try {
                        api.m6.Result$p.b(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 18; continue;
                case 12:
                    arg1 = caughtError;
                    block = 23; continue;
                case 13:
                    api.m6.Result$p.b(arg1);
                    o2 = api.b8.SafeCollector$p.$allocate();
                    arg1 = ((api.a8.Share$A) self).collector;
                    o5 = ((api.r6.Continuation$d) o0).getContext();
                    ((api.b8.SafeCollector$p) o2).$init(arg1, o5);
                case 14:
                    try {
                        arg1 = ((api.a8.Share$A) self).action;
                        ((api.a8.Share$a) o0).e = self;
                        ((api.a8.Share$a) o0).i = o2;
                        ((api.a8.Share$a) o0).l = i4;
                        arg1 = ((api.kotlin.jvm.functions.Function2) arg1).invoke(o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    if (arg1 != o1) { block = 17; continue; }
                case 16:
                    return o1;
                case 17:
                    o4 = self;
                case 18:
                    ((api.b8.SafeCollector$p) o2).releaseIntercepted();
                    arg1 = ((api.a8.Share$A) o4).collector;
                    i2 = (arg1 instanceof api.a8.Share$A ? 1 : 0);
                    if (i2 == 0) { block = 22; continue; }
                case 19:
                    arg1 = bridge.Runtime.cast(arg1, api.a8.Share$A.class);
                    i2 = 0;
                    o2 = null;
                    ((api.a8.Share$a) o0).e = o2;
                    ((api.a8.Share$a) o0).i = o2;
                    ((api.a8.Share$a) o0).l = i3;
                    arg1 = ((api.a8.Share$A) arg1).b(o0);
                    if (arg1 != o1) { block = 21; continue; }
                case 20:
                    return o1;
                case 21:
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 22:
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 23:
                    ((api.b8.SafeCollector$p) o2).releaseIntercepted();
                    throw (Throwable) arg1;
            }
        }
    }

    /** emit(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object; */
    public static Object emit(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.a8.Share$A) self).collector;
        arg1 = ((api.a8.FlowCollector) o0).emit(arg1, arg2);
        return arg1;
    }
}
