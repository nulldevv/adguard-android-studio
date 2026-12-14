package G6;

/** CorePlugin.java */
public class a$e implements F6.l$c {
    public a$e() {}

    public void a(F6.l item, e9.r item2) {
        e9.t item3 = (e9.t) item2;
        this.b(item, item3);
    }

    public void b(F6.l item, e9.t item2) {
        boolean flag = G6.a.l(item2);
        if (flag) {
            int value = item.length();
            item.E((e9.r) item2);
            F6.o item3 = G6.b.f;
            F6.q item4 = item.A();
            Boolean item5 = Boolean.valueOf(flag);
            item3.d(item4, (Object) item5);
            item.z((e9.r) item2, value);
            if (flag) {
                return;
            }
            item.s((e9.r) item2);
            return;
        }
        item.g((e9.r) item2);
        int value2 = item.length();
        item.E((e9.r) item2);
        F6.o item6 = G6.b.f;
        F6.q item7 = item.A();
        Boolean item8 = Boolean.valueOf(flag);
        item6.d(item7, (Object) item8);
        item.z((e9.r) item2, value2);
        if (flag) {
            return;
        }
        item.s((e9.r) item2);
    }
}
