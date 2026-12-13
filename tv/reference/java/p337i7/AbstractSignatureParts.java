package p337i7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p116M7.EnumC1011t;
import p116M7.InterfaceC1000i;
import p116M7.InterfaceC1003l;
import p116M7.InterfaceC1004m;
import p116M7.InterfaceC1005n;
import p116M7.InterfaceC1006o;
import p151Q6.JavaToKotlinClassMap;
import p242a7.AbstractAnnotationTypeQualifierResolver;
import p242a7.AnnotationQualifierApplicabilityType;
import p242a7.AnnotationQualifiersFqNames2;
import p242a7.JavaTypeQualifiersByElementType;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Arrays;
import p386n6._Collections;
import p417q7.FqNameUnsafe;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: i7.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractSignatureParts.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractSignatureParts<TAnnotation> {

    /* JADX INFO: renamed from: i7.a$a */
    /* JADX INFO: compiled from: AbstractSignatureParts.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC1000i f13941a;

        /* JADX INFO: renamed from: b */
        public final JavaTypeQualifiersByElementType f13942b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC1005n f13943c;

        public a(InterfaceC1000i interfaceC1000i, JavaTypeQualifiersByElementType javaTypeQualifiersByElementType, InterfaceC1005n interfaceC1005n) {
            this.f13941a = interfaceC1000i;
            this.f13942b = javaTypeQualifiersByElementType;
            this.f13943c = interfaceC1005n;
        }

        /* JADX INFO: renamed from: a */
        public final JavaTypeQualifiersByElementType m15675a() {
            return this.f13942b;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC1000i m15676b() {
            return this.f13941a;
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC1005n m15677c() {
            return this.f13943c;
        }
    }

    /* JADX INFO: renamed from: i7.a$b */
    /* JADX INFO: compiled from: AbstractSignatureParts.kt */
    public static final class b extends Lambda implements Function1<Integer, typeQualifiers> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ predefinedEnhancementInfo4 f13944e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ typeQualifiers[] f13945i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(predefinedEnhancementInfo4 predefinedenhancementinfo4, typeQualifiers[] typequalifiersArr) {
            super(1);
            this.f13944e = predefinedenhancementinfo4;
            this.f13945i = typequalifiersArr;
        }

        /* JADX INFO: renamed from: a */
        public final typeQualifiers m15678a(int i9) {
            Map<Integer, typeQualifiers> mapM15769a;
            typeQualifiers typequalifiers;
            predefinedEnhancementInfo4 predefinedenhancementinfo4 = this.f13944e;
            if (predefinedenhancementinfo4 != null && (mapM15769a = predefinedenhancementinfo4.m15769a()) != null && (typequalifiers = mapM15769a.get(Integer.valueOf(i9))) != null) {
                return typequalifiers;
            }
            typeQualifiers[] typequalifiersArr = this.f13945i;
            return (i9 < 0 || i9 > _Arrays.m22180M(typequalifiersArr)) ? typeQualifiers.f13958e.m15698a() : typequalifiersArr[i9];
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ typeQualifiers invoke(Integer num) {
            return m15678a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: i7.a$c */
    /* JADX INFO: compiled from: AbstractSignatureParts.kt */
    public static final class c extends Lambda implements Function1<TAnnotation, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractSignatureParts<TAnnotation> f13946e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ a f13947i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractSignatureParts<TAnnotation> abstractSignatureParts, a aVar) {
            super(1);
            this.f13946e = abstractSignatureParts;
            this.f13947i = aVar;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(TAnnotation extractNullability) {
            Intrinsics.m19859f(extractNullability, "$this$extractNullability");
            return Boolean.valueOf(this.f13946e.mo15656h(extractNullability, this.f13947i.m15676b()));
        }
    }

    /* JADX INFO: renamed from: i7.a$d */
    /* JADX INFO: compiled from: AbstractSignatureParts.kt */
    public static final class d extends Lambda implements Function1<a, Iterable<? extends a>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractSignatureParts<TAnnotation> f13948e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC1006o f13949i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractSignatureParts<TAnnotation> abstractSignatureParts, InterfaceC1006o interfaceC1006o) {
            super(1);
            this.f13948e = abstractSignatureParts;
            this.f13949i = interfaceC1006o;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterable<a> invoke(a it) {
            InterfaceC1000i interfaceC1000iM15676b;
            InterfaceC1004m interfaceC1004mMo3128n;
            List<InterfaceC1005n> listMo3115f0;
            a aVar;
            InterfaceC1000i interfaceC1000iM15676b2;
            Intrinsics.m19859f(it, "it");
            if ((this.f13948e.mo15669u() && (interfaceC1000iM15676b2 = it.m15676b()) != null && this.f13949i.mo3137s0(interfaceC1000iM15676b2)) || (interfaceC1000iM15676b = it.m15676b()) == null || (interfaceC1004mMo3128n = this.f13949i.mo3128n(interfaceC1000iM15676b)) == null || (listMo3115f0 = this.f13949i.mo3115f0(interfaceC1004mMo3128n)) == null) {
                return null;
            }
            List<InterfaceC1003l> listMo3143v0 = this.f13949i.mo3143v0(it.m15676b());
            InterfaceC1006o interfaceC1006o = this.f13949i;
            AbstractSignatureParts<TAnnotation> abstractSignatureParts = this.f13948e;
            Iterator<T> it2 = listMo3115f0.iterator();
            Iterator<T> it3 = listMo3143v0.iterator();
            ArrayList arrayList = new ArrayList(Math.min(Iterables2.m22336x(listMo3115f0, 10), Iterables2.m22336x(listMo3143v0, 10)));
            while (it2.hasNext() && it3.hasNext()) {
                Object next = it2.next();
                InterfaceC1003l interfaceC1003l = (InterfaceC1003l) it3.next();
                InterfaceC1005n interfaceC1005n = (InterfaceC1005n) next;
                if (interfaceC1006o.mo3093F(interfaceC1003l)) {
                    aVar = new a(null, it.m15675a(), interfaceC1005n);
                } else {
                    InterfaceC1000i interfaceC1000iMo3097H = interfaceC1006o.mo3097H(interfaceC1003l);
                    aVar = new a(interfaceC1000iMo3097H, abstractSignatureParts.m15651c(interfaceC1000iMo3097H, it.m15675a()), interfaceC1005n);
                }
                arrayList.add(aVar);
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: A */
    public boolean mo15647A(InterfaceC1000i interfaceC1000i) {
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        return false;
    }

    /* JADX INFO: renamed from: B */
    public final NullabilityQualifierWithMigrationStatus m15648B(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus2) {
        if (nullabilityQualifierWithMigrationStatus == null) {
            return nullabilityQualifierWithMigrationStatus2;
        }
        if (nullabilityQualifierWithMigrationStatus2 == null) {
            return nullabilityQualifierWithMigrationStatus;
        }
        if (nullabilityQualifierWithMigrationStatus.m15705d() && !nullabilityQualifierWithMigrationStatus2.m15705d()) {
            return nullabilityQualifierWithMigrationStatus2;
        }
        if (nullabilityQualifierWithMigrationStatus.m15705d() || !nullabilityQualifierWithMigrationStatus2.m15705d()) {
            return (nullabilityQualifierWithMigrationStatus.m15704c().compareTo(nullabilityQualifierWithMigrationStatus2.m15704c()) >= 0 && nullabilityQualifierWithMigrationStatus.m15704c().compareTo(nullabilityQualifierWithMigrationStatus2.m15704c()) > 0) ? nullabilityQualifierWithMigrationStatus : nullabilityQualifierWithMigrationStatus2;
        }
        return nullabilityQualifierWithMigrationStatus;
    }

    /* JADX INFO: renamed from: C */
    public final List<a> m15649C(InterfaceC1000i interfaceC1000i) {
        return m15654f(new a(interfaceC1000i, m15651c(interfaceC1000i, mo15662n()), null), new d(this, mo15670v()));
    }

    /* JADX INFO: renamed from: b */
    public final Function1<Integer, typeQualifiers> m15650b(InterfaceC1000i interfaceC1000i, Iterable<? extends InterfaceC1000i> overrides, predefinedEnhancementInfo4 predefinedenhancementinfo4, boolean z9) {
        int size;
        InterfaceC1000i interfaceC1000iM15676b;
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        Intrinsics.m19859f(overrides, "overrides");
        List<a> listM15649C = m15649C(interfaceC1000i);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(overrides, 10));
        Iterator<? extends InterfaceC1000i> it = overrides.iterator();
        while (it.hasNext()) {
            arrayList.add(m15649C(it.next()));
        }
        if (m15666r()) {
            size = 1;
        } else {
            if (mo15672x() && (!(overrides instanceof Collection) || !((Collection) overrides).isEmpty())) {
                Iterator<? extends InterfaceC1000i> it2 = overrides.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!mo15673y(interfaceC1000i, it2.next())) {
                            size = 1;
                        }
                    }
                }
            }
            size = listM15649C.size();
        }
        typeQualifiers[] typequalifiersArr = new typeQualifiers[size];
        int i9 = 0;
        while (i9 < size) {
            typeQualifiers typequalifiersM15653e = m15653e(listM15649C.get(i9));
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                a aVar = (a) _Collections.m21926p0((List) it3.next(), i9);
                typeQualifiers typequalifiersM15652d = (aVar == null || (interfaceC1000iM15676b = aVar.m15676b()) == null) ? null : m15652d(interfaceC1000iM15676b);
                if (typequalifiersM15652d != null) {
                    arrayList2.add(typequalifiersM15652d);
                }
            }
            typequalifiersArr[i9] = typeEnhancementUtils.m15779a(typequalifiersM15653e, arrayList2, i9 == 0 && mo15672x(), i9 == 0 && mo15663o(), z9);
            i9++;
        }
        return new b(predefinedenhancementinfo4, typequalifiersArr);
    }

    /* JADX INFO: renamed from: c */
    public final JavaTypeQualifiersByElementType m15651c(InterfaceC1000i interfaceC1000i, JavaTypeQualifiersByElementType javaTypeQualifiersByElementType) {
        return mo15657i().m8787c(javaTypeQualifiersByElementType, mo15658j(interfaceC1000i));
    }

    /* JADX INFO: renamed from: d */
    public final typeQualifiers m15652d(InterfaceC1000i interfaceC1000i) {
        typeQualifiers3 typequalifiers3M15668t;
        typeQualifiers3 typequalifiers3M15668t2 = m15668t(interfaceC1000i);
        typeQualifiers2 typequalifiers2 = null;
        if (typequalifiers3M15668t2 == null) {
            InterfaceC1000i interfaceC1000iMo15665q = mo15665q(interfaceC1000i);
            typequalifiers3M15668t = interfaceC1000iMo15665q != null ? m15668t(interfaceC1000iMo15665q) : null;
        } else {
            typequalifiers3M15668t = typequalifiers3M15668t2;
        }
        InterfaceC1006o interfaceC1006oMo15670v = mo15670v();
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f4881a;
        if (javaToKotlinClassMap.m5539l(mo15667s(interfaceC1006oMo15670v.mo3130o(interfaceC1000i)))) {
            typequalifiers2 = typeQualifiers2.READ_ONLY;
        } else if (javaToKotlinClassMap.m5538k(mo15667s(interfaceC1006oMo15670v.mo3089D(interfaceC1000i)))) {
            typequalifiers2 = typeQualifiers2.MUTABLE;
        }
        return new typeQualifiers(typequalifiers3M15668t, typequalifiers2, mo15670v().mo3116g0(interfaceC1000i) || mo15647A(interfaceC1000i), typequalifiers3M15668t != typequalifiers3M15668t2);
    }

    /* JADX INFO: renamed from: e */
    public final typeQualifiers m15653e(a aVar) {
        Iterable<? extends TAnnotation> iterableM22325m;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM8859d;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM15659k;
        InterfaceC1000i interfaceC1000iM15676b;
        InterfaceC1004m interfaceC1004mMo3128n;
        if (aVar.m15676b() == null) {
            InterfaceC1006o interfaceC1006oMo15670v = mo15670v();
            InterfaceC1005n interfaceC1005nM15677c = aVar.m15677c();
            if ((interfaceC1005nM15677c != null ? interfaceC1006oMo15670v.mo3146x(interfaceC1005nM15677c) : null) == EnumC1011t.IN) {
                return typeQualifiers.f13958e.m15698a();
            }
        }
        boolean z9 = false;
        boolean z10 = aVar.m15677c() == null;
        InterfaceC1000i interfaceC1000iM15676b2 = aVar.m15676b();
        if (interfaceC1000iM15676b2 == null || (iterableM22325m = mo15658j(interfaceC1000iM15676b2)) == null) {
            iterableM22325m = Collections5.m22325m();
        }
        InterfaceC1006o interfaceC1006oMo15670v2 = mo15670v();
        InterfaceC1000i interfaceC1000iM15676b3 = aVar.m15676b();
        InterfaceC1005n interfaceC1005nMo3086B = (interfaceC1000iM15676b3 == null || (interfaceC1004mMo3128n = interfaceC1006oMo15670v2.mo3128n(interfaceC1000iM15676b3)) == null) ? null : interfaceC1006oMo15670v2.mo3086B(interfaceC1004mMo3128n);
        boolean z11 = mo15661m() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
        if (z10) {
            if (z11 || !mo15664p() || (interfaceC1000iM15676b = aVar.m15676b()) == null || !mo15671w(interfaceC1000iM15676b)) {
                iterableM22325m = _Collections.m21880F0(mo15660l(), iterableM22325m);
            } else {
                Iterable<TAnnotation> iterableMo15660l = mo15660l();
                ArrayList arrayList = new ArrayList();
                for (TAnnotation tannotation : iterableMo15660l) {
                    if (!mo15657i().m8797m(tannotation)) {
                        arrayList.add(tannotation);
                    }
                }
                iterableM22325m = _Collections.m21882H0(arrayList, iterableM22325m);
            }
        }
        typeQualifiers2 typequalifiers2M8789e = mo15657i().m8789e(iterableM22325m);
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM8790f = mo15657i().m8790f(iterableM22325m, new c(this, aVar));
        if (nullabilityQualifierWithMigrationStatusM8790f != null) {
            typeQualifiers3 typequalifiers3M15704c = nullabilityQualifierWithMigrationStatusM8790f.m15704c();
            if (nullabilityQualifierWithMigrationStatusM8790f.m15704c() == typeQualifiers3.NOT_NULL && interfaceC1005nMo3086B != null) {
                z9 = true;
            }
            return new typeQualifiers(typequalifiers3M15704c, typequalifiers2M8789e, z9, nullabilityQualifierWithMigrationStatusM8790f.m15705d());
        }
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityTypeMo15661m = (z10 || z11) ? mo15661m() : AnnotationQualifierApplicabilityType.TYPE_USE;
        JavaTypeQualifiersByElementType javaTypeQualifiersByElementTypeM15675a = aVar.m15675a();
        AnnotationQualifiersFqNames2 annotationQualifiersFqNames2M8895a = javaTypeQualifiersByElementTypeM15675a != null ? javaTypeQualifiersByElementTypeM15675a.m8895a(annotationQualifierApplicabilityTypeMo15661m) : null;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM15659k2 = interfaceC1005nMo3086B != null ? m15659k(interfaceC1005nMo3086B) : null;
        if (nullabilityQualifierWithMigrationStatusM15659k2 == null || (nullabilityQualifierWithMigrationStatusM8859d = NullabilityQualifierWithMigrationStatus.m15702b(nullabilityQualifierWithMigrationStatusM15659k2, typeQualifiers3.NOT_NULL, false, 2, null)) == null) {
            nullabilityQualifierWithMigrationStatusM8859d = annotationQualifiersFqNames2M8895a != null ? annotationQualifiersFqNames2M8895a.m8859d() : null;
        }
        boolean z12 = (nullabilityQualifierWithMigrationStatusM15659k2 != null ? nullabilityQualifierWithMigrationStatusM15659k2.m15704c() : null) == typeQualifiers3.NOT_NULL || !(interfaceC1005nMo3086B == null || annotationQualifiersFqNames2M8895a == null || !annotationQualifiersFqNames2M8895a.m8858c());
        InterfaceC1005n interfaceC1005nM15677c2 = aVar.m15677c();
        if (interfaceC1005nM15677c2 == null || (nullabilityQualifierWithMigrationStatusM15659k = m15659k(interfaceC1005nM15677c2)) == null) {
            nullabilityQualifierWithMigrationStatusM15659k = null;
        } else if (nullabilityQualifierWithMigrationStatusM15659k.m15704c() == typeQualifiers3.NULLABLE) {
            nullabilityQualifierWithMigrationStatusM15659k = NullabilityQualifierWithMigrationStatus.m15702b(nullabilityQualifierWithMigrationStatusM15659k, typeQualifiers3.FORCE_FLEXIBILITY, false, 2, null);
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM15648B = m15648B(nullabilityQualifierWithMigrationStatusM15659k, nullabilityQualifierWithMigrationStatusM8859d);
        typeQualifiers3 typequalifiers3M15704c2 = nullabilityQualifierWithMigrationStatusM15648B != null ? nullabilityQualifierWithMigrationStatusM15648B.m15704c() : null;
        if (nullabilityQualifierWithMigrationStatusM15648B != null && nullabilityQualifierWithMigrationStatusM15648B.m15705d()) {
            z9 = true;
        }
        return new typeQualifiers(typequalifiers3M15704c2, typequalifiers2M8789e, z12, z9);
    }

    /* JADX INFO: renamed from: f */
    public final <T> List<T> m15654f(T t9, Function1<? super T, ? extends Iterable<? extends T>> function1) {
        ArrayList arrayList = new ArrayList(1);
        m15655g(t9, arrayList, function1);
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final <T> void m15655g(T t9, List<T> list, Function1<? super T, ? extends Iterable<? extends T>> function1) {
        list.add(t9);
        Iterable<? extends T> iterableInvoke = function1.invoke(t9);
        if (iterableInvoke != null) {
            Iterator<? extends T> it = iterableInvoke.iterator();
            while (it.hasNext()) {
                m15655g(it.next(), list, function1);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract boolean mo15656h(TAnnotation tannotation, InterfaceC1000i interfaceC1000i);

    /* JADX INFO: renamed from: i */
    public abstract AbstractAnnotationTypeQualifierResolver<TAnnotation> mo15657i();

    /* JADX INFO: renamed from: j */
    public abstract Iterable<TAnnotation> mo15658j(InterfaceC1000i interfaceC1000i);

    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0081  */
    /* JADX WARN: Code duplicated, block: B:42:0x0095  */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[LOOP:1: B:30:0x0060->B:63:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[LOOP:3: B:46:0x00a0->B:71:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: k */
    public final NullabilityQualifierWithMigrationStatus m15659k(InterfaceC1005n interfaceC1005n) {
        List<InterfaceC1000i> arrayList;
        Iterator<T> it;
        typeQualifiers3 typequalifiers3;
        boolean z9;
        Iterator<T> it2;
        Iterator<T> it3;
        InterfaceC1000i interfaceC1000iMo15665q;
        InterfaceC1006o interfaceC1006oMo15670v = mo15670v();
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = null;
        if (!mo15674z(interfaceC1005n)) {
            return null;
        }
        List<InterfaceC1000i> listMo3140u = interfaceC1006oMo15670v.mo3140u(interfaceC1005n);
        boolean z10 = listMo3140u instanceof Collection;
        if (!z10 || !listMo3140u.isEmpty()) {
            Iterator<T> it4 = listMo3140u.iterator();
            while (it4.hasNext()) {
                if (!interfaceC1006oMo15670v.mo3103P((InterfaceC1000i) it4.next())) {
                    if (!z10 || !listMo3140u.isEmpty()) {
                        Iterator<T> it5 = listMo3140u.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                if (z10 && listMo3140u.isEmpty()) {
                                    break;
                                }
                                it2 = listMo3140u.iterator();
                                while (it2.hasNext()) {
                                    if (mo15665q((InterfaceC1000i) it2.next()) != null) {
                                        arrayList = new ArrayList<>();
                                        it3 = listMo3140u.iterator();
                                        while (it3.hasNext()) {
                                            interfaceC1000iMo15665q = mo15665q((InterfaceC1000i) it3.next());
                                            if (interfaceC1000iMo15665q != null) {
                                                arrayList.add(interfaceC1000iMo15665q);
                                            }
                                        }
                                    }
                                }
                                break;
                            }
                            if (m15668t((InterfaceC1000i) it5.next()) != null) {
                                arrayList = listMo3140u;
                            }
                            if (!(arrayList instanceof Collection) && arrayList.isEmpty()) {
                                typequalifiers3 = typeQualifiers3.NULLABLE;
                                break;
                            }
                            it = arrayList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    typequalifiers3 = typeQualifiers3.NULLABLE;
                                    break;
                                }
                                if (!interfaceC1006oMo15670v.mo3114c0((InterfaceC1000i) it.next())) {
                                    typequalifiers3 = typeQualifiers3.NOT_NULL;
                                    break;
                                }
                            }
                            if (arrayList != listMo3140u) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            nullabilityQualifierWithMigrationStatus = new NullabilityQualifierWithMigrationStatus(typequalifiers3, z9);
                            break;
                        }
                    }
                    if (z10) {
                        it2 = listMo3140u.iterator();
                        while (it2.hasNext()) {
                            if (mo15665q((InterfaceC1000i) it2.next()) != null) {
                                arrayList = new ArrayList<>();
                                it3 = listMo3140u.iterator();
                                while (it3.hasNext()) {
                                    interfaceC1000iMo15665q = mo15665q((InterfaceC1000i) it3.next());
                                    if (interfaceC1000iMo15665q != null) {
                                        arrayList.add(interfaceC1000iMo15665q);
                                    }
                                }
                                if (!(arrayList instanceof Collection)) {
                                    it = arrayList.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            typequalifiers3 = typeQualifiers3.NULLABLE;
                                            break;
                                        }
                                        if (!interfaceC1006oMo15670v.mo3114c0((InterfaceC1000i) it.next())) {
                                            typequalifiers3 = typeQualifiers3.NOT_NULL;
                                            break;
                                        }
                                    }
                                } else {
                                    it = arrayList.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            typequalifiers3 = typeQualifiers3.NULLABLE;
                                            break;
                                        }
                                        if (!interfaceC1006oMo15670v.mo3114c0((InterfaceC1000i) it.next())) {
                                            typequalifiers3 = typeQualifiers3.NOT_NULL;
                                            break;
                                        }
                                    }
                                }
                                if (arrayList != listMo3140u) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                nullabilityQualifierWithMigrationStatus = new NullabilityQualifierWithMigrationStatus(typequalifiers3, z9);
                                break;
                            }
                        }
                        break;
                        break;
                    }
                    it2 = listMo3140u.iterator();
                    while (it2.hasNext()) {
                        if (mo15665q((InterfaceC1000i) it2.next()) != null) {
                            arrayList = new ArrayList<>();
                            it3 = listMo3140u.iterator();
                            while (it3.hasNext()) {
                                interfaceC1000iMo15665q = mo15665q((InterfaceC1000i) it3.next());
                                if (interfaceC1000iMo15665q != null) {
                                    arrayList.add(interfaceC1000iMo15665q);
                                }
                            }
                            if (!(arrayList instanceof Collection)) {
                                it = arrayList.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        typequalifiers3 = typeQualifiers3.NULLABLE;
                                        break;
                                    }
                                    if (!interfaceC1006oMo15670v.mo3114c0((InterfaceC1000i) it.next())) {
                                        typequalifiers3 = typeQualifiers3.NOT_NULL;
                                        break;
                                    }
                                }
                            } else {
                                it = arrayList.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        typequalifiers3 = typeQualifiers3.NULLABLE;
                                        break;
                                    }
                                    if (!interfaceC1006oMo15670v.mo3114c0((InterfaceC1000i) it.next())) {
                                        typequalifiers3 = typeQualifiers3.NOT_NULL;
                                        break;
                                    }
                                }
                            }
                            if (arrayList != listMo3140u) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            nullabilityQualifierWithMigrationStatus = new NullabilityQualifierWithMigrationStatus(typequalifiers3, z9);
                            break;
                        }
                    }
                    break;
                    break;
                }
            }
        }
        return nullabilityQualifierWithMigrationStatus;
    }

    /* JADX INFO: renamed from: l */
    public abstract Iterable<TAnnotation> mo15660l();

    /* JADX INFO: renamed from: m */
    public abstract AnnotationQualifierApplicabilityType mo15661m();

    /* JADX INFO: renamed from: n */
    public abstract JavaTypeQualifiersByElementType mo15662n();

    /* JADX INFO: renamed from: o */
    public abstract boolean mo15663o();

    /* JADX INFO: renamed from: p */
    public abstract boolean mo15664p();

    /* JADX INFO: renamed from: q */
    public abstract InterfaceC1000i mo15665q(InterfaceC1000i interfaceC1000i);

    /* JADX INFO: renamed from: r */
    public boolean m15666r() {
        return false;
    }

    /* JADX INFO: renamed from: s */
    public abstract FqNameUnsafe mo15667s(InterfaceC1000i interfaceC1000i);

    /* JADX INFO: renamed from: t */
    public final typeQualifiers3 m15668t(InterfaceC1000i interfaceC1000i) {
        InterfaceC1006o interfaceC1006oMo15670v = mo15670v();
        if (interfaceC1006oMo15670v.mo3123k0(interfaceC1006oMo15670v.mo3130o(interfaceC1000i))) {
            return typeQualifiers3.NULLABLE;
        }
        if (interfaceC1006oMo15670v.mo3123k0(interfaceC1006oMo15670v.mo3089D(interfaceC1000i))) {
            return null;
        }
        return typeQualifiers3.NOT_NULL;
    }

    /* JADX INFO: renamed from: u */
    public abstract boolean mo15669u();

    /* JADX INFO: renamed from: v */
    public abstract InterfaceC1006o mo15670v();

    /* JADX INFO: renamed from: w */
    public abstract boolean mo15671w(InterfaceC1000i interfaceC1000i);

    /* JADX INFO: renamed from: x */
    public abstract boolean mo15672x();

    /* JADX INFO: renamed from: y */
    public abstract boolean mo15673y(InterfaceC1000i interfaceC1000i, InterfaceC1000i interfaceC1000i2);

    /* JADX INFO: renamed from: z */
    public abstract boolean mo15674z(InterfaceC1005n interfaceC1005n);
}
