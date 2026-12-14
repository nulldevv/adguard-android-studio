package m9;

/** Collector.java */
public class a$b implements m9.e {
    public final l9.h a;
    public l9.h b;
    public final m9.d c;

    public a$b(l9.h item, m9.d item2) {
        this.b = null;
        this.a = item;
        this.c = item2;
    }

    public static l9.h c(m9.a$b item) {
        return item.b;
    }

    public m9.e$a a(l9.m item, int value) {
        return m9.e$a.CONTINUE;
    }

    public m9.e$a b(l9.m item, int value) {
        boolean flag = item instanceof l9.h;
        if (!flag) {
            return m9.e$a.CONTINUE;
        }
        l9.h item2 = (l9.h) item;
        m9.d item3 = this.c;
        l9.h item4 = this.a;
        boolean flag2 = item3.a(item4, item2);
        if (!flag2) {
            return m9.e$a.CONTINUE;
        }
        this.b = item2;
        return m9.e$a.STOP;
    }
}
