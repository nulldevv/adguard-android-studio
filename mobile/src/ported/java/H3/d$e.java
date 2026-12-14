package H3;

/** DnsServersManager.kt */
public final class d$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final I3.b i;
    public final H3.d j;
    public final boolean k;

    public d$e(int value, I3.b item, H3.d item2, boolean flag) {
        super(1);
        this.e = value;
        this.i = item;
        this.j = item2;
        this.k = flag;
    }

    public final H3.d$c a(H3.d$c data) {
        kotlin.jvm.internal.p.g((Object) data, "data");
        int value = this.e;
        if (value < 0) {
            java.util.List list = data.b();
            I3.b item = this.i;
            list.add((Object) item);
            H3.d item2 = this.j;
            int value2 = this.e;
            I3.b item3 = this.i;
            H3.d$e$a item4 = new H3.d$e$a(value2, item3);
            H3.d.d(item2, (kotlin.jvm.functions.Function1) item4);
            boolean flag = this.k;
            if (!flag) {
                return data;
            }
            H3.d item5 = this.j;
            H3.f item6 = H3.d.b(item5);
            I3.b item7 = this.i;
            int value3 = item7.a();
            Integer integer = Integer.valueOf(value3);
            item6.v3(integer);
            I3.b item8 = this.i;
            data.g(item8);
            return data;
        }
        java.util.List list2 = data.b();
        int value4 = list2.size();
        if (value >= value4) {
            java.util.List list3 = data.b();
            I3.b item9 = this.i;
            list3.add((Object) item9);
            H3.d item10 = this.j;
            int value5 = this.e;
            I3.b item11 = this.i;
            H3.d$e$a item12 = new H3.d$e$a(value5, item11);
            H3.d.d(item10, (kotlin.jvm.functions.Function1) item12);
            boolean flag2 = this.k;
            if (!flag2) {
                return data;
            }
            H3.d item13 = this.j;
            H3.f item14 = H3.d.b(item13);
            I3.b item15 = this.i;
            int value6 = item15.a();
            Integer integer2 = Integer.valueOf(value6);
            item14.v3(integer2);
            I3.b item16 = this.i;
            data.g(item16);
            return data;
        }
        java.util.List list4 = data.b();
        int value7 = this.e;
        I3.b item17 = this.i;
        list4.add(value7, (Object) item17);
        H3.d item18 = this.j;
        int value8 = this.e;
        I3.b item19 = this.i;
        H3.d$e$a item20 = new H3.d$e$a(value8, item19);
        H3.d.d(item18, (kotlin.jvm.functions.Function1) item20);
        boolean flag3 = this.k;
        if (!flag3) {
            return data;
        }
        H3.d item21 = this.j;
        H3.f item22 = H3.d.b(item21);
        I3.b item23 = this.i;
        int value9 = item23.a();
        Integer integer3 = Integer.valueOf(value9);
        item22.v3(integer3);
        I3.b item24 = this.i;
        data.g(item24);
        return data;
    }

    public Object invoke(Object object) {
        H3.d$c item = (H3.d$c) object;
        H3.d$c item2 = this.a(item);
        return item2;
    }
}
