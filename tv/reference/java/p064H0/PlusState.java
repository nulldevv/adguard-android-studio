package p064H0;

import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p046F0.ExtTrialInfo;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p376m6.Unit;
import p386n6._Collections;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: H0.i, reason: use source file name */
/* JADX INFO: compiled from: PlusState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00022\u00020\u0001:\u0013\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0082\u0001\u000e\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"¨\u0006#"}, m19802d2 = {"LH0/i;", "La3/b;", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "LH0/i$a;", "LH0/i$b;", "LH0/i$c;", "LH0/i$d;", "LH0/i$e;", "LH0/i$f;", "LH0/i$i;", "LH0/i$j;", "LH0/i$k;", "LH0/i$n;", "LH0/i$o;", "LH0/i$p;", "LH0/i$s;", "LH0/i$t;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface PlusState extends JsonSerializable2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f1796e;

    /* JADX INFO: renamed from: H0.i$a */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LH0/i$a;", "LH0/i;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class a implements PlusState {

        /* JADX INFO: renamed from: e */
        public static final a f1780e = new a();

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 1349889580;
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m2147a(this, serializedJsonView);
        }

        public String toString() {
            return "BlockedApp";
        }
    }

    /* JADX INFO: renamed from: H0.i$b, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0011R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u0011R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010\u000f¨\u0006)"}, m19802d2 = {"LH0/i$b;", "LH0/i;", "", "licenseKey", "LH0/i$m;", "licenseType", "LH0/i$l;", "licenseDuration", "", "licenseDevicesCount", "licenseMaxDevicesCount", "licenseKeyOwner", "<init>", "(Ljava/lang/String;LH0/i$m;LH0/i$l;IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "a", IntegerTokenConverter.CONVERTER_KEY, "LH0/i$m;", "getLicenseType", "()LH0/i$m;", "j", "LH0/i$l;", "getLicenseDuration", "()LH0/i$l;", "k", "I", "getLicenseDevicesCount", "l", "getLicenseMaxDevicesCount", "m", "getLicenseKeyOwner", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class BlockedLicense implements PlusState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String licenseKey;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final m licenseType;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final l licenseDuration;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final int licenseDevicesCount;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final int licenseMaxDevicesCount;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final String licenseKeyOwner;

        public BlockedLicense(String licenseKey, m licenseType, l licenseDuration, int i9, int i10, String str) {
            Intrinsics.m19859f(licenseKey, "licenseKey");
            Intrinsics.m19859f(licenseType, "licenseType");
            Intrinsics.m19859f(licenseDuration, "licenseDuration");
            this.licenseKey = licenseKey;
            this.licenseType = licenseType;
            this.licenseDuration = licenseDuration;
            this.licenseDevicesCount = i9;
            this.licenseMaxDevicesCount = i10;
            this.licenseKeyOwner = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLicenseKey() {
            return this.licenseKey;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockedLicense)) {
                return false;
            }
            BlockedLicense blockedLicense = (BlockedLicense) other;
            return Intrinsics.m19854a(this.licenseKey, blockedLicense.licenseKey) && this.licenseType == blockedLicense.licenseType && Intrinsics.m19854a(this.licenseDuration, blockedLicense.licenseDuration) && this.licenseDevicesCount == blockedLicense.licenseDevicesCount && this.licenseMaxDevicesCount == blockedLicense.licenseMaxDevicesCount && Intrinsics.m19854a(this.licenseKeyOwner, blockedLicense.licenseKeyOwner);
        }

        public int hashCode() {
            int iHashCode = ((((((((this.licenseKey.hashCode() * 31) + this.licenseType.hashCode()) * 31) + this.licenseDuration.hashCode()) * 31) + Integer.hashCode(this.licenseDevicesCount)) * 31) + Integer.hashCode(this.licenseMaxDevicesCount)) * 31;
            String str = this.licenseKeyOwner;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m2147a(this, serializedJsonView);
        }

        public String toString() {
            return "BlockedLicense(licenseKey=" + this.licenseKey + ", licenseType=" + this.licenseType + ", licenseDuration=" + this.licenseDuration + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ", licenseKeyOwner=" + this.licenseKeyOwner + ")";
        }
    }

    /* JADX INFO: renamed from: H0.i$c, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u0011¨\u0006)"}, m19802d2 = {"LH0/i$c;", "LH0/i;", "", "licenseKey", "Ljava/util/Date;", "expirationDate", "licenseKeyOwner", "LF0/a;", "extTrialInfo", "", "licenseDevicesCount", "licenseMaxDevicesCount", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;LF0/a;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "a", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/Date;", "getExpirationDate", "()Ljava/util/Date;", "j", "getLicenseKeyOwner", "k", "LF0/a;", "getExtTrialInfo", "()LF0/a;", "l", "I", "getLicenseDevicesCount", "m", "getLicenseMaxDevicesCount", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class BlockedTrial implements PlusState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String licenseKey;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final Date expirationDate;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final String licenseKeyOwner;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final ExtTrialInfo extTrialInfo;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final int licenseDevicesCount;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final int licenseMaxDevicesCount;

        public BlockedTrial(String str, Date date, String str2, ExtTrialInfo extTrialInfo, int i9, int i10) {
            this.licenseKey = str;
            this.expirationDate = date;
            this.licenseKeyOwner = str2;
            this.extTrialInfo = extTrialInfo;
            this.licenseDevicesCount = i9;
            this.licenseMaxDevicesCount = i10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLicenseKey() {
            return this.licenseKey;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockedTrial)) {
                return false;
            }
            BlockedTrial blockedTrial = (BlockedTrial) other;
            return Intrinsics.m19854a(this.licenseKey, blockedTrial.licenseKey) && Intrinsics.m19854a(this.expirationDate, blockedTrial.expirationDate) && Intrinsics.m19854a(this.licenseKeyOwner, blockedTrial.licenseKeyOwner) && Intrinsics.m19854a(this.extTrialInfo, blockedTrial.extTrialInfo) && this.licenseDevicesCount == blockedTrial.licenseDevicesCount && this.licenseMaxDevicesCount == blockedTrial.licenseMaxDevicesCount;
        }

        public int hashCode() {
            String str = this.licenseKey;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Date date = this.expirationDate;
            int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
            String str2 = this.licenseKeyOwner;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            ExtTrialInfo extTrialInfo = this.extTrialInfo;
            return ((((iHashCode3 + (extTrialInfo != null ? extTrialInfo.hashCode() : 0)) * 31) + Integer.hashCode(this.licenseDevicesCount)) * 31) + Integer.hashCode(this.licenseMaxDevicesCount);
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m2147a(this, serializedJsonView);
        }

        public String toString() {
            return "BlockedTrial(licenseKey=" + this.licenseKey + ", expirationDate=" + this.expirationDate + ", licenseKeyOwner=" + this.licenseKeyOwner + ", extTrialInfo=" + this.extTrialInfo + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ")";
        }
    }

    /* JADX INFO: renamed from: H0.i$d */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LH0/i$d;", "LH0/i;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class d implements PlusState {

        /* JADX INFO: renamed from: e */
        public static final d f1793e = new d();

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return 90656837;
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m2147a(this, serializedJsonView);
        }

        public String toString() {
            return "CachedFree";
        }
    }

    /* JADX INFO: renamed from: H0.i$e, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m19802d2 = {"LH0/i$e;", "LH0/i;", "", "licenseKey", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class CachedPaid implements PlusState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String licenseKey;

        /* JADX WARN: Multi-variable type inference failed */
        public CachedPaid() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLicenseKey() {
            return this.licenseKey;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CachedPaid) && Intrinsics.m19854a(this.licenseKey, ((CachedPaid) other).licenseKey);
        }

        public int hashCode() {
            return this.licenseKey.hashCode();
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m2147a(this, serializedJsonView);
        }

        public String toString() {
            return "CachedPaid(licenseKey=" + this.licenseKey + ")";
        }

        public CachedPaid(String licenseKey) {
            Intrinsics.m19859f(licenseKey, "licenseKey");
            this.licenseKey = licenseKey;
        }

        public /* synthetic */ CachedPaid(String str, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? "" : str);
        }
    }

    /* JADX INFO: renamed from: H0.i$f, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"LH0/i$f;", "LH0/i;", "Ljava/util/Date;", "expirationDate", "<init>", "(Ljava/util/Date;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/Date;", "a", "()Ljava/util/Date;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class CachedTrial implements PlusState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final Date expirationDate;

        /* JADX WARN: Multi-variable type inference failed */
        public CachedTrial() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Date getExpirationDate() {
            return this.expirationDate;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CachedTrial) && Intrinsics.m19854a(this.expirationDate, ((CachedTrial) other).expirationDate);
        }

        public int hashCode() {
            Date date = this.expirationDate;
            if (date == null) {
                return 0;
            }
            return date.hashCode();
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m2147a(this, serializedJsonView);
        }

        public String toString() {
            return "CachedTrial(expirationDate=" + this.expirationDate + ")";
        }

        public CachedTrial(Date date) {
            this.expirationDate = date;
        }

        public /* synthetic */ CachedTrial(Date date, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? null : date);
        }
    }

    /* JADX INFO: renamed from: H0.i$g, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"LH0/i$g;", "La3/a;", "LH0/i;", "<init>", "()V", "", "isoDate", "Ljava/util/Date;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/util/Date;", "Lf3/a;", "view", "c", "(Lf3/a;)LH0/i;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<PlusState> {

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ Companion f1796e = new Companion();

        /* JADX INFO: renamed from: H0.i$g$a */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "it", "LH0/i$f;", "a", "(Lf3/a;)LH0/i$f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, CachedTrial> {

            /* JADX INFO: renamed from: e */
            public static final a f1797e = new a();

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CachedTrial invoke(DeserializedJsonView it) {
                Intrinsics.m19859f(it, "it");
                String strMo10221o = it.mo10221o("expirationDate");
                return new CachedTrial(strMo10221o != null ? Companion.f1796e.m2143d(strMo10221o) : null);
            }
        }

        /* JADX INFO: renamed from: H0.i$g$b */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "it", "LH0/i$e;", "a", "(Lf3/a;)LH0/i$e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DeserializedJsonView, CachedPaid> {

            /* JADX INFO: renamed from: e */
            public static final b f1798e = new b();

            public b() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CachedPaid invoke(DeserializedJsonView it) {
                Intrinsics.m19859f(it, "it");
                String strMo10221o = it.mo10221o("licenseKey");
                if (strMo10221o == null) {
                    strMo10221o = "";
                }
                return new CachedPaid(strMo10221o);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final Date m2143d(String isoDate) {
            try {
                return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).parse(isoDate);
            } catch (Exception unused) {
                return null;
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public PlusState mo7a(DeserializedJsonView view) {
            String str;
            Intrinsics.m19859f(view, "view");
            List<String> listMo10215i = view.mo10215i();
            if (listMo10215i == null || (str = (String) _Collections.m21925o0(listMo10215i)) == null) {
                return t.f1854e;
            }
            switch (str.hashCode()) {
                case -284840886:
                    if (str.equals(EnvironmentCompat.MEDIA_UNKNOWN)) {
                        return t.f1854e;
                    }
                    break;
                case 32336558:
                    if (str.equals("cachedFree")) {
                        return d.f1793e;
                    }
                    break;
                case 32618254:
                    if (str.equals("cachedPaid")) {
                        CachedPaid cachedPaid = (CachedPaid) view.mo10217k(str, b.f1798e);
                        return cachedPaid == null ? new CachedPaid("") : cachedPaid;
                    }
                    break;
                case 1015366420:
                    if (str.equals("cachedTrial")) {
                        CachedTrial cachedTrial = (CachedTrial) view.mo10217k(str, a.f1797e);
                        return cachedTrial == null ? new CachedTrial(null) : cachedTrial;
                    }
                    break;
            }
            return t.f1854e;
        }
    }

    /* JADX INFO: renamed from: H0.i$h */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class h {

        /* JADX INFO: renamed from: H0.i$h$a */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "it", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PlusState f1799e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SerializedJsonView f1800i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PlusState plusState, SerializedJsonView serializedJsonView) {
                super(1);
                this.f1799e = plusState;
                this.f1800i = serializedJsonView;
            }

            /* JADX INFO: renamed from: a */
            public final void m2148a(SerializedJsonView it) {
                Intrinsics.m19859f(it, "it");
                Date expirationDate = ((CachedTrial) this.f1799e).getExpirationDate();
                if (expirationDate != null) {
                    this.f1800i.mo10236b("expirationDate", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format(expirationDate));
                }
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2148a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: H0.i$h$b */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "it", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PlusState f1801e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(PlusState plusState) {
                super(1);
                this.f1801e = plusState;
            }

            /* JADX INFO: renamed from: a */
            public final void m2149a(SerializedJsonView it) {
                Intrinsics.m19859f(it, "it");
                it.mo10236b("licenseKey", ((CachedPaid) this.f1801e).getLicenseKey());
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2149a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: H0.i$h$c */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "it", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f1802e = new c();

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m2150a(SerializedJsonView it) {
                Intrinsics.m19859f(it, "it");
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2150a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: H0.i$h$d */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "it", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public static final d f1803e = new d();

            public d() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m2151a(SerializedJsonView it) {
                Intrinsics.m19859f(it, "it");
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m2151a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m2147a(PlusState plusState, SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            if (plusState instanceof CachedTrial) {
                view.mo10235a("cachedTrial", new a(plusState, view));
                return;
            }
            if (plusState instanceof CachedPaid) {
                view.mo10235a("cachedPaid", new b(plusState));
            } else if (Intrinsics.m19854a(plusState, d.f1793e)) {
                view.mo10235a("cachedFree", c.f1802e);
            } else {
                view.mo10235a(EnvironmentCompat.MEDIA_UNKNOWN, d.f1803e);
            }
        }
    }

    /* JADX INFO: renamed from: H0.i$i, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0011R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0011R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010\u000f¨\u0006)"}, m19802d2 = {"LH0/i$i;", "LH0/i;", "", "licenseKey", "LH0/i$m;", "licenseType", "", "licenseDevicesCount", "licenseMaxDevicesCount", "LH0/i$l;", "licenseDuration", "licenseKeyOwner", "<init>", "(Ljava/lang/String;LH0/i$m;IILH0/i$l;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "a", IntegerTokenConverter.CONVERTER_KEY, "LH0/i$m;", "getLicenseType", "()LH0/i$m;", "j", "I", "getLicenseDevicesCount", "k", "getLicenseMaxDevicesCount", "l", "LH0/i$l;", "getLicenseDuration", "()LH0/i$l;", "m", "getLicenseKeyOwner", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ExpiredLicense implements PlusState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String licenseKey;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final m licenseType;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final int licenseDevicesCount;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final int licenseMaxDevicesCount;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final l licenseDuration;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final String licenseKeyOwner;

        public ExpiredLicense(String licenseKey, m licenseType, int i9, int i10, l licenseDuration, String str) {
            Intrinsics.m19859f(licenseKey, "licenseKey");
            Intrinsics.m19859f(licenseType, "licenseType");
            Intrinsics.m19859f(licenseDuration, "licenseDuration");
            this.licenseKey = licenseKey;
            this.licenseType = licenseType;
            this.licenseDevicesCount = i9;
            this.licenseMaxDevicesCount = i10;
            this.licenseDuration = licenseDuration;
            this.licenseKeyOwner = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLicenseKey() {
            return this.licenseKey;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpiredLicense)) {
                return false;
            }
            ExpiredLicense expiredLicense = (ExpiredLicense) other;
            return Intrinsics.m19854a(this.licenseKey, expiredLicense.licenseKey) && this.licenseType == expiredLicense.licenseType && this.licenseDevicesCount == expiredLicense.licenseDevicesCount && this.licenseMaxDevicesCount == expiredLicense.licenseMaxDevicesCount && Intrinsics.m19854a(this.licenseDuration, expiredLicense.licenseDuration) && Intrinsics.m19854a(this.licenseKeyOwner, expiredLicense.licenseKeyOwner);
        }

        public int hashCode() {
            int iHashCode = ((((((((this.licenseKey.hashCode() * 31) + this.licenseType.hashCode()) * 31) + Integer.hashCode(this.licenseDevicesCount)) * 31) + Integer.hashCode(this.licenseMaxDevicesCount)) * 31) + this.licenseDuration.hashCode()) * 31;
            String str = this.licenseKeyOwner;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m2147a(this, serializedJsonView);
        }

        public String toString() {
            return "ExpiredLicense(licenseKey=" + this.licenseKey + ", licenseType=" + this.licenseType + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ", licenseDuration=" + this.licenseDuration + ", licenseKeyOwner=" + this.licenseKeyOwner + ")";
        }
    }

    /* JADX INFO: renamed from: H0.i$j, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u0011¨\u0006)"}, m19802d2 = {"LH0/i$j;", "LH0/i;", "", "licenseKey", "Ljava/util/Date;", "expirationDate", "licenseKeyOwner", "LF0/a;", "extTrialInfo", "", "licenseDevicesCount", "licenseMaxDevicesCount", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;LF0/a;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "b", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/Date;", "a", "()Ljava/util/Date;", "j", "getLicenseKeyOwner", "k", "LF0/a;", "getExtTrialInfo", "()LF0/a;", "l", "I", "getLicenseDevicesCount", "m", "getLicenseMaxDevicesCount", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ExpiredTrial implements PlusState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String licenseKey;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final Date expirationDate;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final String licenseKeyOwner;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final ExtTrialInfo extTrialInfo;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final int licenseDevicesCount;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final int licenseMaxDevicesCount;

        public ExpiredTrial(String str, Date date, String str2, ExtTrialInfo extTrialInfo, int i9, int i10) {
            this.licenseKey = str;
            this.expirationDate = date;
            this.licenseKeyOwner = str2;
            this.extTrialInfo = extTrialInfo;
            this.licenseDevicesCount = i9;
            this.licenseMaxDevicesCount = i10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Date getExpirationDate() {
            return this.expirationDate;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLicenseKey() {
            return this.licenseKey;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpiredTrial)) {
                return false;
            }
            ExpiredTrial expiredTrial = (ExpiredTrial) other;
            return Intrinsics.m19854a(this.licenseKey, expiredTrial.licenseKey) && Intrinsics.m19854a(this.expirationDate, expiredTrial.expirationDate) && Intrinsics.m19854a(this.licenseKeyOwner, expiredTrial.licenseKeyOwner) && Intrinsics.m19854a(this.extTrialInfo, expiredTrial.extTrialInfo) && this.licenseDevicesCount == expiredTrial.licenseDevicesCount && this.licenseMaxDevicesCount == expiredTrial.licenseMaxDevicesCount;
        }

        public int hashCode() {
            String str = this.licenseKey;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Date date = this.expirationDate;
            int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
            String str2 = this.licenseKeyOwner;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            ExtTrialInfo extTrialInfo = this.extTrialInfo;
            return ((((iHashCode3 + (extTrialInfo != null ? extTrialInfo.hashCode() : 0)) * 31) + Integer.hashCode(this.licenseDevicesCount)) * 31) + Integer.hashCode(this.licenseMaxDevicesCount);
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m2147a(this, serializedJsonView);
        }

        public String toString() {
            return "ExpiredTrial(licenseKey=" + this.licenseKey + ", expirationDate=" + this.expirationDate + ", licenseKeyOwner=" + this.licenseKeyOwner + ", extTrialInfo=" + this.extTrialInfo + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ")";
        }
    }

    /* JADX INFO: renamed from: H0.i$k, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m19802d2 = {"LH0/i$k;", "LH0/i;", "", "licenseKey", "LF0/a;", "extTrialInfo", "<init>", "(Ljava/lang/String;LF0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "b", IntegerTokenConverter.CONVERTER_KEY, "LF0/a;", "a", "()LF0/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Free implements PlusState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String licenseKey;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final ExtTrialInfo extTrialInfo;

        public Free(String str, ExtTrialInfo extTrialInfo) {
            this.licenseKey = str;
            this.extTrialInfo = extTrialInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ExtTrialInfo getExtTrialInfo() {
            return this.extTrialInfo;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLicenseKey() {
            return this.licenseKey;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Free)) {
                return false;
            }
            Free free = (Free) other;
            return Intrinsics.m19854a(this.licenseKey, free.licenseKey) && Intrinsics.m19854a(this.extTrialInfo, free.extTrialInfo);
        }

        public int hashCode() {
            String str = this.licenseKey;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            ExtTrialInfo extTrialInfo = this.extTrialInfo;
            return iHashCode + (extTrialInfo != null ? extTrialInfo.hashCode() : 0);
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m2147a(this, serializedJsonView);
        }

        public String toString() {
            return "Free(licenseKey=" + this.licenseKey + ", extTrialInfo=" + this.extTrialInfo + ")";
        }
    }

    /* JADX INFO: renamed from: H0.i$l */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m19802d2 = {"LH0/i$l;", "La3/b;", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "LH0/i$l$a;", "LH0/i$l$b;", "LH0/i$l$c;", "LH0/i$l$d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface l extends JsonSerializable2 {

        /* JADX INFO: renamed from: H0.i$l$a */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"LH0/i$l$a;", "LH0/i$l;", "<init>", "()V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class a implements l {

            /* JADX INFO: renamed from: e */
            public static final a f1818e = new a();

            /* JADX INFO: renamed from: H0.i$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PlusState.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "it", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7680a extends Lambda implements Function1<SerializedJsonView, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C7680a f1819e = new C7680a();

                public C7680a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m2157a(SerializedJsonView it) {
                    Intrinsics.m19859f(it, "it");
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                    m2157a(serializedJsonView);
                    return Unit.f18551a;
                }
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 952543769;
            }

            @Override // p238a3.JsonSerializable2
            public void serialize(SerializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                view.mo10235a("lifetime", C7680a.f1819e);
            }

            public String toString() {
                return "Lifetime";
            }
        }

        /* JADX INFO: renamed from: H0.i$l$b */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"LH0/i$l$b;", "LH0/i$l;", "<init>", "()V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class b implements l {

            /* JADX INFO: renamed from: e */
            public static final b f1820e = new b();

            /* JADX INFO: renamed from: H0.i$l$b$a */
            /* JADX INFO: compiled from: PlusState.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "it", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f1821e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m2158a(SerializedJsonView it) {
                    Intrinsics.m19859f(it, "it");
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                    m2158a(serializedJsonView);
                    return Unit.f18551a;
                }
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 546184186;
            }

            @Override // p238a3.JsonSerializable2
            public void serialize(SerializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                view.mo10235a(EnvironmentCompat.MEDIA_UNKNOWN, a.f1821e);
            }

            public String toString() {
                return "Unknown";
            }
        }

        /* JADX INFO: renamed from: H0.i$l$c, reason: from toString */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m19802d2 = {"LH0/i$l$c;", "LH0/i$l;", "Ljava/util/Date;", "date", "<init>", "(Ljava/util/Date;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/Date;", "a", "()Ljava/util/Date;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class WithExpirationDate implements l {

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final Date date;

            /* JADX INFO: renamed from: H0.i$l$c$a */
            /* JADX INFO: compiled from: PlusState.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "serializedJsonView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {
                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m2160a(SerializedJsonView serializedJsonView) {
                    Intrinsics.m19859f(serializedJsonView, "serializedJsonView");
                    serializedJsonView.mo10237c("date", Long.valueOf(WithExpirationDate.this.getDate().getTime()));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                    m2160a(serializedJsonView);
                    return Unit.f18551a;
                }
            }

            public WithExpirationDate(Date date) {
                Intrinsics.m19859f(date, "date");
                this.date = date;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Date getDate() {
                return this.date;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof WithExpirationDate) && Intrinsics.m19854a(this.date, ((WithExpirationDate) other).date);
            }

            public int hashCode() {
                return this.date.hashCode();
            }

            @Override // p238a3.JsonSerializable2
            public void serialize(SerializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                view.mo10235a("withExpirationDate", new a());
            }

            public String toString() {
                return "WithExpirationDate(date=" + this.date + ")";
            }
        }

        /* JADX INFO: renamed from: H0.i$l$d, reason: from toString */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m19802d2 = {"LH0/i$l$d;", "LH0/i$l;", "Ljava/util/Date;", "date", "<init>", "(Ljava/util/Date;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/Date;", "a", "()Ljava/util/Date;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class WithNextBillingDate implements l {

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final Date date;

            /* JADX INFO: renamed from: H0.i$l$d$a */
            /* JADX INFO: compiled from: PlusState.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "serializedJsonView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {
                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m2162a(SerializedJsonView serializedJsonView) {
                    Intrinsics.m19859f(serializedJsonView, "serializedJsonView");
                    serializedJsonView.mo10237c("date", Long.valueOf(WithNextBillingDate.this.getDate().getTime()));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                    m2162a(serializedJsonView);
                    return Unit.f18551a;
                }
            }

            public WithNextBillingDate(Date date) {
                Intrinsics.m19859f(date, "date");
                this.date = date;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Date getDate() {
                return this.date;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof WithNextBillingDate) && Intrinsics.m19854a(this.date, ((WithNextBillingDate) other).date);
            }

            public int hashCode() {
                return this.date.hashCode();
            }

            @Override // p238a3.JsonSerializable2
            public void serialize(SerializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                view.mo10235a("withNextBillingDate", new a());
            }

            public String toString() {
                return "WithNextBillingDate(date=" + this.date + ")";
            }
        }
    }

    /* JADX INFO: renamed from: H0.i$m */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m19802d2 = {"LH0/i$m;", "", "<init>", "(Ljava/lang/String;I)V", "Custom", "Unknown", "Personal", "Family", "Standard", "Beta", "Bonus", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum m {
        Custom,
        Unknown,
        Personal,
        Family,
        Standard,
        Beta,
        Bonus;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<m> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: H0.i$n, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0011R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b\u0017\u0010\u0011R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010\u000f¨\u0006("}, m19802d2 = {"LH0/i$n;", "LH0/i;", "", "licenseKey", "LH0/i$m;", "licenseType", "LH0/i$l;", "licenseDuration", "", "licenseDevicesCount", "licenseMaxDevicesCount", "licenseKeyOwner", "<init>", "(Ljava/lang/String;LH0/i$m;LH0/i$l;IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", IntegerTokenConverter.CONVERTER_KEY, "LH0/i$m;", "f", "()LH0/i$m;", "j", "LH0/i$l;", "b", "()LH0/i$l;", "k", "I", "a", "l", "m", DateTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class PaidLicense implements PlusState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String licenseKey;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final m licenseType;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final l licenseDuration;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final int licenseDevicesCount;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final int licenseMaxDevicesCount;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final String licenseKeyOwner;

        public PaidLicense(String licenseKey, m licenseType, l licenseDuration, int i9, int i10, String str) {
            Intrinsics.m19859f(licenseKey, "licenseKey");
            Intrinsics.m19859f(licenseType, "licenseType");
            Intrinsics.m19859f(licenseDuration, "licenseDuration");
            this.licenseKey = licenseKey;
            this.licenseType = licenseType;
            this.licenseDuration = licenseDuration;
            this.licenseDevicesCount = i9;
            this.licenseMaxDevicesCount = i10;
            this.licenseKeyOwner = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getLicenseDevicesCount() {
            return this.licenseDevicesCount;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final l getLicenseDuration() {
            return this.licenseDuration;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLicenseKey() {
            return this.licenseKey;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getLicenseKeyOwner() {
            return this.licenseKeyOwner;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getLicenseMaxDevicesCount() {
            return this.licenseMaxDevicesCount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaidLicense)) {
                return false;
            }
            PaidLicense paidLicense = (PaidLicense) other;
            return Intrinsics.m19854a(this.licenseKey, paidLicense.licenseKey) && this.licenseType == paidLicense.licenseType && Intrinsics.m19854a(this.licenseDuration, paidLicense.licenseDuration) && this.licenseDevicesCount == paidLicense.licenseDevicesCount && this.licenseMaxDevicesCount == paidLicense.licenseMaxDevicesCount && Intrinsics.m19854a(this.licenseKeyOwner, paidLicense.licenseKeyOwner);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final m getLicenseType() {
            return this.licenseType;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.licenseKey.hashCode() * 31) + this.licenseType.hashCode()) * 31) + this.licenseDuration.hashCode()) * 31) + Integer.hashCode(this.licenseDevicesCount)) * 31) + Integer.hashCode(this.licenseMaxDevicesCount)) * 31;
            String str = this.licenseKeyOwner;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m2147a(this, serializedJsonView);
        }

        public String toString() {
            return "PaidLicense(licenseKey=" + this.licenseKey + ", licenseType=" + this.licenseType + ", licenseDuration=" + this.licenseDuration + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ", licenseKeyOwner=" + this.licenseKeyOwner + ")";
        }
    }

    /* JADX INFO: renamed from: H0.i$o, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0015R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010\u001c\u001a\u0004\b3\u0010\u0013¨\u00064"}, m19802d2 = {"LH0/i$o;", "LH0/i;", "", "licenseKey", "LH0/i$r;", "subscriptionType", "LH0/i$q;", "subscriptionDuration", "LH0/i$l;", "licenseDuration", "", "licenseDevicesCount", "licenseMaxDevicesCount", "Ljava/util/Date;", "expirationDate", "licenseKeyOwner", "<init>", "(Ljava/lang/String;LH0/i$r;LH0/i$q;LH0/i$l;IILjava/util/Date;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", IntegerTokenConverter.CONVERTER_KEY, "LH0/i$r;", "g", "()LH0/i$r;", "j", "LH0/i$q;", "f", "()LH0/i$q;", "k", "LH0/i$l;", "getLicenseDuration", "()LH0/i$l;", "l", "I", "b", "m", "n", "Ljava/util/Date;", "a", "()Ljava/util/Date;", "o", DateTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class PaidSubscription implements PlusState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String licenseKey;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final r subscriptionType;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final q subscriptionDuration;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final l licenseDuration;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final int licenseDevicesCount;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final int licenseMaxDevicesCount;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final Date expirationDate;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final String licenseKeyOwner;

        public PaidSubscription(String licenseKey, r subscriptionType, q subscriptionDuration, l licenseDuration, int i9, int i10, Date expirationDate, String str) {
            Intrinsics.m19859f(licenseKey, "licenseKey");
            Intrinsics.m19859f(subscriptionType, "subscriptionType");
            Intrinsics.m19859f(subscriptionDuration, "subscriptionDuration");
            Intrinsics.m19859f(licenseDuration, "licenseDuration");
            Intrinsics.m19859f(expirationDate, "expirationDate");
            this.licenseKey = licenseKey;
            this.subscriptionType = subscriptionType;
            this.subscriptionDuration = subscriptionDuration;
            this.licenseDuration = licenseDuration;
            this.licenseDevicesCount = i9;
            this.licenseMaxDevicesCount = i10;
            this.expirationDate = expirationDate;
            this.licenseKeyOwner = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Date getExpirationDate() {
            return this.expirationDate;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getLicenseDevicesCount() {
            return this.licenseDevicesCount;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLicenseKey() {
            return this.licenseKey;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getLicenseKeyOwner() {
            return this.licenseKeyOwner;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getLicenseMaxDevicesCount() {
            return this.licenseMaxDevicesCount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaidSubscription)) {
                return false;
            }
            PaidSubscription paidSubscription = (PaidSubscription) other;
            return Intrinsics.m19854a(this.licenseKey, paidSubscription.licenseKey) && this.subscriptionType == paidSubscription.subscriptionType && this.subscriptionDuration == paidSubscription.subscriptionDuration && Intrinsics.m19854a(this.licenseDuration, paidSubscription.licenseDuration) && this.licenseDevicesCount == paidSubscription.licenseDevicesCount && this.licenseMaxDevicesCount == paidSubscription.licenseMaxDevicesCount && Intrinsics.m19854a(this.expirationDate, paidSubscription.expirationDate) && Intrinsics.m19854a(this.licenseKeyOwner, paidSubscription.licenseKeyOwner);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final q getSubscriptionDuration() {
            return this.subscriptionDuration;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final r getSubscriptionType() {
            return this.subscriptionType;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((this.licenseKey.hashCode() * 31) + this.subscriptionType.hashCode()) * 31) + this.subscriptionDuration.hashCode()) * 31) + this.licenseDuration.hashCode()) * 31) + Integer.hashCode(this.licenseDevicesCount)) * 31) + Integer.hashCode(this.licenseMaxDevicesCount)) * 31) + this.expirationDate.hashCode()) * 31;
            String str = this.licenseKeyOwner;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m2147a(this, serializedJsonView);
        }

        public String toString() {
            return "PaidSubscription(licenseKey=" + this.licenseKey + ", subscriptionType=" + this.subscriptionType + ", subscriptionDuration=" + this.subscriptionDuration + ", licenseDuration=" + this.licenseDuration + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ", expirationDate=" + this.expirationDate + ", licenseKeyOwner=" + this.licenseKeyOwner + ")";
        }
    }

    /* JADX INFO: renamed from: H0.i$p, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001b\u0010)R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010\u001c\u001a\u0004\b3\u0010\u0013¨\u00064"}, m19802d2 = {"LH0/i$p;", "LH0/i;", "", "licenseKey", "LH0/i$r;", "subscriptionType", "", "licenseDevicesCount", "licenseMaxDevicesCount", "Ljava/util/Date;", "nextBillDate", "LH0/i$q;", "subscriptionDuration", "LH0/i$l;", "licenseDuration", "licenseKeyOwner", "<init>", "(Ljava/lang/String;LH0/i$r;IILjava/util/Date;LH0/i$q;LH0/i$l;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "b", IntegerTokenConverter.CONVERTER_KEY, "LH0/i$r;", "g", "()LH0/i$r;", "j", "I", "a", "k", DateTokenConverter.CONVERTER_KEY, "l", "Ljava/util/Date;", "()Ljava/util/Date;", "m", "LH0/i$q;", "f", "()LH0/i$q;", "n", "LH0/i$l;", "getLicenseDuration", "()LH0/i$l;", "o", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class PastDueSubscription implements PlusState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String licenseKey;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final r subscriptionType;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final int licenseDevicesCount;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final int licenseMaxDevicesCount;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final Date nextBillDate;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final q subscriptionDuration;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final l licenseDuration;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final String licenseKeyOwner;

        public PastDueSubscription(String licenseKey, r subscriptionType, int i9, int i10, Date nextBillDate, q subscriptionDuration, l licenseDuration, String str) {
            Intrinsics.m19859f(licenseKey, "licenseKey");
            Intrinsics.m19859f(subscriptionType, "subscriptionType");
            Intrinsics.m19859f(nextBillDate, "nextBillDate");
            Intrinsics.m19859f(subscriptionDuration, "subscriptionDuration");
            Intrinsics.m19859f(licenseDuration, "licenseDuration");
            this.licenseKey = licenseKey;
            this.subscriptionType = subscriptionType;
            this.licenseDevicesCount = i9;
            this.licenseMaxDevicesCount = i10;
            this.nextBillDate = nextBillDate;
            this.subscriptionDuration = subscriptionDuration;
            this.licenseDuration = licenseDuration;
            this.licenseKeyOwner = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getLicenseDevicesCount() {
            return this.licenseDevicesCount;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLicenseKey() {
            return this.licenseKey;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLicenseKeyOwner() {
            return this.licenseKeyOwner;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getLicenseMaxDevicesCount() {
            return this.licenseMaxDevicesCount;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Date getNextBillDate() {
            return this.nextBillDate;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PastDueSubscription)) {
                return false;
            }
            PastDueSubscription pastDueSubscription = (PastDueSubscription) other;
            return Intrinsics.m19854a(this.licenseKey, pastDueSubscription.licenseKey) && this.subscriptionType == pastDueSubscription.subscriptionType && this.licenseDevicesCount == pastDueSubscription.licenseDevicesCount && this.licenseMaxDevicesCount == pastDueSubscription.licenseMaxDevicesCount && Intrinsics.m19854a(this.nextBillDate, pastDueSubscription.nextBillDate) && this.subscriptionDuration == pastDueSubscription.subscriptionDuration && Intrinsics.m19854a(this.licenseDuration, pastDueSubscription.licenseDuration) && Intrinsics.m19854a(this.licenseKeyOwner, pastDueSubscription.licenseKeyOwner);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final q getSubscriptionDuration() {
            return this.subscriptionDuration;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final r getSubscriptionType() {
            return this.subscriptionType;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((this.licenseKey.hashCode() * 31) + this.subscriptionType.hashCode()) * 31) + Integer.hashCode(this.licenseDevicesCount)) * 31) + Integer.hashCode(this.licenseMaxDevicesCount)) * 31) + this.nextBillDate.hashCode()) * 31) + this.subscriptionDuration.hashCode()) * 31) + this.licenseDuration.hashCode()) * 31;
            String str = this.licenseKeyOwner;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m2147a(this, serializedJsonView);
        }

        public String toString() {
            return "PastDueSubscription(licenseKey=" + this.licenseKey + ", subscriptionType=" + this.subscriptionType + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ", nextBillDate=" + this.nextBillDate + ", subscriptionDuration=" + this.subscriptionDuration + ", licenseDuration=" + this.licenseDuration + ", licenseKeyOwner=" + this.licenseKeyOwner + ")";
        }
    }

    /* JADX INFO: renamed from: H0.i$q */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m19802d2 = {"LH0/i$q;", "", "<init>", "(Ljava/lang/String;I)V", "Monthly", "Yearly", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum q {
        Monthly,
        Yearly;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<q> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: H0.i$r */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m19802d2 = {"LH0/i$r;", "", "<init>", "(Ljava/lang/String;I)V", "Custom", "Unknown", "Personal", "Family", "Standard", "Beta", "Bonus", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum r {
        Custom,
        Unknown,
        Personal,
        Family,
        Standard,
        Beta,
        Bonus;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<r> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: H0.i$s, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b\u0017\u0010\u0011¨\u0006("}, m19802d2 = {"LH0/i$s;", "LH0/i;", "", "licenseKey", "Ljava/util/Date;", "expirationDate", "licenseKeyOwner", "LF0/a;", "extTrialInfo", "", "licenseDevicesCount", "licenseMaxDevicesCount", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;LF0/a;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/Date;", "a", "()Ljava/util/Date;", "j", DateTokenConverter.CONVERTER_KEY, "k", "LF0/a;", "getExtTrialInfo", "()LF0/a;", "l", "I", "b", "m", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Trial implements PlusState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String licenseKey;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final Date expirationDate;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final String licenseKeyOwner;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final ExtTrialInfo extTrialInfo;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final int licenseDevicesCount;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final int licenseMaxDevicesCount;

        public Trial(String str, Date date, String str2, ExtTrialInfo extTrialInfo, int i9, int i10) {
            this.licenseKey = str;
            this.expirationDate = date;
            this.licenseKeyOwner = str2;
            this.extTrialInfo = extTrialInfo;
            this.licenseDevicesCount = i9;
            this.licenseMaxDevicesCount = i10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Date getExpirationDate() {
            return this.expirationDate;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getLicenseDevicesCount() {
            return this.licenseDevicesCount;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLicenseKey() {
            return this.licenseKey;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getLicenseKeyOwner() {
            return this.licenseKeyOwner;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getLicenseMaxDevicesCount() {
            return this.licenseMaxDevicesCount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Trial)) {
                return false;
            }
            Trial trial = (Trial) other;
            return Intrinsics.m19854a(this.licenseKey, trial.licenseKey) && Intrinsics.m19854a(this.expirationDate, trial.expirationDate) && Intrinsics.m19854a(this.licenseKeyOwner, trial.licenseKeyOwner) && Intrinsics.m19854a(this.extTrialInfo, trial.extTrialInfo) && this.licenseDevicesCount == trial.licenseDevicesCount && this.licenseMaxDevicesCount == trial.licenseMaxDevicesCount;
        }

        public int hashCode() {
            String str = this.licenseKey;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Date date = this.expirationDate;
            int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
            String str2 = this.licenseKeyOwner;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            ExtTrialInfo extTrialInfo = this.extTrialInfo;
            return ((((iHashCode3 + (extTrialInfo != null ? extTrialInfo.hashCode() : 0)) * 31) + Integer.hashCode(this.licenseDevicesCount)) * 31) + Integer.hashCode(this.licenseMaxDevicesCount);
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m2147a(this, serializedJsonView);
        }

        public String toString() {
            return "Trial(licenseKey=" + this.licenseKey + ", expirationDate=" + this.expirationDate + ", licenseKeyOwner=" + this.licenseKeyOwner + ", extTrialInfo=" + this.extTrialInfo + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ")";
        }
    }

    /* JADX INFO: renamed from: H0.i$t */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"LH0/i$t;", "LH0/i;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class t implements PlusState {

        /* JADX INFO: renamed from: e */
        public static final t f1854e = new t();

        public boolean equals(Object other) {
            return this == other || (other instanceof t);
        }

        public int hashCode() {
            return -1328773613;
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m2147a(this, serializedJsonView);
        }

        public String toString() {
            return "Unknown";
        }
    }
}
