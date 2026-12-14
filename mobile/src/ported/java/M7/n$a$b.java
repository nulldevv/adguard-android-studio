package M7;

/** EnumEntrySyntheticClassDescriptor.java */
public class n$a$b implements kotlin.jvm.functions.Function1 {
    public final M7.n e;
    public final M7.n$a i;

    public n$a$b(M7.n$a item, M7.n item2) {
        this.i = item;
        this.e = item2;
    }

    public java.util.Collection a(i8.f item) {
        M7.n$a item2 = this.i;
        return M7.n$a.j(item2, item);
    }

    public Object invoke(Object object) {
        i8.f item = (i8.f) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
