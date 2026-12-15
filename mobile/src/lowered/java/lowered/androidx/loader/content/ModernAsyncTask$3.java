package lowered.androidx.loader.content;

/** ModernAsyncTask.java (androidx.loader.content.ModernAsyncTask$3) */
public final class ModernAsyncTask$3 {
    /** Landroidx/loader/content/ModernAsyncTask; */
    public Object this$0;

    /** <init>(Landroidx/loader/content/ModernAsyncTask;Ljava/util/concurrent/Callable;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.loader.content.ModernAsyncTask$3) self).this$0 = arg1;
        ((api.java.util.concurrent.FutureTask) self).$init(arg2);
        return;
    }

    /** done()V */
    public static void done(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "An error occurred while executing doInBackground()";
                case 1:
                    try {
                        o1 = ((api.java.util.concurrent.FutureTask) self).get();
                        o2 = ((api.androidx.loader.content.ModernAsyncTask$3) self).this$0;
                        ((api.androidx.loader.content.ModernAsyncTask) o2).postResultIfNotInvoked(o1);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.util.concurrent.CancellationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 10; continue;
                case 3:
                    o1 = caughtError;
                    block = 6; continue;
                case 4:
                    o1 = caughtError;
                    block = 8; continue;
                case 5:
                    o0 = caughtError;
                    block = 9; continue;
                case 6:
                    o2 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o2).$init(o0, o1);
                    throw (Throwable) o2;
                case 7:
                    o0 = ((api.androidx.loader.content.ModernAsyncTask$3) self).this$0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.loader.content.ModernAsyncTask) o0).postResultIfNotInvoked(o1);
                    block = 10; continue;
                case 8:
                    o2 = api.java.lang.RuntimeException.$allocate();
                    o1 = ((api.java.lang.Throwable) o1).getCause();
                    ((api.java.lang.RuntimeException) o2).$init(o0, o1);
                    throw (Throwable) o2;
                case 9:
                    o1 = "AsyncTask";
                    api.io.sentry.android.core.SentryLogcatAdapter.h(o1, o0);
                case 10:
                    return;
            }
        }
    }
}
