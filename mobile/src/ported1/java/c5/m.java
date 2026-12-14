package c5;

/** R8$$SyntheticClass */
public final class m implements androidx.lifecycle.Observer {
    public final c5.n a;
    public final androidx.lifecycle.Observer b;

    public m(c5.n item, androidx.lifecycle.Observer observer) {
        this.a = item;
        this.b = observer;
    }

    public final void onChanged(Object object) {
        c5.n item = this.a;
        androidx.lifecycle.Observer observer = this.b;
        e5.c item2 = (e5.c) object;
        c5.n.a(item, observer, item2);
    }
}
