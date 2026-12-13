package p546z1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.LicenseExpirationPeriod;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z1.j, reason: use source file name and from toString */
/* JADX INFO: compiled from: LicenseExpirationNotification.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\rB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, m34209d2 = {"Lz1/j;", "LX3/b;", "Lcom/adguard/android/storage/LicenseExpirationPeriod;", "type", "", "time", "<init>", "(Lcom/adguard/android/storage/LicenseExpirationPeriod;J)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "a", "(Lcom/adguard/android/storage/LicenseExpirationPeriod;J)Lz1/j;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/adguard/android/storage/LicenseExpirationPeriod;", DateTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/storage/LicenseExpirationPeriod;", IntegerTokenConverter.CONVERTER_KEY, "J", "c", "()J", "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class LicenseExpirationNotification implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final LicenseExpirationPeriod type;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final long time;

    /* JADX INFO: renamed from: z1.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LicenseExpirationNotification.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lz1/j$a;", "LX3/a;", "Lz1/j;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lz1/j;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<LicenseExpirationNotification> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LicenseExpirationNotification mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            String strMo13978p = view.mo13978p("type");
            LicenseExpirationPeriod licenseExpirationPeriod = null;
            if (strMo13978p != null) {
                for (LicenseExpirationPeriod licenseExpirationPeriod2 : LicenseExpirationPeriod.values()) {
                    if (Intrinsics3.m34262b(licenseExpirationPeriod2.name(), strMo13978p)) {
                        licenseExpirationPeriod = licenseExpirationPeriod2;
                        break;
                    }
                }
            }
            Long lMo13963a = view.mo13963a("time");
            return new LicenseExpirationNotification(licenseExpirationPeriod, lMo13963a != null ? lMo13963a.longValue() : 0L);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public LicenseExpirationNotification(LicenseExpirationPeriod licenseExpirationPeriod, long j10) {
        this.type = licenseExpirationPeriod;
        this.time = j10;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ LicenseExpirationNotification m40643b(LicenseExpirationNotification licenseExpirationNotification, LicenseExpirationPeriod licenseExpirationPeriod, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            licenseExpirationPeriod = licenseExpirationNotification.type;
        }
        if ((i10 & 2) != 0) {
            j10 = licenseExpirationNotification.time;
        }
        return licenseExpirationNotification.m40644a(licenseExpirationPeriod, j10);
    }

    /* JADX INFO: renamed from: a */
    public final LicenseExpirationNotification m40644a(LicenseExpirationPeriod type, long time) {
        return new LicenseExpirationNotification(type, time);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final LicenseExpirationPeriod getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LicenseExpirationNotification)) {
            return false;
        }
        LicenseExpirationNotification licenseExpirationNotification = (LicenseExpirationNotification) other;
        return this.type == licenseExpirationNotification.type && this.time == licenseExpirationNotification.time;
    }

    public int hashCode() {
        LicenseExpirationPeriod licenseExpirationPeriod = this.type;
        return ((licenseExpirationPeriod == null ? 0 : licenseExpirationPeriod.hashCode()) * 31) + Long.hashCode(this.time);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        LicenseExpirationPeriod licenseExpirationPeriod = this.type;
        if (licenseExpirationPeriod != null) {
            view.mo13997e("type", licenseExpirationPeriod.name());
        }
        view.mo13998f("time", Long.valueOf(this.time));
    }

    public String toString() {
        return "LicenseExpirationNotification(type=" + this.type + ", time=" + this.time + ")";
    }
}
