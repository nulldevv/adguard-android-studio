package p434o8;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.TypeAttributes2;
import p009A8.TypeConstructor;
import p009A8.TypeProjectionImpl;
import p009A8.TypeSubstitution4;
import p009A8.Variance;
import p019B8.KotlinTypeRefiner;
import p068G7.KotlinBuiltIns;
import p098J7.ClassifierDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.TypeParameterDescriptor;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o8.n, reason: use source file name */
/* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class IntegerLiteralTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: f */
    public static final a f38852f = new a(null);

    /* JADX INFO: renamed from: a */
    public final long f38853a;

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor f38854b;

    /* JADX INFO: renamed from: c */
    public final Set<KotlinType2> f38855c;

    /* JADX INFO: renamed from: d */
    public final KotlinType4 f38856d;

    /* JADX INFO: renamed from: e */
    public final Lazy5 f38857e;

    /* JADX INFO: renamed from: o8.n$a */
    /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
    public static final class a {

        /* JADX INFO: renamed from: o8.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
        public enum EnumC11670a {
            COMMON_SUPER_TYPE,
            INTERSECTION_TYPE;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
        }

        /* JADX INFO: renamed from: o8.n$a$b */
        /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f38858a;

            static {
                int[] iArr = new int[EnumC11670a.values().length];
                try {
                    iArr[EnumC11670a.COMMON_SUPER_TYPE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC11670a.INTERSECTION_TYPE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f38858a = iArr;
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final KotlinType4 m36820a(Collection<? extends KotlinType4> collection, EnumC11670a enumC11670a) {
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
                next = IntegerLiteralTypeConstructor.f38852f.m36822c((KotlinType4) next, kotlinType4, enumC11670a);
            }
            return (KotlinType4) next;
        }

        /* JADX INFO: renamed from: b */
        public final KotlinType4 m36821b(Collection<? extends KotlinType4> types) {
            Intrinsics3.m34267g(types, "types");
            return m36820a(types, EnumC11670a.INTERSECTION_TYPE);
        }

        /* JADX INFO: renamed from: c */
        public final KotlinType4 m36822c(KotlinType4 kotlinType4, KotlinType4 kotlinType5, EnumC11670a enumC11670a) {
            if (kotlinType4 == null || kotlinType5 == null) {
                return null;
            }
            TypeConstructor typeConstructorMo253J0 = kotlinType4.mo253J0();
            TypeConstructor typeConstructorMo253J1 = kotlinType5.mo253J0();
            boolean z9 = typeConstructorMo253J0 instanceof IntegerLiteralTypeConstructor;
            if (z9 && (typeConstructorMo253J1 instanceof IntegerLiteralTypeConstructor)) {
                return m36824e((IntegerLiteralTypeConstructor) typeConstructorMo253J0, (IntegerLiteralTypeConstructor) typeConstructorMo253J1, enumC11670a);
            }
            if (z9) {
                return m36823d((IntegerLiteralTypeConstructor) typeConstructorMo253J0, kotlinType5);
            }
            if (typeConstructorMo253J1 instanceof IntegerLiteralTypeConstructor) {
                return m36823d((IntegerLiteralTypeConstructor) typeConstructorMo253J1, kotlinType4);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public final KotlinType4 m36823d(IntegerLiteralTypeConstructor integerLiteralTypeConstructor, KotlinType4 kotlinType4) {
            if (integerLiteralTypeConstructor.m36817g().contains(kotlinType4)) {
                return kotlinType4;
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public final KotlinType4 m36824e(IntegerLiteralTypeConstructor integerLiteralTypeConstructor, IntegerLiteralTypeConstructor integerLiteralTypeConstructor2, EnumC11670a enumC11670a) {
            Set setM28219q0;
            int i10 = b.f38858a[enumC11670a.ordinal()];
            if (i10 == 1) {
                setM28219q0 = _Collections.m28219q0(integerLiteralTypeConstructor.m36817g(), integerLiteralTypeConstructor2.m36817g());
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                setM28219q0 = _Collections.m28204e1(integerLiteralTypeConstructor.m36817g(), integerLiteralTypeConstructor2.m36817g());
            }
            return KotlinTypeFactory.m300e(TypeAttributes2.f335i.m411i(), new IntegerLiteralTypeConstructor(integerLiteralTypeConstructor.f38853a, integerLiteralTypeConstructor.f38854b, setM28219q0, null), false);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: o8.n$b */
    /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
    public static final class b extends Lambda implements InterfaceC10177a<List<KotlinType4>> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<KotlinType4> invoke() {
            KotlinType4 kotlinType4Mo6912r = IntegerLiteralTypeConstructor.this.mo287o().m4000x().mo6912r();
            Intrinsics3.m34266f(kotlinType4Mo6912r, "getDefaultType(...)");
            List<KotlinType4> listM28630s = Collections4.m28630s(TypeSubstitution4.m533f(kotlinType4Mo6912r, CollectionsJVM.m28616e(new TypeProjectionImpl(Variance.IN_VARIANCE, IntegerLiteralTypeConstructor.this.f38856d)), null, 2, null));
            if (!IntegerLiteralTypeConstructor.this.m36818i()) {
                listM28630s.add(IntegerLiteralTypeConstructor.this.mo287o().m3970L());
            }
            return listM28630s;
        }
    }

    /* JADX INFO: renamed from: o8.n$c */
    /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
    public static final class c extends Lambda implements Function1<KotlinType2, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final c f38860e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(KotlinType2 it) {
            Intrinsics3.m34267g(it, "it");
            return it.toString();
        }
    }

    public /* synthetic */ IntegerLiteralTypeConstructor(long j10, ModuleDescriptor moduleDescriptor, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, moduleDescriptor, set);
    }

    /* JADX INFO: renamed from: h */
    private final List<KotlinType2> m36816h() {
        return (List) this.f38857e.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final Set<KotlinType2> m36817g() {
        return this.f38855c;
    }

    @Override // p009A8.TypeConstructor
    public List<TypeParameterDescriptor> getParameters() {
        return Collections4.m28624m();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m36818i() {
        Collection<KotlinType2> collectionM36835a = PrimitiveTypeUtil.m36835a(this.f38854b);
        if ((collectionM36835a instanceof Collection) && collectionM36835a.isEmpty()) {
            return true;
        }
        Iterator<T> it = collectionM36835a.iterator();
        while (it.hasNext()) {
            if (!(!this.f38855c.contains((KotlinType2) it.next()))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final String m36819j() {
        return '[' + _Collections.m28223u0(this.f38855c, ",", null, null, 0, null, c.f38860e, 30, null) + ']';
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo287o() {
        return this.f38854b.mo1431o();
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: p */
    public Collection<KotlinType2> mo288p() {
        return m36816h();
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: q */
    public TypeConstructor mo289q(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: r */
    public ClassifierDescriptor mo290r() {
        return null;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: s */
    public boolean mo291s() {
        return false;
    }

    public String toString() {
        return "IntegerLiteralType" + m36819j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IntegerLiteralTypeConstructor(long j10, ModuleDescriptor moduleDescriptor, Set<? extends KotlinType2> set) {
        this.f38856d = KotlinTypeFactory.m300e(TypeAttributes2.f335i.m411i(), this, false);
        this.f38857e = LazyJVM.m27662b(new b());
        this.f38853a = j10;
        this.f38854b = moduleDescriptor;
        this.f38855c = set;
    }
}
