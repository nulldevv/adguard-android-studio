package o6;

/** MapBuilder.kt */
public final class d$b extends o6.d$d implements java.util.Iterator, C6.a {
    public d$b(o6.d map) {
        super(map);
        kotlin.jvm.internal.p.f((Object) map, "map");
    }

    public o6.d$c i() {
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
        int value5 = this.c();
        o6.d$c item3 = new o6.d$c(item2, value5);
        this.e();
        return item3;
    }

    public final void j(StringBuilder sb) {
        kotlin.jvm.internal.p.f((Object) sb, "sb");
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
        Object[] array = o6.d.c(item2);
        int value5 = this.c();
        Object object = array[value5];
        o6.d item3 = this.d();
        if (object != item3) {
            sb.append(object);
            sb.append((char) 61);
            o6.d item4 = this.d();
            Object[] array2 = o6.d.h(item4);
            kotlin.jvm.internal.p.c((Object) array2);
            int value6 = this.c();
            Object object2 = array2[value6];
            o6.d item5 = this.d();
            if (object2 != item5) {
                sb.append(object2);
                this.e();
                return;
            }
            sb.append("(this Map)");
            this.e();
            return;
        }
        sb.append("(this Map)");
        sb.append((char) 61);
        o6.d item6 = this.d();
        Object[] array3 = o6.d.h(item6);
        kotlin.jvm.internal.p.c((Object) array3);
        int value7 = this.c();
        Object object3 = array3[value7];
        o6.d item7 = this.d();
        if (object3 != item7) {
            sb.append(object3);
            this.e();
            return;
        }
        sb.append("(this Map)");
        this.e();
    }

    public final int k() {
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
        Object[] array = o6.d.c(item2);
        int value5 = this.c();
        Object object = array[value5];
        if (object == null) {
            o6.d item3 = this.d();
            Object[] array2 = o6.d.h(item3);
            kotlin.jvm.internal.p.c((Object) array2);
            int value6 = this.c();
            Object object2 = array2[value6];
            if (object2 == null) {
                int value7 = (0 ^ 0);
                this.e();
                return value7;
            }
            int value8 = object2.hashCode();
            int value9 = (0 ^ value8);
            this.e();
            return value9;
        }
        int value10 = object.hashCode();
        o6.d item4 = this.d();
        Object[] array3 = o6.d.h(item4);
        kotlin.jvm.internal.p.c((Object) array3);
        int value11 = this.c();
        Object object3 = array3[value11];
        if (object3 == null) {
            int value12 = (value10 ^ 0);
            this.e();
            return value12;
        }
        int value13 = object3.hashCode();
        int value14 = (value10 ^ value13);
        this.e();
        return value14;
    }

    public Object next() {
        o6.d$c item = this.i();
        return item;
    }
}
