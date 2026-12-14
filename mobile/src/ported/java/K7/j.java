package K7;

/** BuiltInAnnotationDescriptor.kt */
public final class j implements K7.c {
    public final G7.h a;
    public final i8.c b;
    public final java.util.Map c;
    public final boolean d;
    public final e7.g e;

    public j(G7.h builtIns, i8.c fqName, java.util.Map allValueArguments, boolean flag) {
        kotlin.jvm.internal.p.g((Object) builtIns, "builtIns");
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        kotlin.jvm.internal.p.g((Object) allValueArguments, "allValueArguments");
        this.a = builtIns;
        this.b = fqName;
        this.c = allValueArguments;
        this.d = flag;
        e7.k item = e7.k.PUBLICATION;
        K7.j$a item2 = new K7.j$a(this);
        e7.g item3 = e7.h.a(item, (t7.a) item2);
        this.e = item3;
    }

    public j(G7.h item, i8.c item2, java.util.Map map, boolean flag, int value, kotlin.jvm.internal.h item3) {
        this(item, item2, map, ((value & 8) != 0 ? false : flag));
    }

    public static final G7.h b(K7.j item) {
        return item.a;
    }

    public java.util.Map a() {
        return this.c;
    }

    public i8.c d() {
        return this.b;
    }

    public J7.b0 getSource() {
        J7.b0 item = J7.b0.a;
        kotlin.jvm.internal.p.f((Object) item, "NO_SOURCE");
        return item;
    }

    public A8.G getType() {
        e7.g item = this.e;
        Object object = item.getValue();
        kotlin.jvm.internal.p.f(object, "getValue(...)");
        return (A8.G) object;
    }
}
