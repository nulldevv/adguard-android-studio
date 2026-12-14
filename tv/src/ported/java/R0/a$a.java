package R0;

/** FileDescriptorProtector.kt */
public final class a$a implements R0.a {
    public final c1.h a;
    public final c1.g b;
    public final B6.a c;

    public a$a(c1.h routingManager, c1.g iPv6RoutingStrategy, B6.a processBeforeMakeSocketTransparent) {
        kotlin.jvm.internal.p.f((Object) routingManager, "routingManager");
        kotlin.jvm.internal.p.f((Object) iPv6RoutingStrategy, "iPv6RoutingStrategy");
        kotlin.jvm.internal.p.f((Object) processBeforeMakeSocketTransparent, "processBeforeMakeSocketTransparent");
        this.a = routingManager;
        this.b = iPv6RoutingStrategy;
        this.c = processBeforeMakeSocketTransparent;
    }

    public boolean a(int value) {
        return true;
    }

    public boolean b(int value) {
        c1.h item = this.a;
        c1.g item2 = this.b;
        B6.a item3 = this.c;
        return item.n(value, item2, item3);
    }
}
