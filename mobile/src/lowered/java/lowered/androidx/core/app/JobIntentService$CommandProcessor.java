package lowered.androidx.core.app;

/** JobIntentService.java (androidx.core.app.JobIntentService$CommandProcessor) */
public final class JobIntentService$CommandProcessor {
    /** Landroidx/core/app/JobIntentService; */
    public Object this$0;

    /** <init>(Landroidx/core/app/JobIntentService;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.JobIntentService$CommandProcessor) self).this$0 = arg1;
        ((api.android.os.AsyncTask) self).$init();
        return;
    }

    /** doInBackground([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object doInBackground(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Void[].class);
        arg1 = ((api.androidx.core.app.JobIntentService$CommandProcessor) self).doInBackground(arg1);
        return arg1;
    }

    /** doInBackground([Ljava/lang/Void;)Ljava/lang/Void; */
    public static Object doInBackground$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.core.app.JobIntentService$CommandProcessor) self).this$0;
                    arg1 = ((api.androidx.core.app.JobIntentService) arg1).dequeueWork();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.JobIntentService$CommandProcessor) self).this$0;
                    o1 = ((api.androidx.core.app.JobIntentService$GenericWorkItem) arg1).getIntent();
                    ((api.androidx.core.app.JobIntentService) o0).onHandleWork(o1);
                    ((api.androidx.core.app.JobIntentService$GenericWorkItem) arg1).complete();
                    block = 0; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** onCancelled(Ljava/lang/Object;)V */
    public static void onCancelled(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Void.class);
        ((api.androidx.core.app.JobIntentService$CommandProcessor) self).onCancelled(arg1);
        return;
    }

    /** onCancelled(Ljava/lang/Void;)V */
    public static void onCancelled$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.core.app.JobIntentService$CommandProcessor) self).this$0;
        ((api.androidx.core.app.JobIntentService) arg1).processorFinished();
        return;
    }

    /** onPostExecute(Ljava/lang/Object;)V */
    public static void onPostExecute(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Void.class);
        ((api.androidx.core.app.JobIntentService$CommandProcessor) self).onPostExecute(arg1);
        return;
    }

    /** onPostExecute(Ljava/lang/Void;)V */
    public static void onPostExecute$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.core.app.JobIntentService$CommandProcessor) self).this$0;
        ((api.androidx.core.app.JobIntentService) arg1).processorFinished();
        return;
    }
}
