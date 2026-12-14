package O6;

/** HandlerScheduler.java */
public final class c extends P6.g {
    public final android.os.Handler c;
    public final boolean d;

    public c(android.os.Handler handler, boolean flag) {
        super();
        this.c = handler;
        this.d = flag;
    }

    public P6.g$b c() {
        android.os.Handler handler = this.c;
        boolean flag = this.d;
        O6.c$a item = new O6.c$a(handler, flag);
        return item;
    }

    public Q6.b d(Runnable runnable, long value, java.util.concurrent.TimeUnit timeUnit) {
        if (runnable == null) {
            NullPointerException nullPointerException = new NullPointerException("run == null");
            throw nullPointerException;
        }
        if (timeUnit == null) {
            NullPointerException nullPointerException2 = new NullPointerException("unit == null");
            throw nullPointerException2;
        }
        Runnable runnable2 = b7.a.l(runnable);
        android.os.Handler handler = this.c;
        O6.c$b item = new O6.c$b(handler, runnable2);
        android.os.Handler handler2 = this.c;
        android.os.Message message = android.os.Message.obtain(handler2, (Runnable) item);
        boolean flag = this.d;
        if (!flag) {
            android.os.Handler handler3 = this.c;
            long value2 = timeUnit.toMillis(value);
            handler3.sendMessageDelayed(message, value2);
            return item;
        }
        message.setAsynchronous(true);
        android.os.Handler handler4 = this.c;
        long value3 = timeUnit.toMillis(value);
        handler4.sendMessageDelayed(message, value3);
        return item;
    }
}
