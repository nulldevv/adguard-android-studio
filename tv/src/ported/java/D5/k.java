package D5;

/** R8$$SyntheticClass */
public final class k implements Runnable {
    public final D5.q e;
    public final String i;

    public k(D5.q item, String text) {
        this.e = item;
        this.i = text;
    }

    public final void run() {
        D5.q item = this.e;
        String text = this.i;
        D5.q.c(item, text);
    }
}
