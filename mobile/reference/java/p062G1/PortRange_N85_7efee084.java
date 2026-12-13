package p062G1;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G1.w, reason: use source file name and from toString */
/* JADX INFO: compiled from: PortRange_N85_7efee084.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0012¢\u0006\u0004\b\u0005\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0011¨\u0006\u001e"}, m34209d2 = {"LG1/w;", "LX3/b;", "", "firstPort", "lastPort", "<init>", "(II)V", "()V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "I", "getFirstPort", IntegerTokenConverter.CONVERTER_KEY, "getLastPort", "j", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class PortRange_N85_7efee084 implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int firstPort;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final int lastPort;

    /* JADX INFO: renamed from: G1.w$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PortRange_N85_7efee084.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LG1/w$a;", "LX3/a;", "LG1/w;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LG1/w;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<PortRange_N85_7efee084> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PortRange_N85_7efee084 mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Integer numMo13964b = view.mo13964b("firstPort");
            int iIntValue = numMo13964b != null ? numMo13964b.intValue() : 0;
            Integer numMo13964b2 = view.mo13964b("lastPort");
            return new PortRange_N85_7efee084(iIntValue, numMo13964b2 != null ? numMo13964b2.intValue() : 0);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PortRange_N85_7efee084(int i10, int i11) {
        this.firstPort = i10;
        this.lastPort = i11;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortRange_N85_7efee084)) {
            return false;
        }
        PortRange_N85_7efee084 portRange_N85_7efee084 = (PortRange_N85_7efee084) other;
        return this.firstPort == portRange_N85_7efee084.firstPort && this.lastPort == portRange_N85_7efee084.lastPort;
    }

    public int hashCode() {
        return (Integer.hashCode(this.firstPort) * 31) + Integer.hashCode(this.lastPort);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14002j("firstPort", Integer.valueOf(this.firstPort));
        view.mo14002j("lastPort", Integer.valueOf(this.lastPort));
    }

    public String toString() {
        return "PortRange_N85_7efee084(firstPort=" + this.firstPort + ", lastPort=" + this.lastPort + ")";
    }

    public PortRange_N85_7efee084() {
        this(0, 0);
    }
}
