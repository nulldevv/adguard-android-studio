package l9;

/** Element.java */
public class h$a implements m9.g {
    public final StringBuilder a;
    public final l9.h b;

    public h$a(l9.h item, StringBuilder stringBuilder) {
        this.b = item;
        this.a = stringBuilder;
    }

    public void a(l9.m item, int value) {
        boolean flag = item instanceof l9.h;
        if (!flag) {
            return;
        }
        l9.h item2 = (l9.h) item;
        boolean flag2 = item2.s0();
        if (!flag2) {
            return;
        }
        l9.m item3 = item.t();
        boolean flag3 = item3 instanceof l9.p;
        if (!flag3) {
            return;
        }
        StringBuilder stringBuilder = this.a;
        boolean flag4 = l9.p.Y(stringBuilder);
        if (flag4) {
            return;
        }
        StringBuilder stringBuilder2 = this.a;
        stringBuilder2.append((char) 32);
    }

    public void b(l9.m item, int value) {
        boolean flag = item instanceof l9.p;
        if (!flag) {
            boolean flag2 = item instanceof l9.h;
            if (!flag2) {
                return;
            }
            l9.h item2 = (l9.h) item;
            StringBuilder stringBuilder = this.a;
            int value2 = stringBuilder.length();
            if (value2 <= 0) {
                return;
            }
            boolean flag3 = item2.s0();
            if (flag3) {
                StringBuilder stringBuilder2 = this.a;
                boolean flag4 = l9.p.Y(stringBuilder2);
                if (flag4) {
                    return;
                }
                StringBuilder stringBuilder3 = this.a;
                stringBuilder3.append((char) 32);
                return;
            }
            org.jsoup.parser.h item3 = l9.h.S(item2);
            String text = item3.c();
            boolean flag5 = text.equals((Object) "br");
            if (!flag5) {
                return;
            }
            StringBuilder stringBuilder4 = this.a;
            boolean flag6 = l9.p.Y(stringBuilder4);
            if (flag6) {
                return;
            }
            StringBuilder stringBuilder5 = this.a;
            stringBuilder5.append((char) 32);
            return;
        }
        l9.p item4 = (l9.p) item;
        StringBuilder stringBuilder6 = this.a;
        l9.h.R(stringBuilder6, item4);
    }
}
