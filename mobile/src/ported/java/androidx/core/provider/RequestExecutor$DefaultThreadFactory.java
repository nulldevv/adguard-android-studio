package androidx.core.provider;

/** RequestExecutor.java */
class RequestExecutor$DefaultThreadFactory implements java.util.concurrent.ThreadFactory {
    private int mPriority;
    private String mThreadName;

    public RequestExecutor$DefaultThreadFactory(String text, int value) {
        this.mThreadName = text;
        this.mPriority = value;
    }

    public Thread newThread(Runnable runnable) {
        String text = this.mThreadName;
        int value = this.mPriority;
        androidx.core.provider.RequestExecutor$DefaultThreadFactory$ProcessPriorityThread processPriorityThread = new androidx.core.provider.RequestExecutor$DefaultThreadFactory$ProcessPriorityThread(runnable, text, value);
        return processPriorityThread;
    }
}
