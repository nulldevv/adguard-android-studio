package p570o2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o2.w0, reason: use source file name */
/* JADX INFO: compiled from: SettingConfirmationRequest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0007\t\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0007\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, m34209d2 = {"Lo2/w0;", "", "<init>", "()V", "Lo2/z0;", "host", "Le7/E;", "a", "(Lo2/z0;)V", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "Lo2/w0$a;", "Lo2/w0$b;", "Lo2/w0$c;", "Lo2/w0$d;", "Lo2/w0$e;", "Lo2/w0$f;", "Lo2/w0$g;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class SettingConfirmationRequest {

    /* JADX INFO: renamed from: o2.w0$a, reason: from toString */
    /* JADX INFO: compiled from: SettingConfirmationRequest.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\n¨\u0006\u0013"}, m34209d2 = {"Lo2/w0$a;", "Lo2/w0;", "", "filterId", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AnnoyanceFilterConsent extends SettingConfirmationRequest {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int filterId;

        public AnnoyanceFilterConsent(int i10) {
            super(null);
            this.filterId = i10;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getFilterId() {
            return this.filterId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AnnoyanceFilterConsent) && this.filterId == ((AnnoyanceFilterConsent) other).filterId;
        }

        public int hashCode() {
            return Integer.hashCode(this.filterId);
        }

        public String toString() {
            return "AnnoyanceFilterConsent(filterId=" + this.filterId + ")";
        }
    }

    /* JADX INFO: renamed from: o2.w0$b */
    /* JADX INFO: compiled from: SettingConfirmationRequest.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lo2/w0$b;", "Lo2/w0;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends SettingConfirmationRequest {

        /* JADX INFO: renamed from: a */
        public static final b f38626a = new b();

        public b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: o2.w0$c */
    /* JADX INFO: compiled from: SettingConfirmationRequest.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lo2/w0$c;", "Lo2/w0;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends SettingConfirmationRequest {

        /* JADX INFO: renamed from: a */
        public static final c f38627a = new c();

        public c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: o2.w0$d */
    /* JADX INFO: compiled from: SettingConfirmationRequest.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lo2/w0$d;", "Lo2/w0;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d extends SettingConfirmationRequest {

        /* JADX INFO: renamed from: a */
        public static final d f38628a = new d();

        public d() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: o2.w0$e */
    /* JADX INFO: compiled from: SettingConfirmationRequest.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lo2/w0$e;", "Lo2/w0;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e extends SettingConfirmationRequest {

        /* JADX INFO: renamed from: a */
        public static final e f38629a = new e();

        public e() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: o2.w0$f */
    /* JADX INFO: compiled from: SettingConfirmationRequest.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lo2/w0$f;", "Lo2/w0;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f extends SettingConfirmationRequest {

        /* JADX INFO: renamed from: a */
        public static final f f38630a = new f();

        public f() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: o2.w0$g, reason: from toString */
    /* JADX INFO: compiled from: SettingConfirmationRequest.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m34209d2 = {"Lo2/w0$g;", "Lo2/w0;", "", "privacyUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class SamsungPayPermissions extends SettingConfirmationRequest {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String privacyUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SamsungPayPermissions(String privacyUrl) {
            super(null);
            Intrinsics3.m34267g(privacyUrl, "privacyUrl");
            this.privacyUrl = privacyUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getPrivacyUrl() {
            return this.privacyUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SamsungPayPermissions) && Intrinsics3.m34262b(this.privacyUrl, ((SamsungPayPermissions) other).privacyUrl);
        }

        public int hashCode() {
            return this.privacyUrl.hashCode();
        }

        public String toString() {
            return "SamsungPayPermissions(privacyUrl=" + this.privacyUrl + ")";
        }
    }

    public SettingConfirmationRequest() {
    }

    /* JADX INFO: renamed from: a */
    public final void m36201a(SettingHost host) {
        Intrinsics3.m34267g(host, "host");
        ((SettingConfirmations) DI.f41138a.m39276f(Reflection.m34216b(SettingConfirmations.class), null)).m36213j(this, host);
    }

    public /* synthetic */ SettingConfirmationRequest(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
