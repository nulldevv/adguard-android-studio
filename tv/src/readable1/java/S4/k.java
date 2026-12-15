package S4;

import O4.b;
import T4.c;
import com.airbnb.lottie.h;

/** DropShadowEffectParser.java */
public class k {
    public static final T4.c$a f = T4.c$a.a(new String[]{"ef"});
    public static final T4.c$a g = T4.c$a.a(new String[]{"nm", "v"});
    public O4.a a;
    public b b;
    public b c;
    public b d;
    public b e;

    public final void a(c value, h value2) {
        value.l();
        String text = "";

        while (value.o()) {
            int number = value.S(g);
            if (number != 0) {
                byte octet = 1;
                if (number != 1) {
                    value.T();
                    value.w();
                } else {
                    label46: {
                        text.hashCode();
                        switch (text.hashCode()) {
                            case 353103893:
                                if (text.equals("Distance")) {
                                    octet = 0;
                                    break label46;
                                }
                                break;
                            case 397447147:
                                if (text.equals("Opacity")) {
                                    break label46;
                                }
                                break;
                            case 1041377119:
                                if (text.equals("Direction")) {
                                    octet = 2;
                                    break label46;
                                }
                                break;
                            case 1379387491:
                                if (text.equals("Shadow Color")) {
                                    octet = 3;
                                    break label46;
                                }
                                break;
                            case 1383710113:
                                if (text.equals("Softness")) {
                                    octet = 4;
                                    break label46;
                                }
                        }

                        octet = -1;
                    }

                    switch (octet) {
                        case 0:
                            this.d = S4.d.e(value, value2);
                            break;
                        case 1:
                            this.b = S4.d.f(value, value2, false);
                            break;
                        case 2:
                            this.c = S4.d.f(value, value2, false);
                            break;
                        case 3:
                            this.a = S4.d.c(value, value2);
                            break;
                        case 4:
                            this.e = S4.d.e(value, value2);
                            break;
                        default:
                            value.w();
                    }
                }
            } else {
                text = value.q();
            }
        }

        value.j();
    }

    public j b(c value, h value2) {
        while (value.o()) {
            if (value.S(f) != 0) {
                value.T();
                value.w();
            } else {
                value.i();

                while (value.o()) {
                    this.a(value, value2);
                }

                value.m();
            }
        }

        O4.a value3 = this.a;
        if (value3 != null) {
            b value4 = this.b;
            if (value4 != null) {
                b value5 = this.c;
                if (value5 != null) {
                    b value6 = this.d;
                    if (value6 != null) {
                        b value7 = this.e;
                        if (value7 != null) {
                            return new j(value3, value4, value5, value6, value7);
                        }
                    }
                }
            }
        }

        return null;
    }
}
