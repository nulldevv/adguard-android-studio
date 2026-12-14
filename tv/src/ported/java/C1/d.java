package C1;

/** R8$$SyntheticClass */
public final class d implements Runnable {
    public final C1.c e;
    public final Z1.b i;
    public final android.os.Bundle j;

    public d(C1.c item, Z1.b item2, android.os.Bundle bundle) {
        this.e = item;
        this.i = item2;
        this.j = bundle;
    }

    public final void run() {
        C1.c item = this.e;
        Z1.b item2 = this.i;
        android.os.Bundle bundle = this.j;
        C1.c$e.a(item, item2, bundle);
    }
}
