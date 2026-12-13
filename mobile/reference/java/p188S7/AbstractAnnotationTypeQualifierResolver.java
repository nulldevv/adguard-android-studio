package p188S7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p068G7.StandardNames;
import p269a8.NullabilityQualifierWithMigrationStatus;
import p269a8.typeQualifiers2;
import p323e7.Tuples;
import p334f7._Arrays;
import p334f7._Collections;
import p334f7._Sets;
import p368i8.FqName;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S7.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractAnnotationTypeQualifierResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractAnnotationTypeQualifierResolver<TAnnotation> {

    /* JADX INFO: renamed from: c */
    public static final a f9476c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final Map<String, AnnotationQualifierApplicabilityType> f9477d;

    /* JADX INFO: renamed from: a */
    public final JavaTypeEnhancementState f9478a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap<Object, TAnnotation> f9479b;

    /* JADX INFO: renamed from: S7.a$a */
    /* JADX INFO: compiled from: AbstractAnnotationTypeQualifierResolver.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: S7.a$b */
    /* JADX INFO: compiled from: AbstractAnnotationTypeQualifierResolver.kt */
    public static final class b extends Lambda implements Function1<TAnnotation, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f9480e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(TAnnotation extractNullability) {
            Intrinsics3.m34267g(extractNullability, "$this$extractNullability");
            return Boolean.FALSE;
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType : AnnotationQualifierApplicabilityType.values()) {
            String javaTarget = annotationQualifierApplicabilityType.getJavaTarget();
            if (linkedHashMap.get(javaTarget) == null) {
                linkedHashMap.put(javaTarget, annotationQualifierApplicabilityType);
            }
        }
        f9477d = linkedHashMap;
    }

    public AbstractAnnotationTypeQualifierResolver(JavaTypeEnhancementState javaTypeEnhancementState) {
        Intrinsics3.m34267g(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f9478a = javaTypeEnhancementState;
        this.f9479b = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final Set<AnnotationQualifierApplicabilityType> m10914a(Set<? extends AnnotationQualifierApplicabilityType> set) {
        return set.contains(AnnotationQualifierApplicabilityType.TYPE_USE) ? _Sets.m28329l(_Sets.m28328k(_Arrays.m28475L0(AnnotationQualifierApplicabilityType.values()), AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS), set) : set;
    }

    /* JADX INFO: renamed from: b */
    public abstract Iterable<String> mo10915b(TAnnotation tannotation, boolean z9);

    /* JADX INFO: renamed from: c */
    public final JavaTypeQualifiersByElementType m10916c(JavaTypeQualifiersByElementType javaTypeQualifiersByElementType, Iterable<? extends TAnnotation> annotations) {
        EnumMap<AnnotationQualifierApplicabilityType, AnnotationQualifiersFqNames2> enumMapM11025b;
        Intrinsics3.m34267g(annotations, "annotations");
        if (this.f9478a.m11019b()) {
            return javaTypeQualifiersByElementType;
        }
        ArrayList<AnnotationQualifiersFqNames2> arrayList = new ArrayList();
        Iterator<? extends TAnnotation> it = annotations.iterator();
        while (it.hasNext()) {
            AnnotationQualifiersFqNames2 annotationQualifiersFqNames2M10917d = m10917d(it.next());
            if (annotationQualifiersFqNames2M10917d != null) {
                arrayList.add(annotationQualifiersFqNames2M10917d);
            }
        }
        if (arrayList.isEmpty()) {
            return javaTypeQualifiersByElementType;
        }
        EnumMap enumMap = (javaTypeQualifiersByElementType == null || (enumMapM11025b = javaTypeQualifiersByElementType.m11025b()) == null) ? new EnumMap(AnnotationQualifierApplicabilityType.class) : new EnumMap((EnumMap) enumMapM11025b);
        boolean z9 = false;
        for (AnnotationQualifiersFqNames2 annotationQualifiersFqNames2 : arrayList) {
            Iterator<AnnotationQualifierApplicabilityType> it2 = annotationQualifiersFqNames2.m10989e().iterator();
            while (it2.hasNext()) {
                enumMap.put(it2.next(), annotationQualifiersFqNames2);
                z9 = true;
            }
        }
        return !z9 ? javaTypeQualifiersByElementType : new JavaTypeQualifiersByElementType(enumMap);
    }

    /* JADX INFO: renamed from: d */
    public final AnnotationQualifiersFqNames2 m10917d(TAnnotation tannotation) {
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM10920g;
        AnnotationQualifiersFqNames2 annotationQualifiersFqNames2M10931r = m10931r(tannotation);
        if (annotationQualifiersFqNames2M10931r != null) {
            return annotationQualifiersFqNames2M10931r;
        }
        Tuples<TAnnotation, Set<AnnotationQualifierApplicabilityType>> tuplesM10933t = m10933t(tannotation);
        if (tuplesM10933t == null) {
            return null;
        }
        TAnnotation tannotationM27664a = tuplesM10933t.m27664a();
        Set<AnnotationQualifierApplicabilityType> setM27665b = tuplesM10933t.m27665b();
        ReportLevel reportLevelM10930q = m10930q(tannotation);
        if (reportLevelM10930q == null) {
            reportLevelM10930q = m10929p(tannotationM27664a);
        }
        if (reportLevelM10930q.isIgnore() || (nullabilityQualifierWithMigrationStatusM10920g = m10920g(tannotationM27664a, b.f9480e)) == null) {
            return null;
        }
        return new AnnotationQualifiersFqNames2(NullabilityQualifierWithMigrationStatus.m14467b(nullabilityQualifierWithMigrationStatusM10920g, null, reportLevelM10930q.isWarning(), 1, null), setM27665b, false, 4, null);
    }

    /* JADX INFO: renamed from: e */
    public final typeQualifiers2 m10918e(Iterable<? extends TAnnotation> annotations) {
        typeQualifiers2 typequalifiers2;
        Intrinsics3.m34267g(annotations, "annotations");
        Iterator<? extends TAnnotation> it = annotations.iterator();
        typeQualifiers2 typequalifiers3 = null;
        while (it.hasNext()) {
            FqName fqNameMo10922i = mo10922i(it.next());
            if (JvmAnnotationNames2.m10863p().contains(fqNameMo10922i)) {
                typequalifiers2 = typeQualifiers2.READ_ONLY;
            } else if (JvmAnnotationNames2.m10860m().contains(fqNameMo10922i)) {
                typequalifiers2 = typeQualifiers2.MUTABLE;
            } else {
                continue;
            }
            if (typequalifiers3 != null && typequalifiers3 != typequalifiers2) {
                return null;
            }
            typequalifiers3 = typequalifiers2;
        }
        return typequalifiers3;
    }

    /* JADX INFO: renamed from: f */
    public final NullabilityQualifierWithMigrationStatus m10919f(Iterable<? extends TAnnotation> annotations, Function1<? super TAnnotation, Boolean> forceWarning) {
        Intrinsics3.m34267g(annotations, "annotations");
        Intrinsics3.m34267g(forceWarning, "forceWarning");
        Iterator<? extends TAnnotation> it = annotations.iterator();
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = null;
        while (it.hasNext()) {
            NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM10920g = m10920g(it.next(), forceWarning);
            if (nullabilityQualifierWithMigrationStatus != null) {
                if (nullabilityQualifierWithMigrationStatusM10920g != null && !Intrinsics3.m34262b(nullabilityQualifierWithMigrationStatusM10920g, nullabilityQualifierWithMigrationStatus) && (!nullabilityQualifierWithMigrationStatusM10920g.m14470d() || nullabilityQualifierWithMigrationStatus.m14470d())) {
                    if (nullabilityQualifierWithMigrationStatusM10920g.m14470d() || !nullabilityQualifierWithMigrationStatus.m14470d()) {
                        return null;
                    }
                }
            }
            nullabilityQualifierWithMigrationStatus = nullabilityQualifierWithMigrationStatusM10920g;
        }
        return nullabilityQualifierWithMigrationStatus;
    }

    /* JADX INFO: renamed from: g */
    public final NullabilityQualifierWithMigrationStatus m10920g(TAnnotation tannotation, Function1<? super TAnnotation, Boolean> function1) {
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM10927n;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM10927n2 = m10927n(tannotation, function1.invoke(tannotation).booleanValue());
        if (nullabilityQualifierWithMigrationStatusM10927n2 != null) {
            return nullabilityQualifierWithMigrationStatusM10927n2;
        }
        TAnnotation tannotationM10932s = m10932s(tannotation);
        if (tannotationM10932s == null) {
            return null;
        }
        ReportLevel reportLevelM10929p = m10929p(tannotation);
        if (reportLevelM10929p.isIgnore() || (nullabilityQualifierWithMigrationStatusM10927n = m10927n(tannotationM10932s, function1.invoke(tannotationM10932s).booleanValue())) == null) {
            return null;
        }
        return NullabilityQualifierWithMigrationStatus.m14467b(nullabilityQualifierWithMigrationStatusM10927n, null, reportLevelM10929p.isWarning(), 1, null);
    }

    /* JADX INFO: renamed from: h */
    public final TAnnotation m10921h(TAnnotation tannotation, FqName fqName) {
        for (TAnnotation tannotation2 : mo10924k(tannotation)) {
            if (Intrinsics3.m34262b(mo10922i(tannotation2), fqName)) {
                return tannotation2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public abstract FqName mo10922i(TAnnotation tannotation);

    /* JADX INFO: renamed from: j */
    public abstract Object mo10923j(TAnnotation tannotation);

    /* JADX INFO: renamed from: k */
    public abstract Iterable<TAnnotation> mo10924k(TAnnotation tannotation);

    /* JADX INFO: renamed from: l */
    public final boolean m10925l(TAnnotation tannotation, FqName fqName) {
        Iterable<TAnnotation> iterableMo10924k = mo10924k(tannotation);
        if ((iterableMo10924k instanceof Collection) && ((Collection) iterableMo10924k).isEmpty()) {
            return false;
        }
        Iterator<TAnnotation> it = iterableMo10924k.iterator();
        while (it.hasNext()) {
            if (Intrinsics3.m34262b(mo10922i(it.next()), fqName)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m10926m(TAnnotation annotation) {
        Intrinsics3.m34267g(annotation, "annotation");
        TAnnotation tannotationM10921h = m10921h(annotation, StandardNames.a.f2768H);
        if (tannotationM10921h == null) {
            return false;
        }
        Iterable<String> iterableMo10915b = mo10915b(tannotationM10921h, false);
        if ((iterableMo10915b instanceof Collection) && ((Collection) iterableMo10915b).isEmpty()) {
            return false;
        }
        Iterator<String> it = iterableMo10915b.iterator();
        while (it.hasNext()) {
            if (Intrinsics3.m34262b(it.next(), "TYPE")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        if (r6.equals("ALWAYS") != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a3, code lost:
    
        if (r6.equals("NEVER") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ac, code lost:
    
        if (r6.equals("MAYBE") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00af, code lost:
    
        r6 = p269a8.typeQualifiers3.NULLABLE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p269a8.NullabilityQualifierWithMigrationStatus m10927n(TAnnotation r6, boolean r7) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p188S7.AbstractAnnotationTypeQualifierResolver.m10927n(java.lang.Object, boolean):a8.i");
    }

    /* JADX INFO: renamed from: o */
    public final ReportLevel m10928o(TAnnotation tannotation) {
        FqName fqNameMo10922i = mo10922i(tannotation);
        return (fqNameMo10922i == null || !AnnotationQualifiersFqNames.m10937c().containsKey(fqNameMo10922i)) ? m10929p(tannotation) : this.f9478a.m11020c().invoke(fqNameMo10922i);
    }

    /* JADX INFO: renamed from: p */
    public final ReportLevel m10929p(TAnnotation tannotation) {
        ReportLevel reportLevelM10930q = m10930q(tannotation);
        return reportLevelM10930q != null ? reportLevelM10930q : this.f9478a.m11021d().m11026a();
    }

    /* JADX INFO: renamed from: q */
    public final ReportLevel m10930q(TAnnotation tannotation) {
        Iterable<String> iterableMo10915b;
        String str;
        ReportLevel reportLevel = this.f9478a.m11021d().m11028c().get(mo10922i(tannotation));
        if (reportLevel != null) {
            return reportLevel;
        }
        TAnnotation tannotationM10921h = m10921h(tannotation, AnnotationQualifiersFqNames.m10938d());
        if (tannotationM10921h == null || (iterableMo10915b = mo10915b(tannotationM10921h, false)) == null || (str = (String) _Collections.m28215m0(iterableMo10915b)) == null) {
            return null;
        }
        ReportLevel reportLevelM11027b = this.f9478a.m11021d().m11027b();
        if (reportLevelM11027b != null) {
            return reportLevelM11027b;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return ReportLevel.IGNORE;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return ReportLevel.STRICT;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return ReportLevel.WARN;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final AnnotationQualifiersFqNames2 m10931r(TAnnotation tannotation) {
        AnnotationQualifiersFqNames2 annotationQualifiersFqNames2;
        if (this.f9478a.m11019b() || (annotationQualifiersFqNames2 = AnnotationQualifiersFqNames.m10935a().get(mo10922i(tannotation))) == null) {
            return null;
        }
        ReportLevel reportLevelM10928o = m10928o(tannotation);
        if (reportLevelM10928o == ReportLevel.IGNORE) {
            reportLevelM10928o = null;
        }
        if (reportLevelM10928o == null) {
            return null;
        }
        return AnnotationQualifiersFqNames2.m10985b(annotationQualifiersFqNames2, NullabilityQualifierWithMigrationStatus.m14467b(annotationQualifiersFqNames2.m10988d(), null, reportLevelM10928o.isWarning(), 1, null), null, false, 6, null);
    }

    /* JADX INFO: renamed from: s */
    public final TAnnotation m10932s(TAnnotation annotation) {
        TAnnotation tannotationM10932s;
        Intrinsics3.m34267g(annotation, "annotation");
        if (this.f9478a.m11021d().m11029d()) {
            return null;
        }
        if (_Collections.m28197b0(AnnotationQualifiersFqNames.m10936b(), mo10922i(annotation)) || m10925l(annotation, AnnotationQualifiersFqNames.m10940f())) {
            return annotation;
        }
        if (!m10925l(annotation, AnnotationQualifiersFqNames.m10941g())) {
            return null;
        }
        ConcurrentHashMap<Object, TAnnotation> concurrentHashMap = this.f9479b;
        Object objMo10923j = mo10923j(annotation);
        TAnnotation tannotation = concurrentHashMap.get(objMo10923j);
        if (tannotation != null) {
            return tannotation;
        }
        Iterator<TAnnotation> it = mo10924k(annotation).iterator();
        do {
            if (!it.hasNext()) {
                tannotationM10932s = null;
                break;
            }
            tannotationM10932s = m10932s(it.next());
        } while (tannotationM10932s == null);
        if (tannotationM10932s == null) {
            return null;
        }
        TAnnotation tannotationPutIfAbsent = concurrentHashMap.putIfAbsent(objMo10923j, tannotationM10932s);
        return tannotationPutIfAbsent == null ? tannotationM10932s : tannotationPutIfAbsent;
    }

    /* JADX INFO: renamed from: t */
    public final Tuples<TAnnotation, Set<AnnotationQualifierApplicabilityType>> m10933t(TAnnotation tannotation) {
        TAnnotation tannotationM10921h;
        TAnnotation next;
        if (this.f9478a.m11021d().m11029d() || (tannotationM10921h = m10921h(tannotation, AnnotationQualifiersFqNames.m10939e())) == null) {
            return null;
        }
        Iterator<TAnnotation> it = mo10924k(tannotation).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (m10932s(next) == null);
        if (next == null) {
            return null;
        }
        Iterable<String> iterableMo10915b = mo10915b(tannotationM10921h, true);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<String> it2 = iterableMo10915b.iterator();
        while (it2.hasNext()) {
            AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = f9477d.get(it2.next());
            if (annotationQualifierApplicabilityType != null) {
                linkedHashSet.add(annotationQualifierApplicabilityType);
            }
        }
        return new Tuples<>(next, m10914a(linkedHashSet));
    }
}
