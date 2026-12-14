package l8;

/** Delegates.kt */
public final class g$b extends w7.b {
    public final l8.g b;

    public g$b(Object object, l8.g item) {
        super(object);
        this.b = item;
    }

    public boolean d(A7.k property, Object object, Object object2) {
        kotlin.jvm.internal.p.g((Object) property, "property");
        l8.g item = this.b;
        boolean flag = item.l0();
        if (flag) {
            IllegalStateException illegalStateException = new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
            throw illegalStateException;
        }
        return true;
    }
}
