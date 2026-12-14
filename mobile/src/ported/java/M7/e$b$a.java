package M7;

/** AbstractTypeParameterDescriptor.java */
public class e$b$a implements t7.a {
    public final M7.e$b e;

    public e$b$a(M7.e$b item) {
        this.e = item;
    }

    public t8.h a() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Scope for type parameter ");
        M7.e$b item = this.e;
        i8.f item2 = item.e;
        String text = item2.d();
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        M7.e$b item3 = this.e;
        M7.e item4 = item3.i;
        java.util.List list = item4.getUpperBounds();
        return t8.n.j(text2, (java.util.Collection) list);
    }

    public Object invoke() {
        t8.h item = this.a();
        return item;
    }
}
