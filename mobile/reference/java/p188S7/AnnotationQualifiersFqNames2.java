package p188S7;

import ch.qos.logback.core.CoreConstants;
import java.util.Collection;
import p269a8.NullabilityQualifierWithMigrationStatus;
import p269a8.typeQualifiers3;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.r, reason: use source file name */
/* JADX INFO: compiled from: AnnotationQualifiersFqNames.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationQualifiersFqNames2 {

    /* JADX INFO: renamed from: a */
    public final NullabilityQualifierWithMigrationStatus f9512a;

    /* JADX INFO: renamed from: b */
    public final Collection<AnnotationQualifierApplicabilityType> f9513b;

    /* JADX INFO: renamed from: c */
    public final boolean f9514c;

    /* JADX WARN: Multi-variable type inference failed */
    public AnnotationQualifiersFqNames2(NullabilityQualifierWithMigrationStatus nullabilityQualifier, Collection<? extends AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes, boolean z9) {
        Intrinsics3.m34267g(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics3.m34267g(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f9512a = nullabilityQualifier;
        this.f9513b = qualifierApplicabilityTypes;
        this.f9514c = z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ AnnotationQualifiersFqNames2 m10985b(AnnotationQualifiersFqNames2 annotationQualifiersFqNames2, NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, Collection collection, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            nullabilityQualifierWithMigrationStatus = annotationQualifiersFqNames2.f9512a;
        }
        if ((i10 & 2) != 0) {
            collection = annotationQualifiersFqNames2.f9513b;
        }
        if ((i10 & 4) != 0) {
            z9 = annotationQualifiersFqNames2.f9514c;
        }
        return annotationQualifiersFqNames2.m10986a(nullabilityQualifierWithMigrationStatus, collection, z9);
    }

    /* JADX INFO: renamed from: a */
    public final AnnotationQualifiersFqNames2 m10986a(NullabilityQualifierWithMigrationStatus nullabilityQualifier, Collection<? extends AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes, boolean z9) {
        Intrinsics3.m34267g(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics3.m34267g(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        return new AnnotationQualifiersFqNames2(nullabilityQualifier, qualifierApplicabilityTypes, z9);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10987c() {
        return this.f9514c;
    }

    /* JADX INFO: renamed from: d */
    public final NullabilityQualifierWithMigrationStatus m10988d() {
        return this.f9512a;
    }

    /* JADX INFO: renamed from: e */
    public final Collection<AnnotationQualifierApplicabilityType> m10989e() {
        return this.f9513b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnnotationQualifiersFqNames2)) {
            return false;
        }
        AnnotationQualifiersFqNames2 annotationQualifiersFqNames2 = (AnnotationQualifiersFqNames2) obj;
        return Intrinsics3.m34262b(this.f9512a, annotationQualifiersFqNames2.f9512a) && Intrinsics3.m34262b(this.f9513b, annotationQualifiersFqNames2.f9513b) && this.f9514c == annotationQualifiersFqNames2.f9514c;
    }

    public int hashCode() {
        return (((this.f9512a.hashCode() * 31) + this.f9513b.hashCode()) * 31) + Boolean.hashCode(this.f9514c);
    }

    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.f9512a + ", qualifierApplicabilityTypes=" + this.f9513b + ", definitelyNotNull=" + this.f9514c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ AnnotationQualifiersFqNames2(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, Collection collection, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifierWithMigrationStatus, collection, (i10 & 4) != 0 ? nullabilityQualifierWithMigrationStatus.m14469c() == typeQualifiers3.NOT_NULL : z9);
    }
}
