package x8;

/** SOARecord.java */
public class E0 extends x8.v0 {
    public x8.j0 m;
    public x8.j0 n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;

    public E0() {
        super();
    }

    public E0(x8.j0 item, int value, long value2, x8.j0 item2, x8.j0 item3, long value3, long value4, long value5, long value6, long value7) {
        super(item, 6, value, value2);
        x8.j0 item4 = x8.v0.e("host", item2);
        this.m = item4;
        x8.j0 item5 = x8.v0.e("admin", item3);
        this.n = item5;
        long value8 = x8.v0.g("serial", value3);
        this.o = value8;
        long value9 = x8.v0.g("refresh", value4);
        this.p = value9;
        long value10 = x8.v0.g("retry", value5);
        this.q = value10;
        long value11 = x8.v0.g("expire", value6);
        this.r = value11;
        long value12 = x8.v0.g("minimum", value7);
        this.s = value12;
    }

    public void A(x8.u item, x8.n item2, boolean flag) {
        x8.j0 item3 = this.m;
        item3.A(item, item2, flag);
        x8.j0 item4 = this.n;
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

    public x8.v0 p() {
        x8.E0 item = new x8.E0();
        return item;
    }

    public void y(x8.s item) {
        x8.j0 item2 = new x8.j0(item);
        this.m = item2;
        x8.j0 item3 = new x8.j0(item);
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
        x8.j0 item = this.m;
        stringBuffer.append((Object) item);
        stringBuffer.append(" ");
        x8.j0 item2 = this.n;
        stringBuffer.append((Object) item2);
        boolean flag = x8.n0.a("multiline");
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
