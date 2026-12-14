package lowered.androidx.loader.content;

/** androidx.loader.content.ModernAsyncTask$InternalHandler */
public final class ModernAsyncTask$InternalHandler {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) self).$init(o0);
        return;
    }

    /** handleMessage(Landroid/os/Message;)V */
    public static void handleMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.os.Message) arg1).obj;
                    o0 = bridge.Runtime.cast(o0, api.androidx.loader.content.ModernAsyncTask$AsyncTaskResult.class);
                    iA1 = ((api.android.os.Message) arg1).what;
                    i1 = 1;
                    if (iA1 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (iA1 == i1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = ((api.androidx.loader.content.ModernAsyncTask$AsyncTaskResult) o0).mTask;
                    o0 = ((api.androidx.loader.content.ModernAsyncTask$AsyncTaskResult) o0).mData;
                    ((api.androidx.loader.content.ModernAsyncTask) arg1).onProgressUpdate(o0);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.androidx.loader.content.ModernAsyncTask$AsyncTaskResult) o0).mTask;
                    o0 = ((api.androidx.loader.content.ModernAsyncTask$AsyncTaskResult) o0).mData;
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    ((api.androidx.loader.content.ModernAsyncTask) arg1).finish(o0);
                case 5:
                    return;
            }
        }
    }
}
