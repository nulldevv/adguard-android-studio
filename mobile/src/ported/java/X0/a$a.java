package X0;

/** FileDescriptorProtector.kt */
public final class a$a implements X0.a {
    public final i1.h a;
    public final i1.g b;
    public final t7.a c;

    public a$a(i1.h routingManager, i1.g iPv6RoutingStrategy, t7.a processBeforeMakeSocketTransparent) {
        kotlin.jvm.internal.p.g((Object) routingManager, "routingManager");
        kotlin.jvm.internal.p.g((Object) iPv6RoutingStrategy, "iPv6RoutingStrategy");
        kotlin.jvm.internal.p.g((Object) processBeforeMakeSocketTransparent, "processBeforeMakeSocketTransparent");
        this.a = routingManager;
        this.b = iPv6RoutingStrategy;
        this.c = processBeforeMakeSocketTransparent;
    }

    public boolean a(int value) {
        return true;
    }

    public boolean b(int value) {
        i1.h item = this.a;
        i1.g item2 = this.b;
        t7.a item3 = this.c;
        return item.n(value, item2, item3);
    }
}
