package x8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** TXTBase.java */
public abstract class U0 extends v0 {
    public List m;

    public void A(u value, n value2, boolean flag) {
        Iterator iterator = this.m.iterator();

        while (iterator.hasNext()) {
            value.h((byte[])iterator.next());
        }
    }

    public void y(s value) {
        this.m = new ArrayList(2);

        while (value.k() > 0) {
            byte[] bytes = value.g();
            this.m.add(bytes);
        }
    }

    public String z() {
        StringBuffer buffer = new StringBuffer();
        Iterator iterator = this.m.iterator();

        while (iterator.hasNext()) {
            buffer.append(v0.d((byte[])iterator.next(), true));
            if (iterator.hasNext()) {
                buffer.append(" ");
            }
        }

        return buffer.toString();
    }
}
