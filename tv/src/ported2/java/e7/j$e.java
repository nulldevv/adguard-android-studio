package e7;

/** LazyJavaScope.kt */
public final class j$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final e7.j e;

    public j$e(e7.j item) {
        super(1);
        this.e = item;
    }

    public final R6.V a(q7.f name) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        e7.j item = this.e;
        e7.j item2 = item.B();
        if (item2 == null) {
            e7.j item3 = this.e;
            H7.i item4 = item3.y();
            Object object = ((B6.a) item4).invoke();
            e7.b item5 = (e7.b) object;
            h7.n item6 = item5.c(name);
            if (item6 == null) {
                return null;
            }
            boolean flag = item6.G();
            if (flag) {
                return null;
            }
            e7.j item7 = this.e;
            R6.V item8 = e7.j.j(item7, item6);
            return item8;
        }
        e7.j item9 = this.e;
        e7.j item10 = item9.B();
        H7.h item11 = e7.j.h(item10);
        Object object2 = ((kotlin.jvm.functions.Function1) item11).invoke((Object) name);
        return (R6.V) object2;
    }

    public Object invoke(Object object) {
        q7.f item = (q7.f) object;
        R6.V item2 = this.a(item);
        return item2;
    }
}
