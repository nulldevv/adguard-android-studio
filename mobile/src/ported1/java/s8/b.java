package s8;

/** SamConversionResolverImpl.kt */
public final class b implements s8.a {
    public final Iterable a;
    public final z8.b b;

    public b(z8.n storageManager, Iterable samWithReceiverResolvers) {
        kotlin.jvm.internal.p.g((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.g((Object) samWithReceiverResolvers, "samWithReceiverResolvers");
        this.a = samWithReceiverResolvers;
        z8.b item = storageManager.b();
        this.b = item;
    }
}
