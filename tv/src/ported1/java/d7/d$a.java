package d7;

/** LazyJavaAnnotations.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final d7.d e;

    public d$a(d7.d item) {
        super(1);
        this.e = item;
    }

    public final S6.c a(h7.a annotation) {
        kotlin.jvm.internal.p.f((Object) annotation, "annotation");
        b7.c item = b7.c.a;
        d7.d item2 = this.e;
        d7.g item3 = d7.d.b(item2);
        d7.d item4 = this.e;
        boolean flag = d7.d.a(item4);
        return item.e(annotation, item3, flag);
    }

    public Object invoke(Object object) {
        h7.a item = (h7.a) object;
        S6.c item2 = this.a(item);
        return item2;
    }
}
