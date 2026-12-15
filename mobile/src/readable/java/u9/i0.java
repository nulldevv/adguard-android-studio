package u9;

import java.util.BitSet;

/** NXTRecord.java */
public class i0 extends v0 {
    public j0 m;
    public BitSet n;

    public void A(u value, n value2, boolean flag) {
        this.m.A(value, null, flag);
        int number = this.n.length();
        int number2 = 0;

        for (int index = 0; number2 < number; number2++) {
            int number3;
            if (this.n.get(number2)) {
                number3 = 1 << 7 - number2 % 8;
            } else {
                number3 = 0;
            }

            number3 = index | number3;
            if (number2 % 8 != 7) {
                index = number3;
                if (number2 != number - 1) {
                    continue;
                }
            }

            value.l(number3);
            index = 0;
        }
    }

    public v0 o() {
        return new i0();
    }

    public void y(s value) {
        this.m = new j0(value);
        this.n = new BitSet();
        int number = value.k();

        for (int index = 0; index < number; index++) {
            int number2 = value.j();

            for (int index2 = 0; index2 < 8; index2++) {
                if ((1 << 7 - index2 & number2) != 0) {
                    this.n.set(index * 8 + index2);
                }
            }
        }
    }

    public String z() {
        StringBuffer buffer = new StringBuffer();
        buffer.append(this.m);
        int number = this.n.length();

        for (short number2 = 0; number2 < number; number2++) {
            if (this.n.get(number2)) {
                buffer.append(" ");
                buffer.append(X0.d(number2));
            }
        }

        return buffer.toString();
    }
}
