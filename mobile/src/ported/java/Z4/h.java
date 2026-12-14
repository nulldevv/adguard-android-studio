package Z4;

/** R8$$SyntheticClass */
public final class h implements Runnable {
    public final Z4.k e;
    public final int[] i;
    public final int j;
    public final String k;
    public final android.os.Bundle l;

    public h(Z4.k item, int[] array, int value, String text, android.os.Bundle bundle) {
        this.e = item;
        this.i = array;
        this.j = value;
        this.k = text;
        this.l = bundle;
    }

    public final void run() {
        Z4.k item = this.e;
        int[] array = this.i;
        int value = this.j;
        String text = this.k;
        android.os.Bundle bundle = this.l;
        Z4.k.h(item, array, value, text, bundle);
    }
}
