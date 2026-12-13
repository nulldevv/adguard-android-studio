package p278b2;

import android.widget.Button;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b2.r, reason: use source file name and from toString */
/* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m34209d2 = {"Lb2/r;", "", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/Button;", "importButton", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "<init>", "(Landroid/widget/ProgressBar;Landroid/widget/Button;Landroidx/recyclerview/widget/RecyclerView;)V", "", "busy", "hasSelectedCategories", "Le7/E;", "a", "(ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/widget/ProgressBar;", "getProgressBar", "()Landroid/widget/ProgressBar;", "b", "Landroid/widget/Button;", "getImportButton", "()Landroid/widget/Button;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ImpexButtonViews {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final ProgressBar progressBar;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Button importButton;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final RecyclerView recyclerView;

    public ImpexButtonViews(ProgressBar progressBar, Button importButton, RecyclerView recyclerView) {
        Intrinsics3.m34267g(progressBar, "progressBar");
        Intrinsics3.m34267g(importButton, "importButton");
        Intrinsics3.m34267g(recyclerView, "recyclerView");
        this.progressBar = progressBar;
        this.importButton = importButton;
        this.recyclerView = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public final void m15317a(boolean busy, boolean hasSelectedCategories) {
        boolean z9 = false;
        this.progressBar.setVisibility(busy ? 0 : 8);
        Button button = this.importButton;
        if (!busy && hasSelectedCategories) {
            z9 = true;
        }
        button.setEnabled(z9);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImpexButtonViews)) {
            return false;
        }
        ImpexButtonViews impexButtonViews = (ImpexButtonViews) other;
        return Intrinsics3.m34262b(this.progressBar, impexButtonViews.progressBar) && Intrinsics3.m34262b(this.importButton, impexButtonViews.importButton) && Intrinsics3.m34262b(this.recyclerView, impexButtonViews.recyclerView);
    }

    public int hashCode() {
        return (((this.progressBar.hashCode() * 31) + this.importButton.hashCode()) * 31) + this.recyclerView.hashCode();
    }

    public String toString() {
        return "ImpexButtonViews(progressBar=" + this.progressBar + ", importButton=" + this.importButton + ", recyclerView=" + this.recyclerView + ")";
    }
}
