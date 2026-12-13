package p009A8;

import java.util.ArrayDeque;
import java.util.Set;
import p049E8.InterfaceC0506d;
import p049E8.InterfaceC0511i;
import p049E8.InterfaceC0512j;
import p049E8.InterfaceC0517o;
import p109K8.SmartSet;
import p323e7.Unit;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.g0, reason: use source file name */
/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public class AbstractTypeChecker3 {

    /* JADX INFO: renamed from: a */
    public final boolean f369a;

    /* JADX INFO: renamed from: b */
    public final boolean f370b;

    /* JADX INFO: renamed from: c */
    public final boolean f371c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC0517o f372d;

    /* JADX INFO: renamed from: e */
    public final AbstractTypePreparator f373e;

    /* JADX INFO: renamed from: f */
    public final AbstractTypeRefiner f374f;

    /* JADX INFO: renamed from: g */
    public int f375g;

    /* JADX INFO: renamed from: h */
    public boolean f376h;

    /* JADX INFO: renamed from: i */
    public ArrayDeque<InterfaceC0512j> f377i;

    /* JADX INFO: renamed from: j */
    public Set<InterfaceC0512j> f378j;

    /* JADX INFO: renamed from: A8.g0$a */
    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public interface a {

        /* JADX INFO: renamed from: A8.g0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class C10835a implements a {

            /* JADX INFO: renamed from: a */
            public boolean f379a;

            @Override // p009A8.AbstractTypeChecker3.a
            /* JADX INFO: renamed from: a */
            public void mo481a(InterfaceC10177a<Boolean> block) {
                Intrinsics3.m34267g(block, "block");
                if (this.f379a) {
                    return;
                }
                this.f379a = block.invoke().booleanValue();
            }

            /* JADX INFO: renamed from: b */
            public final boolean m482b() {
                return this.f379a;
            }
        }

        /* JADX INFO: renamed from: a */
        void mo481a(InterfaceC10177a<Boolean> interfaceC10177a);
    }

    /* JADX INFO: renamed from: A8.g0$b */
    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public enum b {
        CHECK_ONLY_LOWER,
        CHECK_SUBTYPE_AND_LOWER,
        SKIP_LOWER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    }

    /* JADX INFO: renamed from: A8.g0$c */
    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public static abstract class c {

        /* JADX INFO: renamed from: A8.g0$c$a */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static abstract class a extends c {
            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: A8.g0$c$b */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class b extends c {

            /* JADX INFO: renamed from: a */
            public static final b f380a = new b();

            public b() {
                super(null);
            }

            @Override // p009A8.AbstractTypeChecker3.c
            /* JADX INFO: renamed from: a */
            public InterfaceC0512j mo483a(AbstractTypeChecker3 state, InterfaceC0511i type) {
                Intrinsics3.m34267g(state, "state");
                Intrinsics3.m34267g(type, "type");
                return state.m473j().mo911I(type);
            }
        }

        /* JADX INFO: renamed from: A8.g0$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class C10836c extends c {

            /* JADX INFO: renamed from: a */
            public static final C10836c f381a = new C10836c();

            public C10836c() {
                super(null);
            }

            @Override // p009A8.AbstractTypeChecker3.c
            /* JADX INFO: renamed from: a */
            public /* bridge */ /* synthetic */ InterfaceC0512j mo483a(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0511i interfaceC0511i) {
                return (InterfaceC0512j) m484b(abstractTypeChecker3, interfaceC0511i);
            }

            /* JADX INFO: renamed from: b */
            public Void m484b(AbstractTypeChecker3 state, InterfaceC0511i type) {
                Intrinsics3.m34267g(state, "state");
                Intrinsics3.m34267g(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        /* JADX INFO: renamed from: A8.g0$c$d */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class d extends c {

            /* JADX INFO: renamed from: a */
            public static final d f382a = new d();

            public d() {
                super(null);
            }

            @Override // p009A8.AbstractTypeChecker3.c
            /* JADX INFO: renamed from: a */
            public InterfaceC0512j mo483a(AbstractTypeChecker3 state, InterfaceC0511i type) {
                Intrinsics3.m34267g(state, "state");
                Intrinsics3.m34267g(type, "type");
                return state.m473j().mo933h(type);
            }
        }

        public c() {
        }

        /* JADX INFO: renamed from: a */
        public abstract InterfaceC0512j mo483a(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0511i interfaceC0511i);

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AbstractTypeChecker3(boolean z9, boolean z10, boolean z11, InterfaceC0517o typeSystemContext, AbstractTypePreparator kotlinTypePreparator, AbstractTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(typeSystemContext, "typeSystemContext");
        Intrinsics3.m34267g(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f369a = z9;
        this.f370b = z10;
        this.f371c = z11;
        this.f372d = typeSystemContext;
        this.f373e = kotlinTypePreparator;
        this.f374f = kotlinTypeRefiner;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Boolean m466d(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0511i interfaceC0511i, InterfaceC0511i interfaceC0511i2, boolean z9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return abstractTypeChecker3.m467c(interfaceC0511i, interfaceC0511i2, z9);
    }

    /* JADX INFO: renamed from: c */
    public Boolean m467c(InterfaceC0511i subType, InterfaceC0511i superType, boolean z9) {
        Intrinsics3.m34267g(subType, "subType");
        Intrinsics3.m34267g(superType, "superType");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m468e() {
        ArrayDeque<InterfaceC0512j> arrayDeque = this.f377i;
        Intrinsics3.m34264d(arrayDeque);
        arrayDeque.clear();
        Set<InterfaceC0512j> set = this.f378j;
        Intrinsics3.m34264d(set);
        set.clear();
        this.f376h = false;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo469f(InterfaceC0511i subType, InterfaceC0511i superType) {
        Intrinsics3.m34267g(subType, "subType");
        Intrinsics3.m34267g(superType, "superType");
        return true;
    }

    /* JADX INFO: renamed from: g */
    public b m470g(InterfaceC0512j subType, InterfaceC0506d superType) {
        Intrinsics3.m34267g(subType, "subType");
        Intrinsics3.m34267g(superType, "superType");
        return b.CHECK_SUBTYPE_AND_LOWER;
    }

    /* JADX INFO: renamed from: h */
    public final ArrayDeque<InterfaceC0512j> m471h() {
        return this.f377i;
    }

    /* JADX INFO: renamed from: i */
    public final Set<InterfaceC0512j> m472i() {
        return this.f378j;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC0517o m473j() {
        return this.f372d;
    }

    /* JADX INFO: renamed from: k */
    public final void m474k() {
        this.f376h = true;
        if (this.f377i == null) {
            this.f377i = new ArrayDeque<>(4);
        }
        if (this.f378j == null) {
            this.f378j = SmartSet.f6169j.m7265a();
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m475l(InterfaceC0511i type) {
        Intrinsics3.m34267g(type, "type");
        return this.f371c && this.f372d.mo952s(type);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m476m() {
        return this.f369a;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m477n() {
        return this.f370b;
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC0511i m478o(InterfaceC0511i type) {
        Intrinsics3.m34267g(type, "type");
        return this.f373e.mo485a(type);
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC0511i m479p(InterfaceC0511i type) {
        Intrinsics3.m34267g(type, "type");
        return this.f374f.mo486a(type);
    }

    /* JADX INFO: renamed from: q */
    public boolean m480q(Function1<? super a, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        a.C10835a c10835a = new a.C10835a();
        block.invoke(c10835a);
        return c10835a.m482b();
    }
}
