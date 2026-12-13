package p474s4;

import androidx.p562lifecycle.ViewModel;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: s4.c, reason: use source file name */
/* JADX INFO: compiled from: VpnPrepareViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0011\u0010\f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u000b¨\u0006\r"}, m34209d2 = {"Ls4/c;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Le7/E;", "b", "Ls4/c$a;", "a", "Ls4/c$a;", "dialogState", "", "()Z", "isDialogShown", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class VpnPrepareViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public a dialogState = a.NotShown;

    /* JADX INFO: renamed from: s4.c$a */
    /* JADX INFO: compiled from: VpnPrepareViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"Ls4/c$a;", "", "<init>", "(Ljava/lang/String;I)V", "Shown", "NotShown", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        Shown,
        NotShown;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m37951a() {
        return this.dialogState == a.Shown;
    }

    /* JADX INFO: renamed from: b */
    public final void m37952b() {
        this.dialogState = a.Shown;
    }
}
