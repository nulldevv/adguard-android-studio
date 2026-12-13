package p501z1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p376m6.Unit;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: z1.a, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \t2\u00020\u0001:\u000b\n\u000b\f\r\t\u000e\u000f\u0010\u0011\u0012\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\n\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, m19802d2 = {"Lz1/a;", "La3/b;", "<init>", "()V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "Lz1/a$a;", "Lz1/a$b;", "Lz1/a$c;", "Lz1/a$d;", "Lz1/a$e;", "Lz1/a$g;", "Lz1/a$h;", "Lz1/a$i;", "Lz1/a$j;", "Lz1/a$k;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class FilteringLogEvent_N92_fabac9d7 implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: z1.a$a, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lz1/a$a;", "Lz1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class BlockedByFirewallRequest extends FilteringLogEvent_N92_fabac9d7 {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long creationTime;

        public BlockedByFirewallRequest() {
            this(0L, 1, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BlockedByFirewallRequest) && this.creationTime == ((BlockedByFirewallRequest) other).creationTime;
        }

        public int hashCode() {
            return Long.hashCode(this.creationTime);
        }

        public String toString() {
            return "BlockedByFirewallRequest(creationTime=" + this.creationTime + ")";
        }

        public /* synthetic */ BlockedByFirewallRequest(long j9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? 0L : j9);
        }

        public BlockedByFirewallRequest(long j9) {
            super(null);
            this.creationTime = j9;
        }
    }

    /* JADX INFO: renamed from: z1.a$b, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lz1/a$b;", "Lz1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class BlockedByNetworkRuleRequest extends FilteringLogEvent_N92_fabac9d7 {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long creationTime;

        public BlockedByNetworkRuleRequest() {
            this(0L, 1, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BlockedByNetworkRuleRequest) && this.creationTime == ((BlockedByNetworkRuleRequest) other).creationTime;
        }

        public int hashCode() {
            return Long.hashCode(this.creationTime);
        }

        public String toString() {
            return "BlockedByNetworkRuleRequest(creationTime=" + this.creationTime + ")";
        }

        public /* synthetic */ BlockedByNetworkRuleRequest(long j9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? 0L : j9);
        }

        public BlockedByNetworkRuleRequest(long j9) {
            super(null);
            this.creationTime = j9;
        }
    }

    /* JADX INFO: renamed from: z1.a$c, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lz1/a$c;", "Lz1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class BlockedGQuicRequest extends FilteringLogEvent_N92_fabac9d7 {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long creationTime;

        public BlockedGQuicRequest() {
            this(0L, 1, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BlockedGQuicRequest) && this.creationTime == ((BlockedGQuicRequest) other).creationTime;
        }

        public int hashCode() {
            return Long.hashCode(this.creationTime);
        }

        public String toString() {
            return "BlockedGQuicRequest(creationTime=" + this.creationTime + ")";
        }

        public /* synthetic */ BlockedGQuicRequest(long j9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? 0L : j9);
        }

        public BlockedGQuicRequest(long j9) {
            super(null);
            this.creationTime = j9;
        }
    }

    /* JADX INFO: renamed from: z1.a$d, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lz1/a$d;", "Lz1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class BlockedStunRequest extends FilteringLogEvent_N92_fabac9d7 {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long creationTime;

        public BlockedStunRequest() {
            this(0L, 1, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BlockedStunRequest) && this.creationTime == ((BlockedStunRequest) other).creationTime;
        }

        public int hashCode() {
            return Long.hashCode(this.creationTime);
        }

        public String toString() {
            return "BlockedStunRequest(creationTime=" + this.creationTime + ")";
        }

        public /* synthetic */ BlockedStunRequest(long j9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? 0L : j9);
        }

        public BlockedStunRequest(long j9) {
            super(null);
            this.creationTime = j9;
        }
    }

    /* JADX INFO: renamed from: z1.a$e, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lz1/a$e;", "Lz1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class BypassedRequest extends FilteringLogEvent_N92_fabac9d7 {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long creationTime;

        public BypassedRequest() {
            this(0L, 1, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BypassedRequest) && this.creationTime == ((BypassedRequest) other).creationTime;
        }

        public int hashCode() {
            return Long.hashCode(this.creationTime);
        }

        public String toString() {
            return "BypassedRequest(creationTime=" + this.creationTime + ")";
        }

        public /* synthetic */ BypassedRequest(long j9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? 0L : j9);
        }

        public BypassedRequest(long j9) {
            super(null);
            this.creationTime = j9;
        }
    }

    /* JADX INFO: renamed from: z1.a$f, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lz1/a$f;", "La3/a;", "Lz1/a;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Lz1/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<FilteringLogEvent_N92_fabac9d7> {

        /* JADX INFO: renamed from: z1.a$f$a */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "Lz1/a$g;", "a", "(Lf3/a;)Lz1/a$g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, DnsRequest> {

            /* JADX INFO: renamed from: e */
            public static final a f21895e = new a();

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                Long lMo10207a = view.mo10207a("startTime");
                return new DnsRequest(lMo10207a != null ? lMo10207a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: z1.a$f$b */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "Lz1/a$a;", "a", "(Lf3/a;)Lz1/a$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DeserializedJsonView, BlockedByFirewallRequest> {

            /* JADX INFO: renamed from: e */
            public static final b f21896e = new b();

            public b() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedByFirewallRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                Long lMo10207a = view.mo10207a("creationTime");
                return new BlockedByFirewallRequest(lMo10207a != null ? lMo10207a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: z1.a$f$c */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "Lz1/a$b;", "a", "(Lf3/a;)Lz1/a$b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DeserializedJsonView, BlockedByNetworkRuleRequest> {

            /* JADX INFO: renamed from: e */
            public static final c f21897e = new c();

            public c() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedByNetworkRuleRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                Long lMo10207a = view.mo10207a("creationTime");
                return new BlockedByNetworkRuleRequest(lMo10207a != null ? lMo10207a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: z1.a$f$d */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "Lz1/a$c;", "a", "(Lf3/a;)Lz1/a$c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<DeserializedJsonView, BlockedGQuicRequest> {

            /* JADX INFO: renamed from: e */
            public static final d f21898e = new d();

            public d() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedGQuicRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                Long lMo10207a = view.mo10207a("creationTime");
                return new BlockedGQuicRequest(lMo10207a != null ? lMo10207a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: z1.a$f$e */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "Lz1/a$d;", "a", "(Lf3/a;)Lz1/a$d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<DeserializedJsonView, BlockedStunRequest> {

            /* JADX INFO: renamed from: e */
            public static final e f21899e = new e();

            public e() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedStunRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                Long lMo10207a = view.mo10207a("creationTime");
                return new BlockedStunRequest(lMo10207a != null ? lMo10207a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: z1.a$f$f, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "Lz1/a$e;", "a", "(Lf3/a;)Lz1/a$e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7914f extends Lambda implements Function1<DeserializedJsonView, BypassedRequest> {

            /* JADX INFO: renamed from: e */
            public static final C7914f f21900e = new C7914f();

            public C7914f() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BypassedRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                Long lMo10207a = view.mo10207a("creationTime");
                return new BypassedRequest(lMo10207a != null ? lMo10207a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: z1.a$f$g */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "Lz1/a$k;", "a", "(Lf3/a;)Lz1/a$k;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class g extends Lambda implements Function1<DeserializedJsonView, WhitelistedByNetworkRuleRequest> {

            /* JADX INFO: renamed from: e */
            public static final g f21901e = new g();

            public g() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final WhitelistedByNetworkRuleRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                Long lMo10207a = view.mo10207a("creationTime");
                return new WhitelistedByNetworkRuleRequest(lMo10207a != null ? lMo10207a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: z1.a$f$h */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "Lz1/a$i;", "a", "(Lf3/a;)Lz1/a$i;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class h extends Lambda implements Function1<DeserializedJsonView, ProcessedProxyRequest> {

            /* JADX INFO: renamed from: e */
            public static final h f21902e = new h();

            public h() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProcessedProxyRequest invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                Long lMo10207a = view.mo10207a("creationTime");
                return new ProcessedProxyRequest(lMo10207a != null ? lMo10207a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: z1.a$f$i */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "Lz1/a$j;", "a", "(Lf3/a;)Lz1/a$j;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class i extends Lambda implements Function1<DeserializedJsonView, RemovedHtmlElement> {

            /* JADX INFO: renamed from: e */
            public static final i f21903e = new i();

            public i() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RemovedHtmlElement invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                Long lMo10207a = view.mo10207a("creationTime");
                return new RemovedHtmlElement(lMo10207a != null ? lMo10207a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: z1.a$f$j */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "Lz1/a$h;", "a", "(Lf3/a;)Lz1/a$h;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class j extends Lambda implements Function1<DeserializedJsonView, ModifiedCookie> {

            /* JADX INFO: renamed from: e */
            public static final j f21904e = new j();

            public j() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ModifiedCookie invoke(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                Long lMo10207a = view.mo10207a("creationTime");
                return new ModifiedCookie(lMo10207a != null ? lMo10207a.longValue() : 0L);
            }
        }

        public Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FilteringLogEvent_N92_fabac9d7 mo7a(DeserializedJsonView view) {
            String str;
            Intrinsics.m19859f(view, "view");
            List<String> listMo10215i = view.mo10215i();
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i9 = 1;
            long j9 = 0;
            if (listMo10215i == null || (str = (String) _Collections.m21925o0(listMo10215i)) == null) {
                return new BlockedGQuicRequest(j9, i9, defaultConstructorMarker);
            }
            switch (str.hashCode()) {
                case -2041584977:
                    if (str.equals("processedProxyRequest")) {
                        ProcessedProxyRequest processedProxyRequest = (ProcessedProxyRequest) view.mo10217k(str, h.f21902e);
                        return processedProxyRequest == null ? new ProcessedProxyRequest(j9, i9, defaultConstructorMarker) : processedProxyRequest;
                    }
                    break;
                case -1028885240:
                    if (str.equals("bypassedRequest")) {
                        BypassedRequest bypassedRequest = (BypassedRequest) view.mo10217k(str, C7914f.f21900e);
                        return bypassedRequest == null ? new BypassedRequest(j9, i9, defaultConstructorMarker) : bypassedRequest;
                    }
                    break;
                case -315621747:
                    if (str.equals("modifiedCookie")) {
                        ModifiedCookie modifiedCookie = (ModifiedCookie) view.mo10217k(str, j.f21904e);
                        return modifiedCookie == null ? new ModifiedCookie(j9, i9, defaultConstructorMarker) : modifiedCookie;
                    }
                    break;
                case -39673374:
                    if (str.equals("whitelistedByNetworkRuleRequest")) {
                        WhitelistedByNetworkRuleRequest whitelistedByNetworkRuleRequest = (WhitelistedByNetworkRuleRequest) view.mo10217k(str, g.f21901e);
                        return whitelistedByNetworkRuleRequest == null ? new WhitelistedByNetworkRuleRequest(j9, i9, defaultConstructorMarker) : whitelistedByNetworkRuleRequest;
                    }
                    break;
                case 2297256:
                    if (str.equals("blockedByNetworkRuleRequest")) {
                        BlockedByNetworkRuleRequest blockedByNetworkRuleRequest = (BlockedByNetworkRuleRequest) view.mo10217k(str, c.f21897e);
                        return blockedByNetworkRuleRequest == null ? new BlockedByNetworkRuleRequest(j9, i9, defaultConstructorMarker) : blockedByNetworkRuleRequest;
                    }
                    break;
                case 442653777:
                    if (str.equals("removedHtmlElement")) {
                        RemovedHtmlElement removedHtmlElement = (RemovedHtmlElement) view.mo10217k(str, i.f21903e);
                        return removedHtmlElement == null ? new RemovedHtmlElement(j9, i9, defaultConstructorMarker) : removedHtmlElement;
                    }
                    break;
                case 957934486:
                    if (str.equals("blockedGQuicRequest")) {
                        BlockedGQuicRequest blockedGQuicRequest = (BlockedGQuicRequest) view.mo10217k(str, d.f21898e);
                        return blockedGQuicRequest == null ? new BlockedGQuicRequest(j9, i9, defaultConstructorMarker) : blockedGQuicRequest;
                    }
                    break;
                case 1516353257:
                    if (str.equals("blockedStunRequest")) {
                        BlockedStunRequest blockedStunRequest = (BlockedStunRequest) view.mo10217k(str, e.f21899e);
                        return blockedStunRequest == null ? new BlockedStunRequest(j9, i9, defaultConstructorMarker) : blockedStunRequest;
                    }
                    break;
                case 1613558668:
                    if (str.equals("blockedByFirewallRequest")) {
                        BlockedByFirewallRequest blockedByFirewallRequest = (BlockedByFirewallRequest) view.mo10217k(str, b.f21896e);
                        return blockedByFirewallRequest == null ? new BlockedByFirewallRequest(j9, i9, defaultConstructorMarker) : blockedByFirewallRequest;
                    }
                    break;
                case 1892062502:
                    if (str.equals("dnsRequest")) {
                        DnsRequest dnsRequest = (DnsRequest) view.mo10217k(str, a.f21895e);
                        return dnsRequest == null ? new DnsRequest(j9, i9, defaultConstructorMarker) : dnsRequest;
                    }
                    break;
            }
            return new BlockedGQuicRequest(j9, i9, defaultConstructorMarker);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: z1.a$g, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lz1/a$g;", "Lz1/a;", "", "startTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class DnsRequest extends FilteringLogEvent_N92_fabac9d7 {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long startTime;

        public DnsRequest() {
            this(0L, 1, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DnsRequest) && this.startTime == ((DnsRequest) other).startTime;
        }

        public int hashCode() {
            return Long.hashCode(this.startTime);
        }

        public String toString() {
            return "DnsRequest(startTime=" + this.startTime + ")";
        }

        public /* synthetic */ DnsRequest(long j9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? 0L : j9);
        }

        public DnsRequest(long j9) {
            super(null);
            this.startTime = j9;
        }
    }

    /* JADX INFO: renamed from: z1.a$h, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lz1/a$h;", "Lz1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ModifiedCookie extends FilteringLogEvent_N92_fabac9d7 {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long creationTime;

        public ModifiedCookie() {
            this(0L, 1, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ModifiedCookie) && this.creationTime == ((ModifiedCookie) other).creationTime;
        }

        public int hashCode() {
            return Long.hashCode(this.creationTime);
        }

        public String toString() {
            return "ModifiedCookie(creationTime=" + this.creationTime + ")";
        }

        public /* synthetic */ ModifiedCookie(long j9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? 0L : j9);
        }

        public ModifiedCookie(long j9) {
            super(null);
            this.creationTime = j9;
        }
    }

    /* JADX INFO: renamed from: z1.a$i, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lz1/a$i;", "Lz1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ProcessedProxyRequest extends FilteringLogEvent_N92_fabac9d7 {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long creationTime;

        public ProcessedProxyRequest() {
            this(0L, 1, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProcessedProxyRequest) && this.creationTime == ((ProcessedProxyRequest) other).creationTime;
        }

        public int hashCode() {
            return Long.hashCode(this.creationTime);
        }

        public String toString() {
            return "ProcessedProxyRequest(creationTime=" + this.creationTime + ")";
        }

        public /* synthetic */ ProcessedProxyRequest(long j9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? 0L : j9);
        }

        public ProcessedProxyRequest(long j9) {
            super(null);
            this.creationTime = j9;
        }
    }

    /* JADX INFO: renamed from: z1.a$j, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lz1/a$j;", "Lz1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class RemovedHtmlElement extends FilteringLogEvent_N92_fabac9d7 {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long creationTime;

        public RemovedHtmlElement() {
            this(0L, 1, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RemovedHtmlElement) && this.creationTime == ((RemovedHtmlElement) other).creationTime;
        }

        public int hashCode() {
            return Long.hashCode(this.creationTime);
        }

        public String toString() {
            return "RemovedHtmlElement(creationTime=" + this.creationTime + ")";
        }

        public /* synthetic */ RemovedHtmlElement(long j9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? 0L : j9);
        }

        public RemovedHtmlElement(long j9) {
            super(null);
            this.creationTime = j9;
        }
    }

    /* JADX INFO: renamed from: z1.a$k, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"Lz1/a$k;", "Lz1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class WhitelistedByNetworkRuleRequest extends FilteringLogEvent_N92_fabac9d7 {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long creationTime;

        public WhitelistedByNetworkRuleRequest() {
            this(0L, 1, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCreationTime() {
            return this.creationTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WhitelistedByNetworkRuleRequest) && this.creationTime == ((WhitelistedByNetworkRuleRequest) other).creationTime;
        }

        public int hashCode() {
            return Long.hashCode(this.creationTime);
        }

        public String toString() {
            return "WhitelistedByNetworkRuleRequest(creationTime=" + this.creationTime + ")";
        }

        public /* synthetic */ WhitelistedByNetworkRuleRequest(long j9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? 0L : j9);
        }

        public WhitelistedByNetworkRuleRequest(long j9) {
            super(null);
            this.creationTime = j9;
        }
    }

    /* JADX INFO: renamed from: z1.a$l */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<SerializedJsonView, Unit> {
        public l() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m26307a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10237c("startTime", Long.valueOf(((DnsRequest) FilteringLogEvent_N92_fabac9d7.this).getStartTime()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m26307a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: z1.a$m */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<SerializedJsonView, Unit> {
        public m() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m26308a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10237c("creationTime", Long.valueOf(((BlockedByFirewallRequest) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m26308a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: z1.a$n */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class n extends Lambda implements Function1<SerializedJsonView, Unit> {
        public n() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m26309a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10237c("creationTime", Long.valueOf(((BlockedByNetworkRuleRequest) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m26309a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: z1.a$o */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class o extends Lambda implements Function1<SerializedJsonView, Unit> {
        public o() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m26310a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10237c("creationTime", Long.valueOf(((BlockedGQuicRequest) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m26310a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: z1.a$p */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class p extends Lambda implements Function1<SerializedJsonView, Unit> {
        public p() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m26311a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10237c("creationTime", Long.valueOf(((BlockedStunRequest) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m26311a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: z1.a$q */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class q extends Lambda implements Function1<SerializedJsonView, Unit> {
        public q() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m26312a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10237c("creationTime", Long.valueOf(((BypassedRequest) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m26312a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: z1.a$r */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class r extends Lambda implements Function1<SerializedJsonView, Unit> {
        public r() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m26313a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10237c("creationTime", Long.valueOf(((WhitelistedByNetworkRuleRequest) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m26313a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: z1.a$s */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class s extends Lambda implements Function1<SerializedJsonView, Unit> {
        public s() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m26314a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10237c("creationTime", Long.valueOf(((ProcessedProxyRequest) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m26314a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: z1.a$t */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class t extends Lambda implements Function1<SerializedJsonView, Unit> {
        public t() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m26315a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10237c("creationTime", Long.valueOf(((RemovedHtmlElement) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m26315a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: z1.a$u */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class u extends Lambda implements Function1<SerializedJsonView, Unit> {
        public u() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m26316a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10237c("creationTime", Long.valueOf(((ModifiedCookie) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m26316a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    public FilteringLogEvent_N92_fabac9d7() {
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        if (this instanceof BlockedByFirewallRequest) {
            view.mo10235a("blockedByFirewallRequest", new m());
            return;
        }
        if (this instanceof BlockedByNetworkRuleRequest) {
            view.mo10235a("blockedByNetworkRuleRequest", new n());
            return;
        }
        if (this instanceof BlockedGQuicRequest) {
            view.mo10235a("blockedGQuicRequest", new o());
            return;
        }
        if (this instanceof BlockedStunRequest) {
            view.mo10235a("blockedStunRequest", new p());
            return;
        }
        if (this instanceof BypassedRequest) {
            view.mo10235a("bypassedRequest", new q());
            return;
        }
        if (this instanceof WhitelistedByNetworkRuleRequest) {
            view.mo10235a("whitelistedByNetworkRuleRequest", new r());
            return;
        }
        if (this instanceof ProcessedProxyRequest) {
            view.mo10235a("processedProxyRequest", new s());
            return;
        }
        if (this instanceof RemovedHtmlElement) {
            view.mo10235a("removedHtmlElement", new t());
        } else if (this instanceof ModifiedCookie) {
            view.mo10235a("modifiedCookie", new u());
        } else if (this instanceof DnsRequest) {
            view.mo10235a("dnsRequest", new l());
        }
    }

    public /* synthetic */ FilteringLogEvent_N92_fabac9d7(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
