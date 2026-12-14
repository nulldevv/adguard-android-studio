package W7;

/** LazyJavaScope.kt */
public final class j$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final W7.j e;

    public j$e(W7.j item) {
        super(1);
        this.e = item;
    }

    public final J7.V a(i8.f name) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        W7.j item = this.e;
        W7.j item2 = item.B();
        if (item2 == null) {
            W7.j item3 = this.e;
            z8.i item4 = item3.y();
            Object object = ((t7.a) item4).invoke();
            W7.b item5 = (W7.b) object;
            Z7.n item6 = item5.b(name);
            if (item6 == null) {
                return null;
            }
            boolean flag = item6.G();
            if (flag) {
                return null;
            }
            W7.j item7 = this.e;
            J7.V item8 = W7.j.j(item7, item6);
            return item8;
        }
        W7.j item9 = this.e;
        W7.j item10 = item9.B();
        z8.h item11 = W7.j.h(item10);
        Object object2 = ((kotlin.jvm.functions.Function1) item11).invoke((Object) name);
        return (J7.V) object2;
    }

    public Object invoke(Object object) {
        i8.f item = (i8.f) object;
        J7.V item2 = this.a(item);
        return item2;
    }
}
