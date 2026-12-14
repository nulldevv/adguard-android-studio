package m9;

/** Collector.java */
public class a$a implements m9.g {
    public final l9.h a;
    public final m9.c b;
    public final m9.d c;

    public a$a(l9.h item, m9.c item2, m9.d item3) {
        this.a = item;
        this.b = item2;
        this.c = item3;
    }

    public void a(l9.m item, int value) {

    }

    public void b(l9.m item, int value) {
        boolean flag = item instanceof l9.h;
        if (!flag) {
            return;
        }
        l9.h item2 = (l9.h) item;
        m9.d item3 = this.c;
        l9.h item4 = this.a;
        boolean flag2 = item3.a(item4, item2);
        if (!flag2) {
            return;
        }
        m9.c item5 = this.b;
        ((java.util.AbstractCollection) item5).add((Object) item2);
    }
}
