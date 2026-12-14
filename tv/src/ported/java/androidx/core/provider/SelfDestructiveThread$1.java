package androidx.core.provider;

/** SelfDestructiveThread.java */
class SelfDestructiveThread$1 implements android.os.Handler.Callback {
    final androidx.core.provider.SelfDestructiveThread this$0;

    public SelfDestructiveThread$1(androidx.core.provider.SelfDestructiveThread selfDestructiveThread) {
        this.this$0 = selfDestructiveThread;
    }

    public boolean handleMessage(android.os.Message message) {
        int value = message.what;
        if (value == 0) {
            androidx.core.provider.SelfDestructiveThread selfDestructiveThread = this.this$0;
            selfDestructiveThread.onDestruction();
            return true;
        }
        if (value == 1) {
            androidx.core.provider.SelfDestructiveThread selfDestructiveThread2 = this.this$0;
            Object object = message.obj;
            Runnable runnable = (Runnable) object;
            selfDestructiveThread2.onInvokeRunnable(runnable);
            return true;
        }
        return true;
    }
}
