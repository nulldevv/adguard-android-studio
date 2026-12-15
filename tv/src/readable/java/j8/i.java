package j8;

import l8.d;
import m8.g;
import o8.a;
import o8.c;
import o8.h;

/** FencedCodeBlockParser.java */
public class i extends a {
    public final g a;
    public String b;
    public StringBuilder c;

    public i(char character, int number, int number2) {
        g value = new g();
        this.a = value;
        this.c = new StringBuilder();
        value.s(character);
        value.u(number);
        value.t(number2);
    }

    public static i i(CharSequence charSequence, int number, int number2) {
        return k(charSequence, number, number2);
    }

    public static g j(i value) {
        return value.a;
    }

    public static i k(CharSequence charSequence, int number, int number2) {
        int number3 = charSequence.length();
        int number4 = 0;
        int number5 = number;

        int number6;
        for (number6 = 0; number5 < number3; number5++) {
            char character = charSequence.charAt(number5);
            if (character != '`') {
                if (character != '~') {
                    break;
                }

                number6++;
            } else {
                number4++;
            }
        }

        if (number4 >= 3 && number6 == 0) {
            return d.b('`', charSequence, number + number4) != -1 ? null : new i('`', number4, number2);
        } else {
            return number6 >= 3 && number4 == 0 ? new i('~', number6, number2) : null;
        }
    }

    public void b() {
        this.a.v(l8.a.e(this.b.trim()));
        this.a.w(this.c.toString());
    }

    public c d(h value) {
        int number = value.d();
        int number2 = value.f();
        CharSequence charSequence = value.c();
        if (value.b() < d.a && this.l(charSequence, number)) {
            return o8.c.c();
        } else {
            number = this.a.o();

            for (int index = charSequence.length(); number > 0 && number2 < index && charSequence.charAt(number2) == ' '; number--) {
                number2++;
            }

            return o8.c.b(number2);
        }
    }

    public m8.a g() {
        return this.a;
    }

    public void h(CharSequence charSequence) {
        if (this.b == null) {
            this.b = charSequence.toString();
        } else {
            this.c.append(charSequence);
            this.c.append('\n');
        }
    }

    public final boolean l(CharSequence charSequence, int number) {
        char character = this.a.n();
        int number2 = this.a.p();
        int number3 = d.k(character, charSequence, number, charSequence.length()) - number;
        boolean flag = false;
        if (number3 < number2) {
            return false;
        } else {
            if (d.m(charSequence, number + number3, charSequence.length()) == charSequence.length()) {
                flag = true;
            }

            return flag;
        }
    }
}
