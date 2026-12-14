package g6;

/** DisposeOnCancel.java */
public final class c implements java.util.concurrent.Future {
    public final Y5.b e;

    public c(Y5.b item) {
        this.e = item;
    }

    public boolean cancel(boolean flag) {
        Y5.b item = this.e;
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
