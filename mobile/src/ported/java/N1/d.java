package N1;

/** R8$$SyntheticClass */
public final class d implements Runnable {
    public final N1.c e;
    public final U2.b i;
    public final android.os.Bundle j;

    public d(N1.c item, U2.b item2, android.os.Bundle bundle) {
        this.e = item;
        this.i = item2;
        this.j = bundle;
    }

    public final void run() {
        N1.c item = this.e;
        U2.b item2 = this.i;
        android.os.Bundle bundle = this.j;
        N1.c$e.a(item, item2, bundle);
    }
}
