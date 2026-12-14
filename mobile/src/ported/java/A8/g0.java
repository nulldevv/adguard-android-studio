package A8;

/** AbstractTypeChecker.kt */
public class g0 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final E8.o d;
    public final A8.h e;
    public final A8.i f;
    public int g;
    public boolean h;
    public java.util.ArrayDeque i;
    public java.util.Set j;

    public g0(boolean flag, boolean flag2, boolean flag3, E8.o typeSystemContext, A8.h kotlinTypePreparator, A8.i kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) typeSystemContext, "typeSystemContext");
        kotlin.jvm.internal.p.g((Object) kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        this.a = flag;
        this.b = flag2;
        this.c = flag3;
        this.d = typeSystemContext;
        this.e = kotlinTypePreparator;
        this.f = kotlinTypeRefiner;
    }

    public static final int a(A8.g0 item) {
        return item.g;
    }

    public static final void b(A8.g0 item, int value) {
        item.g = value;
    }

    public static Boolean d(A8.g0 item, E8.i item2, E8.i item3, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
            throw unsupportedOperationException;
        }
        int value2 = (value & 4);
        if (value2 == 0) {
            return item.c(item2, item3, flag);
        }
        return item.c(item2, item3, false);
    }

    public Boolean c(E8.i subType, E8.i superType, boolean flag) {
        kotlin.jvm.internal.p.g((Object) subType, "subType");
        kotlin.jvm.internal.p.g((Object) superType, "superType");
        return null;
    }

    public final void e() {
        java.util.ArrayDeque arrayDeque = this.i;
        kotlin.jvm.internal.p.d((Object) arrayDeque);
        arrayDeque.clear();
        java.util.Set set = this.j;
        kotlin.jvm.internal.p.d((Object) set);
        set.clear();
        this.h = false;
    }

    public boolean f(E8.i subType, E8.i superType) {
        kotlin.jvm.internal.p.g((Object) subType, "subType");
        kotlin.jvm.internal.p.g((Object) superType, "superType");
        return true;
    }

    public A8.g0$b g(E8.j subType, E8.d superType) {
        kotlin.jvm.internal.p.g((Object) subType, "subType");
        kotlin.jvm.internal.p.g((Object) superType, "superType");
        return A8.g0$b.CHECK_SUBTYPE_AND_LOWER;
    }

    public final java.util.ArrayDeque h() {
        return this.i;
    }

    public final java.util.Set i() {
        return this.j;
    }

    public final E8.o j() {
        return this.d;
    }

    public final void k() {
        this.h = true;
        java.util.ArrayDeque arrayDeque = this.i;
        if (arrayDeque != null) {
            java.util.Set set = this.j;
            if (set != null) {
                return;
            }
            K8.g$b item = K8.g.j;
            K8.g item2 = item.a();
            this.j = item2;
            return;
        }
        java.util.ArrayDeque arrayDeque2 = new java.util.ArrayDeque(4);
        this.i = arrayDeque2;
        java.util.Set set2 = this.j;
        if (set2 != null) {
            return;
        }
        K8.g$b item3 = K8.g.j;
        K8.g item4 = item3.a();
        this.j = item4;
    }

    public final boolean l(E8.i type) {
        kotlin.jvm.internal.p.g((Object) type, "type");
        boolean flag = this.c;
        if (!flag) {
            return false;
        }
        E8.o item = this.d;
        boolean flag2 = item.s(type);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public final boolean m() {
        return this.a;
    }

    public final boolean n() {
        return this.b;
    }

    public final E8.i o(E8.i type) {
        kotlin.jvm.internal.p.g((Object) type, "type");
        A8.h item = this.e;
        return item.a(type);
    }

    public final E8.i p(E8.i type) {
        kotlin.jvm.internal.p.g((Object) type, "type");
        A8.i item = this.f;
        return item.a(type);
    }

    public boolean q(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        A8.g0$a$a item = new A8.g0$a$a();
        block.invoke((Object) item);
        return item.b();
    }
}
