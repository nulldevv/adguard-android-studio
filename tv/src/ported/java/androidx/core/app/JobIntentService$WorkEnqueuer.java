package androidx.core.app;

/** JobIntentService.java */
abstract class JobIntentService$WorkEnqueuer {
    final android.content.ComponentName mComponentName;
    boolean mHasJobId;
    int mJobId;

    public JobIntentService$WorkEnqueuer(android.content.ComponentName componentName) {
        this.mComponentName = componentName;
    }

    public abstract void enqueueWork(android.content.Intent intent);

    public void ensureJobId(int value) {
        boolean flag = this.mHasJobId;
        if (flag) {
            int value2 = this.mJobId;
            if (value2 != value) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Given job ID ");
                stringBuilder.append(value);
                stringBuilder.append(" is different than previous ");
                int value3 = this.mJobId;
                stringBuilder.append(value3);
                String text = stringBuilder.toString();
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
                throw illegalArgumentException;
            }
            return;
        }
        this.mHasJobId = true;
        this.mJobId = value;
    }

    public void serviceProcessingFinished() {

    }

    public void serviceProcessingStarted() {

    }

    public void serviceStartReceived() {

    }
}
