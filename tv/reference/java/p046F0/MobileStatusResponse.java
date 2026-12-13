package p046F0;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Date;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F0.f, reason: use source file name and from toString */
/* JADX INFO: compiled from: MobileStatusResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b*\b\u0086\b\u0018\u0000 L2\u00020\u0001:\u0001CB\u0081\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010/\u001a\u0004\b0\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b'\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\"R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b9\u00107\u001a\u0004\b:\u0010\"R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b+\u0010=R\u0017\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b>\u0010<\u001a\u0004\b2\u0010=R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b?\u0010/\u001a\u0004\b@\u0010 R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b1\u0010GR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K¨\u0006M"}, m19802d2 = {"LF0/f;", "La3/b;", "LF0/e;", NotificationCompat.CATEGORY_STATUS, "LF0/c;", "licenseKeyStatus", "", "licenseKey", "licenseKeyOwner", "LF0/d;", "licenseType", "", "licenseDevicesCount", "licenseMaxDevicesCount", "", "lifetime", "trial", "countryCode", "Ljava/util/Date;", "expirationDate", "LF0/g;", "subscriptionStatusResponse", "LF0/a;", "extTrialInfo", "<init>", "(LF0/e;LF0/c;Ljava/lang/String;Ljava/lang/String;LF0/d;IIZZLjava/lang/String;Ljava/util/Date;LF0/g;LF0/a;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "LF0/e;", "j", "()LF0/e;", IntegerTokenConverter.CONVERTER_KEY, "LF0/c;", "f", "()LF0/c;", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "k", "l", "LF0/d;", "h", "()LF0/d;", "m", "I", "c", "n", "g", "o", "Z", "()Z", "p", "q", "getCountryCode", "r", "Ljava/util/Date;", "a", "()Ljava/util/Date;", "s", "LF0/g;", "()LF0/g;", "t", "LF0/a;", "b", "()LF0/a;", "u", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: F0.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MobileStatusResponse.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LF0/f$a;", "La3/a;", "LF0/f;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LF0/f;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<MobileStatusResponse> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MobileStatusResponse mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            MobileStatus mobileStatusM1463a = MobileStatus.INSTANCE.m1463a(view.mo10221o(NotificationCompat.CATEGORY_STATUS));
            LicenseKeyStatus licenseKeyStatusM1461a = LicenseKeyStatus.INSTANCE.m1461a(view.mo10221o("license_status"));
            String strMo10221o = view.mo10221o("license_key");
            String strMo10221o2 = view.mo10221o("license_key_owner");
            MobileLicenseType mobileLicenseTypeM1462a = MobileLicenseType.INSTANCE.m1462a(view.mo10221o("license_type"));
            Integer numMo10208b = view.mo10208b("license_devices_count");
            int iIntValue = numMo10208b != null ? numMo10208b.intValue() : 0;
            Integer numMo10208b2 = view.mo10208b("license_max_devices_count");
            int iIntValue2 = numMo10208b2 != null ? numMo10208b2.intValue() : 0;
            Boolean boolMo10213g = view.mo10213g("lifetime");
            boolean zBooleanValue = boolMo10213g != null ? boolMo10213g.booleanValue() : false;
            Boolean boolMo10213g2 = view.mo10213g("license_trial");
            boolean zBooleanValue2 = boolMo10213g2 != null ? boolMo10213g2.booleanValue() : false;
            String strMo10221o3 = view.mo10221o("country_code");
            Long lMo10207a = view.mo10207a("expiration_time_millis");
            return new MobileStatusResponse(mobileStatusM1463a, licenseKeyStatusM1461a, strMo10221o, strMo10221o2, mobileLicenseTypeM1462a, iIntValue, iIntValue2, zBooleanValue, zBooleanValue2, strMo10221o3, lMo10207a != null ? new Date(lMo10207a.longValue()) : null, (SubscriptionStatusResponse) view.mo10222p("subscription", SubscriptionStatusResponse.INSTANCE), (ExtTrialInfo) view.mo10222p("ext_trial_info", ExtTrialInfo.INSTANCE));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public MobileStatusResponse(MobileStatus mobileStatus, LicenseKeyStatus licenseKeyStatus, String str, String str2, MobileLicenseType mobileLicenseType, int i9, int i10, boolean z9, boolean z10, String str3, Date date, SubscriptionStatusResponse subscriptionStatusResponse, ExtTrialInfo extTrialInfo) {
        this.status = mobileStatus;
        this.licenseKeyStatus = licenseKeyStatus;
        this.licenseKey = str;
        this.licenseKeyOwner = str2;
        this.licenseType = mobileLicenseType;
        this.licenseDevicesCount = i9;
        this.licenseMaxDevicesCount = i10;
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
        return this.status == mobileStatusResponse.status && this.licenseKeyStatus == mobileStatusResponse.licenseKeyStatus && Intrinsics.m19854a(this.licenseKey, mobileStatusResponse.licenseKey) && Intrinsics.m19854a(this.licenseKeyOwner, mobileStatusResponse.licenseKeyOwner) && this.licenseType == mobileStatusResponse.licenseType && this.licenseDevicesCount == mobileStatusResponse.licenseDevicesCount && this.licenseMaxDevicesCount == mobileStatusResponse.licenseMaxDevicesCount && this.lifetime == mobileStatusResponse.lifetime && this.trial == mobileStatusResponse.trial && Intrinsics.m19854a(this.countryCode, mobileStatusResponse.countryCode) && Intrinsics.m19854a(this.expirationDate, mobileStatusResponse.expirationDate) && Intrinsics.m19854a(this.subscriptionStatusResponse, mobileStatusResponse.subscriptionStatusResponse) && Intrinsics.m19854a(this.extTrialInfo, mobileStatusResponse.extTrialInfo);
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

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10236b("license_key", this.licenseKey);
        view.mo10236b("license_key_owner", this.licenseKeyOwner);
        view.mo10241g("license_devices_count", Integer.valueOf(this.licenseDevicesCount));
        view.mo10241g("license_max_devices_count", Integer.valueOf(this.licenseMaxDevicesCount));
        view.mo10246l("lifetime", Boolean.valueOf(this.lifetime));
        view.mo10246l("license_trial", Boolean.valueOf(this.trial));
        view.mo10236b("country_code", this.countryCode);
        Date date = this.expirationDate;
        view.mo10237c("expiration_time_millis", date != null ? Long.valueOf(date.getTime()) : null);
        SubscriptionStatusResponse subscriptionStatusResponse = this.subscriptionStatusResponse;
        if (subscriptionStatusResponse != null) {
            view.mo10248n("subscription", subscriptionStatusResponse);
        }
        ExtTrialInfo extTrialInfo = this.extTrialInfo;
        if (extTrialInfo != null) {
            view.mo10248n("ext_trial_info", extTrialInfo);
        }
        LicenseKeyStatus licenseKeyStatus = this.licenseKeyStatus;
        if (licenseKeyStatus != null) {
            view.mo10236b("license_key_status", licenseKeyStatus.getWire());
        }
        MobileLicenseType mobileLicenseType = this.licenseType;
        if (mobileLicenseType != null) {
            view.mo10236b("license_type", mobileLicenseType.getWire());
        }
        MobileStatus mobileStatus = this.status;
        if (mobileStatus != null) {
            view.mo10236b(NotificationCompat.CATEGORY_STATUS, mobileStatus.getWire());
        }
    }

    public String toString() {
        return "MobileStatusResponse(status=" + this.status + ", licenseKeyStatus=" + this.licenseKeyStatus + ", licenseKey=" + this.licenseKey + ", licenseKeyOwner=" + this.licenseKeyOwner + ", licenseType=" + this.licenseType + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ", lifetime=" + this.lifetime + ", trial=" + this.trial + ", countryCode=" + this.countryCode + ", expirationDate=" + this.expirationDate + ", subscriptionStatusResponse=" + this.subscriptionStatusResponse + ", extTrialInfo=" + this.extTrialInfo + ")";
    }
}
