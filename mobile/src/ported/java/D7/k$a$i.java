package D7;

/** KClassImpl.kt */
public final class k$a$i extends kotlin.jvm.internal.r implements t7.a {
    public final D7.k e;

    public k$a$i(D7.k item) {
        super(0);
        this.e = item;
    }

    public final J7.e a() {
        D7.k item = this.e;
        i8.b item2 = D7.k.Q(item);
        D7.k item3 = this.e;
        e7.g item4 = item3.U();
        Object object = item4.getValue();
        D7.k$a item5 = (D7.k$a) object;
        O7.k item6 = ((D7.n$b) item5).a();
        J7.H item7 = item6.b();
        boolean flag = item2.k();
        if (!flag) {
            J7.e item8 = J7.x.a(item7, item2);
            if (item8 != null) {
                return item8;
            }
            D7.k item9 = this.e;
            return D7.k.P(item9, item2, item6);
        }
        D7.k item10 = this.e;
        Class type = item10.k();
        Class type2 = kotlin.Metadata.class;
        boolean flag2 = type.isAnnotationPresent(type2);
        if (!flag2) {
            J7.e item11 = J7.x.a(item7, item2);
            if (item11 != null) {
                return item11;
            }
            D7.k item12 = this.e;
            return D7.k.P(item12, item2, item6);
        }
        w8.k item13 = item6.a();
        J7.e item14 = item13.b(item2);
        if (item14 != null) {
            return item14;
        }
        D7.k item15 = this.e;
        return D7.k.P(item15, item2, item6);
    }

    public Object invoke() {
        J7.e item = this.a();
        return item;
    }
}
