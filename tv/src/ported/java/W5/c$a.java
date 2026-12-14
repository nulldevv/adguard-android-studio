package W5;

/** HandlerScheduler.java */
public final class c$a extends X5.g$b {
    public final android.os.Handler e;
    public final boolean i;
    public volatile boolean j;

    public c$a(android.os.Handler handler, boolean flag) {
        super();
        this.e = handler;
        this.i = flag;
    }

    public Y5.b c(Runnable runnable, long value, java.util.concurrent.TimeUnit timeUnit) {
        if (runnable == null) {
            NullPointerException nullPointerException = new NullPointerException("run == null");
            throw nullPointerException;
        }
        if (timeUnit == null) {
            NullPointerException nullPointerException2 = new NullPointerException("unit == null");
            throw nullPointerException2;
        }
        boolean flag = this.j;
        if (!flag) {
            Runnable runnable2 = j6.a.l(runnable);
            android.os.Handler handler = this.e;
            W5.c$b item = new W5.c$b(handler, runnable2);
            android.os.Handler handler2 = this.e;
            android.os.Message message = android.os.Message.obtain(handler2, (Runnable) item);
            message.obj = this;
            boolean flag2 = this.i;
            if (!flag2) {
                android.os.Handler handler3 = this.e;
                long value2 = timeUnit.toMillis(value);
                handler3.sendMessageDelayed(message, value2);
                boolean flag3 = this.j;
                if (!flag3) {
                    return item;
                }
                android.os.Handler handler4 = this.e;
                handler4.removeCallbacks((Runnable) item);
                return Y5.b.e();
            }
            message.setAsynchronous(true);
            android.os.Handler handler5 = this.e;
            long value3 = timeUnit.toMillis(value);
            handler5.sendMessageDelayed(message, value3);
            boolean flag4 = this.j;
            if (!flag4) {
                return item;
            }
            android.os.Handler handler6 = this.e;
            handler6.removeCallbacks((Runnable) item);
            return Y5.b.e();
        }
        return Y5.b.e();
    }

    public void dispose() {
        this.j = true;
        android.os.Handler handler = this.e;
        handler.removeCallbacksAndMessages((Object) this);
    }
}
