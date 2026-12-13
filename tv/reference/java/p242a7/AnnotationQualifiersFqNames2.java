package p242a7;

import ch.qos.logback.core.CoreConstants;
import java.util.Collection;
import p337i7.NullabilityQualifierWithMigrationStatus;
import p337i7.typeQualifiers3;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.r, reason: use source file name */
/* JADX INFO: compiled from: AnnotationQualifiersFqNames.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationQualifiersFqNames2 {

    /* JADX INFO: renamed from: a */
    public final NullabilityQualifierWithMigrationStatus f7076a;

    /* JADX INFO: renamed from: b */
    public final Collection<AnnotationQualifierApplicabilityType> f7077b;

    /* JADX INFO: renamed from: c */
    public final boolean f7078c;

    /* JADX WARN: Multi-variable type inference failed */
    public AnnotationQualifiersFqNames2(NullabilityQualifierWithMigrationStatus nullabilityQualifier, Collection<? extends AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes, boolean z9) {
        Intrinsics.m19859f(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics.m19859f(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f7076a = nullabilityQualifier;
        this.f7077b = qualifierApplicabilityTypes;
        this.f7078c = z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ AnnotationQualifiersFqNames2 m8856b(AnnotationQualifiersFqNames2 annotationQualifiersFqNames2, NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, Collection collection, boolean z9, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            nullabilityQualifierWithMigrationStatus = annotationQualifiersFqNames2.f7076a;
        }
        if ((i9 & 2) != 0) {
            collection = annotationQualifiersFqNames2.f7077b;
        }
        if ((i9 & 4) != 0) {
            z9 = annotationQualifiersFqNames2.f7078c;
        }
        return annotationQualifiersFqNames2.m8857a(nullabilityQualifierWithMigrationStatus, collection, z9);
    }

    /* JADX INFO: renamed from: a */
    public final AnnotationQualifiersFqNames2 m8857a(NullabilityQualifierWithMigrationStatus nullabilityQualifier, Collection<? extends AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes, boolean z9) {
        Intrinsics.m19859f(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics.m19859f(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        return new AnnotationQualifiersFqNames2(nullabilityQualifier, qualifierApplicabilityTypes, z9);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8858c() {
        return this.f7078c;
    }

    /* JADX INFO: renamed from: d */
    public final NullabilityQualifierWithMigrationStatus m8859d() {
        return this.f7076a;
    }

    /* JADX INFO: renamed from: e */
    public final Collection<AnnotationQualifierApplicabilityType> m8860e() {
        return this.f7077b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnnotationQualifiersFqNames2)) {
            return false;
        }
        AnnotationQualifiersFqNames2 annotationQualifiersFqNames2 = (AnnotationQualifiersFqNames2) obj;
        return Intrinsics.m19854a(this.f7076a, annotationQualifiersFqNames2.f7076a) && Intrinsics.m19854a(this.f7077b, annotationQualifiersFqNames2.f7077b) && this.f7078c == annotationQualifiersFqNames2.f7078c;
    }

    public int hashCode() {
        return (((this.f7076a.hashCode() * 31) + this.f7077b.hashCode()) * 31) + Boolean.hashCode(this.f7078c);
    }

    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.f7076a + ", qualifierApplicabilityTypes=" + this.f7077b + ", definitelyNotNull=" + this.f7078c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ AnnotationQualifiersFqNames2(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, Collection collection, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifierWithMigrationStatus, collection, (i9 & 4) != 0 ? nullabilityQualifierWithMigrationStatus.m15704c() == typeQualifiers3.NOT_NULL : z9);
    }
}
