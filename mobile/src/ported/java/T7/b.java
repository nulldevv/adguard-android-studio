package T7;

/** JavaAnnotationMapper.kt */
public class b implements K7.c, U7.g {
    public static final A7.k[] f;
    public final i8.c a;
    public final J7.b0 b;
    public final z8.i c;
    public final Z7.b d;
    public final boolean e;

    static {
        Class type = T7.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        kotlin.jvm.internal.B item = new kotlin.jvm.internal.B((A7.e) kClass, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;");
        A7.m item2 = kotlin.jvm.internal.H.h((kotlin.jvm.internal.A) item);
        A7.k[] array = new A7.k[1];
        array[0] = item2;
        f = array;
    }

    public b(V7.g c, Z7.a item, i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) c, "c");
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        this.a = fqName;
        if (item == null) {
            J7.b0 item2 = J7.b0.a;
            kotlin.jvm.internal.p.f((Object) item2, "NO_SOURCE");
            this.b = item2;
            z8.n item3 = c.e();
            T7.b$a item4 = new T7.b$a(c, this);
            z8.i item5 = item3.f((t7.a) item4);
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
            Object object = f7.q.m0((Iterable) collection);
            Z7.b item6 = (Z7.b) object;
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
        V7.b item7 = c.a();
        Y7.b item8 = item7.t();
        Y7.a item9 = item8.a((Z7.l) item);
        if (item9 == null) {
            J7.b0 item10 = J7.b0.a;
            kotlin.jvm.internal.p.f((Object) item10, "NO_SOURCE");
            this.b = item10;
            z8.n item11 = c.e();
            T7.b$a item12 = new T7.b$a(c, this);
            z8.i item13 = item11.f((t7.a) item12);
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
            Object object2 = f7.q.m0((Iterable) collection2);
            Z7.b item14 = (Z7.b) object2;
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
        z8.n item15 = c.e();
        T7.b$a item16 = new T7.b$a(c, this);
        z8.i item17 = item15.f((t7.a) item16);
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
        Object object3 = f7.q.m0((Iterable) collection3);
        Z7.b item18 = (Z7.b) object3;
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
        return f7.L.h();
    }

    public final Z7.b b() {
        return this.d;
    }

    public A8.O c() {
        z8.i item = this.c;
        A7.k[] array = T7.b.f;
        A7.k item2 = array[0];
        Object object = z8.m.a(item, (Object) this, item2);
        return (A8.O) object;
    }

    public i8.c d() {
        return this.a;
    }

    public J7.b0 getSource() {
        return this.b;
    }

    public A8.G getType() {
        A8.O item = this.c();
        return item;
    }

    public boolean k() {
        return this.e;
    }
}
