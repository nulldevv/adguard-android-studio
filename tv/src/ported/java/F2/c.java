package F2;

/** LogFailures.kt */
public final class c {
    public static final F2.c$b b;
    public final p2.c a;

    static {
        F2.c$b item = new F2.c$b((kotlin.jvm.internal.h) null);
        b = item;
    }

    public c() {
        p2.c item = new p2.c(0);
        this.a = item;
    }

    public final F2.c$a a() {
        p2.c item = this.a;
        int value = item.a();
        if (value <= 3) {
            p2.c item2 = this.a;
            int value2 = item2.b();
            if (value2 >= 3) {
                if (value2 != 3) {
                    return F2.c$a.NONE;
                }
                F2.c$a item3 = F2.c$a.NOTICE;
                return item3;
            }
            F2.c$a item4 = F2.c$a.WRITE;
            return item4;
        }
        return F2.c$a.NONE;
    }
}
