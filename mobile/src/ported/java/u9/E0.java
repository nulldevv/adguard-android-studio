package u9;

/** SOARecord.java */
public class E0 extends u9.v0 {
    public u9.j0 m;
    public u9.j0 n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;

    public E0() {
        super();
    }

    public E0(u9.j0 item, int value, long value2, u9.j0 item2, u9.j0 item3, long value3, long value4, long value5, long value6, long value7) {
        super(item, 6, value, value2);
        u9.j0 item4 = u9.v0.d("host", item2);
        this.m = item4;
        u9.j0 item5 = u9.v0.d("admin", item3);
        this.n = item5;
        long value8 = u9.v0.f("serial", value3);
        this.o = value8;
        long value9 = u9.v0.f("refresh", value4);
        this.p = value9;
        long value10 = u9.v0.f("retry", value5);
        this.q = value10;
        long value11 = u9.v0.f("expire", value6);
        this.r = value11;
        long value12 = u9.v0.f("minimum", value7);
        this.s = value12;
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        u9.j0 item3 = this.m;
        item3.A(item, item2, flag);
        u9.j0 item4 = this.n;
        item4.A(item, item2, flag);
        long value = this.o;
        item.k(value);
        long value2 = this.p;
        item.k(value2);
        long value3 = this.q;
        item.k(value3);
        long value4 = this.r;
        item.k(value4);
        long value5 = this.s;
        item.k(value5);
    }

    public long I() {
        return this.s;
    }

    public long J() {
        return this.o;
    }

    public u9.v0 o() {
        u9.E0 item = new u9.E0();
        return item;
    }

    public void y(u9.s item) {
        u9.j0 item2 = new u9.j0(item);
        this.m = item2;
        u9.j0 item3 = new u9.j0(item);
        this.n = item3;
        long value = item.i();
        this.o = value;
        long value2 = item.i();
        this.p = value2;
        long value3 = item.i();
        this.q = value3;
        long value4 = item.i();
        this.r = value4;
        long value5 = item.i();
        this.s = value5;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        u9.j0 item = this.m;
        stringBuffer.append((Object) item);
        stringBuffer.append(" ");
        u9.j0 item2 = this.n;
        stringBuffer.append((Object) item2);
        boolean flag = u9.n0.a("multiline");
        if (!flag) {
            stringBuffer.append(" ");
            long value = this.o;
            stringBuffer.append(value);
            stringBuffer.append(" ");
            long value2 = this.p;
            stringBuffer.append(value2);
            stringBuffer.append(" ");
            long value3 = this.q;
            stringBuffer.append(value3);
            stringBuffer.append(" ");
            long value4 = this.r;
            stringBuffer.append(value4);
            stringBuffer.append(" ");
            long value5 = this.s;
            stringBuffer.append(value5);
            return stringBuffer.toString();
        }
        stringBuffer.append(" (\n\t\t\t\t\t");
        long value6 = this.o;
        stringBuffer.append(value6);
        stringBuffer.append("\t; serial\n\t\t\t\t\t");
        long value7 = this.p;
        stringBuffer.append(value7);
        stringBuffer.append("\t; refresh\n\t\t\t\t\t");
        long value8 = this.q;
        stringBuffer.append(value8);
        stringBuffer.append("\t; retry\n\t\t\t\t\t");
        long value9 = this.r;
        stringBuffer.append(value9);
        stringBuffer.append("\t; expire\n\t\t\t\t\t");
        long value10 = this.s;
        stringBuffer.append(value10);
        stringBuffer.append(" )\t; minimum");
        return stringBuffer.toString();
    }
}
