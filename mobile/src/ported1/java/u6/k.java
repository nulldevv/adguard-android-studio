package u6;

/** R8$$SyntheticClass */
public final class k implements Runnable {
    public final u6.q e;
    public final String i;

    public k(u6.q item, String text) {
        this.e = item;
        this.i = text;
    }

    public final void run() {
        u6.q item = this.e;
        String text = this.i;
        u6.q.c(item, text);
    }
}
