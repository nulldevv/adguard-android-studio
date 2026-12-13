package p190V0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import java.util.Set;
import p386n6.SetsJVM;
import p386n6._Collections;
import p444t4.BuildAuthenticity;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V0.a, reason: use source file name */
/* JADX INFO: compiled from: WebmasterIdSupporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u00192\u00020\u0001:\u0002\b\u000bB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u000b\u0010\u0015¨\u0006\u001a"}, m19802d2 = {"LV0/a;", "", "", "webmasterId", "Lt4/c;", "buildAuthenticity", "<init>", "(Ljava/lang/String;Lt4/c;)V", "a", "()Ljava/lang/String;", "Ljava/lang/String;", "b", "Lt4/c;", "LV0/a$b;", "c", "LV0/a$b;", "knownWebmaster", "", DateTokenConverter.CONVERTER_KEY, "Z", "getAdGuardVpnPromotionAllowed", "()Z", "adGuardVpnPromotionAllowed", "e", "cryptoPaymentAllowed", "f", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: V0.a$b */
    /* JADX INFO: compiled from: WebmasterIdSupporter.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0082\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B'\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0010\u0010\u000fj\u0002\b\u0013¨\u0006\u0014"}, m19802d2 = {"LV0/a$b;", "", "", "", "webmasterIds", "", "adGuardVpnPromotionAllowed", "cryptoPaymentAllowed", "<init>", "(Ljava/lang/String;ILjava/util/Set;ZZ)V", "Ljava/util/Set;", "getWebmasterIds", "()Ljava/util/Set;", "Z", "getAdGuardVpnPromotionAllowed", "()Z", "getCryptoPaymentAllowed", "Companion", "a", "HuaweiAppGallery", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum b {
        HuaweiAppGallery(SetsJVM.m22028c("29687"), false, false);

        private final boolean adGuardVpnPromotionAllowed;
        private final boolean cryptoPaymentAllowed;
        private final Set<String> webmasterIds;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: V0.a$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: WebmasterIdSupporter.kt */
        @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LV0/a$b$a;", "", "<init>", "()V", "", "webmasterId", "LV0/a$b;", "a", "(Ljava/lang/String;)LV0/a$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class Companion {
            public Companion() {
            }

            /* JADX INFO: renamed from: a */
            public final b m6943a(String webmasterId) {
                b next;
                Iterator<b> it = b.getEntries().iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (_Collections.m21905b0(next.getWebmasterIds(), webmasterId)) {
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
        Intrinsics.m19859f(buildAuthenticity, "buildAuthenticity");
        this.webmasterId = str;
        this.buildAuthenticity = buildAuthenticity;
        b bVarM6943a = b.INSTANCE.m6943a(str);
        this.knownWebmaster = bVarM6943a;
        this.adGuardVpnPromotionAllowed = bVarM6943a != null ? bVarM6943a.getAdGuardVpnPromotionAllowed() : true;
        this.cryptoPaymentAllowed = bVarM6943a != null ? bVarM6943a.getCryptoPaymentAllowed() : true;
    }

    /* JADX INFO: renamed from: a */
    public final String m6941a() {
        return !Intrinsics.m19854a(this.buildAuthenticity.mo24706a(), Boolean.FALSE) ? this.webmasterId : "24059";
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getCryptoPaymentAllowed() {
        return this.cryptoPaymentAllowed;
    }
}
