package androidx.work.impl;

import android.content.Context;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import ch.qos.logback.core.CoreConstants;
import java.io.File;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.work.impl.Api21Impl, reason: use source file name */
/* JADX INFO: compiled from: WorkDatabasePathHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(21)
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m19802d2 = {"Landroidx/work/impl/Api21Impl;", "", "()V", "getNoBackupFilesDir", "Ljava/io/File;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "work-runtime_release"}, m19803k = 1, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class WorkDatabasePathHelper2 {
    public static final WorkDatabasePathHelper2 INSTANCE = new WorkDatabasePathHelper2();

    private WorkDatabasePathHelper2() {
    }

    @DoNotInline
    public final File getNoBackupFilesDir(Context context) {
        Intrinsics.m19859f(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        Intrinsics.m19858e(noBackupFilesDir, "context.noBackupFilesDir");
        return noBackupFilesDir;
    }
}
