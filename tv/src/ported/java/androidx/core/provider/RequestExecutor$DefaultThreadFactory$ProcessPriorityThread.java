package androidx.core.provider;

/** RequestExecutor.java */
class RequestExecutor$DefaultThreadFactory$ProcessPriorityThread extends Thread {
    private final int mPriority;

    public RequestExecutor$DefaultThreadFactory$ProcessPriorityThread(Runnable runnable, String text, int value) {
        super(runnable, text);
        this.mPriority = value;
    }

    public void run() {
        int value = this.mPriority;
        android.os.Process.setThreadPriority(value);
        super.run();
    }
}
