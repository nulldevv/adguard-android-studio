package p546z1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.TrialExpirationPeriod;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z1.r, reason: use source file name and from toString */
/* JADX INFO: compiled from: TrialExpirationNotification.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\rB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, m34209d2 = {"Lz1/r;", "LX3/b;", "Lcom/adguard/android/storage/TrialExpirationPeriod;", "type", "", "time", "<init>", "(Lcom/adguard/android/storage/TrialExpirationPeriod;J)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "a", "(Lcom/adguard/android/storage/TrialExpirationPeriod;J)Lz1/r;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/adguard/android/storage/TrialExpirationPeriod;", DateTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/storage/TrialExpirationPeriod;", IntegerTokenConverter.CONVERTER_KEY, "J", "c", "()J", "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class TrialExpirationNotification implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final TrialExpirationPeriod type;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final long time;

    /* JADX INFO: renamed from: z1.r$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TrialExpirationNotification.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lz1/r$a;", "LX3/a;", "Lz1/r;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lz1/r;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<TrialExpirationNotification> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TrialExpirationNotification mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            String strMo13978p = view.mo13978p("type");
            TrialExpirationPeriod trialExpirationPeriod = null;
            if (strMo13978p != null) {
                for (TrialExpirationPeriod trialExpirationPeriod2 : TrialExpirationPeriod.values()) {
                    if (Intrinsics3.m34262b(trialExpirationPeriod2.name(), strMo13978p)) {
                        trialExpirationPeriod = trialExpirationPeriod2;
                        break;
                    }
                }
            }
            Long lMo13963a = view.mo13963a("time");
            return new TrialExpirationNotification(trialExpirationPeriod, lMo13963a != null ? lMo13963a.longValue() : 0L);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public TrialExpirationNotification(TrialExpirationPeriod trialExpirationPeriod, long j10) {
        this.type = trialExpirationPeriod;
        this.time = j10;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ TrialExpirationNotification m40693b(TrialExpirationNotification trialExpirationNotification, TrialExpirationPeriod trialExpirationPeriod, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            trialExpirationPeriod = trialExpirationNotification.type;
        }
        if ((i10 & 2) != 0) {
            j10 = trialExpirationNotification.time;
        }
        return trialExpirationNotification.m40694a(trialExpirationPeriod, j10);
    }

    /* JADX INFO: renamed from: a */
    public final TrialExpirationNotification m40694a(TrialExpirationPeriod type, long time) {
        return new TrialExpirationNotification(type, time);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final TrialExpirationPeriod getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrialExpirationNotification)) {
            return false;
        }
        TrialExpirationNotification trialExpirationNotification = (TrialExpirationNotification) other;
        return this.type == trialExpirationNotification.type && this.time == trialExpirationNotification.time;
    }

    public int hashCode() {
        TrialExpirationPeriod trialExpirationPeriod = this.type;
        return ((trialExpirationPeriod == null ? 0 : trialExpirationPeriod.hashCode()) * 31) + Long.hashCode(this.time);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        TrialExpirationPeriod trialExpirationPeriod = this.type;
        if (trialExpirationPeriod != null) {
            view.mo13997e("type", trialExpirationPeriod.name());
        }
        view.mo13998f("time", Long.valueOf(this.time));
    }

    public String toString() {
        return "TrialExpirationNotification(type=" + this.type + ", time=" + this.time + ")";
    }
}
