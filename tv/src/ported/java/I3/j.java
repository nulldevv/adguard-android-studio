package I3;

/** R8$$SyntheticClass */
public final class j implements Runnable {
    public final android.view.ViewGroup e;
    public final I3.k i;
    public final z3.n j;
    public final int k;

    public j(android.view.ViewGroup viewGroup, I3.k item, z3.n item2, int value) {
        this.e = viewGroup;
        this.i = item;
        this.j = item2;
        this.k = value;
    }

    public final void run() {
        android.view.ViewGroup viewGroup = this.e;
        I3.k item = this.i;
        z3.n item2 = this.j;
        int value = this.k;
        I3.k.l(viewGroup, item, item2, value);
    }
}
