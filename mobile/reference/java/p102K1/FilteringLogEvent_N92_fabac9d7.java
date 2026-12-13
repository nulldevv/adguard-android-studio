package p102K1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: K1.a, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \t2\u00020\u0001:\u000b\n\u000b\f\r\t\u000e\u000f\u0010\u0011\u0012\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\n\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, m34209d2 = {"LK1/a;", "LX3/b;", "<init>", "()V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "LK1/a$a;", "LK1/a$b;", "LK1/a$c;", "LK1/a$d;", "LK1/a$e;", "LK1/a$g;", "LK1/a$h;", "LK1/a$i;", "LK1/a$j;", "LK1/a$k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class FilteringLogEvent_N92_fabac9d7 implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: K1.a$a, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LK1/a$a;", "LK1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public /* synthetic */ BlockedByFirewallRequest(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0L : j10);
        }

        public BlockedByFirewallRequest(long j10) {
            super(null);
            this.creationTime = j10;
        }
    }

    /* JADX INFO: renamed from: K1.a$b, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LK1/a$b;", "LK1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public /* synthetic */ BlockedByNetworkRuleRequest(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0L : j10);
        }

        public BlockedByNetworkRuleRequest(long j10) {
            super(null);
            this.creationTime = j10;
        }
    }

    /* JADX INFO: renamed from: K1.a$c, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LK1/a$c;", "LK1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public /* synthetic */ BlockedGQuicRequest(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0L : j10);
        }

        public BlockedGQuicRequest(long j10) {
            super(null);
            this.creationTime = j10;
        }
    }

    /* JADX INFO: renamed from: K1.a$d, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LK1/a$d;", "LK1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public /* synthetic */ BlockedStunRequest(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0L : j10);
        }

        public BlockedStunRequest(long j10) {
            super(null);
            this.creationTime = j10;
        }
    }

    /* JADX INFO: renamed from: K1.a$e, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LK1/a$e;", "LK1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public /* synthetic */ BypassedRequest(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0L : j10);
        }

        public BypassedRequest(long j10) {
            super(null);
            this.creationTime = j10;
        }
    }

    /* JADX INFO: renamed from: K1.a$f, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LK1/a$f;", "LX3/a;", "LK1/a;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LK1/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<FilteringLogEvent_N92_fabac9d7> {

        /* JADX INFO: renamed from: K1.a$f$a */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LK1/a$g;", "a", "(Lc4/a;)LK1/a$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, DnsRequest> {

            /* JADX INFO: renamed from: e */
            public static final a f5965e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                Long lMo13963a = view.mo13963a("startTime");
                return new DnsRequest(lMo13963a != null ? lMo13963a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: K1.a$f$b */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LK1/a$a;", "a", "(Lc4/a;)LK1/a$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DeserializedJsonView, BlockedByFirewallRequest> {

            /* JADX INFO: renamed from: e */
            public static final b f5966e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedByFirewallRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                Long lMo13963a = view.mo13963a("creationTime");
                return new BlockedByFirewallRequest(lMo13963a != null ? lMo13963a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: K1.a$f$c */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LK1/a$b;", "a", "(Lc4/a;)LK1/a$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DeserializedJsonView, BlockedByNetworkRuleRequest> {

            /* JADX INFO: renamed from: e */
            public static final c f5967e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedByNetworkRuleRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                Long lMo13963a = view.mo13963a("creationTime");
                return new BlockedByNetworkRuleRequest(lMo13963a != null ? lMo13963a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: K1.a$f$d */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LK1/a$c;", "a", "(Lc4/a;)LK1/a$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<DeserializedJsonView, BlockedGQuicRequest> {

            /* JADX INFO: renamed from: e */
            public static final d f5968e = new d();

            public d() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedGQuicRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                Long lMo13963a = view.mo13963a("creationTime");
                return new BlockedGQuicRequest(lMo13963a != null ? lMo13963a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: K1.a$f$e */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LK1/a$d;", "a", "(Lc4/a;)LK1/a$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<DeserializedJsonView, BlockedStunRequest> {

            /* JADX INFO: renamed from: e */
            public static final e f5969e = new e();

            public e() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BlockedStunRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                Long lMo13963a = view.mo13963a("creationTime");
                return new BlockedStunRequest(lMo13963a != null ? lMo13963a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: K1.a$f$f, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LK1/a$e;", "a", "(Lc4/a;)LK1/a$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10941f extends Lambda implements Function1<DeserializedJsonView, BypassedRequest> {

            /* JADX INFO: renamed from: e */
            public static final C10941f f5970e = new C10941f();

            public C10941f() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BypassedRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                Long lMo13963a = view.mo13963a("creationTime");
                return new BypassedRequest(lMo13963a != null ? lMo13963a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: K1.a$f$g */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LK1/a$k;", "a", "(Lc4/a;)LK1/a$k;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements Function1<DeserializedJsonView, WhitelistedByNetworkRuleRequest> {

            /* JADX INFO: renamed from: e */
            public static final g f5971e = new g();

            public g() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final WhitelistedByNetworkRuleRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                Long lMo13963a = view.mo13963a("creationTime");
                return new WhitelistedByNetworkRuleRequest(lMo13963a != null ? lMo13963a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: K1.a$f$h */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LK1/a$i;", "a", "(Lc4/a;)LK1/a$i;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class h extends Lambda implements Function1<DeserializedJsonView, ProcessedProxyRequest> {

            /* JADX INFO: renamed from: e */
            public static final h f5972e = new h();

            public h() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ProcessedProxyRequest invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                Long lMo13963a = view.mo13963a("creationTime");
                return new ProcessedProxyRequest(lMo13963a != null ? lMo13963a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: K1.a$f$i */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LK1/a$j;", "a", "(Lc4/a;)LK1/a$j;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class i extends Lambda implements Function1<DeserializedJsonView, RemovedHtmlElement> {

            /* JADX INFO: renamed from: e */
            public static final i f5973e = new i();

            public i() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RemovedHtmlElement invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                Long lMo13963a = view.mo13963a("creationTime");
                return new RemovedHtmlElement(lMo13963a != null ? lMo13963a.longValue() : 0L);
            }
        }

        /* JADX INFO: renamed from: K1.a$f$j */
        /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LK1/a$h;", "a", "(Lc4/a;)LK1/a$h;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class j extends Lambda implements Function1<DeserializedJsonView, ModifiedCookie> {

            /* JADX INFO: renamed from: e */
            public static final j f5974e = new j();

            public j() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ModifiedCookie invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                Long lMo13963a = view.mo13963a("creationTime");
                return new ModifiedCookie(lMo13963a != null ? lMo13963a.longValue() : 0L);
            }
        }

        public Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FilteringLogEvent_N92_fabac9d7 mo0a(DeserializedJsonView view) {
            String str;
            Intrinsics3.m34267g(view, "view");
            List<String> listMo13971i = view.mo13971i();
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i10 = 1;
            long j10 = 0;
            if (listMo13971i == null || (str = (String) _Collections.m28216n0(listMo13971i)) == null) {
                return new BlockedGQuicRequest(j10, i10, defaultConstructorMarker);
            }
            switch (str.hashCode()) {
                case -2041584977:
                    if (str.equals("processedProxyRequest")) {
                        ProcessedProxyRequest processedProxyRequest = (ProcessedProxyRequest) view.mo13973k(str, h.f5972e);
                        return processedProxyRequest == null ? new ProcessedProxyRequest(j10, i10, defaultConstructorMarker) : processedProxyRequest;
                    }
                    break;
                case -1028885240:
                    if (str.equals("bypassedRequest")) {
                        BypassedRequest bypassedRequest = (BypassedRequest) view.mo13973k(str, C10941f.f5970e);
                        return bypassedRequest == null ? new BypassedRequest(j10, i10, defaultConstructorMarker) : bypassedRequest;
                    }
                    break;
                case -315621747:
                    if (str.equals("modifiedCookie")) {
                        ModifiedCookie modifiedCookie = (ModifiedCookie) view.mo13973k(str, j.f5974e);
                        return modifiedCookie == null ? new ModifiedCookie(j10, i10, defaultConstructorMarker) : modifiedCookie;
                    }
                    break;
                case -39673374:
                    if (str.equals("whitelistedByNetworkRuleRequest")) {
                        WhitelistedByNetworkRuleRequest whitelistedByNetworkRuleRequest = (WhitelistedByNetworkRuleRequest) view.mo13973k(str, g.f5971e);
                        return whitelistedByNetworkRuleRequest == null ? new WhitelistedByNetworkRuleRequest(j10, i10, defaultConstructorMarker) : whitelistedByNetworkRuleRequest;
                    }
                    break;
                case 2297256:
                    if (str.equals("blockedByNetworkRuleRequest")) {
                        BlockedByNetworkRuleRequest blockedByNetworkRuleRequest = (BlockedByNetworkRuleRequest) view.mo13973k(str, c.f5967e);
                        return blockedByNetworkRuleRequest == null ? new BlockedByNetworkRuleRequest(j10, i10, defaultConstructorMarker) : blockedByNetworkRuleRequest;
                    }
                    break;
                case 442653777:
                    if (str.equals("removedHtmlElement")) {
                        RemovedHtmlElement removedHtmlElement = (RemovedHtmlElement) view.mo13973k(str, i.f5973e);
                        return removedHtmlElement == null ? new RemovedHtmlElement(j10, i10, defaultConstructorMarker) : removedHtmlElement;
                    }
                    break;
                case 957934486:
                    if (str.equals("blockedGQuicRequest")) {
                        BlockedGQuicRequest blockedGQuicRequest = (BlockedGQuicRequest) view.mo13973k(str, d.f5968e);
                        return blockedGQuicRequest == null ? new BlockedGQuicRequest(j10, i10, defaultConstructorMarker) : blockedGQuicRequest;
                    }
                    break;
                case 1516353257:
                    if (str.equals("blockedStunRequest")) {
                        BlockedStunRequest blockedStunRequest = (BlockedStunRequest) view.mo13973k(str, e.f5969e);
                        return blockedStunRequest == null ? new BlockedStunRequest(j10, i10, defaultConstructorMarker) : blockedStunRequest;
                    }
                    break;
                case 1613558668:
                    if (str.equals("blockedByFirewallRequest")) {
                        BlockedByFirewallRequest blockedByFirewallRequest = (BlockedByFirewallRequest) view.mo13973k(str, b.f5966e);
                        return blockedByFirewallRequest == null ? new BlockedByFirewallRequest(j10, i10, defaultConstructorMarker) : blockedByFirewallRequest;
                    }
                    break;
                case 1892062502:
                    if (str.equals("dnsRequest")) {
                        DnsRequest dnsRequest = (DnsRequest) view.mo13973k(str, a.f5965e);
                        return dnsRequest == null ? new DnsRequest(j10, i10, defaultConstructorMarker) : dnsRequest;
                    }
                    break;
            }
            return new BlockedGQuicRequest(j10, i10, defaultConstructorMarker);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: K1.a$g, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LK1/a$g;", "LK1/a;", "", "startTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public /* synthetic */ DnsRequest(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0L : j10);
        }

        public DnsRequest(long j10) {
            super(null);
            this.startTime = j10;
        }
    }

    /* JADX INFO: renamed from: K1.a$h, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LK1/a$h;", "LK1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public /* synthetic */ ModifiedCookie(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0L : j10);
        }

        public ModifiedCookie(long j10) {
            super(null);
            this.creationTime = j10;
        }
    }

    /* JADX INFO: renamed from: K1.a$i, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LK1/a$i;", "LK1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public /* synthetic */ ProcessedProxyRequest(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0L : j10);
        }

        public ProcessedProxyRequest(long j10) {
            super(null);
            this.creationTime = j10;
        }
    }

    /* JADX INFO: renamed from: K1.a$j, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LK1/a$j;", "LK1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public /* synthetic */ RemovedHtmlElement(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0L : j10);
        }

        public RemovedHtmlElement(long j10) {
            super(null);
            this.creationTime = j10;
        }
    }

    /* JADX INFO: renamed from: K1.a$k, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LK1/a$k;", "LK1/a;", "", "creationTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "a", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public /* synthetic */ WhitelistedByNetworkRuleRequest(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0L : j10);
        }

        public WhitelistedByNetworkRuleRequest(long j10) {
            super(null);
            this.creationTime = j10;
        }
    }

    /* JADX INFO: renamed from: K1.a$l */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<SerializedJsonView, Unit> {
        public l() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m7068a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13998f("startTime", Long.valueOf(((DnsRequest) FilteringLogEvent_N92_fabac9d7.this).getStartTime()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m7068a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: K1.a$m */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<SerializedJsonView, Unit> {
        public m() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m7069a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13998f("creationTime", Long.valueOf(((BlockedByFirewallRequest) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m7069a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: K1.a$n */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements Function1<SerializedJsonView, Unit> {
        public n() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m7070a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13998f("creationTime", Long.valueOf(((BlockedByNetworkRuleRequest) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m7070a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: K1.a$o */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements Function1<SerializedJsonView, Unit> {
        public o() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m7071a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13998f("creationTime", Long.valueOf(((BlockedGQuicRequest) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m7071a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: K1.a$p */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements Function1<SerializedJsonView, Unit> {
        public p() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m7072a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13998f("creationTime", Long.valueOf(((BlockedStunRequest) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m7072a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: K1.a$q */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements Function1<SerializedJsonView, Unit> {
        public q() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m7073a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13998f("creationTime", Long.valueOf(((BypassedRequest) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m7073a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: K1.a$r */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements Function1<SerializedJsonView, Unit> {
        public r() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m7074a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13998f("creationTime", Long.valueOf(((WhitelistedByNetworkRuleRequest) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m7074a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: K1.a$s */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements Function1<SerializedJsonView, Unit> {
        public s() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m7075a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13998f("creationTime", Long.valueOf(((ProcessedProxyRequest) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m7075a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: K1.a$t */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements Function1<SerializedJsonView, Unit> {
        public t() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m7076a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13998f("creationTime", Long.valueOf(((RemovedHtmlElement) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m7076a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: K1.a$u */
    /* JADX INFO: compiled from: FilteringLogEvent_N92_fabac9d7.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements Function1<SerializedJsonView, Unit> {
        public u() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m7077a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13998f("creationTime", Long.valueOf(((ModifiedCookie) FilteringLogEvent_N92_fabac9d7.this).getCreationTime()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m7077a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    public FilteringLogEvent_N92_fabac9d7() {
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        if (this instanceof BlockedByFirewallRequest) {
            view.mo13994b("blockedByFirewallRequest", new m());
            return;
        }
        if (this instanceof BlockedByNetworkRuleRequest) {
            view.mo13994b("blockedByNetworkRuleRequest", new n());
            return;
        }
        if (this instanceof BlockedGQuicRequest) {
            view.mo13994b("blockedGQuicRequest", new o());
            return;
        }
        if (this instanceof BlockedStunRequest) {
            view.mo13994b("blockedStunRequest", new p());
            return;
        }
        if (this instanceof BypassedRequest) {
            view.mo13994b("bypassedRequest", new q());
            return;
        }
        if (this instanceof WhitelistedByNetworkRuleRequest) {
            view.mo13994b("whitelistedByNetworkRuleRequest", new r());
            return;
        }
        if (this instanceof ProcessedProxyRequest) {
            view.mo13994b("processedProxyRequest", new s());
            return;
        }
        if (this instanceof RemovedHtmlElement) {
            view.mo13994b("removedHtmlElement", new t());
        } else if (this instanceof ModifiedCookie) {
            view.mo13994b("modifiedCookie", new u());
        } else if (this instanceof DnsRequest) {
            view.mo13994b("dnsRequest", new l());
        }
    }

    public /* synthetic */ FilteringLogEvent_N92_fabac9d7(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
