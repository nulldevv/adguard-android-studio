package D7;

/** KDeclarationContainerImpl.kt */
public enum n$c {
    DECLARED,
    INHERITED;

    private static final m7.a $ENTRIES = m7.b.a(values());

    public final boolean accept(J7.b member) {
        kotlin.jvm.internal.p.g((Object) member, "member");
        J7.b$a item = member.j();
        boolean flag = item.isReal();
        D7.n$c item2 = D7.n$c.DECLARED;
        if (this != item2) {
            if (flag != false) {
                return false;
            }
            return true;
        }
        if (flag != true) {
            return false;
        }
        return true;
    }
}
