package e7;

/** LazyJavaPackageScope.kt */
public final class i$d extends kotlin.jvm.internal.r implements B6.a {
    public final d7.g e;
    public final e7.i i;

    public i$d(d7.g item, e7.i item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final java.util.Set a() {
        d7.g item = this.e;
        d7.b item2 = item.a();
        a7.p item3 = item2.d();
        e7.i item4 = this.i;
        e7.h item5 = item4.S();
        q7.c item6 = ((U6.z) item5).d();
        return item3.a(item6);
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
