package S6;

/** BuiltInAnnotationDescriptor.kt */
public final class j implements S6.c {
    public final O6.h a;
    public final q7.c b;
    public final java.util.Map c;
    public final boolean d;
    public final m6.g e;

    public j(O6.h builtIns, q7.c fqName, java.util.Map allValueArguments, boolean flag) {
        kotlin.jvm.internal.p.f((Object) builtIns, "builtIns");
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        kotlin.jvm.internal.p.f((Object) allValueArguments, "allValueArguments");
        this.a = builtIns;
        this.b = fqName;
        this.c = allValueArguments;
        this.d = flag;
        m6.k item = m6.k.PUBLICATION;
        S6.j$a item2 = new S6.j$a(this);
        m6.g item3 = m6.h.b(item, (B6.a) item2);
        this.e = item3;
    }

    public j(O6.h item, q7.c item2, java.util.Map map, boolean flag, int value, kotlin.jvm.internal.h item3) {
        this(item, item2, map, ((value & 8) != 0 ? false : flag));
    }

    public static final O6.h b(S6.j item) {
        return item.a;
    }

    public java.util.Map a() {
        return this.c;
    }

    public q7.c d() {
        return this.b;
    }

    public R6.b0 getSource() {
        R6.b0 item = R6.b0.a;
        kotlin.jvm.internal.p.e((Object) item, "NO_SOURCE");
        return item;
    }

    public I7.G getType() {
        m6.g item = this.e;
        Object object = item.getValue();
        kotlin.jvm.internal.p.e(object, "getValue(...)");
        return (I7.G) object;
    }
}
