package p081J;

import android.net.Uri;
import p300f0.CollectRequisiteExportResult;
import p300f0.ExportState;
import p300f0.RequisiteForExport;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: J.o, reason: use source file name */
/* JADX INFO: compiled from: StorageImpExManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"LJ/o;", "", "Landroid/net/Uri;", "uri", "Lf0/c;", "requisiteForExport", "Lf0/b;", "b", "(Landroid/net/Uri;Lf0/c;)Lf0/b;", "Lf0/a;", "a", "(Landroid/net/Uri;)Lf0/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface StorageImpExManager {
    /* JADX INFO: renamed from: a */
    CollectRequisiteExportResult mo2881a(Uri uri);

    /* JADX INFO: renamed from: b */
    ExportState mo2882b(Uri uri, RequisiteForExport requisiteForExport);
}
