package g3;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final g3.d e;
    public final String i;

    public c(g3.d item, String text) {
        this.e = item;
        this.i = text;
    }

    public final void run() {
        g3.d item = this.e;
        String text = this.i;
        g3.d.s(item, text);
    }
}
