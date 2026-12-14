package I4;

/** R8$$SyntheticClass */
public final class j implements Runnable {
    public final android.view.ViewGroup e;
    public final I4.k i;
    public final y4.p j;
    public final int k;

    public j(android.view.ViewGroup viewGroup, I4.k item, y4.p item2, int value) {
        this.e = viewGroup;
        this.i = item;
        this.j = item2;
        this.k = value;
    }

    public final void run() {
        android.view.ViewGroup viewGroup = this.e;
        I4.k item = this.i;
        y4.p item2 = this.j;
        int value = this.k;
        I4.k.l(viewGroup, item, item2, value);
    }
}
