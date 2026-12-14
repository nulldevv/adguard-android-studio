package t7;

/** Delegates.kt */
public final class g$b extends E6.b {
    public final t7.g b;

    public g$b(Object object, t7.g item) {
        super(object);
        this.b = item;
    }

    public boolean d(I6.k property, Object object, Object object2) {
        kotlin.jvm.internal.p.f((Object) property, "property");
        t7.g item = this.b;
        boolean flag = item.l0();
        if (flag) {
            IllegalStateException illegalStateException = new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
            throw illegalStateException;
        }
        return true;
    }
}
