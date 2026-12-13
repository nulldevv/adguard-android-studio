package p110L;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p371j0.CollectRequisiteExportResult;
import p371j0.CollectRequisiteImportResult;
import p371j0.ExportState;
import p371j0.RequisiteForExport;
import p371j0.RequisiteForImport;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: L.q, reason: use source file name */
/* JADX INFO: compiled from: StorageImpExManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"LL/q;", "", "", "a", "()Ljava/lang/String;", "Landroid/net/Uri;", "uri", "Lj0/d;", "requisiteForExport", "Lj0/c;", "g", "(Landroid/net/Uri;Lj0/d;)Lj0/c;", "Lj0/a;", "c", "(Landroid/net/Uri;)Lj0/a;", "Lj0/b;", DateTokenConverter.CONVERTER_KEY, "(Landroid/net/Uri;)Lj0/b;", "Lj0/e;", "requisite", "Le7/E;", "b", "(Lj0/e;)V", "f", "e", "(Landroid/net/Uri;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface StorageImpExManager {
    /* JADX INFO: renamed from: a */
    String mo7331a();

    /* JADX INFO: renamed from: b */
    void mo7332b(RequisiteForImport requisite);

    /* JADX INFO: renamed from: c */
    CollectRequisiteExportResult mo7333c(Uri uri);

    /* JADX INFO: renamed from: d */
    CollectRequisiteImportResult mo7334d(Uri uri);

    /* JADX INFO: renamed from: e */
    void mo7335e(Uri uri);

    /* JADX INFO: renamed from: f */
    void mo7336f(RequisiteForImport requisite);

    /* JADX INFO: renamed from: g */
    ExportState mo7337g(Uri uri, RequisiteForExport requisiteForExport);
}
