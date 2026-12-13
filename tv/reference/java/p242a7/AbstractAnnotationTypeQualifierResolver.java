package p242a7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p133O6.StandardNames;
import p337i7.NullabilityQualifierWithMigrationStatus;
import p337i7.typeQualifiers2;
import p376m6.Tuples;
import p386n6._Arrays;
import p386n6._Collections;
import p386n6._Sets;
import p417q7.FqName;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a7.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractAnnotationTypeQualifierResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractAnnotationTypeQualifierResolver<TAnnotation> {

    /* JADX INFO: renamed from: c */
    public static final a f7040c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final Map<String, AnnotationQualifierApplicabilityType> f7041d;

    /* JADX INFO: renamed from: a */
    public final JavaTypeEnhancementState f7042a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap<Object, TAnnotation> f7043b;

    /* JADX INFO: renamed from: a7.a$a */
    /* JADX INFO: compiled from: AbstractAnnotationTypeQualifierResolver.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: a7.a$b */
    /* JADX INFO: compiled from: AbstractAnnotationTypeQualifierResolver.kt */
    public static final class b extends Lambda implements Function1<TAnnotation, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f7044e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(TAnnotation extractNullability) {
            Intrinsics.m19859f(extractNullability, "$this$extractNullability");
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
        f7041d = linkedHashMap;
    }

    public AbstractAnnotationTypeQualifierResolver(JavaTypeEnhancementState javaTypeEnhancementState) {
        Intrinsics.m19859f(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f7042a = javaTypeEnhancementState;
        this.f7043b = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final Set<AnnotationQualifierApplicabilityType> m8785a(Set<? extends AnnotationQualifierApplicabilityType> set) {
        return set.contains(AnnotationQualifierApplicabilityType.TYPE_USE) ? _Sets.m22037l(_Sets.m22036k(_Arrays.m22171G0(AnnotationQualifierApplicabilityType.values()), AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS), set) : set;
    }

    /* JADX INFO: renamed from: b */
    public abstract Iterable<String> mo8786b(TAnnotation tannotation, boolean z9);

    /* JADX INFO: renamed from: c */
    public final JavaTypeQualifiersByElementType m8787c(JavaTypeQualifiersByElementType javaTypeQualifiersByElementType, Iterable<? extends TAnnotation> annotations) {
        EnumMap<AnnotationQualifierApplicabilityType, AnnotationQualifiersFqNames2> enumMapM8896b;
        Intrinsics.m19859f(annotations, "annotations");
        if (this.f7042a.m8890b()) {
            return javaTypeQualifiersByElementType;
        }
        ArrayList<AnnotationQualifiersFqNames2> arrayList = new ArrayList();
        Iterator<? extends TAnnotation> it = annotations.iterator();
        while (it.hasNext()) {
            AnnotationQualifiersFqNames2 annotationQualifiersFqNames2M8788d = m8788d(it.next());
            if (annotationQualifiersFqNames2M8788d != null) {
                arrayList.add(annotationQualifiersFqNames2M8788d);
            }
        }
        if (arrayList.isEmpty()) {
            return javaTypeQualifiersByElementType;
        }
        EnumMap enumMap = (javaTypeQualifiersByElementType == null || (enumMapM8896b = javaTypeQualifiersByElementType.m8896b()) == null) ? new EnumMap(AnnotationQualifierApplicabilityType.class) : new EnumMap((EnumMap) enumMapM8896b);
        boolean z9 = false;
        for (AnnotationQualifiersFqNames2 annotationQualifiersFqNames2 : arrayList) {
            Iterator<AnnotationQualifierApplicabilityType> it2 = annotationQualifiersFqNames2.m8860e().iterator();
            while (it2.hasNext()) {
                enumMap.put(it2.next(), annotationQualifiersFqNames2);
                z9 = true;
            }
        }
        return !z9 ? javaTypeQualifiersByElementType : new JavaTypeQualifiersByElementType(enumMap);
    }

    /* JADX INFO: renamed from: d */
    public final AnnotationQualifiersFqNames2 m8788d(TAnnotation tannotation) {
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM8791g;
        AnnotationQualifiersFqNames2 annotationQualifiersFqNames2M8802r = m8802r(tannotation);
        if (annotationQualifiersFqNames2M8802r != null) {
            return annotationQualifiersFqNames2M8802r;
        }
        Tuples<TAnnotation, Set<AnnotationQualifierApplicabilityType>> tuplesM8804t = m8804t(tannotation);
        if (tuplesM8804t == null) {
            return null;
        }
        TAnnotation tannotationM21608a = tuplesM8804t.m21608a();
        Set<AnnotationQualifierApplicabilityType> setM21609b = tuplesM8804t.m21609b();
        ReportLevel reportLevelM8801q = m8801q(tannotation);
        if (reportLevelM8801q == null) {
            reportLevelM8801q = m8800p(tannotationM21608a);
        }
        if (reportLevelM8801q.isIgnore() || (nullabilityQualifierWithMigrationStatusM8791g = m8791g(tannotationM21608a, b.f7044e)) == null) {
            return null;
        }
        return new AnnotationQualifiersFqNames2(NullabilityQualifierWithMigrationStatus.m15702b(nullabilityQualifierWithMigrationStatusM8791g, null, reportLevelM8801q.isWarning(), 1, null), setM21609b, false, 4, null);
    }

    /* JADX INFO: renamed from: e */
    public final typeQualifiers2 m8789e(Iterable<? extends TAnnotation> annotations) {
        typeQualifiers2 typequalifiers2;
        Intrinsics.m19859f(annotations, "annotations");
        Iterator<? extends TAnnotation> it = annotations.iterator();
        typeQualifiers2 typequalifiers3 = null;
        while (it.hasNext()) {
            FqName fqNameMo8793i = mo8793i(it.next());
            if (JvmAnnotationNames2.m8734p().contains(fqNameMo8793i)) {
                typequalifiers2 = typeQualifiers2.READ_ONLY;
            } else if (JvmAnnotationNames2.m8731m().contains(fqNameMo8793i)) {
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
    public final NullabilityQualifierWithMigrationStatus m8790f(Iterable<? extends TAnnotation> annotations, Function1<? super TAnnotation, Boolean> forceWarning) {
        Intrinsics.m19859f(annotations, "annotations");
        Intrinsics.m19859f(forceWarning, "forceWarning");
        Iterator<? extends TAnnotation> it = annotations.iterator();
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = null;
        while (it.hasNext()) {
            NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM8791g = m8791g(it.next(), forceWarning);
            if (nullabilityQualifierWithMigrationStatus != null) {
                if (nullabilityQualifierWithMigrationStatusM8791g != null && !Intrinsics.m19854a(nullabilityQualifierWithMigrationStatusM8791g, nullabilityQualifierWithMigrationStatus) && (!nullabilityQualifierWithMigrationStatusM8791g.m15705d() || nullabilityQualifierWithMigrationStatus.m15705d())) {
                    if (nullabilityQualifierWithMigrationStatusM8791g.m15705d() || !nullabilityQualifierWithMigrationStatus.m15705d()) {
                        return null;
                    }
                }
            }
            nullabilityQualifierWithMigrationStatus = nullabilityQualifierWithMigrationStatusM8791g;
        }
        return nullabilityQualifierWithMigrationStatus;
    }

    /* JADX INFO: renamed from: g */
    public final NullabilityQualifierWithMigrationStatus m8791g(TAnnotation tannotation, Function1<? super TAnnotation, Boolean> function1) {
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM8798n;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM8798n2 = m8798n(tannotation, function1.invoke(tannotation).booleanValue());
        if (nullabilityQualifierWithMigrationStatusM8798n2 != null) {
            return nullabilityQualifierWithMigrationStatusM8798n2;
        }
        TAnnotation tannotationM8803s = m8803s(tannotation);
        if (tannotationM8803s == null) {
            return null;
        }
        ReportLevel reportLevelM8800p = m8800p(tannotation);
        if (reportLevelM8800p.isIgnore() || (nullabilityQualifierWithMigrationStatusM8798n = m8798n(tannotationM8803s, function1.invoke(tannotationM8803s).booleanValue())) == null) {
            return null;
        }
        return NullabilityQualifierWithMigrationStatus.m15702b(nullabilityQualifierWithMigrationStatusM8798n, null, reportLevelM8800p.isWarning(), 1, null);
    }

    /* JADX INFO: renamed from: h */
    public final TAnnotation m8792h(TAnnotation tannotation, FqName fqName) {
        for (TAnnotation tannotation2 : mo8795k(tannotation)) {
            if (Intrinsics.m19854a(mo8793i(tannotation2), fqName)) {
                return tannotation2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public abstract FqName mo8793i(TAnnotation tannotation);

    /* JADX INFO: renamed from: j */
    public abstract Object mo8794j(TAnnotation tannotation);

    /* JADX INFO: renamed from: k */
    public abstract Iterable<TAnnotation> mo8795k(TAnnotation tannotation);

    /* JADX INFO: renamed from: l */
    public final boolean m8796l(TAnnotation tannotation, FqName fqName) {
        Iterable<TAnnotation> iterableMo8795k = mo8795k(tannotation);
        if ((iterableMo8795k instanceof Collection) && ((Collection) iterableMo8795k).isEmpty()) {
            return false;
        }
        Iterator<TAnnotation> it = iterableMo8795k.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m19854a(mo8793i(it.next()), fqName)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m8797m(TAnnotation annotation) {
        Intrinsics.m19859f(annotation, "annotation");
        TAnnotation tannotationM8792h = m8792h(annotation, StandardNames.a.f4102H);
        if (tannotationM8792h == null) {
            return false;
        }
        Iterable<String> iterableMo8786b = mo8786b(tannotationM8792h, false);
        if ((iterableMo8786b instanceof Collection) && ((Collection) iterableMo8786b).isEmpty()) {
            return false;
        }
        Iterator<String> it = iterableMo8786b.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m19854a(it.next(), "TYPE")) {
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
    
        r6 = p337i7.typeQualifiers3.NULLABLE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p337i7.NullabilityQualifierWithMigrationStatus m8798n(TAnnotation r6, boolean r7) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p242a7.AbstractAnnotationTypeQualifierResolver.m8798n(java.lang.Object, boolean):i7.i");
    }

    /* JADX INFO: renamed from: o */
    public final ReportLevel m8799o(TAnnotation tannotation) {
        FqName fqNameMo8793i = mo8793i(tannotation);
        return (fqNameMo8793i == null || !AnnotationQualifiersFqNames.m8808c().containsKey(fqNameMo8793i)) ? m8800p(tannotation) : this.f7042a.m8891c().invoke(fqNameMo8793i);
    }

    /* JADX INFO: renamed from: p */
    public final ReportLevel m8800p(TAnnotation tannotation) {
        ReportLevel reportLevelM8801q = m8801q(tannotation);
        return reportLevelM8801q != null ? reportLevelM8801q : this.f7042a.m8892d().m8897a();
    }

    /* JADX INFO: renamed from: q */
    public final ReportLevel m8801q(TAnnotation tannotation) {
        Iterable<String> iterableMo8786b;
        String str;
        ReportLevel reportLevel = this.f7042a.m8892d().m8899c().get(mo8793i(tannotation));
        if (reportLevel != null) {
            return reportLevel;
        }
        TAnnotation tannotationM8792h = m8792h(tannotation, AnnotationQualifiersFqNames.m8809d());
        if (tannotationM8792h == null || (iterableMo8786b = mo8786b(tannotationM8792h, false)) == null || (str = (String) _Collections.m21924n0(iterableMo8786b)) == null) {
            return null;
        }
        ReportLevel reportLevelM8898b = this.f7042a.m8892d().m8898b();
        if (reportLevelM8898b != null) {
            return reportLevelM8898b;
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
    public final AnnotationQualifiersFqNames2 m8802r(TAnnotation tannotation) {
        AnnotationQualifiersFqNames2 annotationQualifiersFqNames2;
        if (this.f7042a.m8890b() || (annotationQualifiersFqNames2 = AnnotationQualifiersFqNames.m8806a().get(mo8793i(tannotation))) == null) {
            return null;
        }
        ReportLevel reportLevelM8799o = m8799o(tannotation);
        if (reportLevelM8799o == ReportLevel.IGNORE) {
            reportLevelM8799o = null;
        }
        if (reportLevelM8799o == null) {
            return null;
        }
        return AnnotationQualifiersFqNames2.m8856b(annotationQualifiersFqNames2, NullabilityQualifierWithMigrationStatus.m15702b(annotationQualifiersFqNames2.m8859d(), null, reportLevelM8799o.isWarning(), 1, null), null, false, 6, null);
    }

    /* JADX INFO: renamed from: s */
    public final TAnnotation m8803s(TAnnotation annotation) {
        TAnnotation tannotationM8803s;
        Intrinsics.m19859f(annotation, "annotation");
        if (this.f7042a.m8892d().m8900d()) {
            return null;
        }
        if (_Collections.m21905b0(AnnotationQualifiersFqNames.m8807b(), mo8793i(annotation)) || m8796l(annotation, AnnotationQualifiersFqNames.m8811f())) {
            return annotation;
        }
        if (!m8796l(annotation, AnnotationQualifiersFqNames.m8812g())) {
            return null;
        }
        ConcurrentHashMap<Object, TAnnotation> concurrentHashMap = this.f7043b;
        Object objMo8794j = mo8794j(annotation);
        TAnnotation tannotation = concurrentHashMap.get(objMo8794j);
        if (tannotation != null) {
            return tannotation;
        }
        Iterator<TAnnotation> it = mo8795k(annotation).iterator();
        do {
            if (!it.hasNext()) {
                tannotationM8803s = null;
                break;
            }
            tannotationM8803s = m8803s(it.next());
        } while (tannotationM8803s == null);
        if (tannotationM8803s == null) {
            return null;
        }
        TAnnotation tannotationPutIfAbsent = concurrentHashMap.putIfAbsent(objMo8794j, tannotationM8803s);
        return tannotationPutIfAbsent == null ? tannotationM8803s : tannotationPutIfAbsent;
    }

    /* JADX INFO: renamed from: t */
    public final Tuples<TAnnotation, Set<AnnotationQualifierApplicabilityType>> m8804t(TAnnotation tannotation) {
        TAnnotation tannotationM8792h;
        TAnnotation next;
        if (this.f7042a.m8892d().m8900d() || (tannotationM8792h = m8792h(tannotation, AnnotationQualifiersFqNames.m8810e())) == null) {
            return null;
        }
        Iterator<TAnnotation> it = mo8795k(tannotation).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (m8803s(next) == null);
        if (next == null) {
            return null;
        }
        Iterable<String> iterableMo8786b = mo8786b(tannotationM8792h, true);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<String> it2 = iterableMo8786b.iterator();
        while (it2.hasNext()) {
            AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = f7041d.get(it2.next());
            if (annotationQualifierApplicabilityType != null) {
                linkedHashSet.add(annotationQualifierApplicabilityType);
            }
        }
        return new Tuples<>(next, m8785a(linkedHashSet));
    }
}
