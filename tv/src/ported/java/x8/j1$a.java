package x8;

/** ZoneTransferIn.java */
public class j1$a implements x8.j1$c {
    public java.util.List a;
    public java.util.List b;

    public j1$a() {}

    public j1$a(x8.i1 item) {
        this();
    }

    public static java.util.List f(x8.j1$a item) {
        return item.a;
    }

    public static java.util.List g(x8.j1$a item) {
        return item.b;
    }

    public void a(x8.v0 item) {
        java.util.List list = this.b;
        int value = list.size();
        int value2 = (value + -1);
        Object object = list.get(value2);
        x8.j1$b item2 = (x8.j1$b) object;
        java.util.List list2 = item2.c;
        list2.add((Object) item);
        long value3 = x8.j1.a(item);
        item2.b = value3;
    }

    public void b() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.a = arrayList;
    }

    public void c() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.b = arrayList;
    }

    public void d(x8.v0 item) {
        x8.j1$b item2 = new x8.j1$b((x8.i1) null);
        java.util.List list = item2.d;
        list.add((Object) item);
        long value = x8.j1.a(item);
        item2.a = value;
        java.util.List list2 = this.b;
        list2.add((Object) item2);
    }

    public void e(x8.v0 item) {
        java.util.List list = this.b;
        if (list == null) {
            java.util.List list2 = this.a;
            list2.add((Object) item);
            return;
        }
        int value = list.size();
        int value2 = (value + -1);
        Object object = list.get(value2);
        x8.j1$b item2 = (x8.j1$b) object;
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
}
