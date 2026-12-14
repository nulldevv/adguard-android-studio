package P8;

/** EventLoop.kt */
public final class a0 {
    private a0() {}

    public static final P8.X a() {
        Thread thread = Thread.currentThread();
        P8.f item = new P8.f(thread);
        return item;
    }
}
