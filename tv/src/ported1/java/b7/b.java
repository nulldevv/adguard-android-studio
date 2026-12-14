package b7;

/** JavaAnnotationMapper.kt */
public class b implements S6.c, c7.g {
    public static final I6.k[] f;
    public final q7.c a;
    public final R6.b0 b;
    public final H7.i c;
    public final h7.b d;
    public final boolean e;

    static {
        Class type = b7.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        kotlin.jvm.internal.B item = new kotlin.jvm.internal.B((I6.e) kClass, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;");
        I6.m item2 = kotlin.jvm.internal.G.h((kotlin.jvm.internal.A) item);
        I6.k[] array = new I6.k[1];
        array[0] = item2;
        f = array;
    }

    public b(d7.g c, h7.a item, q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) c, "c");
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        this.a = fqName;
        if (item == null) {
            R6.b0 item2 = R6.b0.a;
            kotlin.jvm.internal.p.e((Object) item2, "NO_SOURCE");
            this.b = item2;
            H7.n item3 = c.e();
            b7.b$a item4 = new b7.b$a(c, this);
            H7.i item5 = item3.a((B6.a) item4);
            this.c = item5;
            if (item == null) {
                this.d = null;
                if (item == null) {
                    this.e = false;
                    return;
                }
                boolean flag = item.k();
                if (flag != true) {
                    this.e = false;
                    return;
                }
                this.e = true;
                return;
            }
            java.util.Collection collection = item.getArguments();
            if (collection == null) {
                this.d = null;
                if (item == null) {
                    this.e = false;
                    return;
                }
                boolean flag2 = item.k();
                if (flag2 != true) {
                    this.e = false;
                    return;
                }
                this.e = true;
                return;
            }
            Object object = n6.q.n0((Iterable) collection);
            h7.b item6 = (h7.b) object;
            this.d = item6;
            if (item == null) {
                this.e = false;
                return;
            }
            boolean flag3 = item.k();
            if (flag3 != true) {
                this.e = false;
                return;
            }
            this.e = true;
            return;
        }
        d7.b item7 = c.a();
        g7.b item8 = item7.t();
        g7.a item9 = item8.a((h7.l) item);
        if (item9 == null) {
            R6.b0 item10 = R6.b0.a;
            kotlin.jvm.internal.p.e((Object) item10, "NO_SOURCE");
            this.b = item10;
            H7.n item11 = c.e();
            b7.b$a item12 = new b7.b$a(c, this);
            H7.i item13 = item11.a((B6.a) item12);
            this.c = item13;
            if (item == null) {
                this.d = null;
                if (item == null) {
                    this.e = false;
                    return;
                }
                boolean flag4 = item.k();
                if (flag4 != true) {
                    this.e = false;
                    return;
                }
                this.e = true;
                return;
            }
            java.util.Collection collection2 = item.getArguments();
            if (collection2 == null) {
                this.d = null;
                if (item == null) {
                    this.e = false;
                    return;
                }
                boolean flag5 = item.k();
                if (flag5 != true) {
                    this.e = false;
                    return;
                }
                this.e = true;
                return;
            }
            Object object2 = n6.q.n0((Iterable) collection2);
            h7.b item14 = (h7.b) object2;
            this.d = item14;
            if (item == null) {
                this.e = false;
                return;
            }
            boolean flag6 = item.k();
            if (flag6 != true) {
                this.e = false;
                return;
            }
            this.e = true;
            return;
        }
        this.b = item9;
        H7.n item15 = c.e();
        b7.b$a item16 = new b7.b$a(c, this);
        H7.i item17 = item15.a((B6.a) item16);
        this.c = item17;
        if (item == null) {
            this.d = null;
            if (item == null) {
                this.e = false;
                return;
            }
            boolean flag7 = item.k();
            if (flag7 != true) {
                this.e = false;
                return;
            }
            this.e = true;
            return;
        }
        java.util.Collection collection3 = item.getArguments();
        if (collection3 == null) {
            this.d = null;
            if (item == null) {
                this.e = false;
                return;
            }
            boolean flag8 = item.k();
            if (flag8 != true) {
                this.e = false;
                return;
            }
            this.e = true;
            return;
        }
        Object object3 = n6.q.n0((Iterable) collection3);
        h7.b item18 = (h7.b) object3;
        this.d = item18;
        if (item == null) {
            this.e = false;
            return;
        }
        boolean flag9 = item.k();
        if (flag9 != true) {
            this.e = false;
            return;
        }
        this.e = true;
    }

    public java.util.Map a() {
        return n6.L.h();
    }

    public final h7.b b() {
        return this.d;
    }

    public I7.O c() {
        H7.i item = this.c;
        I6.k[] array = b7.b.f;
        I6.k item2 = array[0];
        Object object = H7.m.a(item, (Object) this, item2);
        return (I7.O) object;
    }

    public q7.c d() {
        return this.a;
    }

    public R6.b0 getSource() {
        return this.b;
    }

    public I7.G getType() {
        I7.O item = this.c();
        return item;
    }

    public boolean k() {
        return this.e;
    }
}
