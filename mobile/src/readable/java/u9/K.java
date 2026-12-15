package u9;

import java.security.PublicKey;
import w9.c;

/** KEYBase.java */
public abstract class K extends v0 {
    public int m;
    public int n;
    public int o;
    public byte[] p;
    public int q = -1;
    public PublicKey r = null;

    public void A(u value, n value2, boolean flag) {
        value.i(this.m);
        value.l(this.n);
        value.l(this.o);
        byte[] bytes = this.p;
        if (bytes != null) {
            value.f(bytes);
        }
    }

    public int I() {
        int number = this.q;
        if (number >= 0) {
            return number;
        } else {
            u value = new u();
            byte octet = 0;
            this.A(value, null, false);
            byte[] bytes = value.e();
            int number2;
            if (this.o == 1) {
                byte octet2 = bytes[bytes.length - 3];
                number2 = bytes[bytes.length - 2] & 255;
                number = (octet2 & 255) << 8;
            } else {
                for (number2 = 0; octet < bytes.length - 1; octet += 2) {
                    number2 += ((bytes[octet] & 255) << 8) + (bytes[octet + 1] & 255);
                }

                number = number2;
                if (octet < bytes.length) {
                    number = number2 + ((bytes[octet] & 255) << 8);
                }

                number2 = number >> 16 & 65535;
            }

            number = number + number2 & 65535;
            this.q = number;
            return number;
        }
    }

    public void y(s value) {
        this.m = value.h();
        this.n = value.j();
        this.o = value.j();
        if (value.k() > 0) {
            this.p = value.e();
        }
    }

    public String z() {
        StringBuffer buffer = new StringBuffer();
        buffer.append(this.m);
        buffer.append(" ");
        buffer.append(this.n);
        buffer.append(" ");
        buffer.append(this.o);
        if (this.p != null) {
            if (n0.a("multiline")) {
                buffer.append(" (\n");
                buffer.append(c.a(this.p, 64, "\t", true));
                buffer.append(" ; key_tag = ");
                buffer.append(this.I());
            } else {
                buffer.append(" ");
                buffer.append(c.b(this.p));
            }
        }

        return buffer.toString();
    }
}
