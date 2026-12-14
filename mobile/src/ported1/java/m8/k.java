package m8;

/** OverridingStrategy.kt */
public abstract class k {
    public k() {}

    public abstract void a(J7.b item);

    public abstract void b(J7.b item, J7.b item2);

    public abstract void c(J7.b item, J7.b item2);

    public void d(J7.b member, java.util.Collection overridden) {
        kotlin.jvm.internal.p.g((Object) member, "member");
        kotlin.jvm.internal.p.g((Object) overridden, "overridden");
        member.r0(overridden);
    }
}
