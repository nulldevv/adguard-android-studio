package p143O2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p126M5.UiStateViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O2.e, reason: use source file name and from toString */
/* JADX INFO: compiled from: ExportUiState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"LO2/e;", "LM5/b$a;", "LO2/b;", "dataForExport", "LO2/f;", "ui", "<init>", "(LO2/b;LO2/f;)V", "a", "(LO2/b;LO2/f;)LO2/e;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LO2/b;", "c", "()LO2/b;", "b", "LO2/f;", DateTokenConverter.CONVERTER_KEY, "()LO2/f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ExportState implements UiStateViewModel.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final DataForExport dataForExport;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final ExportUiState4 ui;

    public ExportState(DataForExport dataForExport, ExportUiState4 ui) {
        Intrinsics3.m34267g(ui, "ui");
        this.dataForExport = dataForExport;
        this.ui = ui;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ExportState m9143b(ExportState exportState, DataForExport dataForExport, ExportUiState4 exportUiState4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dataForExport = exportState.dataForExport;
        }
        if ((i10 & 2) != 0) {
            exportUiState4 = exportState.ui;
        }
        return exportState.m9144a(dataForExport, exportUiState4);
    }

    /* JADX INFO: renamed from: a */
    public final ExportState m9144a(DataForExport dataForExport, ExportUiState4 ui) {
        Intrinsics3.m34267g(ui, "ui");
        return new ExportState(dataForExport, ui);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DataForExport getDataForExport() {
        return this.dataForExport;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ExportUiState4 getUi() {
        return this.ui;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportState)) {
            return false;
        }
        ExportState exportState = (ExportState) other;
        return Intrinsics3.m34262b(this.dataForExport, exportState.dataForExport) && Intrinsics3.m34262b(this.ui, exportState.ui);
    }

    public int hashCode() {
        DataForExport dataForExport = this.dataForExport;
        return ((dataForExport == null ? 0 : dataForExport.hashCode()) * 31) + this.ui.hashCode();
    }

    public String toString() {
        return "ExportState(dataForExport=" + this.dataForExport + ", ui=" + this.ui + ")";
    }
}
