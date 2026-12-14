package M;

/** TimelinePointIdentificationAssistantImpl.kt */
public final class h$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final M.h$c e;

    static {
        M.h$c item = new M.h$c();
        e = item;
    }

    public h$c() {
        super(1);
    }

    public final Integer a(c4.a root) {
        kotlin.jvm.internal.p.g((Object) root, "root");
        return root.b("schemeVersion");
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        Integer integer = this.a(item);
        return integer;
    }
}
