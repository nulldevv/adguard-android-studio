package p131N0;

import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p111L0.ExtTrialInfo;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p334f7._Collections;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: N0.k, reason: use source file name */
/* JADX INFO: compiled from: PlusState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00022\u00020\u0001:\u0013\u0003\u0002\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0082\u0001\u000e\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"¨\u0006#"}, m34209d2 = {"LN0/k;", "LX3/b;", "b", "a", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "LN0/k$a;", "LN0/k$b;", "LN0/k$c;", "LN0/k$d;", "LN0/k$e;", "LN0/k$f;", "LN0/k$i;", "LN0/k$j;", "LN0/k$k;", "LN0/k$n;", "LN0/k$o;", "LN0/k$p;", "LN0/k$s;", "LN0/k$t;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface PlusState extends JsonSerializable2 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f7216e;

    /* JADX INFO: renamed from: N0.k$a */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LN0/k$a;", "LN0/k;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class a implements PlusState {

        /* JADX INFO: renamed from: e */
        public static final a f7200e = new a();

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 1349889580;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m8368a(this, serializedJsonView);
        }

        public String toString() {
            return "BlockedApp";
        }
    }

    /* JADX INFO: renamed from: N0.k$b, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0011R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b\u0017\u0010\u0011R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010\u000f¨\u0006("}, m34209d2 = {"LN0/k$b;", "LN0/k;", "", "licenseKey", "LN0/k$m;", "licenseType", "LN0/k$l;", "licenseDuration", "", "licenseDevicesCount", "licenseMaxDevicesCount", "licenseKeyOwner", "<init>", "(Ljava/lang/String;LN0/k$m;LN0/k$l;IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", IntegerTokenConverter.CONVERTER_KEY, "LN0/k$m;", "f", "()LN0/k$m;", "j", "LN0/k$l;", "b", "()LN0/k$l;", "k", "I", "a", "l", "m", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public BlockedLicense(String licenseKey, m licenseType, l licenseDuration, int i10, int i11, String str) {
            Intrinsics3.m34267g(licenseKey, "licenseKey");
            Intrinsics3.m34267g(licenseType, "licenseType");
            Intrinsics3.m34267g(licenseDuration, "licenseDuration");
            this.licenseKey = licenseKey;
            this.licenseType = licenseType;
            this.licenseDuration = licenseDuration;
            this.licenseDevicesCount = i10;
            this.licenseMaxDevicesCount = i11;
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
            if (!(other instanceof BlockedLicense)) {
                return false;
            }
            BlockedLicense blockedLicense = (BlockedLicense) other;
            return Intrinsics3.m34262b(this.licenseKey, blockedLicense.licenseKey) && this.licenseType == blockedLicense.licenseType && Intrinsics3.m34262b(this.licenseDuration, blockedLicense.licenseDuration) && this.licenseDevicesCount == blockedLicense.licenseDevicesCount && this.licenseMaxDevicesCount == blockedLicense.licenseMaxDevicesCount && Intrinsics3.m34262b(this.licenseKeyOwner, blockedLicense.licenseKeyOwner);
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

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m8368a(this, serializedJsonView);
        }

        public String toString() {
            return "BlockedLicense(licenseKey=" + this.licenseKey + ", licenseType=" + this.licenseType + ", licenseDuration=" + this.licenseDuration + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ", licenseKeyOwner=" + this.licenseKeyOwner + ")";
        }
    }

    /* JADX INFO: renamed from: N0.k$c, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b\u0017\u0010\u0011¨\u0006("}, m34209d2 = {"LN0/k$c;", "LN0/k;", "", "licenseKey", "Ljava/util/Date;", "expirationDate", "licenseKeyOwner", "LL0/a;", "extTrialInfo", "", "licenseDevicesCount", "licenseMaxDevicesCount", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;LL0/a;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/Date;", "a", "()Ljava/util/Date;", "j", DateTokenConverter.CONVERTER_KEY, "k", "LL0/a;", "getExtTrialInfo", "()LL0/a;", "l", "I", "b", "m", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public BlockedTrial(String str, Date date, String str2, ExtTrialInfo extTrialInfo, int i10, int i11) {
            this.licenseKey = str;
            this.expirationDate = date;
            this.licenseKeyOwner = str2;
            this.extTrialInfo = extTrialInfo;
            this.licenseDevicesCount = i10;
            this.licenseMaxDevicesCount = i11;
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
            if (!(other instanceof BlockedTrial)) {
                return false;
            }
            BlockedTrial blockedTrial = (BlockedTrial) other;
            return Intrinsics3.m34262b(this.licenseKey, blockedTrial.licenseKey) && Intrinsics3.m34262b(this.expirationDate, blockedTrial.expirationDate) && Intrinsics3.m34262b(this.licenseKeyOwner, blockedTrial.licenseKeyOwner) && Intrinsics3.m34262b(this.extTrialInfo, blockedTrial.extTrialInfo) && this.licenseDevicesCount == blockedTrial.licenseDevicesCount && this.licenseMaxDevicesCount == blockedTrial.licenseMaxDevicesCount;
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

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m8368a(this, serializedJsonView);
        }

        public String toString() {
            return "BlockedTrial(licenseKey=" + this.licenseKey + ", expirationDate=" + this.expirationDate + ", licenseKeyOwner=" + this.licenseKeyOwner + ", extTrialInfo=" + this.extTrialInfo + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ")";
        }
    }

    /* JADX INFO: renamed from: N0.k$d */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LN0/k$d;", "LN0/k;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class d implements PlusState {

        /* JADX INFO: renamed from: e */
        public static final d f7213e = new d();

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return 90656837;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m8368a(this, serializedJsonView);
        }

        public String toString() {
            return "CachedFree";
        }
    }

    /* JADX INFO: renamed from: N0.k$e, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m34209d2 = {"LN0/k$e;", "LN0/k;", "", "licenseKey", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
            return (other instanceof CachedPaid) && Intrinsics3.m34262b(this.licenseKey, ((CachedPaid) other).licenseKey);
        }

        public int hashCode() {
            return this.licenseKey.hashCode();
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m8368a(this, serializedJsonView);
        }

        public String toString() {
            return "CachedPaid(licenseKey=" + this.licenseKey + ")";
        }

        public CachedPaid(String licenseKey) {
            Intrinsics3.m34267g(licenseKey, "licenseKey");
            this.licenseKey = licenseKey;
        }

        public /* synthetic */ CachedPaid(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str);
        }
    }

    /* JADX INFO: renamed from: N0.k$f, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LN0/k$f;", "LN0/k;", "Ljava/util/Date;", "expirationDate", "<init>", "(Ljava/util/Date;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/Date;", "a", "()Ljava/util/Date;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
            return (other instanceof CachedTrial) && Intrinsics3.m34262b(this.expirationDate, ((CachedTrial) other).expirationDate);
        }

        public int hashCode() {
            Date date = this.expirationDate;
            if (date == null) {
                return 0;
            }
            return date.hashCode();
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m8368a(this, serializedJsonView);
        }

        public String toString() {
            return "CachedTrial(expirationDate=" + this.expirationDate + ")";
        }

        public CachedTrial(Date date) {
            this.expirationDate = date;
        }

        public /* synthetic */ CachedTrial(Date date, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : date);
        }
    }

    /* JADX INFO: renamed from: N0.k$g, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LN0/k$g;", "LX3/a;", "LN0/k;", "<init>", "()V", "", "isoDate", "Ljava/util/Date;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/util/Date;", "Lc4/a;", "view", "c", "(Lc4/a;)LN0/k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<PlusState> {

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ Companion f7216e = new Companion();

        /* JADX INFO: renamed from: N0.k$g$a */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "LN0/k$f;", "a", "(Lc4/a;)LN0/k$f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, CachedTrial> {

            /* JADX INFO: renamed from: e */
            public static final a f7217e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CachedTrial invoke(DeserializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                String strMo13978p = it.mo13978p("expirationDate");
                return new CachedTrial(strMo13978p != null ? Companion.f7216e.m8364d(strMo13978p) : null);
            }
        }

        /* JADX INFO: renamed from: N0.k$g$b */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "LN0/k$e;", "a", "(Lc4/a;)LN0/k$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DeserializedJsonView, CachedPaid> {

            /* JADX INFO: renamed from: e */
            public static final b f7218e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CachedPaid invoke(DeserializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                String strMo13978p = it.mo13978p("licenseKey");
                if (strMo13978p == null) {
                    strMo13978p = "";
                }
                return new CachedPaid(strMo13978p);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final Date m8364d(String isoDate) {
            try {
                return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).parse(isoDate);
            } catch (Exception unused) {
                return null;
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public PlusState mo0a(DeserializedJsonView view) {
            String str;
            Intrinsics3.m34267g(view, "view");
            List<String> listMo13971i = view.mo13971i();
            if (listMo13971i == null || (str = (String) _Collections.m28216n0(listMo13971i)) == null) {
                return t.f7274e;
            }
            switch (str.hashCode()) {
                case -284840886:
                    if (str.equals(EnvironmentCompat.MEDIA_UNKNOWN)) {
                        return t.f7274e;
                    }
                    break;
                case 32336558:
                    if (str.equals("cachedFree")) {
                        return d.f7213e;
                    }
                    break;
                case 32618254:
                    if (str.equals("cachedPaid")) {
                        CachedPaid cachedPaid = (CachedPaid) view.mo13973k(str, b.f7218e);
                        return cachedPaid == null ? new CachedPaid("") : cachedPaid;
                    }
                    break;
                case 1015366420:
                    if (str.equals("cachedTrial")) {
                        CachedTrial cachedTrial = (CachedTrial) view.mo13973k(str, a.f7217e);
                        return cachedTrial == null ? new CachedTrial(null) : cachedTrial;
                    }
                    break;
            }
            return t.f7274e;
        }
    }

    /* JADX INFO: renamed from: N0.k$h */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class h {

        /* JADX INFO: renamed from: N0.k$h$a */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "it", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PlusState f7219e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SerializedJsonView f7220i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PlusState plusState, SerializedJsonView serializedJsonView) {
                super(1);
                this.f7219e = plusState;
                this.f7220i = serializedJsonView;
            }

            /* JADX INFO: renamed from: a */
            public final void m8369a(SerializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                Date expirationDate = ((CachedTrial) this.f7219e).getExpirationDate();
                if (expirationDate != null) {
                    this.f7220i.mo13997e("expirationDate", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format(expirationDate));
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m8369a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: N0.k$h$b */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "it", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PlusState f7221e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(PlusState plusState) {
                super(1);
                this.f7221e = plusState;
            }

            /* JADX INFO: renamed from: a */
            public final void m8370a(SerializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                it.mo13997e("licenseKey", ((CachedPaid) this.f7221e).getLicenseKey());
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m8370a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: N0.k$h$c */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "it", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f7222e = new c();

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m8371a(SerializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m8371a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: N0.k$h$d */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "it", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public static final d f7223e = new d();

            public d() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m8372a(SerializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m8372a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m8368a(PlusState plusState, SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            if (plusState instanceof CachedTrial) {
                view.mo13994b("cachedTrial", new a(plusState, view));
                return;
            }
            if (plusState instanceof CachedPaid) {
                view.mo13994b("cachedPaid", new b(plusState));
            } else if (Intrinsics3.m34262b(plusState, d.f7213e)) {
                view.mo13994b("cachedFree", c.f7222e);
            } else {
                view.mo13994b(EnvironmentCompat.MEDIA_UNKNOWN, d.f7223e);
            }
        }
    }

    /* JADX INFO: renamed from: N0.k$i, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0011R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010\u000f¨\u0006("}, m34209d2 = {"LN0/k$i;", "LN0/k;", "", "licenseKey", "LN0/k$m;", "licenseType", "", "licenseDevicesCount", "licenseMaxDevicesCount", "LN0/k$l;", "licenseDuration", "licenseKeyOwner", "<init>", "(Ljava/lang/String;LN0/k$m;IILN0/k$l;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", IntegerTokenConverter.CONVERTER_KEY, "LN0/k$m;", "f", "()LN0/k$m;", "j", "I", "a", "k", "l", "LN0/k$l;", "b", "()LN0/k$l;", "m", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public ExpiredLicense(String licenseKey, m licenseType, int i10, int i11, l licenseDuration, String str) {
            Intrinsics3.m34267g(licenseKey, "licenseKey");
            Intrinsics3.m34267g(licenseType, "licenseType");
            Intrinsics3.m34267g(licenseDuration, "licenseDuration");
            this.licenseKey = licenseKey;
            this.licenseType = licenseType;
            this.licenseDevicesCount = i10;
            this.licenseMaxDevicesCount = i11;
            this.licenseDuration = licenseDuration;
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
            if (!(other instanceof ExpiredLicense)) {
                return false;
            }
            ExpiredLicense expiredLicense = (ExpiredLicense) other;
            return Intrinsics3.m34262b(this.licenseKey, expiredLicense.licenseKey) && this.licenseType == expiredLicense.licenseType && this.licenseDevicesCount == expiredLicense.licenseDevicesCount && this.licenseMaxDevicesCount == expiredLicense.licenseMaxDevicesCount && Intrinsics3.m34262b(this.licenseDuration, expiredLicense.licenseDuration) && Intrinsics3.m34262b(this.licenseKeyOwner, expiredLicense.licenseKeyOwner);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final m getLicenseType() {
            return this.licenseType;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.licenseKey.hashCode() * 31) + this.licenseType.hashCode()) * 31) + Integer.hashCode(this.licenseDevicesCount)) * 31) + Integer.hashCode(this.licenseMaxDevicesCount)) * 31) + this.licenseDuration.hashCode()) * 31;
            String str = this.licenseKeyOwner;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m8368a(this, serializedJsonView);
        }

        public String toString() {
            return "ExpiredLicense(licenseKey=" + this.licenseKey + ", licenseType=" + this.licenseType + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ", licenseDuration=" + this.licenseDuration + ", licenseKeyOwner=" + this.licenseKeyOwner + ")";
        }
    }

    /* JADX INFO: renamed from: N0.k$j, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b\u0017\u0010\u0011¨\u0006("}, m34209d2 = {"LN0/k$j;", "LN0/k;", "", "licenseKey", "Ljava/util/Date;", "expirationDate", "licenseKeyOwner", "LL0/a;", "extTrialInfo", "", "licenseDevicesCount", "licenseMaxDevicesCount", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;LL0/a;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/Date;", "a", "()Ljava/util/Date;", "j", DateTokenConverter.CONVERTER_KEY, "k", "LL0/a;", "getExtTrialInfo", "()LL0/a;", "l", "I", "b", "m", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public ExpiredTrial(String str, Date date, String str2, ExtTrialInfo extTrialInfo, int i10, int i11) {
            this.licenseKey = str;
            this.expirationDate = date;
            this.licenseKeyOwner = str2;
            this.extTrialInfo = extTrialInfo;
            this.licenseDevicesCount = i10;
            this.licenseMaxDevicesCount = i11;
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
            if (!(other instanceof ExpiredTrial)) {
                return false;
            }
            ExpiredTrial expiredTrial = (ExpiredTrial) other;
            return Intrinsics3.m34262b(this.licenseKey, expiredTrial.licenseKey) && Intrinsics3.m34262b(this.expirationDate, expiredTrial.expirationDate) && Intrinsics3.m34262b(this.licenseKeyOwner, expiredTrial.licenseKeyOwner) && Intrinsics3.m34262b(this.extTrialInfo, expiredTrial.extTrialInfo) && this.licenseDevicesCount == expiredTrial.licenseDevicesCount && this.licenseMaxDevicesCount == expiredTrial.licenseMaxDevicesCount;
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

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m8368a(this, serializedJsonView);
        }

        public String toString() {
            return "ExpiredTrial(licenseKey=" + this.licenseKey + ", expirationDate=" + this.expirationDate + ", licenseKeyOwner=" + this.licenseKeyOwner + ", extTrialInfo=" + this.extTrialInfo + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ")";
        }
    }

    /* JADX INFO: renamed from: N0.k$k, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"LN0/k$k;", "LN0/k;", "", "licenseKey", "LL0/a;", "extTrialInfo", "<init>", "(Ljava/lang/String;LL0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "b", IntegerTokenConverter.CONVERTER_KEY, "LL0/a;", "a", "()LL0/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
            return Intrinsics3.m34262b(this.licenseKey, free.licenseKey) && Intrinsics3.m34262b(this.extTrialInfo, free.extTrialInfo);
        }

        public int hashCode() {
            String str = this.licenseKey;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            ExtTrialInfo extTrialInfo = this.extTrialInfo;
            return iHashCode + (extTrialInfo != null ? extTrialInfo.hashCode() : 0);
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m8368a(this, serializedJsonView);
        }

        public String toString() {
            return "Free(licenseKey=" + this.licenseKey + ", extTrialInfo=" + this.extTrialInfo + ")";
        }
    }

    /* JADX INFO: renamed from: N0.k$l */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m34209d2 = {"LN0/k$l;", "LX3/b;", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "LN0/k$l$a;", "LN0/k$l$b;", "LN0/k$l$c;", "LN0/k$l$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface l extends JsonSerializable2 {

        /* JADX INFO: renamed from: N0.k$l$a */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LN0/k$l$a;", "LN0/k$l;", "<init>", "()V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class a implements l {

            /* JADX INFO: renamed from: e */
            public static final a f7238e = new a();

            /* JADX INFO: renamed from: N0.k$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PlusState.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "it", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10960a extends Lambda implements Function1<SerializedJsonView, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C10960a f7239e = new C10960a();

                public C10960a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m8386a(SerializedJsonView it) {
                    Intrinsics3.m34267g(it, "it");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                    m8386a(serializedJsonView);
                    return Unit.f31232a;
                }
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 952543769;
            }

            @Override // p234X3.JsonSerializable2
            public void serialize(SerializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                view.mo13994b("lifetime", C10960a.f7239e);
            }

            public String toString() {
                return "Lifetime";
            }
        }

        /* JADX INFO: renamed from: N0.k$l$b */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LN0/k$l$b;", "LN0/k$l;", "<init>", "()V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b implements l {

            /* JADX INFO: renamed from: e */
            public static final b f7240e = new b();

            /* JADX INFO: renamed from: N0.k$l$b$a */
            /* JADX INFO: compiled from: PlusState.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "it", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f7241e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m8387a(SerializedJsonView it) {
                    Intrinsics3.m34267g(it, "it");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                    m8387a(serializedJsonView);
                    return Unit.f31232a;
                }
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 546184186;
            }

            @Override // p234X3.JsonSerializable2
            public void serialize(SerializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                view.mo13994b(EnvironmentCompat.MEDIA_UNKNOWN, a.f7241e);
            }

            public String toString() {
                return "Unknown";
            }
        }

        /* JADX INFO: renamed from: N0.k$l$c, reason: from toString */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"LN0/k$l$c;", "LN0/k$l;", "Ljava/util/Date;", "date", "<init>", "(Ljava/util/Date;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/Date;", "a", "()Ljava/util/Date;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class WithExpirationDate implements l {

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final Date date;

            /* JADX INFO: renamed from: N0.k$l$c$a */
            /* JADX INFO: compiled from: PlusState.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "serializedJsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {
                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m8389a(SerializedJsonView serializedJsonView) {
                    Intrinsics3.m34267g(serializedJsonView, "serializedJsonView");
                    serializedJsonView.mo13998f("date", Long.valueOf(WithExpirationDate.this.getDate().getTime()));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                    m8389a(serializedJsonView);
                    return Unit.f31232a;
                }
            }

            public WithExpirationDate(Date date) {
                Intrinsics3.m34267g(date, "date");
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
                return (other instanceof WithExpirationDate) && Intrinsics3.m34262b(this.date, ((WithExpirationDate) other).date);
            }

            public int hashCode() {
                return this.date.hashCode();
            }

            @Override // p234X3.JsonSerializable2
            public void serialize(SerializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                view.mo13994b("withExpirationDate", new a());
            }

            public String toString() {
                return "WithExpirationDate(date=" + this.date + ")";
            }
        }

        /* JADX INFO: renamed from: N0.k$l$d, reason: from toString */
        /* JADX INFO: compiled from: PlusState.kt */
        @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"LN0/k$l$d;", "LN0/k$l;", "Ljava/util/Date;", "date", "<init>", "(Ljava/util/Date;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/Date;", "a", "()Ljava/util/Date;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class WithNextBillingDate implements l {

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final Date date;

            /* JADX INFO: renamed from: N0.k$l$d$a */
            /* JADX INFO: compiled from: PlusState.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "serializedJsonView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {
                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m8391a(SerializedJsonView serializedJsonView) {
                    Intrinsics3.m34267g(serializedJsonView, "serializedJsonView");
                    serializedJsonView.mo13998f("date", Long.valueOf(WithNextBillingDate.this.getDate().getTime()));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                    m8391a(serializedJsonView);
                    return Unit.f31232a;
                }
            }

            public WithNextBillingDate(Date date) {
                Intrinsics3.m34267g(date, "date");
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
                return (other instanceof WithNextBillingDate) && Intrinsics3.m34262b(this.date, ((WithNextBillingDate) other).date);
            }

            public int hashCode() {
                return this.date.hashCode();
            }

            @Override // p234X3.JsonSerializable2
            public void serialize(SerializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                view.mo13994b("withNextBillingDate", new a());
            }

            public String toString() {
                return "WithNextBillingDate(date=" + this.date + ")";
            }
        }
    }

    /* JADX INFO: renamed from: N0.k$m */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m34209d2 = {"LN0/k$m;", "", "<init>", "(Ljava/lang/String;I)V", "Custom", "Unknown", "Personal", "Family", "Standard", "Beta", "Bonus", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum m {
        Custom,
        Unknown,
        Personal,
        Family,
        Standard,
        Beta,
        Bonus;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<m> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: N0.k$n, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0011R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b\u0017\u0010\u0011R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010\u000f¨\u0006("}, m34209d2 = {"LN0/k$n;", "LN0/k;", "", "licenseKey", "LN0/k$m;", "licenseType", "LN0/k$l;", "licenseDuration", "", "licenseDevicesCount", "licenseMaxDevicesCount", "licenseKeyOwner", "<init>", "(Ljava/lang/String;LN0/k$m;LN0/k$l;IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", IntegerTokenConverter.CONVERTER_KEY, "LN0/k$m;", "f", "()LN0/k$m;", "j", "LN0/k$l;", "b", "()LN0/k$l;", "k", "I", "a", "l", "m", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public PaidLicense(String licenseKey, m licenseType, l licenseDuration, int i10, int i11, String str) {
            Intrinsics3.m34267g(licenseKey, "licenseKey");
            Intrinsics3.m34267g(licenseType, "licenseType");
            Intrinsics3.m34267g(licenseDuration, "licenseDuration");
            this.licenseKey = licenseKey;
            this.licenseType = licenseType;
            this.licenseDuration = licenseDuration;
            this.licenseDevicesCount = i10;
            this.licenseMaxDevicesCount = i11;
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
            return Intrinsics3.m34262b(this.licenseKey, paidLicense.licenseKey) && this.licenseType == paidLicense.licenseType && Intrinsics3.m34262b(this.licenseDuration, paidLicense.licenseDuration) && this.licenseDevicesCount == paidLicense.licenseDevicesCount && this.licenseMaxDevicesCount == paidLicense.licenseMaxDevicesCount && Intrinsics3.m34262b(this.licenseKeyOwner, paidLicense.licenseKeyOwner);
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

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m8368a(this, serializedJsonView);
        }

        public String toString() {
            return "PaidLicense(licenseKey=" + this.licenseKey + ", licenseType=" + this.licenseType + ", licenseDuration=" + this.licenseDuration + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ", licenseKeyOwner=" + this.licenseKeyOwner + ")";
        }
    }

    /* JADX INFO: renamed from: N0.k$o, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0015R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010\u001c\u001a\u0004\b3\u0010\u0013¨\u00064"}, m34209d2 = {"LN0/k$o;", "LN0/k;", "", "licenseKey", "LN0/k$r;", "subscriptionType", "LN0/k$q;", "subscriptionDuration", "LN0/k$l;", "licenseDuration", "", "licenseDevicesCount", "licenseMaxDevicesCount", "Ljava/util/Date;", "expirationDate", "licenseKeyOwner", "<init>", "(Ljava/lang/String;LN0/k$r;LN0/k$q;LN0/k$l;IILjava/util/Date;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", IntegerTokenConverter.CONVERTER_KEY, "LN0/k$r;", "g", "()LN0/k$r;", "j", "LN0/k$q;", "f", "()LN0/k$q;", "k", "LN0/k$l;", "b", "()LN0/k$l;", "l", "I", "a", "m", "n", "Ljava/util/Date;", "getExpirationDate", "()Ljava/util/Date;", "o", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public PaidSubscription(String licenseKey, r subscriptionType, q subscriptionDuration, l licenseDuration, int i10, int i11, Date expirationDate, String str) {
            Intrinsics3.m34267g(licenseKey, "licenseKey");
            Intrinsics3.m34267g(subscriptionType, "subscriptionType");
            Intrinsics3.m34267g(subscriptionDuration, "subscriptionDuration");
            Intrinsics3.m34267g(licenseDuration, "licenseDuration");
            Intrinsics3.m34267g(expirationDate, "expirationDate");
            this.licenseKey = licenseKey;
            this.subscriptionType = subscriptionType;
            this.subscriptionDuration = subscriptionDuration;
            this.licenseDuration = licenseDuration;
            this.licenseDevicesCount = i10;
            this.licenseMaxDevicesCount = i11;
            this.expirationDate = expirationDate;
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
            if (!(other instanceof PaidSubscription)) {
                return false;
            }
            PaidSubscription paidSubscription = (PaidSubscription) other;
            return Intrinsics3.m34262b(this.licenseKey, paidSubscription.licenseKey) && this.subscriptionType == paidSubscription.subscriptionType && this.subscriptionDuration == paidSubscription.subscriptionDuration && Intrinsics3.m34262b(this.licenseDuration, paidSubscription.licenseDuration) && this.licenseDevicesCount == paidSubscription.licenseDevicesCount && this.licenseMaxDevicesCount == paidSubscription.licenseMaxDevicesCount && Intrinsics3.m34262b(this.expirationDate, paidSubscription.expirationDate) && Intrinsics3.m34262b(this.licenseKeyOwner, paidSubscription.licenseKeyOwner);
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

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m8368a(this, serializedJsonView);
        }

        public String toString() {
            return "PaidSubscription(licenseKey=" + this.licenseKey + ", subscriptionType=" + this.subscriptionType + ", subscriptionDuration=" + this.subscriptionDuration + ", licenseDuration=" + this.licenseDuration + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ", expirationDate=" + this.expirationDate + ", licenseKeyOwner=" + this.licenseKeyOwner + ")";
        }
    }

    /* JADX INFO: renamed from: N0.k$p, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010\u001c\u001a\u0004\b3\u0010\u0013¨\u00064"}, m34209d2 = {"LN0/k$p;", "LN0/k;", "", "licenseKey", "LN0/k$r;", "subscriptionType", "", "licenseDevicesCount", "licenseMaxDevicesCount", "Ljava/util/Date;", "nextBillDate", "LN0/k$q;", "subscriptionDuration", "LN0/k$l;", "licenseDuration", "licenseKeyOwner", "<init>", "(Ljava/lang/String;LN0/k$r;IILjava/util/Date;LN0/k$q;LN0/k$l;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", IntegerTokenConverter.CONVERTER_KEY, "LN0/k$r;", "g", "()LN0/k$r;", "j", "I", "a", "k", "l", "Ljava/util/Date;", "getNextBillDate", "()Ljava/util/Date;", "m", "LN0/k$q;", "f", "()LN0/k$q;", "n", "LN0/k$l;", "b", "()LN0/k$l;", "o", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public PastDueSubscription(String licenseKey, r subscriptionType, int i10, int i11, Date nextBillDate, q subscriptionDuration, l licenseDuration, String str) {
            Intrinsics3.m34267g(licenseKey, "licenseKey");
            Intrinsics3.m34267g(subscriptionType, "subscriptionType");
            Intrinsics3.m34267g(nextBillDate, "nextBillDate");
            Intrinsics3.m34267g(subscriptionDuration, "subscriptionDuration");
            Intrinsics3.m34267g(licenseDuration, "licenseDuration");
            this.licenseKey = licenseKey;
            this.subscriptionType = subscriptionType;
            this.licenseDevicesCount = i10;
            this.licenseMaxDevicesCount = i11;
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
            if (!(other instanceof PastDueSubscription)) {
                return false;
            }
            PastDueSubscription pastDueSubscription = (PastDueSubscription) other;
            return Intrinsics3.m34262b(this.licenseKey, pastDueSubscription.licenseKey) && this.subscriptionType == pastDueSubscription.subscriptionType && this.licenseDevicesCount == pastDueSubscription.licenseDevicesCount && this.licenseMaxDevicesCount == pastDueSubscription.licenseMaxDevicesCount && Intrinsics3.m34262b(this.nextBillDate, pastDueSubscription.nextBillDate) && this.subscriptionDuration == pastDueSubscription.subscriptionDuration && Intrinsics3.m34262b(this.licenseDuration, pastDueSubscription.licenseDuration) && Intrinsics3.m34262b(this.licenseKeyOwner, pastDueSubscription.licenseKeyOwner);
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

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m8368a(this, serializedJsonView);
        }

        public String toString() {
            return "PastDueSubscription(licenseKey=" + this.licenseKey + ", subscriptionType=" + this.subscriptionType + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ", nextBillDate=" + this.nextBillDate + ", subscriptionDuration=" + this.subscriptionDuration + ", licenseDuration=" + this.licenseDuration + ", licenseKeyOwner=" + this.licenseKeyOwner + ")";
        }
    }

    /* JADX INFO: renamed from: N0.k$q */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"LN0/k$q;", "", "<init>", "(Ljava/lang/String;I)V", "Monthly", "Yearly", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum q {
        Monthly,
        Yearly;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<q> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: N0.k$r */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m34209d2 = {"LN0/k$r;", "", "<init>", "(Ljava/lang/String;I)V", "Custom", "Unknown", "Personal", "Family", "Standard", "Beta", "Bonus", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum r {
        Custom,
        Unknown,
        Personal,
        Family,
        Standard,
        Beta,
        Bonus;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<r> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: N0.k$s, reason: from toString */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b\u0017\u0010\u0011¨\u0006("}, m34209d2 = {"LN0/k$s;", "LN0/k;", "", "licenseKey", "Ljava/util/Date;", "expirationDate", "licenseKeyOwner", "LL0/a;", "extTrialInfo", "", "licenseDevicesCount", "licenseMaxDevicesCount", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;LL0/a;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/Date;", "a", "()Ljava/util/Date;", "j", DateTokenConverter.CONVERTER_KEY, "k", "LL0/a;", "getExtTrialInfo", "()LL0/a;", "l", "I", "b", "m", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public Trial(String str, Date date, String str2, ExtTrialInfo extTrialInfo, int i10, int i11) {
            this.licenseKey = str;
            this.expirationDate = date;
            this.licenseKeyOwner = str2;
            this.extTrialInfo = extTrialInfo;
            this.licenseDevicesCount = i10;
            this.licenseMaxDevicesCount = i11;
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
            return Intrinsics3.m34262b(this.licenseKey, trial.licenseKey) && Intrinsics3.m34262b(this.expirationDate, trial.expirationDate) && Intrinsics3.m34262b(this.licenseKeyOwner, trial.licenseKeyOwner) && Intrinsics3.m34262b(this.extTrialInfo, trial.extTrialInfo) && this.licenseDevicesCount == trial.licenseDevicesCount && this.licenseMaxDevicesCount == trial.licenseMaxDevicesCount;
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

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m8368a(this, serializedJsonView);
        }

        public String toString() {
            return "Trial(licenseKey=" + this.licenseKey + ", expirationDate=" + this.expirationDate + ", licenseKeyOwner=" + this.licenseKeyOwner + ", extTrialInfo=" + this.extTrialInfo + ", licenseDevicesCount=" + this.licenseDevicesCount + ", licenseMaxDevicesCount=" + this.licenseMaxDevicesCount + ")";
        }
    }

    /* JADX INFO: renamed from: N0.k$t */
    /* JADX INFO: compiled from: PlusState.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LN0/k$t;", "LN0/k;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class t implements PlusState {

        /* JADX INFO: renamed from: e */
        public static final t f7274e = new t();

        public boolean equals(Object other) {
            return this == other || (other instanceof t);
        }

        public int hashCode() {
            return -1328773613;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView serializedJsonView) {
            h.m8368a(this, serializedJsonView);
        }

        public String toString() {
            return "Unknown";
        }
    }
}
