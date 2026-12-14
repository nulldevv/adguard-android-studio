package U6;

/** AbstractTypeParameterDescriptor.java */
public class e$b$a implements B6.a {
    public final U6.e$b e;

    public e$b$a(U6.e$b item) {
        this.e = item;
    }

    public B7.h a() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Scope for type parameter ");
        U6.e$b item = this.e;
        q7.f item2 = item.e;
        String text = item2.e();
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        U6.e$b item3 = this.e;
        U6.e item4 = item3.i;
        java.util.List list = item4.getUpperBounds();
        return B7.n.j(text2, (java.util.Collection) list);
    }

    public Object invoke() {
        B7.h item = this.a();
        return item;
    }
}
