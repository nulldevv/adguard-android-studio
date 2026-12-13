package p439p2;

import androidx.fragment.app.Fragment;
import com.adguard.android.p298ui.preferences.catalog.flows.FileExportFlow;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p570o2.ActionRowProgress;

/* JADX INFO: renamed from: p2.d, reason: use source file name */
/* JADX INFO: compiled from: SettingFlowsImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\f\u0010\nR\u001a\u0010\u0011\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"Lp2/d;", "Lp2/c;", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;", "a", "Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;", "b", "()Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;", "databaseExport", "c", "logsExport", "Lo2/b;", "Lo2/b;", "()Lo2/b;", "rowProgress", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SettingFlowsImpl implements SettingFlows {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FileExportFlow databaseExport;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FileExportFlow logsExport;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ActionRowProgress rowProgress;

    public SettingFlowsImpl(Fragment fragment) {
        Intrinsics3.m34267g(fragment, "fragment");
        this.databaseExport = new FileExportFlow(fragment, Kind.a.f39117i);
        this.logsExport = new FileExportFlow(fragment, Kind.b.f39122i);
        this.rowProgress = new ActionRowProgress();
    }

    @Override // p439p2.SettingFlows
    /* JADX INFO: renamed from: a, reason: from getter */
    public ActionRowProgress getRowProgress() {
        return this.rowProgress;
    }

    @Override // p439p2.SettingFlows
    /* JADX INFO: renamed from: b, reason: from getter */
    public FileExportFlow getDatabaseExport() {
        return this.databaseExport;
    }

    @Override // p439p2.SettingFlows
    /* JADX INFO: renamed from: c, reason: from getter */
    public FileExportFlow getLogsExport() {
        return this.logsExport;
    }
}
