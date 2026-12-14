package L6;

/** KClassImpl.kt */
public final class k$a$i extends kotlin.jvm.internal.r implements B6.a {
    public final L6.k e;

    public k$a$i(L6.k item) {
        super(0);
        this.e = item;
    }

    public final R6.e a() {
        L6.k item = this.e;
        q7.b item2 = L6.k.Q(item);
        L6.k item3 = this.e;
        m6.g item4 = item3.U();
        Object object = item4.getValue();
        L6.k$a item5 = (L6.k$a) object;
        W6.k item6 = ((L6.n$b) item5).a();
        R6.H item7 = item6.b();
        boolean flag = item2.k();
        if (!flag) {
            R6.e item8 = R6.x.a(item7, item2);
            if (item8 != null) {
                return item8;
            }
            L6.k item9 = this.e;
            return L6.k.P(item9, item2, item6);
        }
        L6.k item10 = this.e;
        Class type = item10.i();
        Class type2 = kotlin.Metadata.class;
        boolean flag2 = type.isAnnotationPresent(type2);
        if (!flag2) {
            R6.e item11 = R6.x.a(item7, item2);
            if (item11 != null) {
                return item11;
            }
            L6.k item12 = this.e;
            return L6.k.P(item12, item2, item6);
        }
        E7.k item13 = item6.a();
        R6.e item14 = item13.b(item2);
        if (item14 != null) {
            return item14;
        }
        L6.k item15 = this.e;
        return L6.k.P(item15, item2, item6);
    }

    public Object invoke() {
        R6.e item = this.a();
        return item;
    }
}
