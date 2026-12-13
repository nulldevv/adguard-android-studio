package p133N2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p143O2.ImportState;
import p143O2.ImportUiState5;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: N2.c, reason: use source file name */
/* JADX INFO: compiled from: ImportViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LO2/j;", "", DateTokenConverter.CONVERTER_KEY, "(LO2/j;)Ljava/lang/String;", "LO2/m;", "check", "c", "(LO2/j;LO2/m;)LO2/j;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ImportViewModel2 {
    /* JADX INFO: renamed from: c */
    public static final ImportState m8529c(ImportState importState, ImportUiState5 importUiState5) {
        importState.m9164h(importUiState5);
        importState.m9163g(true);
        return importState;
    }

    /* JADX INFO: renamed from: d */
    public static final String m8530d(ImportState importState) {
        return "ui=" + importState.getUi().getClass().getSimpleName() + ", pending check=" + importState.getPendingSettingsCheck() + ", resume needed=" + importState.getNeedsDialogResume() + ", data to import=" + (importState.getDataForImport() != null);
    }
}
