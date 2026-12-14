package V7;

/** LazyJavaAnnotations.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V7.d e;

    public d$a(V7.d item) {
        super(1);
        this.e = item;
    }

    public final K7.c a(Z7.a annotation) {
        kotlin.jvm.internal.p.g((Object) annotation, "annotation");
        T7.c item = T7.c.a;
        V7.d item2 = this.e;
        V7.g item3 = V7.d.b(item2);
        V7.d item4 = this.e;
        boolean flag = V7.d.a(item4);
        return item.e(annotation, item3, flag);
    }

    public Object invoke(Object object) {
        Z7.a item = (Z7.a) object;
        K7.c item2 = this.a(item);
        return item2;
    }
}
