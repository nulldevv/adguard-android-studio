package o6;

/** MapBuilder.kt */
public final class d$f extends o6.d$d implements java.util.Iterator, C6.a {
    public d$f(o6.d map) {
        super(map);
        kotlin.jvm.internal.p.f((Object) map, "map");
    }

    public Object next() {
        this.a();
        int value = this.b();
        o6.d item = this.d();
        int value2 = o6.d.d(item);
        if (value >= value2) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        int value3 = this.b();
        int value4 = (value3 + 1);
        this.g(value4);
        this.h(value3);
        o6.d item2 = this.d();
        Object[] array = o6.d.h(item2);
        kotlin.jvm.internal.p.c((Object) array);
        int value5 = this.c();
        Object object = array[value5];
        this.e();
        return object;
    }
}
