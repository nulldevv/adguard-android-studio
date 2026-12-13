package p111L0;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Date;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L0.f, reason: use source file name and from toString */
/* JADX INFO: compiled from: MobileStatusResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b*\b\u0086\b\u0018\u0000 L2\u00020\u0001:\u0001CB\u0081\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010/\u001a\u0004\b0\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b'\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\"R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b9\u00107\u001a\u0004\b:\u0010\"R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b+\u0010=R\u0017\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b>\u0010<\u001a\u0004\b2\u0010=R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b?\u0010/\u001a\u0004\b@\u0010 R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b1\u0010GR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K¨\u0006M"}, m34209d2 = {"LL0/f;", "LX3/b;", "LL0/e;", NotificationCompat.CATEGORY_STATUS, "LL0/c;", "licenseKeyStatus", "", "licenseKey", "licenseKeyOwner", "LL0/d;", "licenseType", "", "licenseDevicesCount", "licenseMaxDevicesCount", "", "lifetime", "trial", "countryCode", "Ljava/util/Date;", "expirationDate", "LL0/g;", "subscriptionStatusResponse", "LL0/a;", "extTrialInfo", "<init>", "(LL0/e;LL0/c;Ljava/lang/String;Ljava/lang/String;LL0/d;IIZZLjava/lang/String;Ljava/util/Date;LL0/g;LL0/a;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "LL0/e;", "j", "()LL0/e;", IntegerTokenConverter.CONVERTER_KEY, "LL0/c;", "f", "()LL0/c;", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "k", "l", "LL0/d;", "h", "()LL0/d;", "m", "I", "c", "n", "g", "o", "Z", "()Z", "p", "q", "getCountryCode", "r", "Ljava/util/Date;", "a", "()Ljava/util/Date;", "s", "LL0/g;", "()LL0/g;", "t", "LL0/a;", "b", "()LL0/a;", "u", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class MobileStatusResponse implements JsonSerializable2 {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final MobileStatus status;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final LicenseKeyStatus licenseKeyStatus;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String licenseKey;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String licenseKeyOwner;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final MobileLicenseType licenseType;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final int licenseDevicesCount;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final int licenseMaxDevicesCount;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final boolean lifetime;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final boolean trial;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final String countryCode;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final Date expirationDate;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final SubscriptionStatusResponse subscriptionStatusResponse;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final ExtTrialInfo extTrialInfo;

    /* JADX INFO: renamed from: L0.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MobileStatusResponse.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LL0/f$a;", "LX3/a;", "LL0/f;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LL0/f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<MobileStatusResponse> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MobileStatusResponse mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            MobileStatus mobileStatusM7377a = MobileStatus.INSTANCE.m7377a(view.mo13978p(NotificationCompat.CATEGORY_STATUS));
            LicenseKeyStatus licenseKeyStatusM7375a = LicenseKeyStatus.INSTANCE.m7375a(view.mo13978p("license_status"));
            String strMo13978p = view.mo13978p("license_key");
            String strMo13978p2 = view.mo13978p("license_key_owner");
            MobileLicenseType mobileLicenseTypeM7376a = MobileLicenseType.INSTANCE.m7376a(view.mo13978p("license_type"));
            Integer numMo13964b = view.mo13964b("license_devices_count");
            int iIntValue = numMo13964b != null ? numMo13964b.intValue() : 0;
            Integer numMo13964b2 = view.mo13964b("license_max_devices_count");
            int iIntValue2 = numMo13964b2 != null ? numMo13964b2.intValue() : 0;
            Boolean boolMo13969g = view.mo13969g("lifetime");
            boolean zBooleanValue = boolMo13969g != null ? boolMo13969g.booleanValue() : false;
            Boolean boolMo13969g2 = view.mo13969g("license_trial");
            boolean zBooleanValue2 = boolMo13969g2 != null ? boolMo13969g2.booleanValue() : false;
            String strMo13978p3 = view.mo13978p("country_code");
            Long lMo13963a = view.mo13963a("expiration_time_millis");
            return new MobileStatusResponse(mobileStatusM7377a, licenseKeyStatusM7375a, strMo13978p, strMo13978p2, mobileLicenseTypeM7376a, iIntValue, iIntValue2, zBooleanValue, zBooleanValue2, strMo13978p3, lMo13963a != null ? new Date(lMo13963a.longValue()) : null, (SubscriptionStatusResponse) view.mo13979q("subscription", SubscriptionStatusResponse.INSTANCE), (ExtTrialInfo) view.mo13979q("ext_trial_info", ExtTrialInfo.INSTANCE));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public MobileStatusResponse(MobileStatus mobileStatus, LicenseKeyStatus licenseKeyStatus, String str, String str2, MobileLicenseType mobileLicenseType, int i10, int i11, boolean z9, boolean z10, String str3, Date date, SubscriptionStatusResponse subscriptionStatusResponse, ExtTrialInfo extTrialInfo) {
        this.status = mobileStatus;
        this.licenseKeyStatus = licenseKeyStatus;
        this.licenseKey = str;
        this.licenseKeyOwner = str2;
        this.licenseType = mobileLicenseType;
        this.licenseDevicesCount = i10;
        this.licenseMaxDevicesCount = i11;
        this.lifetime = z9;
        this.trial = z10;
        this.countryCode = str3;
        this.expirationDate = date;
        this.subscriptionStatusResponse = subscriptionStatusResponse;
        this.extTrialInfo = extTrialInfo;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Date getExpirationDate() {
        return this.expirationDate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ExtTrialInfo getExtTrialInfo() {
        return this.extTrialInfo;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getLicenseDevicesCount() {
        return this.licenseDevicesCount;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLicenseKey() {
        return this.licenseKey;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLicenseKeyOwner() {
        return this.licenseKeyOwner;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileStatusResponse)) {
            return false;
        }
        MobileStatusResponse mobileStatusResponse = (MobileStatusResponse) other;
        return this.status == mobileStatusResponse.status && this.licenseKeyStatus == mobileStatusResponse.licenseKeyStatus && Intrinsics3.m34262b(this.licenseKey, mobileStatusResponse.licenseKey) && Intrinsics3.m34262b(this.licenseKeyOwner, mobileStatusResponse.licenseKeyOwner) && this.licenseType == mobileStatusResponse.licenseType && this.licenseDevicesCount == mobileStatusResponse.licenseDevicesCount && this.licenseMaxDevicesCount == mobileStatusResponse.licenseMaxDevicesCount && this.lifetime == mobileStatusResponse.lifetime && this.trial == mobileStatusResponse.trial && Intrinsics3.m34262b(this.countryCode, mobileStatusResponse.countryCode) && Intrinsics3.m34262b(this.expirationDate, mobileStatusResponse.expirationDate) && Intrinsics3.m34262b(this.subscriptionStatusResponse, mobileStatusResponse.subscriptionStatusResponse) && Intrinsics3.m34262b(this.extTrialInfo, mobileStatusResponse.extTrialInfo);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final LicenseKeyStatus getLicenseKeyStatus() {
        return this.licenseKeyStatus;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getLicenseMaxDevicesCount() {
        return this.licenseMaxDevicesCount;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final MobileLicenseType getLicenseType() {
        return this.licenseType;
    }

    public int hashCode() {
        MobileStatus mobileStatus = this.status;
        int iHashCode = (mobileStatus == null ? 0 : mobileStatus.hashCode()) * 31;
        LicenseKeyStatus licenseKeyStatus = this.licenseKeyStatus;
        int iHashCode2 = (iHashCode + (licenseKeyStatus == null ? 0 : licenseKeyStatus.hashCode())) * 31;
        String str = this.licenseKey;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.licenseKeyOwner;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        MobileLicenseType mobileLicenseType = this.licenseType;
        int iHashCode5 = (((((((((iHashCode4 + (mobileLicenseType == null ? 0 : mobileLicenseType.hashCode())) * 31) + Integer.hashCode(this.licenseDevicesCount)) * 31) + Integer.hashCode(this.licenseMaxDevicesCount)) * 31) + Boolean.hashCode(this.lifetime)) * 31) + Boolean.hashCode(this.trial)) * 31;
        String str3 = this.countryCode;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Date date = this.expirationDate;
        int iHashCode7 = (iHashCode6 + (date == null ? 0 : date.hashCode())) * 31;
        SubscriptionStatusResponse subscriptionStatusResponse = this.subscriptionStatusResponse;
        int iHashCode8 = (iHashCode7 + (subscriptionStatusResponse == null ? 0 : subscriptionStatusResponse.hashCode())) * 31;
        ExtTrialInfo extTrialInfo = this.extTrialInfo;
        return iHashCode8 + (extTrialInfo != null ? extTrialInfo.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getLifetime() {
        return this.lifetime;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final MobileStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final SubscriptionStatusResponse getSubscriptionStatusResponse() {
        return this.subscriptionStatusResponse;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getTrial() {
        return this.trial;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e("license_key", this.licenseKey);
        view.mo13997e("license_key_owner", this.licenseKeyOwner);
        view.mo14002j("license_devices_count", Integer.valueOf(this.licenseDevicesCount));
        view.mo14002j("license_max_devices_count", Integer.valueOf(this.licenseMaxDevicesCount));
        view.mo14007o("lifetime", Boolean.valueOf(this.lifetime));
        view.mo14007o("license_trial", Boolean.valueOf(this.trial));
        view.mo13997e("country_code", this.countryCode);
        Date date = this.expirationDate;
        view.mo13998f("expiration_time_millis", date != null ? Long.valueOf(date.getTime()) : null);
        SubscriptionStatusResponse subscriptionStatusResponse = this.subscriptionStatusResponse;
        if (subscriptionStatusResponse != null) {
            view.mo13995c("subscription", subscriptionStatusResponse);
        }
        ExtTrialInfo extTrialInfo = this.extTrialInfo;
        if (extTrialInfo != null) {
            view.mo13995c("ext_trial_info", extTrialInfo);
        }
        LicenseKeyStatus licenseKeyStatus = this.licenseKeyStatus;
        if (licenseKeyStatus != null) {
            view.mo13997e("license_key_status", licenseKeyStatus.getWire());
        }
        MobileLicenseType mobileLicenseType = this.licenseType;
        if (mobileLicenseType != null) {
            view.mo13997e("license_type", mobileLicenseType.getWire());
        }
        MobileStatus mobileStatus = this.status;
        if (mobileStatus != null) {
            view.mo13997e(NotificationCompat.CATEGORY_STATUS, mobileStatus.getWire());
        }
    }

    public String toString() {
        return "MobileStatusResponse(status=" + this.status + ", licenseKeyStatus=" + this.licenseKeyStatus + ", licenseKey=" + this.licenseKey + ", licenseKeyOwner=" + this.licenseKeyOwner + ", licenseType=" + this.licenseType + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ", lifetime=" + this.lifetime + ", trial=" + this.trial + ", countryCode=" + this.countryCode + ", expirationDate=" + this.expirationDate + ", subscriptionStatusResponse=" + this.subscriptionStatusResponse + ", extTrialInfo=" + this.extTrialInfo + ")";
    }
}
