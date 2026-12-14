package I4;

/** R8$$SyntheticClass */
public final class l implements Runnable {
    public final Integer e;
    public final I4.k i;
    public final android.view.ViewGroup j;
    public final y4.p k;

    public l(Integer integer, I4.k item, android.view.ViewGroup viewGroup, y4.p item2) {
        this.e = integer;
        this.i = item;
        this.j = viewGroup;
        this.k = item2;
    }

    public final void run() {
        Integer integer = this.e;
        I4.k item = this.i;
        android.view.ViewGroup viewGroup = this.j;
        y4.p item2 = this.k;
        I4.k$e.a(integer, item, viewGroup, item2);
    }
}
