package lowered.androidx.loader.content;

/** AsyncTaskLoader.java (androidx.loader.content.AsyncTaskLoader$LoadTask) */
public final class AsyncTaskLoader$LoadTask {
    /** Ljava/util/concurrent/CountDownLatch; */
    public Object mDone;
    /** Landroidx/loader/content/AsyncTaskLoader; */
    public Object this$0;
    public boolean waiting;

    /** <init>(Landroidx/loader/content/AsyncTaskLoader;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) self).this$0 = arg1;
        ((api.androidx.loader.content.ModernAsyncTask) self).$init();
        arg1 = api.java.util.concurrent.CountDownLatch.$allocate();
        i0 = 1;
        ((api.java.util.concurrent.CountDownLatch) arg1).$init(i0);
        ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) self).mDone = arg1;
        return;
    }

    /** doInBackground([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object doInBackground(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Void[].class);
        arg1 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) self).doInBackground(arg1);
        return arg1;
    }

    /** doInBackground([Ljava/lang/Void;)Ljava/lang/Object; */
    public static Object doInBackground$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) self).this$0;
                        arg1 = ((api.androidx.loader.content.AsyncTaskLoader) arg1).onLoadInBackground();
                    } catch (caught.api.androidx.core.os.OperationCanceledException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    i0 = ((api.androidx.loader.content.ModernAsyncTask) self).isCancelled();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    throw (Throwable) arg1;
            }
        }
    }

    /** onCancelled(Ljava/lang/Object;)V */
    public static void onCancelled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) self).this$0;
                        ((api.androidx.loader.content.AsyncTaskLoader) o0).dispatchOnCancelled(self, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    arg1 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) self).mDone;
                    ((api.java.util.concurrent.CountDownLatch) arg1).countDown();
                    return;
                case 2:
                    arg1 = caughtError;
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) self).mDone;
                    ((api.java.util.concurrent.CountDownLatch) o0).countDown();
                    throw (Throwable) arg1;
            }
        }
    }

    /** onPostExecute(Ljava/lang/Object;)V */
    public static void onPostExecute(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) self).this$0;
                        ((api.androidx.loader.content.AsyncTaskLoader) o0).dispatchOnLoadComplete(self, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    arg1 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) self).mDone;
                    ((api.java.util.concurrent.CountDownLatch) arg1).countDown();
                    return;
                case 2:
                    arg1 = caughtError;
                    o0 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) self).mDone;
                    ((api.java.util.concurrent.CountDownLatch) o0).countDown();
                    throw (Throwable) arg1;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) self).waiting = i0;
        o0 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) self).this$0;
        ((api.androidx.loader.content.AsyncTaskLoader) o0).executePendingTask();
        return;
    }

    /** waitForLoader()V */
    public static void waitForLoader(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.loader.content.AsyncTaskLoader$LoadTask) self).mDone;
                        ((api.java.util.concurrent.CountDownLatch) o0).await();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return;
            }
        }
    }
}
