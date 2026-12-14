package I7;

/** AbstractTypeChecker.kt */
public class g0 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final M7.o d;
    public final I7.h e;
    public final I7.i f;
    public int g;
    public boolean h;
    public java.util.ArrayDeque i;
    public java.util.Set j;

    public g0(boolean flag, boolean flag2, boolean flag3, M7.o typeSystemContext, I7.h kotlinTypePreparator, I7.i kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) typeSystemContext, "typeSystemContext");
        kotlin.jvm.internal.p.f((Object) kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        this.a = flag;
        this.b = flag2;
        this.c = flag3;
        this.d = typeSystemContext;
        this.e = kotlinTypePreparator;
        this.f = kotlinTypeRefiner;
    }

    public static final int a(I7.g0 item) {
        return item.g;
    }

    public static final void b(I7.g0 item, int value) {
        item.g = value;
    }

    public static Boolean d(I7.g0 item, M7.i item2, M7.i item3, boolean flag, int value, Object object) {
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

    public Boolean c(M7.i subType, M7.i superType, boolean flag) {
        kotlin.jvm.internal.p.f((Object) subType, "subType");
        kotlin.jvm.internal.p.f((Object) superType, "superType");
        return null;
    }

    public final void e() {
        java.util.ArrayDeque arrayDeque = this.i;
        kotlin.jvm.internal.p.c((Object) arrayDeque);
        arrayDeque.clear();
        java.util.Set set = this.j;
        kotlin.jvm.internal.p.c((Object) set);
        set.clear();
        this.h = false;
    }

    public boolean f(M7.i subType, M7.i superType) {
        kotlin.jvm.internal.p.f((Object) subType, "subType");
        kotlin.jvm.internal.p.f((Object) superType, "superType");
        return true;
    }

    public I7.g0$b g(M7.j subType, M7.d superType) {
        kotlin.jvm.internal.p.f((Object) subType, "subType");
        kotlin.jvm.internal.p.f((Object) superType, "superType");
        return I7.g0$b.CHECK_SUBTYPE_AND_LOWER;
    }

    public final java.util.ArrayDeque h() {
        return this.i;
    }

    public final java.util.Set i() {
        return this.j;
    }

    public final M7.o j() {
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
            S7.g$b item = S7.g.j;
            S7.g item2 = item.a();
            this.j = item2;
            return;
        }
        java.util.ArrayDeque arrayDeque2 = new java.util.ArrayDeque(4);
        this.i = arrayDeque2;
        java.util.Set set2 = this.j;
        if (set2 != null) {
            return;
        }
        S7.g$b item3 = S7.g.j;
        S7.g item4 = item3.a();
        this.j = item4;
    }

    public final boolean l(M7.i type) {
        kotlin.jvm.internal.p.f((Object) type, "type");
        boolean flag = this.c;
        if (!flag) {
            return false;
        }
        M7.o item = this.d;
        boolean flag2 = item.E(type);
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

    public final M7.i o(M7.i type) {
        kotlin.jvm.internal.p.f((Object) type, "type");
        I7.h item = this.e;
        return item.a(type);
    }

    public final M7.i p(M7.i type) {
        kotlin.jvm.internal.p.f((Object) type, "type");
        I7.i item = this.f;
        return item.a(type);
    }

    public boolean q(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.f((Object) block, "block");
        I7.g0$a$a item = new I7.g0$a$a();
        block.invoke((Object) item);
        return item.b();
    }
}
