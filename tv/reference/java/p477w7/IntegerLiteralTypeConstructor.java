package p477w7;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.TypeAttributes2;
import p080I7.TypeConstructor;
import p080I7.TypeProjectionImpl;
import p080I7.TypeSubstitution4;
import p080I7.Variance;
import p089J7.KotlinTypeRefiner;
import p133O6.KotlinBuiltIns;
import p160R6.ClassifierDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.TypeParameterDescriptor;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6._Collections;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: w7.n, reason: use source file name */
/* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class IntegerLiteralTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: f */
    public static final a f21300f = new a(null);

    /* JADX INFO: renamed from: a */
    public final long f21301a;

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor f21302b;

    /* JADX INFO: renamed from: c */
    public final Set<KotlinType2> f21303c;

    /* JADX INFO: renamed from: d */
    public final KotlinType4 f21304d;

    /* JADX INFO: renamed from: e */
    public final Lazy5 f21305e;

    /* JADX INFO: renamed from: w7.n$a */
    /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
    public static final class a {

        /* JADX INFO: renamed from: w7.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
        public enum EnumC7905a {
            COMMON_SUPER_TYPE,
            INTERSECTION_TYPE;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
        }

        /* JADX INFO: renamed from: w7.n$a$b */
        /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f21306a;

            static {
                int[] iArr = new int[EnumC7905a.values().length];
                try {
                    iArr[EnumC7905a.COMMON_SUPER_TYPE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC7905a.INTERSECTION_TYPE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f21306a = iArr;
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final KotlinType4 m25677a(Collection<? extends KotlinType4> collection, EnumC7905a enumC7905a) {
            if (collection.isEmpty()) {
                return null;
            }
            Iterator<T> it = collection.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it.next();
            while (it.hasNext()) {
                KotlinType4 kotlinType4 = (KotlinType4) it.next();
                next = IntegerLiteralTypeConstructor.f21300f.m25679c((KotlinType4) next, kotlinType4, enumC7905a);
            }
            return (KotlinType4) next;
        }

        /* JADX INFO: renamed from: b */
        public final KotlinType4 m25678b(Collection<? extends KotlinType4> types) {
            Intrinsics.m19859f(types, "types");
            return m25677a(types, EnumC7905a.INTERSECTION_TYPE);
        }

        /* JADX INFO: renamed from: c */
        public final KotlinType4 m25679c(KotlinType4 kotlinType4, KotlinType4 kotlinType5, EnumC7905a enumC7905a) {
            if (kotlinType4 == null || kotlinType5 == null) {
                return null;
            }
            TypeConstructor typeConstructorMo2485J0 = kotlinType4.mo2485J0();
            TypeConstructor typeConstructorMo2485J1 = kotlinType5.mo2485J0();
            boolean z9 = typeConstructorMo2485J0 instanceof IntegerLiteralTypeConstructor;
            if (z9 && (typeConstructorMo2485J1 instanceof IntegerLiteralTypeConstructor)) {
                return m25681e((IntegerLiteralTypeConstructor) typeConstructorMo2485J0, (IntegerLiteralTypeConstructor) typeConstructorMo2485J1, enumC7905a);
            }
            if (z9) {
                return m25680d((IntegerLiteralTypeConstructor) typeConstructorMo2485J0, kotlinType5);
            }
            if (typeConstructorMo2485J1 instanceof IntegerLiteralTypeConstructor) {
                return m25680d((IntegerLiteralTypeConstructor) typeConstructorMo2485J1, kotlinType4);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public final KotlinType4 m25680d(IntegerLiteralTypeConstructor integerLiteralTypeConstructor, KotlinType4 kotlinType4) {
            if (integerLiteralTypeConstructor.m25674g().contains(kotlinType4)) {
                return kotlinType4;
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public final KotlinType4 m25681e(IntegerLiteralTypeConstructor integerLiteralTypeConstructor, IntegerLiteralTypeConstructor integerLiteralTypeConstructor2, EnumC7905a enumC7905a) {
            Set setM21928r0;
            int i9 = b.f21306a[enumC7905a.ordinal()];
            if (i9 == 1) {
                setM21928r0 = _Collections.m21928r0(integerLiteralTypeConstructor.m25674g(), integerLiteralTypeConstructor2.m25674g());
            } else {
                if (i9 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                setM21928r0 = _Collections.m21912e1(integerLiteralTypeConstructor.m25674g(), integerLiteralTypeConstructor2.m25674g());
            }
            return KotlinTypeFactory.m2530e(TypeAttributes2.f2252i.m2640i(), new IntegerLiteralTypeConstructor(integerLiteralTypeConstructor.f21301a, integerLiteralTypeConstructor.f21302b, setM21928r0, null), false);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: w7.n$b */
    /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
    public static final class b extends Lambda implements InterfaceC0107a<List<KotlinType4>> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<KotlinType4> invoke() {
            KotlinType4 kotlinType4Mo1936r = IntegerLiteralTypeConstructor.this.mo2519n().m4941x().mo1936r();
            Intrinsics.m19858e(kotlinType4Mo1936r, "getDefaultType(...)");
            List<KotlinType4> listM22331s = Collections5.m22331s(TypeSubstitution4.m2760f(kotlinType4Mo1936r, CollectionsJVM.m22317e(new TypeProjectionImpl(Variance.IN_VARIANCE, IntegerLiteralTypeConstructor.this.f21304d)), null, 2, null));
            if (!IntegerLiteralTypeConstructor.this.m25675i()) {
                listM22331s.add(IntegerLiteralTypeConstructor.this.mo2519n().m4911L());
            }
            return listM22331s;
        }
    }

    /* JADX INFO: renamed from: w7.n$c */
    /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
    public static final class c extends Lambda implements Function1<KotlinType2, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final c f21308e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(KotlinType2 it) {
            Intrinsics.m19859f(it, "it");
            return it.toString();
        }
    }

    public /* synthetic */ IntegerLiteralTypeConstructor(long j9, ModuleDescriptor moduleDescriptor, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(j9, moduleDescriptor, set);
    }

    /* JADX INFO: renamed from: h */
    private final List<KotlinType2> m25673h() {
        return (List) this.f21305e.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final Set<KotlinType2> m25674g() {
        return this.f21303c;
    }

    @Override // p080I7.TypeConstructor
    public List<TypeParameterDescriptor> getParameters() {
        return Collections5.m22325m();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m25675i() {
        Collection<KotlinType2> collectionM25692a = PrimitiveTypeUtil.m25692a(this.f21302b);
        if ((collectionM25692a instanceof Collection) && collectionM25692a.isEmpty()) {
            return true;
        }
        Iterator<T> it = collectionM25692a.iterator();
        while (it.hasNext()) {
            if (!(!this.f21303c.contains((KotlinType2) it.next()))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final String m25676j() {
        return '[' + _Collections.m21932v0(this.f21303c, ",", null, null, 0, null, c.f21308e, 30, null) + ']';
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: n */
    public KotlinBuiltIns mo2519n() {
        return this.f21302b.mo3424n();
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: o */
    public Collection<KotlinType2> mo2520o() {
        return m25673h();
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: p */
    public TypeConstructor mo2521p(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: q */
    public ClassifierDescriptor mo1839w() {
        return null;
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: r */
    public boolean mo1838r() {
        return false;
    }

    public String toString() {
        return "IntegerLiteralType" + m25676j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IntegerLiteralTypeConstructor(long j9, ModuleDescriptor moduleDescriptor, Set<? extends KotlinType2> set) {
        this.f21304d = KotlinTypeFactory.m2530e(TypeAttributes2.f2252i.m2640i(), this, false);
        this.f21305e = LazyJVM.m21605a(new b());
        this.f21301a = j9;
        this.f21302b = moduleDescriptor;
        this.f21303c = set;
    }
}
