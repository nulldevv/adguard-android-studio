package u9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** OPTRecord.java */
public class l0 extends v0 {
    public List m;

    public void A(u value, n value2, boolean flag) {
        List list = this.m;
        if (list != null) {
            Iterator iterator = list.iterator();

            while (iterator.hasNext()) {
                ((w)iterator.next()).f(value);
            }
        }
    }

    public int I() {
        return (int)(super.k >>> 24);
    }

    public int J() {
        return (int)(super.k & 65535L);
    }

    public int K() {
        return super.j;
    }

    public int L() {
        return (int)(super.k >>> 16 & 255L);
    }

    public boolean equals(Object value) {
        boolean flag = super.equals(value) && super.k == ((l0)value).k;

        return flag;
    }

    public v0 o() {
        return new l0();
    }

    public void y(s value) {
        if (value.k() > 0) {
            this.m = new ArrayList();
        }

        while (value.k() > 0) {
            w value2 = w.a(value);
            this.m.add(value2);
        }
    }

    public String z() {
        StringBuffer buffer = new StringBuffer();
        List list = this.m;
        if (list != null) {
            buffer.append(list);
            buffer.append(" ");
        }

        buffer.append(" ; payload ");
        buffer.append(this.K());
        buffer.append(", xrcode ");
        buffer.append(this.I());
        buffer.append(", version ");
        buffer.append(this.L());
        buffer.append(", flags ");
        buffer.append(this.J());
        return buffer.toString();
    }
}
