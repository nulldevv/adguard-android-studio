package C3;

/** LogFailures.kt */
public final class c {
    public static final C3.c$b b;
    public final m3.c a;

    static {
        C3.c$b item = new C3.c$b((kotlin.jvm.internal.h) null);
        b = item;
    }

    public c() {
        m3.c item = new m3.c(0);
        this.a = item;
    }

    public final C3.c$a a() {
        m3.c item = this.a;
        int value = item.a();
        if (value <= 3) {
            m3.c item2 = this.a;
            int value2 = item2.b();
            if (value2 >= 3) {
                if (value2 != 3) {
                    return C3.c$a.NONE;
                }
                C3.c$a item3 = C3.c$a.NOTICE;
                return item3;
            }
            C3.c$a item4 = C3.c$a.WRITE;
            return item4;
        }
        return C3.c$a.NONE;
    }
}
