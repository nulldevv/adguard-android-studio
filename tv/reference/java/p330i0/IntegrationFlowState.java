package p330i0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p342j2.IntegrationInfo;
import p376m6.NoWhenBranchMatchedException;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i0.b, reason: use source file name */
/* JADX INFO: compiled from: IntegrationFlowState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, m19802d2 = {"Li0/b;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "Li0/b$a;", "Li0/b$b;", "Li0/b$d;", "Li0/b$e;", "Li0/b$f;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class IntegrationFlowState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i0.b$a */
    /* JADX INFO: compiled from: IntegrationFlowState.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Li0/b$a;", "Li0/b;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends IntegrationFlowState {

        /* JADX INFO: renamed from: b */
        public static final a f13877b = new a();

        public a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: i0.b$b, reason: from toString */
    /* JADX INFO: compiled from: IntegrationFlowState.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Li0/b$b;", "Li0/b;", "", "enabled", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Z", "a", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Available extends IntegrationFlowState {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean enabled;

        public Available(boolean z9) {
            super(null);
            this.enabled = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Available) && this.enabled == ((Available) other).enabled;
        }

        public int hashCode() {
            return Boolean.hashCode(this.enabled);
        }

        public String toString() {
            return "Available(enabled=" + this.enabled + ")";
        }
    }

    /* JADX INFO: renamed from: i0.b$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: IntegrationFlowState.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Li0/b$c;", "", "<init>", "()V", "Lj2/d;", "info", "Li0/b;", "a", "(Lj2/d;)Li0/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final IntegrationFlowState m15573a(IntegrationInfo info) {
            Intrinsics.m19859f(info, "info");
            if (Intrinsics.m19854a(info, IntegrationInfo.a.f16160b)) {
                return e.f13880b;
            }
            if (Intrinsics.m19854a(info, IntegrationInfo.d.f16162b)) {
                return new Available(true);
            }
            if (Intrinsics.m19854a(info, IntegrationInfo.c.f16161b)) {
                return new Available(false);
            }
            if (Intrinsics.m19854a(info, IntegrationInfo.i.f16167b)) {
                return a.f13877b;
            }
            if (Intrinsics.m19854a(info, IntegrationInfo.e.f16163b)) {
                return f.f13881b;
            }
            if (Intrinsics.m19854a(info, IntegrationInfo.h.f16166b)) {
                return f.f13881b;
            }
            if (Intrinsics.m19854a(info, IntegrationInfo.f.f16164b)) {
                return d.f13879b;
            }
            if (Intrinsics.m19854a(info, IntegrationInfo.g.f16165b)) {
                return d.f13879b;
            }
            if (info instanceof IntegrationInfo.b) {
                return d.f13879b;
            }
            throw new NoWhenBranchMatchedException();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: i0.b$d */
    /* JADX INFO: compiled from: IntegrationFlowState.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Li0/b$d;", "Li0/b;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d extends IntegrationFlowState {

        /* JADX INFO: renamed from: b */
        public static final d f13879b = new d();

        public d() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: i0.b$e */
    /* JADX INFO: compiled from: IntegrationFlowState.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Li0/b$e;", "Li0/b;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class e extends IntegrationFlowState {

        /* JADX INFO: renamed from: b */
        public static final e f13880b = new e();

        public e() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: i0.b$f */
    /* JADX INFO: compiled from: IntegrationFlowState.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Li0/b$f;", "Li0/b;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class f extends IntegrationFlowState {

        /* JADX INFO: renamed from: b */
        public static final f f13881b = new f();

        public f() {
            super(null);
        }
    }

    public IntegrationFlowState() {
    }

    public /* synthetic */ IntegrationFlowState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
