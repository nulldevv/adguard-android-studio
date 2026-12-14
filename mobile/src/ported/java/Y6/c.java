package Y6;

/** DisposeOnCancel.java */
public final class c implements java.util.concurrent.Future {
    public final Q6.b e;

    public c(Q6.b item) {
        this.e = item;
    }

    public boolean cancel(boolean flag) {
        Q6.b item = this.e;
        item.dispose();
        return false;
    }

    public Object get() {
        return null;
    }

    public Object get(long value, java.util.concurrent.TimeUnit timeUnit) {
        return null;
    }

    public boolean isCancelled() {
        return false;
    }

    public boolean isDone() {
        return false;
    }
}
