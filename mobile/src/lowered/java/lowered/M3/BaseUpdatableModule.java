package lowered.M3;

/** BaseUpdatableModule.kt (M3.a) */
public final class BaseUpdatableModule {
    /** LM3/a$a; */
    public static Object e;
    /** LC3/n; */
    public static Object f;
    public String name;
    /** Lo3/f; */
    public Object keeper;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.M3.BaseUpdatableModule$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M3.BaseUpdatableModule$a) o0).$init(o1);
        api.M3.BaseUpdatableModule.e = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.M3.BaseUpdatableModule.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.M3.BaseUpdatableModule.f = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Lm3/N;)V */
    public static void initialize(Object self, Object name, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = api.o3.FlowKeeper.$allocate();
        ((api.o3.FlowKeeper) o0).$init(threading);
        ((api.M3.BaseUpdatableModule) self).$init$2(name, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Lo3/f;)V */
    public static void initialize$2(Object self, Object name, Object keeper) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.M3.BaseUpdatableModule) self).name = name;
        ((api.M3.BaseUpdatableModule) self).keeper = keeper;
        return;
    }

    /** K1(LM3/a;)Ljava/lang/String; */
    public static Object K1(Object arg1) throws Throwable {
        arg1 = ((api.M3.BaseUpdatableModule) arg1).name;
        return arg1;
    }

    /** R0()LM3/a$a; */
    public static Object R0() throws Throwable {
        Object o0 = null;
        o0 = api.M3.BaseUpdatableModule.e;
        return o0;
    }

    /** U0()LC3/n; */
    public static Object U0() throws Throwable {
        Object o0 = null;
        o0 = api.M3.BaseUpdatableModule.f;
        return o0;
    }

    /** D(Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void D(Object self, Object stateListener, Object finish) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "stateListener";
        api.kotlin.jvm.internal.Intrinsics.g(stateListener, o0);
        o0 = "finish";
        api.kotlin.jvm.internal.Intrinsics.g(finish, o0);
        o0 = api.m3.CountDownLatch.$allocate();
        i1 = 1;
        ((api.m3.CountDownLatch) o0).$init(i1);
        o1 = api.M3.BaseUpdatableModule$d.$allocate();
        ((api.M3.BaseUpdatableModule$d) o1).$init(finish, o0);
        ((api.M3.BaseUpdatableModule) self).c2(stateListener, o1);
        ((api.m3.CountDownLatch) o0).a();
        return;
    }

    /** c2(Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void c2(Object self, Object progressListener, Object finish) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M3.BaseUpdatableModule) self).keeper;
                    o1 = ((api.M3.BaseUpdatableModule) self).name;
                    o2 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
                    i3 = 2;
                    ((api.kotlin.jvm.internal.SpreadBuilder) o2).$init(i3);
                    o3 = ((api.M3.UpdatableModule) self).z();
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o3, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 3; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.t7.Functions$a.class);
                    o6 = api.M3.BaseUpdatableModule$b.$allocate();
                    ((api.M3.BaseUpdatableModule$b) o6).$init(o5, progressListener, finish, self);
                    o5 = api.o3.FlowOperations$j.a(o6);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 1; continue;
                case 3:
                    iA1 = 0;
                    progressListener = null;
                    progressListener = new api.o3.FlowOperations$h[iA1];
                    progressListener = ((api.java.util.Collection) o4).toArray(progressListener);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o2).b(progressListener);
                    progressListener = api.M3.BaseUpdatableModule$c.$allocate();
                    ((api.M3.BaseUpdatableModule$c) progressListener).$init(finish);
                    progressListener = api.o3.FlowOperations$j.b(progressListener);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o2).a(progressListener);
                    iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o2).c();
                    progressListener = new api.o3.FlowOperations$h[iA1];
                    progressListener = ((api.kotlin.jvm.internal.SpreadBuilder) o2).d(progressListener);
                    progressListener = bridge.Runtime.cast(progressListener, api.o3.FlowOperations$h[].class);
                    ((api.o3.FlowKeeper) o0).f(o1, progressListener);
                    return;
            }
        }
    }
}
