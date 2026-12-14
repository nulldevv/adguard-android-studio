package Z4;

/** R8$$SyntheticClass */
public final class i implements Runnable {
    public final Z4.k e;
    public final int i;
    public final String j;
    public final android.os.Bundle k;

    public i(Z4.k item, int value, String text, android.os.Bundle bundle) {
        this.e = item;
        this.i = value;
        this.j = text;
        this.k = bundle;
    }

    public final void run() {
        Z4.k item = this.e;
        int value = this.i;
        String text = this.j;
        android.os.Bundle bundle = this.k;
        Z4.k.g(item, value, text, bundle);
    }
}
