package b9;

/** ListItemParser.java */
public class q extends g9.a {
    public final e9.q a;
    public int b;
    public boolean c;

    public q(int value) {
        super();
        e9.q item = new e9.q();
        this.a = item;
        this.b = value;
    }

    public boolean b(e9.a item) {
        boolean flag = this.c;
        if (!flag) {
            return true;
        }
        e9.q item2 = this.a;
        e9.a item3 = ((e9.a) item2).m();
        boolean flag2 = item3 instanceof e9.p;
        if (!flag2) {
            return true;
        }
        e9.p item4 = (e9.p) item3;
        item4.o(false);
        return true;
    }

    public boolean c() {
        return true;
    }

    public g9.c e(g9.h item) {
        boolean flag = item.a();
        if (!flag) {
            int value = item.b();
            int value2 = this.b;
            if (value < value2) {
                return g9.c.d();
            }
            int value3 = item.g();
            int value4 = this.b;
            int value5 = (value3 + value4);
            return g9.c.a(value5);
        }
        e9.q item2 = this.a;
        e9.r item3 = ((e9.r) item2).c();
        if (item3 != null) {
            g9.d item4 = item.e();
            e9.a item5 = item4.g();
            boolean flag2 = item5 instanceof e9.t;
            if (flag2) {
                this.c = true;
                int value6 = item.d();
                return g9.c.b(value6);
            }
            boolean flag3 = item5 instanceof e9.q;
            if (!flag3) {
                this.c = false;
                int value7 = item.d();
                return g9.c.b(value7);
            }
            this.c = true;
            int value8 = item.d();
            return g9.c.b(value8);
        }
        return g9.c.d();
    }

    public e9.a g() {
        e9.q item = this.a;
        return item;
    }
}
