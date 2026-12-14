package z8;

/** SingleThreadValue.java */
public class l {
    public final Object a;
    public final Thread b;

    public l(Object object) {
        this.a = object;
        Thread thread = Thread.currentThread();
        this.b = thread;
    }

    public Object a() {
        boolean flag = this.b();
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException("No value in this thread (hasValue should be checked before)");
            throw illegalStateException;
        }
        return this.a;
    }

    public boolean b() {
        Thread thread = this.b;
        Thread thread2 = Thread.currentThread();
        if (thread != thread2) {
            return false;
        }
        return true;
    }
}
