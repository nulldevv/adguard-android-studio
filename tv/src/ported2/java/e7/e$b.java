package e7;

/** LazyJavaAnnotationDescriptor.kt */
public final class e$b extends kotlin.jvm.internal.r implements B6.a {
    public final e7.e e;

    public e$b(e7.e item) {
        super(0);
        this.e = item;
    }

    public final q7.c a() {
        e7.e item = this.e;
        h7.a item2 = e7.e.e(item);
        q7.b item3 = item2.j();
        if (item3 == null) {
            return null;
        }
        q7.c item4 = item3.b();
        return item4;
    }

    public Object invoke() {
        q7.c item = this.a();
        return item;
    }
}
