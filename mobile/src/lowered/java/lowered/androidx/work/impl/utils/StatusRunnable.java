package lowered.androidx.work.impl.utils;

/** androidx.work.impl.utils.StatusRunnable */
public abstract class StatusRunnable {
    /** Landroidx/work/impl/utils/futures/SettableFuture; */
    public Object mFuture;

    /** runInternal()Ljava/lang/Object; */
    public abstract Object runInternal();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.work.impl.utils.futures.SettableFuture.create();
        ((api.androidx.work.impl.utils.StatusRunnable) self).mFuture = o0;
        return;
    }

    /** forStringIds(Landroidx/work/impl/WorkManagerImpl;Ljava/util/List;)Landroidx/work/impl/utils/StatusRunnable; */
    public static Object forStringIds(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.utils.StatusRunnable$1.$allocate();
        ((api.androidx.work.impl.utils.StatusRunnable$1) o0).$init(arg1, arg2);
        return o0;
    }

    /** forTag(Landroidx/work/impl/WorkManagerImpl;Ljava/lang/String;)Landroidx/work/impl/utils/StatusRunnable; */
    public static Object forTag(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.utils.StatusRunnable$3.$allocate();
        ((api.androidx.work.impl.utils.StatusRunnable$3) o0).$init(arg1, arg2);
        return o0;
    }

    /** forUUID(Landroidx/work/impl/WorkManagerImpl;Ljava/util/UUID;)Landroidx/work/impl/utils/StatusRunnable; */
    public static Object forUUID(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.utils.StatusRunnable$2.$allocate();
        ((api.androidx.work.impl.utils.StatusRunnable$2) o0).$init(arg1, arg2);
        return o0;
    }

    /** forUniqueWork(Landroidx/work/impl/WorkManagerImpl;Ljava/lang/String;)Landroidx/work/impl/utils/StatusRunnable; */
    public static Object forUniqueWork(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.utils.StatusRunnable$4.$allocate();
        ((api.androidx.work.impl.utils.StatusRunnable$4) o0).$init(arg1, arg2);
        return o0;
    }

    /** forWorkQuerySpec(Landroidx/work/impl/WorkManagerImpl;Landroidx/work/WorkQuery;)Landroidx/work/impl/utils/StatusRunnable; */
    public static Object forWorkQuerySpec(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.utils.StatusRunnable$5.$allocate();
        ((api.androidx.work.impl.utils.StatusRunnable$5) o0).$init(arg1, arg2);
        return o0;
    }

    /** getFuture()La6/a; */
    public static Object getFuture(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.utils.StatusRunnable) self).mFuture;
        return o0;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.work.impl.utils.StatusRunnable) self).runInternal();
                        o1 = ((api.androidx.work.impl.utils.StatusRunnable) self).mFuture;
                        ((api.androidx.work.impl.utils.futures.SettableFuture) o1).set(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.androidx.work.impl.utils.StatusRunnable) self).mFuture;
                    ((api.androidx.work.impl.utils.futures.SettableFuture) o1).setException(o0);
                case 3:
                    return;
            }
        }
    }
}
