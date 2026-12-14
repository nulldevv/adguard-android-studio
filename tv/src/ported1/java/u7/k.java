package u7;

/** OverridingStrategy.kt */
public abstract class k {
    public k() {}

    public abstract void a(R6.b item);

    public abstract void b(R6.b item, R6.b item2);

    public abstract void c(R6.b item, R6.b item2);

    public void d(R6.b member, java.util.Collection overridden) {
        kotlin.jvm.internal.p.f((Object) member, "member");
        kotlin.jvm.internal.p.f((Object) overridden, "overridden");
        member.v0(overridden);
    }
}
