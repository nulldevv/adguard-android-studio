package j8;

/** ListItemParser.java */
public class q extends o8.a {
    public final m8.q a;
    public int b;
    public boolean c;

    public q(int value) {
        super();
        m8.q item = new m8.q();
        this.a = item;
        this.b = value;
    }

    public boolean a() {
        return true;
    }

    public o8.c d(o8.h item) {
        boolean flag = item.a();
        if (!flag) {
            int value = item.b();
            int value2 = this.b;
            if (value < value2) {
                return o8.c.d();
            }
            int value3 = item.g();
            int value4 = this.b;
            int value5 = (value3 + value4);
            return o8.c.a(value5);
        }
        m8.q item2 = this.a;
        m8.r item3 = ((m8.r) item2).c();
        if (item3 != null) {
            o8.d item4 = item.e();
            m8.a item5 = item4.g();
            boolean flag2 = item5 instanceof m8.t;
            if (flag2) {
                this.c = true;
                int value6 = item.d();
                return o8.c.b(value6);
            }
            boolean flag3 = item5 instanceof m8.q;
            if (!flag3) {
                this.c = false;
                int value7 = item.d();
                return o8.c.b(value7);
            }
            this.c = true;
            int value8 = item.d();
            return o8.c.b(value8);
        }
        return o8.c.d();
    }

    public boolean f(m8.a item) {
        boolean flag = this.c;
        if (!flag) {
            return true;
        }
        m8.q item2 = this.a;
        m8.a item3 = ((m8.a) item2).m();
        boolean flag2 = item3 instanceof m8.p;
        if (!flag2) {
            return true;
        }
        m8.p item4 = (m8.p) item3;
        item4.o(false);
        return true;
    }

    public m8.a g() {
        m8.q item = this.a;
        return item;
    }
}
