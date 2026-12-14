package androidx.lifecycle;

/** PausingDispatcher.kt */
public final class PausingDispatcher extends X7.D {
    public final androidx.lifecycle.DispatchQueue dispatchQueue;

    public PausingDispatcher() {
        super();
        androidx.lifecycle.DispatchQueue dispatchQueue = new androidx.lifecycle.DispatchQueue();
        this.dispatchQueue = dispatchQueue;
    }

    public void dispatch(r6.g context, Runnable block) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) block, "block");
        androidx.lifecycle.DispatchQueue dispatchQueue2 = this.dispatchQueue;
        dispatchQueue2.dispatchAndEnqueue(context, block);
    }

    public boolean isDispatchNeeded(r6.g context) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        X7.x0 item = X7.T.c();
        X7.x0 item2 = item.N();
        boolean flag = ((X7.D) item2).isDispatchNeeded(context);
        if (!flag) {
            androidx.lifecycle.DispatchQueue dispatchQueue2 = this.dispatchQueue;
            boolean flag2 = dispatchQueue2.canRun();
            return (flag2 ^ true);
        }
        return true;
    }
}
