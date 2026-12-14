package d7;

/** LazyJavaAnnotations.kt */
public final class d implements S6.g {
    public final d7.g e;
    public final h7.d i;
    public final boolean j;
    public final H7.h k;

    public d(d7.g c, h7.d annotationOwner, boolean flag) {
        kotlin.jvm.internal.p.f((Object) c, "c");
        kotlin.jvm.internal.p.f((Object) annotationOwner, "annotationOwner");
        this.e = c;
        this.i = annotationOwner;
        this.j = flag;
        d7.b item = c.a();
        H7.n item2 = item.u();
        d7.d$a item3 = new d7.d$a(this);
        H7.h item4 = item2.i((kotlin.jvm.functions.Function1) item3);
        this.k = item4;
    }

    public d(d7.g item, h7.d item2, boolean flag, int value, kotlin.jvm.internal.h item3) {
        this(item, item2, ((value & 4) != 0 ? false : flag));
    }

    public static final boolean a(d7.d item) {
        return item.j;
    }

    public static final d7.g b(d7.d item) {
        return item.e;
    }

    public boolean T(q7.c item) {
        return S6.g$b.b((S6.g) this, item);
    }

    public S6.c f(q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        h7.d item = this.i;
        h7.a item2 = item.f(fqName);
        if (item2 == null) {
            b7.c item3 = b7.c.a;
            h7.d item4 = this.i;
            d7.g item5 = this.e;
            return item3.a(fqName, item4, item5);
        }
        H7.h item6 = this.k;
        Object object = ((kotlin.jvm.functions.Function1) item6).invoke((Object) item2);
        S6.c item7 = (S6.c) object;
        if (item7 != null) {
            return item7;
        }
        b7.c item8 = b7.c.a;
        h7.d item9 = this.i;
        d7.g item10 = this.e;
        return item8.a(fqName, item9, item10);
    }

    public boolean isEmpty() {
        h7.d item = this.i;
        java.util.Collection collection = item.getAnnotations();
        boolean flag = collection.isEmpty();
        if (!flag) {
            return false;
        }
        h7.d item2 = this.i;
        boolean flag2 = item2.p();
        if (flag2) {
            return false;
        }
        return true;
    }

    public java.util.Iterator iterator() {
        h7.d item = this.i;
        java.util.Collection collection = item.getAnnotations();
        U7.h item2 = n6.q.Z((Iterable) collection);
        H7.h item3 = this.k;
        U7.h item4 = U7.k.y(item2, (kotlin.jvm.functions.Function1) item3);
        b7.c item5 = b7.c.a;
        q7.c item6 = O6.k$a.y;
        h7.d item7 = this.i;
        d7.g item8 = this.e;
        S6.c item9 = item5.a(item6, item7, item8);
        U7.h item10 = U7.k.B(item4, (Object) item9);
        U7.h item11 = U7.k.q(item10);
        return item11.iterator();
    }
}
