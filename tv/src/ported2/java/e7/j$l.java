package e7;

/** LazyJavaScope.kt */
public final class j$l extends kotlin.jvm.internal.r implements B6.a {
    public final e7.j e;
    public final h7.n i;
    public final kotlin.jvm.internal.F j;

    public j$l(e7.j item, h7.n item2, kotlin.jvm.internal.F item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final H7.j a() {
        e7.j item = this.e;
        d7.g item2 = item.w();
        H7.n item3 = item2.e();
        e7.j item4 = this.e;
        h7.n item5 = this.i;
        kotlin.jvm.internal.F item6 = this.j;
        e7.j$l$a item7 = new e7.j$l$a(item4, item5, item6);
        return item3.d((B6.a) item7);
    }

    public Object invoke() {
        H7.j item = this.a();
        return item;
    }
}
