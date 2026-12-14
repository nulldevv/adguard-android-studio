package L6;

/** KDeclarationContainerImpl.kt */
public enum n$c {
    DECLARED,
    INHERITED;

    private static final u6.a $ENTRIES = u6.b.a(values());

    public final boolean accept(R6.b member) {
        kotlin.jvm.internal.p.f((Object) member, "member");
        R6.b$a item = member.j();
        boolean flag = item.isReal();
        L6.n$c item2 = L6.n$c.DECLARED;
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
