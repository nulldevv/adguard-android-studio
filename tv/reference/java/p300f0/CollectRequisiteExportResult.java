package p300f0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f0.a, reason: use source file name */
/* JADX INFO: compiled from: CollectRequisiteExportResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, m19802d2 = {"Lf0/a;", "", "", "explanation", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lf0/a$a;", "Lf0/a$b;", "Lf0/a$c;", "Lf0/a$d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class CollectRequisiteExportResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String explanation;

    /* JADX INFO: renamed from: f0.a$a, reason: from toString */
    /* JADX INFO: compiled from: CollectRequisiteExportResult.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lf0/a$a;", "Lf0/a;", "Lf0/c;", "requisite", "<init>", "(Lf0/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lf0/c;", "()Lf0/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class RequisiteIsCollected extends CollectRequisiteExportResult {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final RequisiteForExport requisite;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequisiteIsCollected(RequisiteForExport requisite) {
            super("The requisite for export is collected", null);
            Intrinsics.m19859f(requisite, "requisite");
            this.requisite = requisite;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final RequisiteForExport getRequisite() {
            return this.requisite;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RequisiteIsCollected) && Intrinsics.m19854a(this.requisite, ((RequisiteIsCollected) other).requisite);
        }

        public int hashCode() {
            return this.requisite.hashCode();
        }

        public String toString() {
            return "RequisiteIsCollected(requisite=" + this.requisite + ")";
        }
    }

    /* JADX INFO: renamed from: f0.a$b */
    /* JADX INFO: compiled from: CollectRequisiteExportResult.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Lf0/a$b;", "Lf0/a;", "", "explanation", "<init>", "(Ljava/lang/String;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends CollectRequisiteExportResult {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String explanation) {
            super("Unknown error occurred, details: '" + explanation + "'", null);
            Intrinsics.m19859f(explanation, "explanation");
        }
    }

    /* JADX INFO: renamed from: f0.a$c */
    /* JADX INFO: compiled from: CollectRequisiteExportResult.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Lf0/a$c;", "Lf0/a;", "", "extension", "<init>", "(Ljava/lang/String;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends CollectRequisiteExportResult {
        public c(String str) {
            super("Unknown the '" + str + "' file extension", null);
        }
    }

    /* JADX INFO: renamed from: f0.a$d */
    /* JADX INFO: compiled from: CollectRequisiteExportResult.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lf0/a$d;", "Lf0/a;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d extends CollectRequisiteExportResult {

        /* JADX INFO: renamed from: b */
        public static final d f13127b = new d();

        public d() {
            super("Uri is null", null);
        }
    }

    public /* synthetic */ CollectRequisiteExportResult(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getExplanation() {
        return this.explanation;
    }

    public CollectRequisiteExportResult(String str) {
        this.explanation = str;
    }
}
