package p269a8;

import ch.qos.logback.core.CoreConstants;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: a8.i, reason: use source file name */
/* JADX INFO: compiled from: NullabilityQualifierWithMigrationStatus.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NullabilityQualifierWithMigrationStatus {

    /* JADX INFO: renamed from: a */
    public final typeQualifiers3 f12958a;

    /* JADX INFO: renamed from: b */
    public final boolean f12959b;

    public NullabilityQualifierWithMigrationStatus(typeQualifiers3 qualifier, boolean z9) {
        Intrinsics3.m34267g(qualifier, "qualifier");
        this.f12958a = qualifier;
        this.f12959b = z9;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ NullabilityQualifierWithMigrationStatus m14467b(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, typeQualifiers3 typequalifiers3, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            typequalifiers3 = nullabilityQualifierWithMigrationStatus.f12958a;
        }
        if ((i10 & 2) != 0) {
            z9 = nullabilityQualifierWithMigrationStatus.f12959b;
        }
        return nullabilityQualifierWithMigrationStatus.m14468a(typequalifiers3, z9);
    }

    /* JADX INFO: renamed from: a */
    public final NullabilityQualifierWithMigrationStatus m14468a(typeQualifiers3 qualifier, boolean z9) {
        Intrinsics3.m34267g(qualifier, "qualifier");
        return new NullabilityQualifierWithMigrationStatus(qualifier, z9);
    }

    /* JADX INFO: renamed from: c */
    public final typeQualifiers3 m14469c() {
        return this.f12958a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m14470d() {
        return this.f12959b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NullabilityQualifierWithMigrationStatus)) {
            return false;
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = (NullabilityQualifierWithMigrationStatus) obj;
        return this.f12958a == nullabilityQualifierWithMigrationStatus.f12958a && this.f12959b == nullabilityQualifierWithMigrationStatus.f12959b;
    }

    public int hashCode() {
        return (this.f12958a.hashCode() * 31) + Boolean.hashCode(this.f12959b);
    }

    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f12958a + ", isForWarningOnly=" + this.f12959b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ NullabilityQualifierWithMigrationStatus(typeQualifiers3 typequalifiers3, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(typequalifiers3, (i10 & 2) != 0 ? false : z9);
    }
}
