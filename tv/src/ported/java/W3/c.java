package W3;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final W3.e e;
    public final int i;
    public final String j;
    public final android.os.Bundle k;

    public c(W3.e item, int value, String text, android.os.Bundle bundle) {
        this.e = item;
        this.i = value;
        this.j = text;
        this.k = bundle;
    }

    public final void run() {
        W3.e item = this.e;
        int value = this.i;
        String text = this.j;
        android.os.Bundle bundle = this.k;
        W3.e.b(item, value, text, bundle);
    }
}
