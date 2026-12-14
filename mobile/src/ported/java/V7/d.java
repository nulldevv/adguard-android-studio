package V7;

/** LazyJavaAnnotations.kt */
public final class d implements K7.g {
    public final V7.g e;
    public final Z7.d i;
    public final boolean j;
    public final z8.h k;

    public d(V7.g c, Z7.d annotationOwner, boolean flag) {
        kotlin.jvm.internal.p.g((Object) c, "c");
        kotlin.jvm.internal.p.g((Object) annotationOwner, "annotationOwner");
        this.e = c;
        this.i = annotationOwner;
        this.j = flag;
        V7.b item = c.a();
        z8.n item2 = item.u();
        V7.d$a item3 = new V7.d$a(this);
        z8.h item4 = item2.i((kotlin.jvm.functions.Function1) item3);
        this.k = item4;
    }

    public d(V7.g item, Z7.d item2, boolean flag, int value, kotlin.jvm.internal.h item3) {
        this(item, item2, ((value & 4) != 0 ? false : flag));
    }

    public static final boolean a(V7.d item) {
        return item.j;
    }

    public static final V7.g b(V7.d item) {
        return item.e;
    }

    public boolean E0(i8.c item) {
        return K7.g$b.b((K7.g) this, item);
    }

    public K7.c f(i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        Z7.d item = this.i;
        Z7.a item2 = item.f(fqName);
        if (item2 == null) {
            T7.c item3 = T7.c.a;
            Z7.d item4 = this.i;
            V7.g item5 = this.e;
            return item3.a(fqName, item4, item5);
        }
        z8.h item6 = this.k;
        Object object = ((kotlin.jvm.functions.Function1) item6).invoke((Object) item2);
        K7.c item7 = (K7.c) object;
        if (item7 != null) {
            return item7;
        }
        T7.c item8 = T7.c.a;
        Z7.d item9 = this.i;
        V7.g item10 = this.e;
        return item8.a(fqName, item9, item10);
    }

    public boolean isEmpty() {
        Z7.d item = this.i;
        java.util.Collection collection = item.getAnnotations();
        boolean flag = collection.isEmpty();
        if (!flag) {
            return false;
        }
        Z7.d item2 = this.i;
        boolean flag2 = item2.o();
        if (flag2) {
            return false;
        }
        return true;
    }

    public java.util.Iterator iterator() {
        Z7.d item = this.i;
        java.util.Collection collection = item.getAnnotations();
        M8.h item2 = f7.q.Z((Iterable) collection);
        z8.h item3 = this.k;
        M8.h item4 = M8.k.y(item2, (kotlin.jvm.functions.Function1) item3);
        T7.c item5 = T7.c.a;
        i8.c item6 = G7.k$a.y;
        Z7.d item7 = this.i;
        V7.g item8 = this.e;
        K7.c item9 = item5.a(item6, item7, item8);
        M8.h item10 = M8.k.B(item4, (Object) item9);
        M8.h item11 = M8.k.q(item10);
        return item11.iterator();
    }
}
