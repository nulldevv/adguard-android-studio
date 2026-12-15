package j8;

import java.util.ArrayList;
import java.util.List;
import l8.d;
import m8.m;
import o8.a;
import o8.c;
import o8.h;

/** IndentedCodeBlockParser.java */
public class l extends a {
    public final m a = new m();
    public final List b = new ArrayList();

    public void b() {
        int number = this.b.size() - 1;

        while (number >= 0 && d.f((CharSequence)this.b.get(number))) {
            number--;
        }

        StringBuilder builder = new StringBuilder();

        for (int index = 0; index < number + 1; index++) {
            builder.append((CharSequence)this.b.get(index));
            builder.append('\n');
        }

        String text = builder.toString();
        this.a.o(text);
    }

    public c d(h value) {
        if (value.b() >= d.a) {
            return c.a(value.g() + d.a);
        } else {
            return value.a() ? c.b(value.d()) : c.d();
        }
    }

    public m8.a g() {
        return this.a;
    }

    public void h(CharSequence charSequence) {
        this.b.add(charSequence);
    }
}
