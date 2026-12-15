package lowered.androidx.loader.content;

/** ModernAsyncTask.java (androidx.loader.content.ModernAsyncTask$2) */
public final class ModernAsyncTask$2 {
    /** Landroidx/loader/content/ModernAsyncTask; */
    public Object this$0;

    /** <init>(Landroidx/loader/content/ModernAsyncTask;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.loader.content.ModernAsyncTask$2) self).this$0 = arg1;
        ((api.androidx.loader.content.ModernAsyncTask$WorkerRunnable) self).$init();
        return;
    }

    /** call()Ljava/lang/Object; */
    public static Object call(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.content.ModernAsyncTask$2) self).this$0;
                    o0 = ((api.androidx.loader.content.ModernAsyncTask) o0).mTaskInvoked;
                    i1 = 1;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
                    i0 = 10;
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        api.android.os.Process.setThreadPriority(i0);
                        o0 = ((api.androidx.loader.content.ModernAsyncTask$2) self).this$0;
                        o3 = ((api.androidx.loader.content.ModernAsyncTask$WorkerRunnable) self).mParams;
                        o2 = ((api.androidx.loader.content.ModernAsyncTask) o0).doInBackground(o3);
                        api.android.os.Binder.flushPendingCommands();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = ((api.androidx.loader.content.ModernAsyncTask$2) self).this$0;
                    ((api.androidx.loader.content.ModernAsyncTask) o0).postResult(o2);
                    return o2;
                case 3:
                    o0 = caughtError;
                case 4:
                    try {
                        o3 = ((api.androidx.loader.content.ModernAsyncTask$2) self).this$0;
                        o3 = ((api.androidx.loader.content.ModernAsyncTask) o3).mCancelled;
                        ((api.java.util.concurrent.atomic.AtomicBoolean) o3).set(i1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    o0 = caughtError;
                    o1 = ((api.androidx.loader.content.ModernAsyncTask$2) self).this$0;
                    ((api.androidx.loader.content.ModernAsyncTask) o1).postResult(o2);
                    throw (Throwable) o0;
            }
        }
    }
}
