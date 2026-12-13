package p080I7;

import java.util.ArrayDeque;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p116M7.InterfaceC0995d;
import p116M7.InterfaceC1000i;
import p116M7.InterfaceC1001j;
import p116M7.InterfaceC1006o;
import p170S7.SmartSet;
import p376m6.Unit;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.g0, reason: use source file name */
/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public class AbstractTypeChecker3 {

    /* JADX INFO: renamed from: a */
    public final boolean f2286a;

    /* JADX INFO: renamed from: b */
    public final boolean f2287b;

    /* JADX INFO: renamed from: c */
    public final boolean f2288c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1006o f2289d;

    /* JADX INFO: renamed from: e */
    public final AbstractTypePreparator f2290e;

    /* JADX INFO: renamed from: f */
    public final AbstractTypeRefiner f2291f;

    /* JADX INFO: renamed from: g */
    public int f2292g;

    /* JADX INFO: renamed from: h */
    public boolean f2293h;

    /* JADX INFO: renamed from: i */
    public ArrayDeque<InterfaceC1001j> f2294i;

    /* JADX INFO: renamed from: j */
    public Set<InterfaceC1001j> f2295j;

    /* JADX INFO: renamed from: I7.g0$a */
    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public interface a {

        /* JADX INFO: renamed from: I7.g0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class C7684a implements a {

            /* JADX INFO: renamed from: a */
            public boolean f2296a;

            @Override // p080I7.AbstractTypeChecker3.a
            /* JADX INFO: renamed from: a */
            public void mo2708a(InterfaceC0107a<Boolean> block) {
                Intrinsics.m19859f(block, "block");
                if (this.f2296a) {
                    return;
                }
                this.f2296a = block.invoke().booleanValue();
            }

            /* JADX INFO: renamed from: b */
            public final boolean m2709b() {
                return this.f2296a;
            }
        }

        /* JADX INFO: renamed from: a */
        void mo2708a(InterfaceC0107a<Boolean> interfaceC0107a);
    }

    /* JADX INFO: renamed from: I7.g0$b */
    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public enum b {
        CHECK_ONLY_LOWER,
        CHECK_SUBTYPE_AND_LOWER,
        SKIP_LOWER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    }

    /* JADX INFO: renamed from: I7.g0$c */
    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public static abstract class c {

        /* JADX INFO: renamed from: I7.g0$c$a */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static abstract class a extends c {
            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I7.g0$c$b */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class b extends c {

            /* JADX INFO: renamed from: a */
            public static final b f2297a = new b();

            public b() {
                super(null);
            }

            @Override // p080I7.AbstractTypeChecker3.c
            /* JADX INFO: renamed from: a */
            public InterfaceC1001j mo2710a(AbstractTypeChecker3 state, InterfaceC1000i type) {
                Intrinsics.m19859f(state, "state");
                Intrinsics.m19859f(type, "type");
                return state.m2700j().mo3130o(type);
            }
        }

        /* JADX INFO: renamed from: I7.g0$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class C7685c extends c {

            /* JADX INFO: renamed from: a */
            public static final C7685c f2298a = new C7685c();

            public C7685c() {
                super(null);
            }

            @Override // p080I7.AbstractTypeChecker3.c
            /* JADX INFO: renamed from: a */
            public /* bridge */ /* synthetic */ InterfaceC1001j mo2710a(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1000i interfaceC1000i) {
                return (InterfaceC1001j) m2711b(abstractTypeChecker3, interfaceC1000i);
            }

            /* JADX INFO: renamed from: b */
            public Void m2711b(AbstractTypeChecker3 state, InterfaceC1000i type) {
                Intrinsics.m19859f(state, "state");
                Intrinsics.m19859f(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        /* JADX INFO: renamed from: I7.g0$c$d */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class d extends c {

            /* JADX INFO: renamed from: a */
            public static final d f2299a = new d();

            public d() {
                super(null);
            }

            @Override // p080I7.AbstractTypeChecker3.c
            /* JADX INFO: renamed from: a */
            public InterfaceC1001j mo2710a(AbstractTypeChecker3 state, InterfaceC1000i type) {
                Intrinsics.m19859f(state, "state");
                Intrinsics.m19859f(type, "type");
                return state.m2700j().mo3089D(type);
            }
        }

        public c() {
        }

        /* JADX INFO: renamed from: a */
        public abstract InterfaceC1001j mo2710a(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1000i interfaceC1000i);

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AbstractTypeChecker3(boolean z9, boolean z10, boolean z11, InterfaceC1006o typeSystemContext, AbstractTypePreparator kotlinTypePreparator, AbstractTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(typeSystemContext, "typeSystemContext");
        Intrinsics.m19859f(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f2286a = z9;
        this.f2287b = z10;
        this.f2288c = z11;
        this.f2289d = typeSystemContext;
        this.f2290e = kotlinTypePreparator;
        this.f2291f = kotlinTypeRefiner;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Boolean m2693d(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1000i interfaceC1000i, InterfaceC1000i interfaceC1000i2, boolean z9, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
        }
        if ((i9 & 4) != 0) {
            z9 = false;
        }
        return abstractTypeChecker3.m2694c(interfaceC1000i, interfaceC1000i2, z9);
    }

    /* JADX INFO: renamed from: c */
    public Boolean m2694c(InterfaceC1000i subType, InterfaceC1000i superType, boolean z9) {
        Intrinsics.m19859f(subType, "subType");
        Intrinsics.m19859f(superType, "superType");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m2695e() {
        ArrayDeque<InterfaceC1001j> arrayDeque = this.f2294i;
        Intrinsics.m19856c(arrayDeque);
        arrayDeque.clear();
        Set<InterfaceC1001j> set = this.f2295j;
        Intrinsics.m19856c(set);
        set.clear();
        this.f2293h = false;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo2696f(InterfaceC1000i subType, InterfaceC1000i superType) {
        Intrinsics.m19859f(subType, "subType");
        Intrinsics.m19859f(superType, "superType");
        return true;
    }

    /* JADX INFO: renamed from: g */
    public b m2697g(InterfaceC1001j subType, InterfaceC0995d superType) {
        Intrinsics.m19859f(subType, "subType");
        Intrinsics.m19859f(superType, "superType");
        return b.CHECK_SUBTYPE_AND_LOWER;
    }

    /* JADX INFO: renamed from: h */
    public final ArrayDeque<InterfaceC1001j> m2698h() {
        return this.f2294i;
    }

    /* JADX INFO: renamed from: i */
    public final Set<InterfaceC1001j> m2699i() {
        return this.f2295j;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC1006o m2700j() {
        return this.f2289d;
    }

    /* JADX INFO: renamed from: k */
    public final void m2701k() {
        this.f2293h = true;
        if (this.f2294i == null) {
            this.f2294i = new ArrayDeque<>(4);
        }
        if (this.f2295j == null) {
            this.f2295j = SmartSet.f5378j.m6191a();
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m2702l(InterfaceC1000i type) {
        Intrinsics.m19859f(type, "type");
        return this.f2288c && this.f2289d.mo3091E(type);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m2703m() {
        return this.f2286a;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m2704n() {
        return this.f2287b;
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC1000i m2705o(InterfaceC1000i type) {
        Intrinsics.m19859f(type, "type");
        return this.f2290e.mo2712a(type);
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC1000i m2706p(InterfaceC1000i type) {
        Intrinsics.m19859f(type, "type");
        return this.f2291f.mo2713a(type);
    }

    /* JADX INFO: renamed from: q */
    public boolean m2707q(Function1<? super a, Unit> block) {
        Intrinsics.m19859f(block, "block");
        a.C7684a c7684a = new a.C7684a();
        block.invoke(c7684a);
        return c7684a.m2709b();
    }
}
