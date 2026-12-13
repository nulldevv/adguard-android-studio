package p089J7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p079I6.KDeclarationContainer;
import p080I7.IntersectionTypeConstructor;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinType5;
import p080I7.SpecialTypes2;
import p080I7.SpecialTypes4;
import p080I7.StubTypes;
import p080I7.TypeAttributes2;
import p080I7.flexibleTypes2;
import p386n6.Iterables2;
import p386n6._Collections;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p477w7.IntegerLiteralTypeConstructor;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J7.w, reason: use source file name */
/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class IntersectionType2 {

    /* JADX INFO: renamed from: a */
    public static final IntersectionType2 f2490a = new IntersectionType2();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: J7.w$a */
    /* JADX INFO: compiled from: IntersectionType.kt */
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a START = new c("START", 0);
        public static final a ACCEPT_NULL = new C7688a("ACCEPT_NULL", 1);
        public static final a UNKNOWN = new d("UNKNOWN", 2);
        public static final a NOT_NULL = new b("NOT_NULL", 3);

        /* JADX INFO: renamed from: J7.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IntersectionType.kt */
        public static final class C7688a extends a {
            public C7688a(String str, int i9) {
                super(str, i9, null);
            }

            @Override // p089J7.IntersectionType2.a
            public a combine(KotlinType5 nextType) {
                Intrinsics.m19859f(nextType, "nextType");
                return getResultNullability(nextType);
            }
        }

        /* JADX INFO: renamed from: J7.w$a$b */
        /* JADX INFO: compiled from: IntersectionType.kt */
        public static final class b extends a {
            public b(String str, int i9) {
                super(str, i9, null);
            }

            @Override // p089J7.IntersectionType2.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public b combine(KotlinType5 nextType) {
                Intrinsics.m19859f(nextType, "nextType");
                return this;
            }
        }

        /* JADX INFO: renamed from: J7.w$a$c */
        /* JADX INFO: compiled from: IntersectionType.kt */
        public static final class c extends a {
            public c(String str, int i9) {
                super(str, i9, null);
            }

            @Override // p089J7.IntersectionType2.a
            public a combine(KotlinType5 nextType) {
                Intrinsics.m19859f(nextType, "nextType");
                return getResultNullability(nextType);
            }
        }

        /* JADX INFO: renamed from: J7.w$a$d */
        /* JADX INFO: compiled from: IntersectionType.kt */
        public static final class d extends a {
            public d(String str, int i9) {
                super(str, i9, null);
            }

            @Override // p089J7.IntersectionType2.a
            public a combine(KotlinType5 nextType) {
                Intrinsics.m19859f(nextType, "nextType");
                a resultNullability = getResultNullability(nextType);
                return resultNullability == a.ACCEPT_NULL ? this : resultNullability;
            }
        }

        private static final /* synthetic */ a[] $values() {
            return new a[]{START, ACCEPT_NULL, UNKNOWN, NOT_NULL};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntries2.m25252a(aVarArr$values);
        }

        public /* synthetic */ a(String str, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i9);
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public abstract a combine(KotlinType5 kotlinType5);

        public final a getResultNullability(KotlinType5 kotlinType5) {
            Intrinsics.m19859f(kotlinType5, "<this>");
            if (kotlinType5.mo2486K0()) {
                return ACCEPT_NULL;
            }
            if ((kotlinType5 instanceof SpecialTypes4) && (((SpecialTypes4) kotlinType5).m2749V0() instanceof StubTypes)) {
                return NOT_NULL;
            }
            if (kotlinType5 instanceof StubTypes) {
                return UNKNOWN;
            }
            return NewKotlinTypeChecker3.f2484a.m3082a(kotlinType5) ? NOT_NULL : UNKNOWN;
        }

        private a(String str, int i9) {
            super(str, i9);
        }
    }

    /* JADX INFO: renamed from: J7.w$b */
    /* JADX INFO: compiled from: IntersectionType.kt */
    public static final class b extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Set<KotlinType4> f2491e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Set<? extends KotlinType4> set) {
            super(0);
            this.f2491e = set;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "This collections cannot be empty! input types: " + _Collections.m21932v0(this.f2491e, null, null, null, 0, null, null, 63, null);
        }
    }

    /* JADX INFO: renamed from: J7.w$c */
    /* JADX INFO: compiled from: IntersectionType.kt */
    public /* synthetic */ class c extends FunctionReference implements Function2<KotlinType2, KotlinType2, Boolean> {
        public c(Object obj) {
            super(2, obj);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "isStrictSupertype";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(IntersectionType2.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Boolean mo26418invoke(KotlinType2 p9, KotlinType2 p10) {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            return Boolean.valueOf(((IntersectionType2) this.receiver).m3164e(p9, p10));
        }
    }

    /* JADX INFO: renamed from: J7.w$d */
    /* JADX INFO: compiled from: IntersectionType.kt */
    public /* synthetic */ class d extends FunctionReference implements Function2<KotlinType2, KotlinType2, Boolean> {
        public d(Object obj) {
            super(2, obj);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "equalTypes";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(NewKotlinTypeChecker2.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Boolean mo26418invoke(KotlinType2 p9, KotlinType2 p10) {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            return Boolean.valueOf(((NewKotlinTypeChecker2) this.receiver).mo3044b(p9, p10));
        }
    }

    /* JADX INFO: renamed from: b */
    public final Collection<KotlinType4> m3161b(Collection<? extends KotlinType4> collection, Function2<? super KotlinType4, ? super KotlinType4, Boolean> function2) {
        ArrayList<KotlinType4> arrayList = new ArrayList(collection);
        Iterator it = arrayList.iterator();
        Intrinsics.m19858e(it, "iterator(...)");
        while (it.hasNext()) {
            KotlinType4 kotlinType4 = (KotlinType4) it.next();
            if (!arrayList.isEmpty()) {
                for (KotlinType4 kotlinType5 : arrayList) {
                    if (kotlinType5 != kotlinType4) {
                        Intrinsics.m19856c(kotlinType5);
                        Intrinsics.m19856c(kotlinType4);
                        if (function2.mo26418invoke(kotlinType5, kotlinType4).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final KotlinType4 m3162c(List<? extends KotlinType4> types) {
        Intrinsics.m19859f(types, "types");
        types.size();
        ArrayList<KotlinType4> arrayList = new ArrayList();
        for (KotlinType4 kotlinType4 : types) {
            if (kotlinType4.mo2485J0() instanceof IntersectionTypeConstructor) {
                Collection<KotlinType2> collectionMo2520o = kotlinType4.mo2485J0().mo2520o();
                Intrinsics.m19858e(collectionMo2520o, "getSupertypes(...)");
                ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(collectionMo2520o, 10));
                for (KotlinType2 kotlinType2 : collectionMo2520o) {
                    Intrinsics.m19856c(kotlinType2);
                    KotlinType4 kotlinType4M2506d = flexibleTypes2.m2506d(kotlinType2);
                    if (kotlinType4.mo2486K0()) {
                        kotlinType4M2506d = kotlinType4M2506d.mo2493N0(true);
                    }
                    arrayList2.add(kotlinType4M2506d);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.add(kotlinType4);
            }
        }
        a aVarCombine = a.START;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            aVarCombine = aVarCombine.combine((KotlinType5) it.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (KotlinType4 kotlinType4M2571i : arrayList) {
            if (aVarCombine == a.NOT_NULL) {
                if (kotlinType4M2571i instanceof NewCapturedType) {
                    kotlinType4M2571i = SpecialTypes2.m2573k((NewCapturedType) kotlinType4M2571i);
                }
                kotlinType4M2571i = SpecialTypes2.m2571i(kotlinType4M2571i, false, 1, null);
            }
            linkedHashSet.add(kotlinType4M2571i);
        }
        ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(types, 10));
        Iterator<T> it2 = types.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((KotlinType4) it2.next()).mo2484I0());
        }
        Iterator it3 = arrayList3.iterator();
        if (!it3.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it3.next();
        while (it3.hasNext()) {
            next = ((TypeAttributes2) next).m2634j((TypeAttributes2) it3.next());
        }
        return m3163d(linkedHashSet).mo2495P0((TypeAttributes2) next);
    }

    /* JADX INFO: renamed from: d */
    public final KotlinType4 m3163d(Set<? extends KotlinType4> set) {
        if (set.size() == 1) {
            return (KotlinType4) _Collections.m21886L0(set);
        }
        new b(set);
        Collection<KotlinType4> collectionM3161b = m3161b(set, new c(this));
        collectionM3161b.isEmpty();
        KotlinType4 kotlinType4M25678b = IntegerLiteralTypeConstructor.f21300f.m25678b(collectionM3161b);
        if (kotlinType4M25678b != null) {
            return kotlinType4M25678b;
        }
        Collection<KotlinType4> collectionM3161b2 = m3161b(collectionM3161b, new d(NewKotlinTypeChecker.f2478b.m3077a()));
        collectionM3161b2.isEmpty();
        return collectionM3161b2.size() < 2 ? (KotlinType4) _Collections.m21886L0(collectionM3161b2) : new IntersectionTypeConstructor(set).m2514d();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3164e(KotlinType2 kotlinType2, KotlinType2 kotlinType3) {
        NewKotlinTypeChecker2 newKotlinTypeChecker2M3077a = NewKotlinTypeChecker.f2478b.m3077a();
        return newKotlinTypeChecker2M3077a.mo3045c(kotlinType2, kotlinType3) && !newKotlinTypeChecker2M3077a.mo3045c(kotlinType3, kotlinType2);
    }
}
