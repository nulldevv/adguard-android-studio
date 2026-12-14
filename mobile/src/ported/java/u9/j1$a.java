package u9;

/** ZoneTransferIn.java */
public class j1$a implements u9.j1$c {
    public java.util.List a;
    public java.util.List b;

    public j1$a() {}

    public j1$a(u9.i1 item) {
        this();
    }

    public static java.util.List f(u9.j1$a item) {
        return item.a;
    }

    public static java.util.List g(u9.j1$a item) {
        return item.b;
    }

    public void a() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.a = arrayList;
    }

    public void b(u9.v0 item) {
        u9.j1$b item2 = new u9.j1$b((u9.i1) null);
        java.util.List list = item2.d;
        list.add((Object) item);
        long value = u9.j1.a(item);
        item2.a = value;
        java.util.List list2 = this.b;
        list2.add((Object) item2);
    }

    public void c(u9.v0 item) {
        java.util.List list = this.b;
        if (list == null) {
            java.util.List list2 = this.a;
            list2.add((Object) item);
            return;
        }
        int value = list.size();
        int value2 = (value + -1);
        Object object = list.get(value2);
        u9.j1$b item2 = (u9.j1$b) object;
        java.util.List list3 = item2.c;
        int value3 = list3.size();
        if (value3 <= 0) {
            java.util.List list4 = item2.d;
            list4.add((Object) item);
            return;
        }
        java.util.List list5 = item2.c;
        list5.add((Object) item);
    }

    public void d() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.b = arrayList;
    }

    public void e(u9.v0 item) {
        java.util.List list = this.b;
        int value = list.size();
        int value2 = (value + -1);
        Object object = list.get(value2);
        u9.j1$b item2 = (u9.j1$b) object;
        java.util.List list2 = item2.c;
        list2.add((Object) item);
        long value3 = u9.j1.a(item);
        item2.b = value3;
    }
}
