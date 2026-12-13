package p277b1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import java.util.Set;
import p334f7.SetsJVM;
import p334f7._Collections;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p530x5.BuildAuthenticity;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b1.a, reason: use source file name */
/* JADX INFO: compiled from: WebmasterIdSupporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00182\u00020\u0001:\u0002\b\u000bB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014¨\u0006\u0019"}, m34209d2 = {"Lb1/a;", "", "", "webmasterId", "Lx5/c;", "buildAuthenticity", "<init>", "(Ljava/lang/String;Lx5/c;)V", "a", "()Ljava/lang/String;", "Ljava/lang/String;", "b", "Lx5/c;", "Lb1/a$b;", "c", "Lb1/a$b;", "knownWebmaster", "", DateTokenConverter.CONVERTER_KEY, "Z", "()Z", "adGuardVpnPromotionAllowed", "e", "cryptoPaymentAllowed", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class WebmasterIdSupporter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String webmasterId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final BuildAuthenticity buildAuthenticity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final b knownWebmaster;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean adGuardVpnPromotionAllowed;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean cryptoPaymentAllowed;

    /* JADX INFO: renamed from: b1.a$b */
    /* JADX INFO: compiled from: WebmasterIdSupporter.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0082\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B'\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0010\u0010\u000fj\u0002\b\u0013¨\u0006\u0014"}, m34209d2 = {"Lb1/a$b;", "", "", "", "webmasterIds", "", "adGuardVpnPromotionAllowed", "cryptoPaymentAllowed", "<init>", "(Ljava/lang/String;ILjava/util/Set;ZZ)V", "Ljava/util/Set;", "getWebmasterIds", "()Ljava/util/Set;", "Z", "getAdGuardVpnPromotionAllowed", "()Z", "getCryptoPaymentAllowed", "Companion", "a", "HuaweiAppGallery", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        HuaweiAppGallery(SetsJVM.m28320c("29687"), false, false);

        private final boolean adGuardVpnPromotionAllowed;
        private final boolean cryptoPaymentAllowed;
        private final Set<String> webmasterIds;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b1.a$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: WebmasterIdSupporter.kt */
        @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lb1/a$b$a;", "", "<init>", "()V", "", "webmasterId", "Lb1/a$b;", "a", "(Ljava/lang/String;)Lb1/a$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion {
            public Companion() {
            }

            /* JADX INFO: renamed from: a */
            public final b m15243a(String webmasterId) {
                b next;
                Iterator<b> it = b.getEntries().iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (_Collections.m28197b0(next.getWebmasterIds(), webmasterId)) {
                        return next;
                    }
                }
                next = null;
                return next;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        b(Set set, boolean z9, boolean z10) {
            this.webmasterIds = set;
            this.adGuardVpnPromotionAllowed = z9;
            this.cryptoPaymentAllowed = z10;
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public final boolean getAdGuardVpnPromotionAllowed() {
            return this.adGuardVpnPromotionAllowed;
        }

        public final boolean getCryptoPaymentAllowed() {
            return this.cryptoPaymentAllowed;
        }

        public final Set<String> getWebmasterIds() {
            return this.webmasterIds;
        }
    }

    public WebmasterIdSupporter(String str, BuildAuthenticity buildAuthenticity) {
        Intrinsics3.m34267g(buildAuthenticity, "buildAuthenticity");
        this.webmasterId = str;
        this.buildAuthenticity = buildAuthenticity;
        b bVarM15243a = b.INSTANCE.m15243a(str);
        this.knownWebmaster = bVarM15243a;
        this.adGuardVpnPromotionAllowed = bVarM15243a != null ? bVarM15243a.getAdGuardVpnPromotionAllowed() : true;
        this.cryptoPaymentAllowed = bVarM15243a != null ? bVarM15243a.getCryptoPaymentAllowed() : true;
    }

    /* JADX INFO: renamed from: a */
    public final String m15240a() {
        return !Intrinsics3.m34262b(this.buildAuthenticity.mo39882a(), Boolean.FALSE) ? this.webmasterId : "24059";
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getAdGuardVpnPromotionAllowed() {
        return this.adGuardVpnPromotionAllowed;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getCryptoPaymentAllowed() {
        return this.cryptoPaymentAllowed;
    }
}
