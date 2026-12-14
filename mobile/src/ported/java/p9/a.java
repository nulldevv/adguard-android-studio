package p9;

/** EventRecodingLogger.java */
public class a implements o9.c {
    public String e;
    public q9.j i;
    public java.util.Queue j;

    public a(q9.j item, java.util.Queue queue) {
        this.i = item;
        String text = item.getName();
        this.e = text;
        this.j = queue;
    }

    public final void a(p9.b item, o9.f item2, String text, Object[] array, Throwable throwable) {
        p9.d item3 = new p9.d();
        long value = System.currentTimeMillis();
        item3.j(value);
        item3.c(item);
        q9.j item4 = this.i;
        item3.d(item4);
        String text2 = this.e;
        item3.e(text2);
        item3.f(item2);
        item3.g(text);
        Thread thread = Thread.currentThread();
        String text3 = thread.getName();
        item3.h(text3);
        item3.b(array);
        item3.i(throwable);
        java.util.Queue queue = this.j;
        queue.add((Object) item3);
    }

    public final void b(p9.b item, o9.f item2, String text, Throwable throwable) {
        this.a(item, item2, text, (Object[]) null, throwable);
    }

    public final void c(p9.b item, o9.f item2, String text, Object object) {
        Object[] array = new Object[] {object};
        this.a(item, item2, text, array, (Throwable) null);
    }

    public void debug(String text) {
        p9.b item = p9.b.DEBUG;
        this.b(item, (o9.f) null, text, (Throwable) null);
    }

    public void debug(String text, Object object) {
        p9.b item = p9.b.DEBUG;
        this.c(item, (o9.f) null, text, object);
    }

    public void error(String text) {
        p9.b item = p9.b.ERROR;
        this.b(item, (o9.f) null, text, (Throwable) null);
    }

    public void error(String text, Throwable throwable) {
        p9.b item = p9.b.ERROR;
        this.b(item, (o9.f) null, text, throwable);
    }

    public String getName() {
        return this.e;
    }

    public void info(String text) {
        p9.b item = p9.b.INFO;
        this.b(item, (o9.f) null, text, (Throwable) null);
    }

    public void trace(String text) {
        p9.b item = p9.b.TRACE;
        this.b(item, (o9.f) null, text, (Throwable) null);
    }

    public void warn(String text) {
        p9.b item = p9.b.WARN;
        this.b(item, (o9.f) null, text, (Throwable) null);
    }
}
