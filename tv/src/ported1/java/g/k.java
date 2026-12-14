package g;
import g.l;
import B6.a;

/** R8$$SyntheticClass */
public final class k implements android.view.View.OnClickListener {
    public final kotlin.jvm.internal.E e;
    public final int i;
    public final a j;

    public k(kotlin.jvm.internal.E item, int value, a item2) {
        this.e = item;
        this.i = value;
        this.j = item2;
    }

    public final void onClick(android.view.View view) {
        kotlin.jvm.internal.E item = this.e;
        int value = this.i;
        a item2 = this.j;
        l.a(item, value, item2, view);
    }
}
