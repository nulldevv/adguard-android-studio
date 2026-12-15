package lowered.S8;

/** Channels.kt (S8.i) */
public final class Channels {

    /** a(LS8/f;LR8/t;ZLj7/d;)Ljava/lang/Object; */
    public static Object a(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        arg1 = api.S8.Channels.c(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** b(LS8/f;LR8/t;Lj7/d;)Ljava/lang/Object; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    arg1 = api.S8.Channels.c(arg1, arg2, i0, arg3);
                    arg2 = api.k7.b.d();
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.e7.Unit.a;
                    return arg1;
            }
        }
    }

    /** c(LS8/f;LR8/t;ZLj7/d;)Ljava/lang/Object; */
    public static Object c(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg4 instanceof api.S8.Channels$a ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg4;
                    o0 = bridge.Runtime.cast(o0, api.S8.Channels$a.class);
                    i1 = ((api.S8.Channels$a) o0).m;
                    i2 = -2147483648;
                    i3 = i1 & i2;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i1 = i1 - i2;
                    ((api.S8.Channels$a) o0).m = i1;
                    block = 4; continue;
                case 3:
                    o0 = api.S8.Channels$a.$allocate();
                    ((api.S8.Channels$a) o0).$init(arg4);
                case 4:
                    arg4 = ((api.S8.Channels$a) o0).l;
                    o1 = api.k7.b.d();
                    i2 = ((api.S8.Channels$a) o0).m;
                    i3 = 2;
                    i4 = 1;
                    if (i2 == 0) { block = 15; continue; }
                case 5:
                    if (i2 == i4) { block = 12; continue; }
                case 6:
                    if (i2 != i3) { block = 11; continue; }
                case 7:
                    arg3 = ((api.S8.Channels$a) o0).k;
                    arg1 = ((api.S8.Channels$a) o0).j;
                    arg1 = bridge.Runtime.cast(arg1, api.R8.Channel$f.class);
                    arg2 = ((api.S8.Channels$a) o0).i;
                    arg2 = bridge.Runtime.cast(arg2, api.R8.Channel$t.class);
                    o2 = ((api.S8.Channels$a) o0).e;
                    o2 = bridge.Runtime.cast(o2, api.S8.FlowCollector.class);
                case 8:
                    try {
                        api.e7.Result$p.b(arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    arg4 = arg1;
                    arg1 = o2;
                    block = 17; continue;
                case 10:
                    arg1 = caughtError;
                    block = 27; continue;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    arg3 = ((api.S8.Channels$a) o0).k;
                    arg1 = ((api.S8.Channels$a) o0).j;
                    arg1 = bridge.Runtime.cast(arg1, api.R8.Channel$f.class);
                    arg2 = ((api.S8.Channels$a) o0).i;
                    arg2 = bridge.Runtime.cast(arg2, api.R8.Channel$t.class);
                    o2 = ((api.S8.Channels$a) o0).e;
                    o2 = bridge.Runtime.cast(o2, api.S8.FlowCollector.class);
                case 13:
                    try {
                        api.e7.Result$p.b(arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    block = 20; continue;
                case 15:
                    api.e7.Result$p.b(arg4);
                    api.S8.g.f(arg1);
                case 16:
                    try {
                        arg4 = ((api.R8.Channel$t) arg2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        ((api.S8.Channels$a) o0).e = arg1;
                        ((api.S8.Channels$a) o0).i = arg2;
                        ((api.S8.Channels$a) o0).j = arg4;
                        ((api.S8.Channels$a) o0).k = arg3;
                        ((api.S8.Channels$a) o0).m = i4;
                        o2 = ((api.R8.Channel$f) arg4).a(o0);
                        if (o2 != o1) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    try {
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 19:
                    try {
                        o5 = o2;
                        o2 = arg1;
                        arg1 = arg4;
                        arg4 = o5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 20:
                    try {
                        arg4 = bridge.Runtime.cast(arg4, api.java.lang.Boolean.class);
                        iA3 = ((api.java.lang.Boolean) arg4).booleanValue();
                        if (iA3 == 0) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 21:
                    try {
                        arg4 = ((api.R8.Channel$f) arg1).next();
                        ((api.S8.Channels$a) o0).e = o2;
                        ((api.S8.Channels$a) o0).i = arg2;
                        ((api.S8.Channels$a) o0).j = arg1;
                        ((api.S8.Channels$a) o0).k = arg3;
                        ((api.S8.Channels$a) o0).m = i3;
                        arg4 = ((api.S8.FlowCollector) o2).emit(arg4, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 22:
                    if (arg4 != o1) { block = 9; continue; }
                case 23:
                    return o1;
                case 24:
                    if (arg3 == 0) { block = 26; continue; }
                case 25:
                    iA0 = 0;
                    arg1 = null;
                    api.R8.k.a(arg2, arg1);
                case 26:
                    arg1 = api.e7.Unit.a;
                    return arg1;
                case 27:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 28:
                    arg4 = caughtError;
                    if (arg3 == 0) { block = 30; continue; }
                case 29:
                    api.R8.k.a(arg2, arg1);
                case 30:
                    throw (Throwable) arg4;
            }
        }
    }
}
