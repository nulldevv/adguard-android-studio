package lowered.androidx.room;

/** TransactionExecutor.kt (androidx.room.TransactionExecutor) */
public final class TransactionExecutor {
    /** Ljava/lang/Runnable; */
    public Object active;
    /** Ljava/util/concurrent/Executor; */
    public Object executor;
    /** Ljava/lang/Object; */
    public Object syncLock;
    /** Ljava/util/ArrayDeque; */
    public Object tasks;

    /** <init>(Ljava/util/concurrent/Executor;)V */
    public static void initialize(Object self, Object executor) throws Throwable {
        Object o0 = null;
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.f(executor, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.TransactionExecutor) self).executor = executor;
        executor = api.java.util.ArrayDeque.$allocate();
        ((api.java.util.ArrayDeque) executor).$init();
        ((api.androidx.room.TransactionExecutor) self).tasks = executor;
        executor = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) executor).$init();
        ((api.androidx.room.TransactionExecutor) self).syncLock = executor;
        return;
    }

    /** a(Ljava/lang/Runnable;Landroidx/room/TransactionExecutor;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.androidx.room.TransactionExecutor.execute$lambda$1$lambda$0(arg1, arg2);
        return;
    }

    /** execute$lambda$1$lambda$0(Ljava/lang/Runnable;Landroidx/room/TransactionExecutor;)V */
    public static void execute$lambda$1$lambda$0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$command";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                case 1:
                    try {
                        ((api.java.lang.Runnable) arg1).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.room.TransactionExecutor) arg2).scheduleNext();
                    return;
                case 3:
                    arg1 = caughtError;
                    ((api.androidx.room.TransactionExecutor) arg2).scheduleNext();
                    throw (Throwable) arg1;
            }
        }
    }

    /** execute(Ljava/lang/Runnable;)V */
    public static void execute(Object self, Object command) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "command";
                    api.kotlin.jvm.internal.Intrinsics.f(command, o0);
                    o0 = ((api.androidx.room.TransactionExecutor) self).syncLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.room.TransactionExecutor) self).tasks;
                        o2 = api.androidx.room.z.$allocate();
                        ((api.androidx.room.z) o2).$init(command, self);
                        ((api.java.util.ArrayDeque) o1).offer(o2);
                        command = ((api.androidx.room.TransactionExecutor) self).active;
                        if (command != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.room.TransactionExecutor) self).scheduleNext();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        command = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        command = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) command;
            }
        }
    }

    /** scheduleNext()V */
    public static void scheduleNext(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.TransactionExecutor) self).syncLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.room.TransactionExecutor) self).tasks;
                        o1 = ((api.java.util.ArrayDeque) o1).poll();
                        o2 = o1;
                        o2 = bridge.Runtime.cast(o2, api.java.lang.Runnable.class);
                        ((api.androidx.room.TransactionExecutor) self).active = o2;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.room.TransactionExecutor) self).executor;
                        ((api.java.util.concurrent.Executor) o1).execute(o2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
