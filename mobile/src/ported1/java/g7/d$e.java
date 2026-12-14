package g7;

/** MapBuilder.kt */
public final class d$e extends g7.d$d implements java.util.Iterator, u7.a {
    public d$e(g7.d map) {
        super(map);
        kotlin.jvm.internal.p.g((Object) map, "map");
    }

    public Object next() {
        this.a();
        int value = this.b();
        g7.d item = this.d();
        int value2 = g7.d.d(item);
        if (value >= value2) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        int value3 = this.b();
        int value4 = (value3 + 1);
        this.g(value4);
        this.h(value3);
        g7.d item2 = this.d();
        Object[] array = g7.d.c(item2);
        int value5 = this.c();
        Object object = array[value5];
        this.e();
        return object;
    }
}
