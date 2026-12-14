package n6;

/** AbstractList.kt */
public final class c$d extends n6.c implements java.util.RandomAccess {
    public final n6.c i;
    public final int j;
    public int k;

    public c$d(n6.c list, int value, int value2) {
        super();
        kotlin.jvm.internal.p.f((Object) list, "list");
        this.i = list;
        this.j = value;
        n6.c$a item = n6.c.e;
        int value3 = ((n6.a) list).size();
        item.d(value, value2, value3);
        int value4 = (value2 - value);
        this.k = value4;
    }

    public int a() {
        return this.k;
    }

    public Object get(int value) {
        n6.c$a item = n6.c.e;
        int value2 = this.k;
        item.b(value, value2);
        n6.c item2 = this.i;
        int value3 = this.j;
        int value4 = (value3 + value);
        return item2.get(value4);
    }
}
