package I3;

/** R8$$SyntheticClass */
public final class l implements Runnable {
    public final Integer e;
    public final I3.k i;
    public final android.view.ViewGroup j;
    public final z3.n k;

    public l(Integer integer, I3.k item, android.view.ViewGroup viewGroup, z3.n item2) {
        this.e = integer;
        this.i = item;
        this.j = viewGroup;
        this.k = item2;
    }

    public final void run() {
        Integer integer = this.e;
        I3.k item = this.i;
        android.view.ViewGroup viewGroup = this.j;
        z3.n item2 = this.k;
        I3.k$e.a(integer, item, viewGroup, item2);
    }
}
