package p019B8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p008A7.KDeclarationContainer;
import p009A8.IntersectionTypeConstructor;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinType5;
import p009A8.SpecialTypes2;
import p009A8.SpecialTypes4;
import p009A8.StubTypes;
import p009A8.TypeAttributes2;
import p009A8.flexibleTypes2;
import p334f7.Iterables2;
import p334f7._Collections;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p434o8.IntegerLiteralTypeConstructor;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: B8.w, reason: use source file name */
/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class IntersectionType2 {

    /* JADX INFO: renamed from: a */
    public static final IntersectionType2 f592a = new IntersectionType2();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: B8.w$a */
    /* JADX INFO: compiled from: IntersectionType.kt */
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a START = new c("START", 0);
        public static final a ACCEPT_NULL = new C10840a("ACCEPT_NULL", 1);
        public static final a UNKNOWN = new d("UNKNOWN", 2);
        public static final a NOT_NULL = new b("NOT_NULL", 3);

        /* JADX INFO: renamed from: B8.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IntersectionType.kt */
        public static final class C10840a extends a {
            public C10840a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // p019B8.IntersectionType2.a
            public a combine(KotlinType5 nextType) {
                Intrinsics3.m34267g(nextType, "nextType");
                return getResultNullability(nextType);
            }
        }

        /* JADX INFO: renamed from: B8.w$a$b */
        /* JADX INFO: compiled from: IntersectionType.kt */
        public static final class b extends a {
            public b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // p019B8.IntersectionType2.a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public b combine(KotlinType5 nextType) {
                Intrinsics3.m34267g(nextType, "nextType");
                return this;
            }
        }

        /* JADX INFO: renamed from: B8.w$a$c */
        /* JADX INFO: compiled from: IntersectionType.kt */
        public static final class c extends a {
            public c(String str, int i10) {
                super(str, i10, null);
            }

            @Override // p019B8.IntersectionType2.a
            public a combine(KotlinType5 nextType) {
                Intrinsics3.m34267g(nextType, "nextType");
                return getResultNullability(nextType);
            }
        }

        /* JADX INFO: renamed from: B8.w$a$d */
        /* JADX INFO: compiled from: IntersectionType.kt */
        public static final class d extends a {
            public d(String str, int i10) {
                super(str, i10, null);
            }

            @Override // p019B8.IntersectionType2.a
            public a combine(KotlinType5 nextType) {
                Intrinsics3.m34267g(nextType, "nextType");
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
            $ENTRIES = EnumEntries2.m35125a(aVarArr$values);
        }

        public /* synthetic */ a(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10);
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public abstract a combine(KotlinType5 kotlinType5);

        public final a getResultNullability(KotlinType5 kotlinType5) {
            Intrinsics3.m34267g(kotlinType5, "<this>");
            if (kotlinType5.mo254K0()) {
                return ACCEPT_NULL;
            }
            if ((kotlinType5 instanceof SpecialTypes4) && (((SpecialTypes4) kotlinType5).m522V0() instanceof StubTypes)) {
                return NOT_NULL;
            }
            if (kotlinType5 instanceof StubTypes) {
                return UNKNOWN;
            }
            return NewKotlinTypeChecker3.f586a.m896a(kotlinType5) ? NOT_NULL : UNKNOWN;
        }

        private a(String str, int i10) {
            super(str, i10);
        }
    }

    /* JADX INFO: renamed from: B8.w$b */
    /* JADX INFO: compiled from: IntersectionType.kt */
    public static final class b extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Set<KotlinType4> f593e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Set<? extends KotlinType4> set) {
            super(0);
            this.f593e = set;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "This collections cannot be empty! input types: " + _Collections.m28223u0(this.f593e, null, null, null, 0, null, null, 63, null);
        }
    }

    /* JADX INFO: renamed from: B8.w$c */
    /* JADX INFO: compiled from: IntersectionType.kt */
    public /* synthetic */ class c extends FunctionReference implements Function2<KotlinType2, KotlinType2, Boolean> {
        public c(Object obj) {
            super(2, obj);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean mo40893invoke(KotlinType2 p10, KotlinType2 p11) {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            return Boolean.valueOf(((IntersectionType2) this.receiver).m978e(p10, p11));
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "isStrictSupertype";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(IntersectionType2.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
        }
    }

    /* JADX INFO: renamed from: B8.w$d */
    /* JADX INFO: compiled from: IntersectionType.kt */
    public /* synthetic */ class d extends FunctionReference implements Function2<KotlinType2, KotlinType2, Boolean> {
        public d(Object obj) {
            super(2, obj);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean mo40893invoke(KotlinType2 p10, KotlinType2 p11) {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            return Boolean.valueOf(((NewKotlinTypeChecker2) this.receiver).mo859c(p10, p11));
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "equalTypes";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(NewKotlinTypeChecker2.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
        }
    }

    /* JADX INFO: renamed from: b */
    public final Collection<KotlinType4> m975b(Collection<? extends KotlinType4> collection, Function2<? super KotlinType4, ? super KotlinType4, Boolean> function2) {
        ArrayList<KotlinType4> arrayList = new ArrayList(collection);
        Iterator it = arrayList.iterator();
        Intrinsics3.m34266f(it, "iterator(...)");
        while (it.hasNext()) {
            KotlinType4 kotlinType4 = (KotlinType4) it.next();
            if (!arrayList.isEmpty()) {
                for (KotlinType4 kotlinType5 : arrayList) {
                    if (kotlinType5 != kotlinType4) {
                        Intrinsics3.m34264d(kotlinType5);
                        Intrinsics3.m34264d(kotlinType4);
                        if (function2.mo40893invoke(kotlinType5, kotlinType4).booleanValue()) {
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
    public final KotlinType4 m976c(List<? extends KotlinType4> types) {
        Intrinsics3.m34267g(types, "types");
        types.size();
        ArrayList<KotlinType4> arrayList = new ArrayList();
        for (KotlinType4 kotlinType4 : types) {
            if (kotlinType4.mo253J0() instanceof IntersectionTypeConstructor) {
                Collection<KotlinType2> collectionMo288p = kotlinType4.mo253J0().mo288p();
                Intrinsics3.m34266f(collectionMo288p, "getSupertypes(...)");
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(collectionMo288p, 10));
                for (KotlinType2 kotlinType2 : collectionMo288p) {
                    Intrinsics3.m34264d(kotlinType2);
                    KotlinType4 kotlinType4M274d = flexibleTypes2.m274d(kotlinType2);
                    if (kotlinType4.mo254K0()) {
                        kotlinType4M274d = kotlinType4M274d.mo262N0(true);
                    }
                    arrayList2.add(kotlinType4M274d);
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
        for (KotlinType4 kotlinType4M341i : arrayList) {
            if (aVarCombine == a.NOT_NULL) {
                if (kotlinType4M341i instanceof NewCapturedType) {
                    kotlinType4M341i = SpecialTypes2.m343k((NewCapturedType) kotlinType4M341i);
                }
                kotlinType4M341i = SpecialTypes2.m341i(kotlinType4M341i, false, 1, null);
            }
            linkedHashSet.add(kotlinType4M341i);
        }
        ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(types, 10));
        Iterator<T> it2 = types.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((KotlinType4) it2.next()).mo252I0());
        }
        Iterator it3 = arrayList3.iterator();
        if (!it3.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it3.next();
        while (it3.hasNext()) {
            next = ((TypeAttributes2) next).m405j((TypeAttributes2) it3.next());
        }
        return m977d(linkedHashSet).mo264P0((TypeAttributes2) next);
    }

    /* JADX INFO: renamed from: d */
    public final KotlinType4 m977d(Set<? extends KotlinType4> set) {
        if (set.size() == 1) {
            return (KotlinType4) _Collections.m28178L0(set);
        }
        new b(set);
        Collection<KotlinType4> collectionM975b = m975b(set, new c(this));
        collectionM975b.isEmpty();
        KotlinType4 kotlinType4M36821b = IntegerLiteralTypeConstructor.f38852f.m36821b(collectionM975b);
        if (kotlinType4M36821b != null) {
            return kotlinType4M36821b;
        }
        Collection<KotlinType4> collectionM975b2 = m975b(collectionM975b, new d(NewKotlinTypeChecker.f580b.m891a()));
        collectionM975b2.isEmpty();
        return collectionM975b2.size() < 2 ? (KotlinType4) _Collections.m28178L0(collectionM975b2) : new IntersectionTypeConstructor(set).m282d();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m978e(KotlinType2 kotlinType2, KotlinType2 kotlinType3) {
        NewKotlinTypeChecker2 newKotlinTypeChecker2M891a = NewKotlinTypeChecker.f580b.m891a();
        return newKotlinTypeChecker2M891a.mo858b(kotlinType2, kotlinType3) && !newKotlinTypeChecker2M891a.mo858b(kotlinType3, kotlinType2);
    }
}
