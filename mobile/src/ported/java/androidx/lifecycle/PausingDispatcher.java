package androidx.lifecycle;

/** PausingDispatcher.kt */
public final class PausingDispatcher extends P8.D {
    public final androidx.lifecycle.DispatchQueue dispatchQueue;

    public PausingDispatcher() {
        super();
        androidx.lifecycle.DispatchQueue dispatchQueue = new androidx.lifecycle.DispatchQueue();
        this.dispatchQueue = dispatchQueue;
    }

    public void dispatch(j7.g context, Runnable block) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) block, "block");
        androidx.lifecycle.DispatchQueue dispatchQueue2 = this.dispatchQueue;
        dispatchQueue2.dispatchAndEnqueue(context, block);
    }

    public boolean isDispatchNeeded(j7.g context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        P8.x0 item = P8.T.c();
        P8.x0 item2 = item.N();
        boolean flag = ((P8.D) item2).isDispatchNeeded(context);
        if (!flag) {
            androidx.lifecycle.DispatchQueue dispatchQueue2 = this.dispatchQueue;
            boolean flag2 = dispatchQueue2.canRun();
            return (flag2 ^ true);
        }
        return true;
    }
}
