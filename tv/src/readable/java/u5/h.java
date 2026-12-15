package u5;

import java.nio.charset.StandardCharsets;
import o5.b;

/** EncoderContext.java */
public final class h {
    public final String a;
    public m b;
    public b c;
    public b d;
    public final StringBuilder e;
    public int f;
    public int g;
    public l h;
    public int i;

    public h(String text) {
        byte[] bytes = text.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder builder = new StringBuilder(bytes.length);
        int number = bytes.length;

        for (int index = 0; index < number; index++) {
            char character = (char)(bytes[index] & 255);
            if (character == '?' && text.charAt(index) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }

            builder.append(character);
        }

        this.a = builder.toString();
        this.b = m.FORCE_NONE;
        this.e = new StringBuilder(text.length());
        this.g = -1;
    }

    public int a() {
        return this.e.length();
    }

    public StringBuilder b() {
        return this.e;
    }

    public char c() {
        return this.a.charAt(this.f);
    }

    public String d() {
        return this.a;
    }

    public int e() {
        return this.g;
    }

    public int f() {
        return this.h() - this.f;
    }

    public l g() {
        return this.h;
    }

    public final int h() {
        return this.a.length() - this.i;
    }

    public boolean i() {
        boolean flag = this.f < this.h();

        return flag;
    }

    public void j() {
        this.g = -1;
    }

    public void k() {
        this.h = null;
    }

    public void l(b value, b value2) {
        this.c = value;
        this.d = value2;
    }

    public void m(int number) {
        this.i = number;
    }

    public void n(m value) {
        this.b = value;
    }

    public void o(int number) {
        this.g = number;
    }

    public void p() {
        this.q(this.a());
    }

    public void q(int number) {
        l value = this.h;
        if (value == null || number > value.a()) {
            this.h = l.l(number, this.b, this.c, this.d, true);
        }
    }

    public void r(char character) {
        this.e.append(character);
    }

    public void s(String text) {
        this.e.append(text);
    }
}
