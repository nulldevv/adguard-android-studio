package o2;

/** GenericRows.kt */
public final class B extends N4.v implements o2.D0 {
    public final o2.y0 g;
    public final o2.z0 h;
    public final o2.t0$c i;
    public final o2.s0 j;

    public B(o2.y0 descriptor, o2.z0 host, o2.t0$c bodyAction, o2.s0 snapshot) {
        super((t7.o) new o2.B$a(host, descriptor, snapshot, bodyAction), (t7.a) null, o2.I.f(descriptor.e()), o2.I.e(snapshot), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) host, "host");
        kotlin.jvm.internal.p.g((Object) bodyAction, "bodyAction");
        kotlin.jvm.internal.p.g((Object) snapshot, "snapshot");
        this.g = descriptor;
        this.h = host;
        this.i = bodyAction;
        this.j = snapshot;
    }

    public o2.s0 a() {
        return this.j;
    }

    public o2.y0 b() {
        return this.g;
    }
}
