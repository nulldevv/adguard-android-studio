package S4;

import N4.b;
import T4.c;

/** DocumentDataParser.java */
public class i implements N {
    public static final i a = new i();
    public static final T4.c$a b = T4.c$a.a(new String[]{"t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of"});

    public Object a(c value, float amount) {
        return this.b(value, amount);
    }

    public b b(c value, float amount) {
        N4.b$a value2 = N4.b$a.CENTER;
        value.l();
        String text = null;
        String text2 = null;
        float amount2 = 0.0F;
        float amount3 = 0.0F;
        amount = amount3;
        float amount4 = amount3;
        int number = 0;
        int number2 = 0;
        int number3 = number2;
        boolean flag = true;

        while (value.o()) {
            switch (value.S(b)) {
                case 0:
                    text = value.q();
                    break;
                case 1:
                    text2 = value.q();
                    break;
                case 2:
                    amount2 = (float)value.O();
                    break;
                case 3:
                    int number4 = value.e0();
                    N4.b$a value3 = N4.b$a.CENTER;
                    value2 = value3;
                    if (number4 <= value3.ordinal()) {
                        if (number4 < 0) {
                            value2 = value3;
                        } else {
                            value2 = N4.b$a.values()[number4];
                        }
                    }
                    break;
                case 4:
                    number = value.e0();
                    break;
                case 5:
                    amount3 = (float)value.O();
                    break;
                case 6:
                    amount = (float)value.O();
                    break;
                case 7:
                    number2 = s.d(value);
                    break;
                case 8:
                    number3 = s.d(value);
                    break;
                case 9:
                    amount4 = (float)value.O();
                    break;
                case 10:
                    flag = value.u();
                    break;
                default:
                    value.T();
                    value.w();
            }
        }

        value.j();
        return new b(text, text2, amount2, value2, number, amount3, amount, number2, number3, amount4, flag);
    }
}
