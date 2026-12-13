package p269a8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p049E8.EnumC0522t;
import p049E8.InterfaceC0511i;
import p049E8.InterfaceC0514l;
import p049E8.InterfaceC0515m;
import p049E8.InterfaceC0516n;
import p049E8.InterfaceC0517o;
import p088I7.JavaToKotlinClassMap;
import p188S7.AbstractAnnotationTypeQualifierResolver;
import p188S7.AnnotationQualifierApplicabilityType;
import p188S7.AnnotationQualifiersFqNames2;
import p188S7.JavaTypeQualifiersByElementType;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Arrays;
import p334f7._Collections;
import p368i8.FqNameUnsafe;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a8.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractSignatureParts.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractSignatureParts<TAnnotation> {

    /* JADX INFO: renamed from: a8.a$a */
    /* JADX INFO: compiled from: AbstractSignatureParts.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0511i f12934a;

        /* JADX INFO: renamed from: b */
        public final JavaTypeQualifiersByElementType f12935b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC0516n f12936c;

        public a(InterfaceC0511i interfaceC0511i, JavaTypeQualifiersByElementType javaTypeQualifiersByElementType, InterfaceC0516n interfaceC0516n) {
            this.f12934a = interfaceC0511i;
            this.f12935b = javaTypeQualifiersByElementType;
            this.f12936c = interfaceC0516n;
        }

        /* JADX INFO: renamed from: a */
        public final JavaTypeQualifiersByElementType m14440a() {
            return this.f12935b;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC0511i m14441b() {
            return this.f12934a;
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC0516n m14442c() {
            return this.f12936c;
        }
    }

    /* JADX INFO: renamed from: a8.a$b */
    /* JADX INFO: compiled from: AbstractSignatureParts.kt */
    public static final class b extends Lambda implements Function1<Integer, typeQualifiers> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ predefinedEnhancementInfo4 f12937e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ typeQualifiers[] f12938i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(predefinedEnhancementInfo4 predefinedenhancementinfo4, typeQualifiers[] typequalifiersArr) {
            super(1);
            this.f12937e = predefinedenhancementinfo4;
            this.f12938i = typequalifiersArr;
        }

        /* JADX INFO: renamed from: a */
        public final typeQualifiers m14443a(int i10) {
            Map<Integer, typeQualifiers> mapM14534a;
            typeQualifiers typequalifiers;
            predefinedEnhancementInfo4 predefinedenhancementinfo4 = this.f12937e;
            if (predefinedenhancementinfo4 != null && (mapM14534a = predefinedenhancementinfo4.m14534a()) != null && (typequalifiers = mapM14534a.get(Integer.valueOf(i10))) != null) {
                return typequalifiers;
            }
            typeQualifiers[] typequalifiersArr = this.f12938i;
            return (i10 < 0 || i10 > _Arrays.m28476M(typequalifiersArr)) ? typeQualifiers.f12951e.m14463a() : typequalifiersArr[i10];
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ typeQualifiers invoke(Integer num) {
            return m14443a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: a8.a$c */
    /* JADX INFO: compiled from: AbstractSignatureParts.kt */
    public static final class c extends Lambda implements Function1<TAnnotation, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractSignatureParts<TAnnotation> f12939e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ a f12940i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractSignatureParts<TAnnotation> abstractSignatureParts, a aVar) {
            super(1);
            this.f12939e = abstractSignatureParts;
            this.f12940i = aVar;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(TAnnotation extractNullability) {
            Intrinsics3.m34267g(extractNullability, "$this$extractNullability");
            return Boolean.valueOf(this.f12939e.mo14421h(extractNullability, this.f12940i.m14441b()));
        }
    }

    /* JADX INFO: renamed from: a8.a$d */
    /* JADX INFO: compiled from: AbstractSignatureParts.kt */
    public static final class d extends Lambda implements Function1<a, Iterable<? extends a>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractSignatureParts<TAnnotation> f12941e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC0517o f12942i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractSignatureParts<TAnnotation> abstractSignatureParts, InterfaceC0517o interfaceC0517o) {
            super(1);
            this.f12941e = abstractSignatureParts;
            this.f12942i = interfaceC0517o;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterable<a> invoke(a it) {
            InterfaceC0511i interfaceC0511iM14441b;
            InterfaceC0515m interfaceC0515mMo947p0;
            List<InterfaceC0516n> listMo927a0;
            a aVar;
            InterfaceC0511i interfaceC0511iM14441b2;
            Intrinsics3.m34267g(it, "it");
            if ((this.f12941e.mo14434u() && (interfaceC0511iM14441b2 = it.m14441b()) != null && this.f12942i.mo936j0(interfaceC0511iM14441b2)) || (interfaceC0511iM14441b = it.m14441b()) == null || (interfaceC0515mMo947p0 = this.f12942i.mo947p0(interfaceC0511iM14441b)) == null || (listMo927a0 = this.f12942i.mo927a0(interfaceC0515mMo947p0)) == null) {
                return null;
            }
            List<InterfaceC0514l> listMo921S = this.f12942i.mo921S(it.m14441b());
            InterfaceC0517o interfaceC0517o = this.f12942i;
            AbstractSignatureParts<TAnnotation> abstractSignatureParts = this.f12941e;
            Iterator<T> it2 = listMo927a0.iterator();
            Iterator<T> it3 = listMo921S.iterator();
            ArrayList arrayList = new ArrayList(Math.min(Iterables2.m28635x(listMo927a0, 10), Iterables2.m28635x(listMo921S, 10)));
            while (it2.hasNext() && it3.hasNext()) {
                Object next = it2.next();
                InterfaceC0514l interfaceC0514l = (InterfaceC0514l) it3.next();
                InterfaceC0516n interfaceC0516n = (InterfaceC0516n) next;
                if (interfaceC0517o.mo923W(interfaceC0514l)) {
                    aVar = new a(null, it.m14440a(), interfaceC0516n);
                } else {
                    InterfaceC0511i interfaceC0511iMo898A = interfaceC0517o.mo898A(interfaceC0514l);
                    aVar = new a(interfaceC0511iMo898A, abstractSignatureParts.m14416c(interfaceC0511iMo898A, it.m14440a()), interfaceC0516n);
                }
                arrayList.add(aVar);
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: A */
    public boolean mo14412A(InterfaceC0511i interfaceC0511i) {
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        return false;
    }

    /* JADX INFO: renamed from: B */
    public final NullabilityQualifierWithMigrationStatus m14413B(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus2) {
        if (nullabilityQualifierWithMigrationStatus == null) {
            return nullabilityQualifierWithMigrationStatus2;
        }
        if (nullabilityQualifierWithMigrationStatus2 == null) {
            return nullabilityQualifierWithMigrationStatus;
        }
        if (nullabilityQualifierWithMigrationStatus.m14470d() && !nullabilityQualifierWithMigrationStatus2.m14470d()) {
            return nullabilityQualifierWithMigrationStatus2;
        }
        if (nullabilityQualifierWithMigrationStatus.m14470d() || !nullabilityQualifierWithMigrationStatus2.m14470d()) {
            return (nullabilityQualifierWithMigrationStatus.m14469c().compareTo(nullabilityQualifierWithMigrationStatus2.m14469c()) >= 0 && nullabilityQualifierWithMigrationStatus.m14469c().compareTo(nullabilityQualifierWithMigrationStatus2.m14469c()) > 0) ? nullabilityQualifierWithMigrationStatus : nullabilityQualifierWithMigrationStatus2;
        }
        return nullabilityQualifierWithMigrationStatus;
    }

    /* JADX INFO: renamed from: C */
    public final List<a> m14414C(InterfaceC0511i interfaceC0511i) {
        return m14419f(new a(interfaceC0511i, m14416c(interfaceC0511i, mo14427n()), null), new d(this, mo14435v()));
    }

    /* JADX INFO: renamed from: b */
    public final Function1<Integer, typeQualifiers> m14415b(InterfaceC0511i interfaceC0511i, Iterable<? extends InterfaceC0511i> overrides, predefinedEnhancementInfo4 predefinedenhancementinfo4, boolean z9) {
        int size;
        InterfaceC0511i interfaceC0511iM14441b;
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        Intrinsics3.m34267g(overrides, "overrides");
        List<a> listM14414C = m14414C(interfaceC0511i);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(overrides, 10));
        Iterator<? extends InterfaceC0511i> it = overrides.iterator();
        while (it.hasNext()) {
            arrayList.add(m14414C(it.next()));
        }
        if (m14431r()) {
            size = 1;
        } else {
            if (mo14437x() && (!(overrides instanceof Collection) || !((Collection) overrides).isEmpty())) {
                Iterator<? extends InterfaceC0511i> it2 = overrides.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!mo14438y(interfaceC0511i, it2.next())) {
                            size = 1;
                        }
                    }
                }
            }
            size = listM14414C.size();
        }
        typeQualifiers[] typequalifiersArr = new typeQualifiers[size];
        int i10 = 0;
        while (i10 < size) {
            typeQualifiers typequalifiersM14418e = m14418e(listM14414C.get(i10));
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                a aVar = (a) _Collections.m28217o0((List) it3.next(), i10);
                typeQualifiers typequalifiersM14417d = (aVar == null || (interfaceC0511iM14441b = aVar.m14441b()) == null) ? null : m14417d(interfaceC0511iM14441b);
                if (typequalifiersM14417d != null) {
                    arrayList2.add(typequalifiersM14417d);
                }
            }
            typequalifiersArr[i10] = typeEnhancementUtils.m14544a(typequalifiersM14418e, arrayList2, i10 == 0 && mo14437x(), i10 == 0 && mo14428o(), z9);
            i10++;
        }
        return new b(predefinedenhancementinfo4, typequalifiersArr);
    }

    /* JADX INFO: renamed from: c */
    public final JavaTypeQualifiersByElementType m14416c(InterfaceC0511i interfaceC0511i, JavaTypeQualifiersByElementType javaTypeQualifiersByElementType) {
        return mo14422i().m10916c(javaTypeQualifiersByElementType, mo14423j(interfaceC0511i));
    }

    /* JADX INFO: renamed from: d */
    public final typeQualifiers m14417d(InterfaceC0511i interfaceC0511i) {
        typeQualifiers3 typequalifiers3M14433t;
        typeQualifiers3 typequalifiers3M14433t2 = m14433t(interfaceC0511i);
        typeQualifiers2 typequalifiers2 = null;
        if (typequalifiers3M14433t2 == null) {
            InterfaceC0511i interfaceC0511iMo14430q = mo14430q(interfaceC0511i);
            typequalifiers3M14433t = interfaceC0511iMo14430q != null ? m14433t(interfaceC0511iMo14430q) : null;
        } else {
            typequalifiers3M14433t = typequalifiers3M14433t2;
        }
        InterfaceC0517o interfaceC0517oMo14435v = mo14435v();
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f5450a;
        if (javaToKotlinClassMap.m6388l(mo14432s(interfaceC0517oMo14435v.mo911I(interfaceC0511i)))) {
            typequalifiers2 = typeQualifiers2.READ_ONLY;
        } else if (javaToKotlinClassMap.m6387k(mo14432s(interfaceC0517oMo14435v.mo933h(interfaceC0511i)))) {
            typequalifiers2 = typeQualifiers2.MUTABLE;
        }
        return new typeQualifiers(typequalifiers3M14433t, typequalifiers2, mo14435v().mo930e0(interfaceC0511i) || mo14412A(interfaceC0511i), typequalifiers3M14433t != typequalifiers3M14433t2);
    }

    /* JADX INFO: renamed from: e */
    public final typeQualifiers m14418e(a aVar) {
        Iterable<? extends TAnnotation> iterableM28624m;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM10988d;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM14424k;
        InterfaceC0511i interfaceC0511iM14441b;
        InterfaceC0515m interfaceC0515mMo947p0;
        if (aVar.m14441b() == null) {
            InterfaceC0517o interfaceC0517oMo14435v = mo14435v();
            InterfaceC0516n interfaceC0516nM14442c = aVar.m14442c();
            if ((interfaceC0516nM14442c != null ? interfaceC0517oMo14435v.mo960w0(interfaceC0516nM14442c) : null) == EnumC0522t.IN) {
                return typeQualifiers.f12951e.m14463a();
            }
        }
        boolean z9 = false;
        boolean z10 = aVar.m14442c() == null;
        InterfaceC0511i interfaceC0511iM14441b2 = aVar.m14441b();
        if (interfaceC0511iM14441b2 == null || (iterableM28624m = mo14423j(interfaceC0511iM14441b2)) == null) {
            iterableM28624m = Collections4.m28624m();
        }
        InterfaceC0517o interfaceC0517oMo14435v2 = mo14435v();
        InterfaceC0511i interfaceC0511iM14441b3 = aVar.m14441b();
        InterfaceC0516n interfaceC0516nMo963y0 = (interfaceC0511iM14441b3 == null || (interfaceC0515mMo947p0 = interfaceC0517oMo14435v2.mo947p0(interfaceC0511iM14441b3)) == null) ? null : interfaceC0517oMo14435v2.mo963y0(interfaceC0515mMo947p0);
        boolean z11 = mo14426m() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
        if (z10) {
            if (z11 || !mo14429p() || (interfaceC0511iM14441b = aVar.m14441b()) == null || !mo14436w(interfaceC0511iM14441b)) {
                iterableM28624m = _Collections.m28172F0(mo14425l(), iterableM28624m);
            } else {
                Iterable<TAnnotation> iterableMo14425l = mo14425l();
                ArrayList arrayList = new ArrayList();
                for (TAnnotation tannotation : iterableMo14425l) {
                    if (!mo14422i().m10926m(tannotation)) {
                        arrayList.add(tannotation);
                    }
                }
                iterableM28624m = _Collections.m28174H0(arrayList, iterableM28624m);
            }
        }
        typeQualifiers2 typequalifiers2M10918e = mo14422i().m10918e(iterableM28624m);
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM10919f = mo14422i().m10919f(iterableM28624m, new c(this, aVar));
        if (nullabilityQualifierWithMigrationStatusM10919f != null) {
            typeQualifiers3 typequalifiers3M14469c = nullabilityQualifierWithMigrationStatusM10919f.m14469c();
            if (nullabilityQualifierWithMigrationStatusM10919f.m14469c() == typeQualifiers3.NOT_NULL && interfaceC0516nMo963y0 != null) {
                z9 = true;
            }
            return new typeQualifiers(typequalifiers3M14469c, typequalifiers2M10918e, z9, nullabilityQualifierWithMigrationStatusM10919f.m14470d());
        }
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityTypeMo14426m = (z10 || z11) ? mo14426m() : AnnotationQualifierApplicabilityType.TYPE_USE;
        JavaTypeQualifiersByElementType javaTypeQualifiersByElementTypeM14440a = aVar.m14440a();
        AnnotationQualifiersFqNames2 annotationQualifiersFqNames2M11024a = javaTypeQualifiersByElementTypeM14440a != null ? javaTypeQualifiersByElementTypeM14440a.m11024a(annotationQualifierApplicabilityTypeMo14426m) : null;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM14424k2 = interfaceC0516nMo963y0 != null ? m14424k(interfaceC0516nMo963y0) : null;
        if (nullabilityQualifierWithMigrationStatusM14424k2 == null || (nullabilityQualifierWithMigrationStatusM10988d = NullabilityQualifierWithMigrationStatus.m14467b(nullabilityQualifierWithMigrationStatusM14424k2, typeQualifiers3.NOT_NULL, false, 2, null)) == null) {
            nullabilityQualifierWithMigrationStatusM10988d = annotationQualifiersFqNames2M11024a != null ? annotationQualifiersFqNames2M11024a.m10988d() : null;
        }
        boolean z12 = (nullabilityQualifierWithMigrationStatusM14424k2 != null ? nullabilityQualifierWithMigrationStatusM14424k2.m14469c() : null) == typeQualifiers3.NOT_NULL || !(interfaceC0516nMo963y0 == null || annotationQualifiersFqNames2M11024a == null || !annotationQualifiersFqNames2M11024a.m10987c());
        InterfaceC0516n interfaceC0516nM14442c2 = aVar.m14442c();
        if (interfaceC0516nM14442c2 == null || (nullabilityQualifierWithMigrationStatusM14424k = m14424k(interfaceC0516nM14442c2)) == null) {
            nullabilityQualifierWithMigrationStatusM14424k = null;
        } else if (nullabilityQualifierWithMigrationStatusM14424k.m14469c() == typeQualifiers3.NULLABLE) {
            nullabilityQualifierWithMigrationStatusM14424k = NullabilityQualifierWithMigrationStatus.m14467b(nullabilityQualifierWithMigrationStatusM14424k, typeQualifiers3.FORCE_FLEXIBILITY, false, 2, null);
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM14413B = m14413B(nullabilityQualifierWithMigrationStatusM14424k, nullabilityQualifierWithMigrationStatusM10988d);
        typeQualifiers3 typequalifiers3M14469c2 = nullabilityQualifierWithMigrationStatusM14413B != null ? nullabilityQualifierWithMigrationStatusM14413B.m14469c() : null;
        if (nullabilityQualifierWithMigrationStatusM14413B != null && nullabilityQualifierWithMigrationStatusM14413B.m14470d()) {
            z9 = true;
        }
        return new typeQualifiers(typequalifiers3M14469c2, typequalifiers2M10918e, z12, z9);
    }

    /* JADX INFO: renamed from: f */
    public final <T> List<T> m14419f(T t10, Function1<? super T, ? extends Iterable<? extends T>> function1) {
        ArrayList arrayList = new ArrayList(1);
        m14420g(t10, arrayList, function1);
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final <T> void m14420g(T t10, List<T> list, Function1<? super T, ? extends Iterable<? extends T>> function1) {
        list.add(t10);
        Iterable<? extends T> iterableInvoke = function1.invoke(t10);
        if (iterableInvoke != null) {
            Iterator<? extends T> it = iterableInvoke.iterator();
            while (it.hasNext()) {
                m14420g(it.next(), list, function1);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract boolean mo14421h(TAnnotation tannotation, InterfaceC0511i interfaceC0511i);

    /* JADX INFO: renamed from: i */
    public abstract AbstractAnnotationTypeQualifierResolver<TAnnotation> mo14422i();

    /* JADX INFO: renamed from: j */
    public abstract Iterable<TAnnotation> mo14423j(InterfaceC0511i interfaceC0511i);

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
    public final NullabilityQualifierWithMigrationStatus m14424k(InterfaceC0516n interfaceC0516n) {
        List<InterfaceC0511i> arrayList;
        Iterator<T> it;
        typeQualifiers3 typequalifiers3;
        boolean z9;
        Iterator<T> it2;
        Iterator<T> it3;
        InterfaceC0511i interfaceC0511iMo14430q;
        InterfaceC0517o interfaceC0517oMo14435v = mo14435v();
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = null;
        if (!mo14439z(interfaceC0516n)) {
            return null;
        }
        List<InterfaceC0511i> listMo961x = interfaceC0517oMo14435v.mo961x(interfaceC0516n);
        boolean z10 = listMo961x instanceof Collection;
        if (!z10 || !listMo961x.isEmpty()) {
            Iterator<T> it4 = listMo961x.iterator();
            while (it4.hasNext()) {
                if (!interfaceC0517oMo14435v.mo899A0((InterfaceC0511i) it4.next())) {
                    if (!z10 || !listMo961x.isEmpty()) {
                        Iterator<T> it5 = listMo961x.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                if (z10 && listMo961x.isEmpty()) {
                                    break;
                                }
                                it2 = listMo961x.iterator();
                                while (it2.hasNext()) {
                                    if (mo14430q((InterfaceC0511i) it2.next()) != null) {
                                        arrayList = new ArrayList<>();
                                        it3 = listMo961x.iterator();
                                        while (it3.hasNext()) {
                                            interfaceC0511iMo14430q = mo14430q((InterfaceC0511i) it3.next());
                                            if (interfaceC0511iMo14430q != null) {
                                                arrayList.add(interfaceC0511iMo14430q);
                                            }
                                        }
                                    }
                                }
                                break;
                            }
                            if (m14433t((InterfaceC0511i) it5.next()) != null) {
                                arrayList = listMo961x;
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
                                if (!interfaceC0517oMo14435v.mo905E0((InterfaceC0511i) it.next())) {
                                    typequalifiers3 = typeQualifiers3.NOT_NULL;
                                    break;
                                }
                            }
                            if (arrayList != listMo961x) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            nullabilityQualifierWithMigrationStatus = new NullabilityQualifierWithMigrationStatus(typequalifiers3, z9);
                            break;
                        }
                    }
                    if (z10) {
                        it2 = listMo961x.iterator();
                        while (it2.hasNext()) {
                            if (mo14430q((InterfaceC0511i) it2.next()) != null) {
                                arrayList = new ArrayList<>();
                                it3 = listMo961x.iterator();
                                while (it3.hasNext()) {
                                    interfaceC0511iMo14430q = mo14430q((InterfaceC0511i) it3.next());
                                    if (interfaceC0511iMo14430q != null) {
                                        arrayList.add(interfaceC0511iMo14430q);
                                    }
                                }
                                if (!(arrayList instanceof Collection)) {
                                    it = arrayList.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            typequalifiers3 = typeQualifiers3.NULLABLE;
                                            break;
                                        }
                                        if (!interfaceC0517oMo14435v.mo905E0((InterfaceC0511i) it.next())) {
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
                                        if (!interfaceC0517oMo14435v.mo905E0((InterfaceC0511i) it.next())) {
                                            typequalifiers3 = typeQualifiers3.NOT_NULL;
                                            break;
                                        }
                                    }
                                }
                                if (arrayList != listMo961x) {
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
                    it2 = listMo961x.iterator();
                    while (it2.hasNext()) {
                        if (mo14430q((InterfaceC0511i) it2.next()) != null) {
                            arrayList = new ArrayList<>();
                            it3 = listMo961x.iterator();
                            while (it3.hasNext()) {
                                interfaceC0511iMo14430q = mo14430q((InterfaceC0511i) it3.next());
                                if (interfaceC0511iMo14430q != null) {
                                    arrayList.add(interfaceC0511iMo14430q);
                                }
                            }
                            if (!(arrayList instanceof Collection)) {
                                it = arrayList.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        typequalifiers3 = typeQualifiers3.NULLABLE;
                                        break;
                                    }
                                    if (!interfaceC0517oMo14435v.mo905E0((InterfaceC0511i) it.next())) {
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
                                    if (!interfaceC0517oMo14435v.mo905E0((InterfaceC0511i) it.next())) {
                                        typequalifiers3 = typeQualifiers3.NOT_NULL;
                                        break;
                                    }
                                }
                            }
                            if (arrayList != listMo961x) {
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
    public abstract Iterable<TAnnotation> mo14425l();

    /* JADX INFO: renamed from: m */
    public abstract AnnotationQualifierApplicabilityType mo14426m();

    /* JADX INFO: renamed from: n */
    public abstract JavaTypeQualifiersByElementType mo14427n();

    /* JADX INFO: renamed from: o */
    public abstract boolean mo14428o();

    /* JADX INFO: renamed from: p */
    public abstract boolean mo14429p();

    /* JADX INFO: renamed from: q */
    public abstract InterfaceC0511i mo14430q(InterfaceC0511i interfaceC0511i);

    /* JADX INFO: renamed from: r */
    public boolean m14431r() {
        return false;
    }

    /* JADX INFO: renamed from: s */
    public abstract FqNameUnsafe mo14432s(InterfaceC0511i interfaceC0511i);

    /* JADX INFO: renamed from: t */
    public final typeQualifiers3 m14433t(InterfaceC0511i interfaceC0511i) {
        InterfaceC0517o interfaceC0517oMo14435v = mo14435v();
        if (interfaceC0517oMo14435v.mo942n(interfaceC0517oMo14435v.mo911I(interfaceC0511i))) {
            return typeQualifiers3.NULLABLE;
        }
        if (interfaceC0517oMo14435v.mo942n(interfaceC0517oMo14435v.mo933h(interfaceC0511i))) {
            return null;
        }
        return typeQualifiers3.NOT_NULL;
    }

    /* JADX INFO: renamed from: u */
    public abstract boolean mo14434u();

    /* JADX INFO: renamed from: v */
    public abstract InterfaceC0517o mo14435v();

    /* JADX INFO: renamed from: w */
    public abstract boolean mo14436w(InterfaceC0511i interfaceC0511i);

    /* JADX INFO: renamed from: x */
    public abstract boolean mo14437x();

    /* JADX INFO: renamed from: y */
    public abstract boolean mo14438y(InterfaceC0511i interfaceC0511i, InterfaceC0511i interfaceC0511i2);

    /* JADX INFO: renamed from: z */
    public abstract boolean mo14439z(InterfaceC0516n interfaceC0516n);
}
