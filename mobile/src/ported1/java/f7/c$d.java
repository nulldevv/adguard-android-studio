package f7;

/** AbstractList.kt */
public final class c$d extends f7.c implements java.util.RandomAccess {
    public final f7.c i;
    public final int j;
    public int k;

    public c$d(f7.c list, int value, int value2) {
        super();
        kotlin.jvm.internal.p.g((Object) list, "list");
        this.i = list;
        this.j = value;
        f7.c$a item = f7.c.e;
        int value3 = ((f7.a) list).size();
        item.d(value, value2, value3);
        int value4 = (value2 - value);
        this.k = value4;
    }

    public int a() {
        return this.k;
    }

    public Object get(int value) {
        f7.c$a item = f7.c.e;
        int value2 = this.k;
        item.b(value, value2);
        f7.c item2 = this.i;
        int value3 = this.j;
        int value4 = (value3 + value);
        return item2.get(value4);
    }
}
