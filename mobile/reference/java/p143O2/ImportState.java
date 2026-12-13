package p143O2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Set;
import p126M5.UiStateViewModel;
import p334f7.Sets2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O2.j, reason: use source file name and from toString */
/* JADX INFO: compiled from: ImportUiState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010*\u001a\u0004\b$\u0010+\"\u0004\b,\u0010-R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010.\u001a\u0004\b\u001e\u0010/\"\u0004\b0\u00101¨\u00062"}, m34209d2 = {"LO2/j;", "LM5/b$a;", "LO2/c;", "dataForImport", "LO2/k;", "ui", "", "LO2/n;", "skippedSettings", "LO2/m;", "pendingSettingsCheck", "", "needsDialogResume", "<init>", "(LO2/c;LO2/k;Ljava/util/Set;LO2/m;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "LO2/c;", "()LO2/c;", "f", "(LO2/c;)V", "b", "LO2/k;", "e", "()LO2/k;", "j", "(LO2/k;)V", "c", "Ljava/util/Set;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/Set;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/Set;)V", "LO2/m;", "()LO2/m;", "h", "(LO2/m;)V", "Z", "()Z", "g", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ImportState implements UiStateViewModel.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public DataForImport dataForImport;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public ImportUiState4 ui;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public Set<? extends ImportUiState6> skippedSettings;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public ImportUiState5 pendingSettingsCheck;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public boolean needsDialogResume;

    public ImportState(DataForImport dataForImport, ImportUiState4 ui, Set<? extends ImportUiState6> skippedSettings, ImportUiState5 importUiState5, boolean z9) {
        Intrinsics3.m34267g(ui, "ui");
        Intrinsics3.m34267g(skippedSettings, "skippedSettings");
        this.dataForImport = dataForImport;
        this.ui = ui;
        this.skippedSettings = skippedSettings;
        this.pendingSettingsCheck = importUiState5;
        this.needsDialogResume = z9;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DataForImport getDataForImport() {
        return this.dataForImport;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getNeedsDialogResume() {
        return this.needsDialogResume;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ImportUiState5 getPendingSettingsCheck() {
        return this.pendingSettingsCheck;
    }

    /* JADX INFO: renamed from: d */
    public final Set<ImportUiState6> m9160d() {
        return this.skippedSettings;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ImportUiState4 getUi() {
        return this.ui;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImportState)) {
            return false;
        }
        ImportState importState = (ImportState) other;
        return Intrinsics3.m34262b(this.dataForImport, importState.dataForImport) && Intrinsics3.m34262b(this.ui, importState.ui) && Intrinsics3.m34262b(this.skippedSettings, importState.skippedSettings) && this.pendingSettingsCheck == importState.pendingSettingsCheck && this.needsDialogResume == importState.needsDialogResume;
    }

    /* JADX INFO: renamed from: f */
    public final void m9162f(DataForImport dataForImport) {
        this.dataForImport = dataForImport;
    }

    /* JADX INFO: renamed from: g */
    public final void m9163g(boolean z9) {
        this.needsDialogResume = z9;
    }

    /* JADX INFO: renamed from: h */
    public final void m9164h(ImportUiState5 importUiState5) {
        this.pendingSettingsCheck = importUiState5;
    }

    public int hashCode() {
        DataForImport dataForImport = this.dataForImport;
        int iHashCode = (((((dataForImport == null ? 0 : dataForImport.hashCode()) * 31) + this.ui.hashCode()) * 31) + this.skippedSettings.hashCode()) * 31;
        ImportUiState5 importUiState5 = this.pendingSettingsCheck;
        return ((iHashCode + (importUiState5 != null ? importUiState5.hashCode() : 0)) * 31) + Boolean.hashCode(this.needsDialogResume);
    }

    /* JADX INFO: renamed from: i */
    public final void m9165i(Set<? extends ImportUiState6> set) {
        Intrinsics3.m34267g(set, "<set-?>");
        this.skippedSettings = set;
    }

    /* JADX INFO: renamed from: j */
    public final void m9166j(ImportUiState4 importUiState4) {
        Intrinsics3.m34267g(importUiState4, "<set-?>");
        this.ui = importUiState4;
    }

    public String toString() {
        return "ImportState(dataForImport=" + this.dataForImport + ", ui=" + this.ui + ", skippedSettings=" + this.skippedSettings + ", pendingSettingsCheck=" + this.pendingSettingsCheck + ", needsDialogResume=" + this.needsDialogResume + ")";
    }

    public /* synthetic */ ImportState(DataForImport dataForImport, ImportUiState4 importUiState4, Set set, ImportUiState5 importUiState5, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(dataForImport, importUiState4, (i10 & 4) != 0 ? Sets2.m28321d() : set, (i10 & 8) != 0 ? null : importUiState5, (i10 & 16) != 0 ? false : z9);
    }
}
