package p251b2;

import androidx.p516lifecycle.ViewModel;
import p263c4.RealTimeLiveData;
import p431s1.Links;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b2.g, reason: use source file name */
/* JADX INFO: compiled from: TvDialogAdGuardVpnQrViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00122\u00020\u0001:\u0002\u000b\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010¨\u0006\u0013"}, m19802d2 = {"Lb2/g;", "Landroidx/lifecycle/ViewModel;", "Ls1/h;", "links", "<init>", "(Ls1/h;)V", "", "downloadUrl", "Lm6/E;", "b", "(Ljava/lang/String;)V", "a", "Ls1/h;", "Lc4/h;", "Lb2/g$b;", "Lc4/h;", "()Lc4/h;", "uiEffectLiveData", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogAdGuardVpnQrViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RealTimeLiveData<b> uiEffectLiveData;

    /* JADX INFO: renamed from: b2.g$b */
    /* JADX INFO: compiled from: TvDialogAdGuardVpnQrViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, m19802d2 = {"Lb2/g$b;", "", "a", "Lb2/g$b$a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: b2.g$b$a, reason: from toString */
        /* JADX INFO: compiled from: TvDialogAdGuardVpnQrViewModel.kt */
        @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m19802d2 = {"Lb2/g$b$a;", "Lb2/g$b;", "", "downloadUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class ShowQrCode implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String downloadUrl;

            public ShowQrCode(String downloadUrl) {
                Intrinsics.m19859f(downloadUrl, "downloadUrl");
                this.downloadUrl = downloadUrl;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getDownloadUrl() {
                return this.downloadUrl;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowQrCode) && Intrinsics.m19854a(this.downloadUrl, ((ShowQrCode) other).downloadUrl);
            }

            public int hashCode() {
                return this.downloadUrl.hashCode();
            }

            public String toString() {
                return "ShowQrCode(downloadUrl=" + this.downloadUrl + ")";
            }
        }
    }

    public TvDialogAdGuardVpnQrViewModel(Links links) {
        Intrinsics.m19859f(links, "links");
        this.links = links;
        this.uiEffectLiveData = new RealTimeLiveData<>();
    }

    /* JADX INFO: renamed from: a */
    public final RealTimeLiveData<b> m9787a() {
        return this.uiEffectLiveData;
    }

    /* JADX INFO: renamed from: b */
    public final void m9788b(String downloadUrl) {
        if (downloadUrl == null) {
            downloadUrl = this.links.mo15082w("tv_dialog_adguard_vpn_qr_view_model");
        }
        this.uiEffectLiveData.postValue(new b.ShowQrCode(downloadUrl));
    }
}
