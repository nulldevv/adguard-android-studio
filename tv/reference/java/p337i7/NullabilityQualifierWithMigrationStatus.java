package p337i7;

import ch.qos.logback.core.CoreConstants;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i7.i, reason: use source file name */
/* JADX INFO: compiled from: NullabilityQualifierWithMigrationStatus.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NullabilityQualifierWithMigrationStatus {

    /* JADX INFO: renamed from: a */
    public final typeQualifiers3 f13965a;

    /* JADX INFO: renamed from: b */
    public final boolean f13966b;

    public NullabilityQualifierWithMigrationStatus(typeQualifiers3 qualifier, boolean z9) {
        Intrinsics.m19859f(qualifier, "qualifier");
        this.f13965a = qualifier;
        this.f13966b = z9;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ NullabilityQualifierWithMigrationStatus m15702b(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, typeQualifiers3 typequalifiers3, boolean z9, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            typequalifiers3 = nullabilityQualifierWithMigrationStatus.f13965a;
        }
        if ((i9 & 2) != 0) {
            z9 = nullabilityQualifierWithMigrationStatus.f13966b;
        }
        return nullabilityQualifierWithMigrationStatus.m15703a(typequalifiers3, z9);
    }

    /* JADX INFO: renamed from: a */
    public final NullabilityQualifierWithMigrationStatus m15703a(typeQualifiers3 qualifier, boolean z9) {
        Intrinsics.m19859f(qualifier, "qualifier");
        return new NullabilityQualifierWithMigrationStatus(qualifier, z9);
    }

    /* JADX INFO: renamed from: c */
    public final typeQualifiers3 m15704c() {
        return this.f13965a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m15705d() {
        return this.f13966b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NullabilityQualifierWithMigrationStatus)) {
            return false;
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = (NullabilityQualifierWithMigrationStatus) obj;
        return this.f13965a == nullabilityQualifierWithMigrationStatus.f13965a && this.f13966b == nullabilityQualifierWithMigrationStatus.f13966b;
    }

    public int hashCode() {
        return (this.f13965a.hashCode() * 31) + Boolean.hashCode(this.f13966b);
    }

    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f13965a + ", isForWarningOnly=" + this.f13966b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ NullabilityQualifierWithMigrationStatus(typeQualifiers3 typequalifiers3, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(typequalifiers3, (i9 & 2) != 0 ? false : z9);
    }
}
