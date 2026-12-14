package U6;

/** EnumEntrySyntheticClassDescriptor.java */
public class n$a$b implements kotlin.jvm.functions.Function1 {
    public final U6.n e;
    public final U6.n$a i;

    public n$a$b(U6.n$a item, U6.n item2) {
        this.i = item;
        this.e = item2;
    }

    public java.util.Collection a(q7.f item) {
        U6.n$a item2 = this.i;
        return U6.n$a.j(item2, item);
    }

    public Object invoke(Object object) {
        q7.f item = (q7.f) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
