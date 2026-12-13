package p463v3;

import androidx.p516lifecycle.ViewModel;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: v3.c, reason: use source file name */
/* JADX INFO: compiled from: VpnPrepareViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0011\u0010\f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u000b¨\u0006\r"}, m19802d2 = {"Lv3/c;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Lm6/E;", "b", "Lv3/c$a;", "a", "Lv3/c$a;", "dialogState", "", "()Z", "isDialogShown", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class VpnPrepareViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public a dialogState = a.NotShown;

    /* JADX INFO: renamed from: v3.c$a */
    /* JADX INFO: compiled from: VpnPrepareViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m19802d2 = {"Lv3/c$a;", "", "<init>", "(Ljava/lang/String;I)V", "Shown", "NotShown", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum a {
        Shown,
        NotShown;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m25430a() {
        return this.dialogState == a.Shown;
    }

    /* JADX INFO: renamed from: b */
    public final void m25431b() {
        this.dialogState = a.Shown;
    }
}
