package Z3;

/** R8$$SyntheticClass */
public final class h implements androidx.lifecycle.Observer {
    public final Z3.i a;
    public final androidx.lifecycle.Observer b;

    public h(Z3.i item, androidx.lifecycle.Observer observer) {
        this.a = item;
        this.b = observer;
    }

    public final void onChanged(Object object) {
        Z3.i item = this.a;
        androidx.lifecycle.Observer observer = this.b;
        b4.a item2 = (b4.a) object;
        Z3.i.a(item, observer, item2);
    }
}
