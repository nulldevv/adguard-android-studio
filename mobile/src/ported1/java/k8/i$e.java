package k8;

/** GeneratedMessageLite.java */
public final class i$e implements k8.h$b {
    public final k8.j$b e;
    public final int i;
    public final k8.z$b j;
    public final boolean k;
    public final boolean l;

    public i$e(k8.j$b item, int value, k8.z$b item2, boolean flag, boolean flag2) {
        this.e = item;
        this.i = value;
        this.j = item2;
        this.k = flag;
        this.l = flag2;
    }

    public k8.z$b a() {
        return this.j;
    }

    public k8.z$c b() {
        k8.z$b item = this.j;
        return item.getJavaType();
    }

    public int c(k8.i$e item) {
        int value = this.i;
        int value2 = item.i;
        return (value - value2);
    }

    public int compareTo(Object object) {
        k8.i$e item = (k8.i$e) object;
        return this.c(item);
    }

    public k8.j$b d() {
        return this.e;
    }

    public k8.q$a g(k8.q$a item, k8.q item2) {
        k8.i$b item3 = (k8.i$b) item;
        k8.i item4 = (k8.i) item2;
        k8.i$b item5 = item3.l(item4);
        return item5;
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
