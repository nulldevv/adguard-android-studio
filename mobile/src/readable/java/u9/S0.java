package u9;

import java.util.Date;
import w9.c;

/** TSIGRecord.java */
public class S0 extends v0 {
    public j0 m;
    public Date n;
    public int o;
    public byte[] p;
    public int q;
    public int r;
    public byte[] s;

    public void A(u value, n value2, boolean flag) {
        this.m.A(value, null, flag);
        long time = this.n.getTime() / 1000L;
        value.i((int)(time >> 32));
        value.k(time & 4294967295L);
        value.i(this.o);
        value.i(this.p.length);
        value.f(this.p);
        value.i(this.q);
        value.i(this.r);
        byte[] bytes = this.s;
        if (bytes != null) {
            value.i(bytes.length);
            value.f(this.s);
        } else {
            value.i(0);
        }
    }

    public v0 o() {
        return new S0();
    }

    public void y(s value) {
        this.m = new j0(value);
        this.n = new Date((((long)value.h() << 32) + value.i()) * 1000L);
        this.o = value.h();
        this.p = value.f(value.h());
        this.q = value.h();
        this.r = value.h();
        int number = value.h();
        if (number > 0) {
            this.s = value.f(number);
        } else {
            this.s = null;
        }
    }

    public String z() {
        StringBuffer buffer = new StringBuffer();
        buffer.append(this.m);
        buffer.append(" ");
        if (n0.a("multiline")) {
            buffer.append("(\n\t");
        }

        buffer.append(this.n.getTime() / 1000L);
        buffer.append(" ");
        buffer.append(this.o);
        buffer.append(" ");
        buffer.append(this.p.length);
        if (n0.a("multiline")) {
            buffer.append("\n");
            buffer.append(c.a(this.p, 64, "\t", false));
        } else {
            buffer.append(" ");
            buffer.append(c.b(this.p));
        }

        buffer.append(" ");
        buffer.append(u0.a(this.r));
        buffer.append(" ");
        byte[] bytes = this.s;
        if (bytes == null) {
            buffer.append(0);
        } else {
            buffer.append(bytes.length);
            if (n0.a("multiline")) {
                buffer.append("\n\n\n\t");
            } else {
                buffer.append(" ");
            }

            if (this.r == 18) {
                bytes = this.s;
                if (bytes.length != 6) {
                    buffer.append("<invalid BADTIME other data>");
                } else {
                    long number = bytes[0] & 255;
                    long number2 = bytes[1] & 255;
                    long number3 = (bytes[2] & 255) << 24;
                    long number4 = (bytes[3] & 255) << 16;
                    long number5 = (bytes[4] & 255) << 8;
                    long number6 = bytes[5] & 255;
                    buffer.append("<server time: ");
                    buffer.append(new Date(((number << 40) + (number2 << 32) + number3 + number4 + number5 + number6) * 1000L));
                    buffer.append(">");
                }
            } else {
                buffer.append("<");
                buffer.append(c.b(this.s));
                buffer.append(">");
            }
        }

        if (n0.a("multiline")) {
            buffer.append(" )");
        }

        return buffer.toString();
    }
}
