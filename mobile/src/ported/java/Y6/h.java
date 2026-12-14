package Y6;

/** RxThreadFactory.java */
public final class h extends java.util.concurrent.atomic.AtomicLong implements java.util.concurrent.ThreadFactory {
    public final String e;
    public final int i;
    public final boolean j;

    public h(String text) {
        this(text, 5, false);
    }

    public h(String text, int value) {
        this(text, value, false);
    }

    public h(String text, int value, boolean flag) {
        super();
        this.e = text;
        this.i = value;
        this.j = flag;
    }

    public Thread newThread(Runnable runnable) {
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder(text);
        stringBuilder.append((char) 45);
        long value = this.incrementAndGet();
        stringBuilder.append(value);
        String text2 = stringBuilder.toString();
        boolean flag = this.j;
        if (!flag) {
            Thread thread = new Thread(runnable, text2);
            int value2 = this.i;
            thread.setPriority(value2);
            thread.setDaemon(true);
            return thread;
        }
        Y6.h$a item = new Y6.h$a(runnable, text2);
        int value3 = this.i;
        ((Thread) item).setPriority(value3);
        ((Thread) item).setDaemon(true);
        return item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RxThreadFactory[");
        String text = this.e;
        stringBuilder.append(text);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
