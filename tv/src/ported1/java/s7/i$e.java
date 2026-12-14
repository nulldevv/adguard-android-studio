package s7;

/** GeneratedMessageLite.java */
public final class i$e implements s7.h$b {
    public final s7.j$b e;
    public final int i;
    public final s7.z$b j;
    public final boolean k;
    public final boolean l;

    public i$e(s7.j$b item, int value, s7.z$b item2, boolean flag, boolean flag2) {
        this.e = item;
        this.i = value;
        this.j = item2;
        this.k = flag;
        this.l = flag2;
    }

    public s7.z$b a() {
        return this.j;
    }

    public s7.z$c b() {
        s7.z$b item = this.j;
        return item.getJavaType();
    }

    public s7.q$a c(s7.q$a item, s7.q item2) {
        s7.i$b item3 = (s7.i$b) item;
        s7.i item4 = (s7.i) item2;
        s7.i$b item5 = item3.l(item4);
        return item5;
    }

    public int compareTo(Object object) {
        s7.i$e item = (s7.i$e) object;
        return this.d(item);
    }

    public int d(s7.i$e item) {
        int value = this.i;
        int value2 = item.i;
        return (value - value2);
    }

    public s7.j$b e() {
        return this.e;
    }

    public int getNumber() {
        return this.i;
    }

    public boolean isPacked() {
        return this.l;
    }

    public boolean isRepeated() {
        return this.k;
    }
}
