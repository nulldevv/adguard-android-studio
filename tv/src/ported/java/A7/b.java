package A7;

/** SamConversionResolverImpl.kt */
public final class b implements A7.a {
    public final Iterable a;
    public final H7.b b;

    public b(H7.n storageManager, Iterable samWithReceiverResolvers) {
        kotlin.jvm.internal.p.f((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.f((Object) samWithReceiverResolvers, "samWithReceiverResolvers");
        this.a = samWithReceiverResolvers;
        H7.b item = storageManager.b();
        this.b = item;
    }
}
