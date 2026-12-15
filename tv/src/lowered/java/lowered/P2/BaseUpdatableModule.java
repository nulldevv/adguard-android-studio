package lowered.P2;

/** BaseUpdatableModule.kt (P2.a) */
public final class BaseUpdatableModule {
    /** LP2/a$a; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    public String name;
    /** Lr2/f; */
    public Object keeper;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P2.BaseUpdatableModule$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.P2.BaseUpdatableModule$a) o0).$init(o1);
        api.P2.BaseUpdatableModule.e = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.P2.BaseUpdatableModule.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.P2.BaseUpdatableModule.f = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Lp2/M;)V */
    public static void initialize(Object self, Object name, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = api.r2.FlowKeeper.$allocate();
        ((api.r2.FlowKeeper) o0).$init(threading);
        ((api.P2.BaseUpdatableModule) self).$init$2(name, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Lr2/f;)V */
    public static void initialize$2(Object self, Object name, Object keeper) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.P2.BaseUpdatableModule) self).name = name;
        ((api.P2.BaseUpdatableModule) self).keeper = keeper;
        return;
    }

    /** R1()LP2/a$a; */
    public static Object R1() throws Throwable {
        Object o0 = null;
        o0 = api.P2.BaseUpdatableModule.e;
        return o0;
    }

    /** S1()LF2/n; */
    public static Object S1() throws Throwable {
        Object o0 = null;
        o0 = api.P2.BaseUpdatableModule.f;
        return o0;
    }

    /** T1(LP2/a;)Ljava/lang/String; */
    public static Object T1(Object arg1) throws Throwable {
        arg1 = ((api.P2.BaseUpdatableModule) arg1).name;
        return arg1;
    }

    /** U1(Lkotlin/jvm/functions/Function1;LB6/a;)V */
    public static void U1(Object self, Object progressListener, Object finish) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P2.BaseUpdatableModule) self).keeper;
                    o1 = ((api.P2.BaseUpdatableModule) self).name;
                    o2 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
                    i3 = 2;
                    ((api.kotlin.jvm.internal.SpreadBuilder) o2).$init(i3);
                    o3 = ((api.P2.UpdatableModule) self).O0();
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.n6.q.x(o3, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 3; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.B6.Functions$a.class);
                    o6 = api.P2.BaseUpdatableModule$b.$allocate();
                    ((api.P2.BaseUpdatableModule$b) o6).$init(o5, progressListener, finish, self);
                    o5 = api.r2.FlowOperations$j.a(o6);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 1; continue;
                case 3:
                    iA1 = 0;
                    progressListener = null;
                    progressListener = new api.r2.FlowOperations$h[iA1];
                    progressListener = ((api.java.util.Collection) o4).toArray(progressListener);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o2).b(progressListener);
                    progressListener = api.P2.BaseUpdatableModule$c.$allocate();
                    ((api.P2.BaseUpdatableModule$c) progressListener).$init(finish);
                    progressListener = api.r2.FlowOperations$j.b(progressListener);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o2).a(progressListener);
                    iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o2).c();
                    progressListener = new api.r2.FlowOperations$h[iA1];
                    progressListener = ((api.kotlin.jvm.internal.SpreadBuilder) o2).d(progressListener);
                    progressListener = bridge.Runtime.cast(progressListener, api.r2.FlowOperations$h[].class);
                    ((api.r2.FlowKeeper) o0).f(o1, progressListener);
                    return;
            }
        }
    }

    /** z0(Lkotlin/jvm/functions/Function1;LB6/a;)V */
    public static void z0(Object self, Object stateListener, Object finish) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "stateListener";
        api.kotlin.jvm.internal.Intrinsics.f(stateListener, o0);
        o0 = "finish";
        api.kotlin.jvm.internal.Intrinsics.f(finish, o0);
        o0 = api.p2.CountDownLatch.$allocate();
        i1 = 1;
        ((api.p2.CountDownLatch) o0).$init(i1);
        o1 = api.P2.BaseUpdatableModule$d.$allocate();
        ((api.P2.BaseUpdatableModule$d) o1).$init(finish, o0);
        ((api.P2.BaseUpdatableModule) self).U1(stateListener, o1);
        ((api.p2.CountDownLatch) o0).a();
        return;
    }
}
