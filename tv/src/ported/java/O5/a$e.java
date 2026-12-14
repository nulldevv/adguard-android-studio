package O5;

/** CorePlugin.java */
public class a$e implements N5.l$c {
    public a$e() {}

    public void a(N5.l item, m8.r item2) {
        m8.t item3 = (m8.t) item2;
        this.b(item, item3);
    }

    public void b(N5.l item, m8.t item2) {
        boolean flag = O5.a.l(item2);
        if (flag) {
            int value = item.length();
            item.g((m8.r) item2);
            N5.o item3 = O5.b.f;
            N5.q item4 = item.D();
            Boolean item5 = Boolean.valueOf(flag);
            item3.d(item4, (Object) item5);
            item.C((m8.r) item2, value);
            if (flag) {
                return;
            }
            item.s((m8.r) item2);
            return;
        }
        item.w((m8.r) item2);
        int value2 = item.length();
        item.g((m8.r) item2);
        N5.o item6 = O5.b.f;
        N5.q item7 = item.D();
        Boolean item8 = Boolean.valueOf(flag);
        item6.d(item7, (Object) item8);
        item.C((m8.r) item2, value2);
        if (flag) {
            return;
        }
        item.s((m8.r) item2);
    }
}
