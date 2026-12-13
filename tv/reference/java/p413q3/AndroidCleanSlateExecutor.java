package p413q3;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import java.io.File;
import java.nio.file.Files;
import java.util.Set;
import p386n6.Sets2;
import p496y6.Utils4;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: q3.c, reason: use source file name */
/* JADX INFO: compiled from: AndroidCleanSlateExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\nB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011¨\u0006\u0013"}, m19802d2 = {"Lq3/c;", "Lq3/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "", "protectedNames", "<init>", "(Landroid/content/Context;Ljava/util/Set;)V", "Lm6/E;", "a", "()V", "Ljava/io/File;", "entry", "b", "(Ljava/io/File;)V", "Landroid/content/Context;", "Ljava/util/Set;", "c", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AndroidCleanSlateExecutor implements CleanSlateExecutor {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f19664d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(AndroidCleanSlateExecutor.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Set<String> protectedNames;

    public AndroidCleanSlateExecutor(Context context, Set<String> protectedNames) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(protectedNames, "protectedNames");
        this.context = context;
        this.protectedNames = protectedNames;
    }

    @Override // p413q3.CleanSlateExecutor
    /* JADX INFO: renamed from: a */
    public void mo23355a() {
        File[] fileArrListFiles = this.context.getDataDir().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (this.protectedNames.contains(file.getName())) {
                    f19664d.info("Keeping " + file.getName());
                } else if (Files.isSymbolicLink(file.toPath())) {
                    f19664d.info("Leaving the symlink " + file.getName() + " alone");
                } else {
                    Intrinsics.m19856c(file);
                    m23356b(file);
                }
            }
        }
        File externalCacheDir = this.context.getExternalCacheDir();
        if (externalCacheDir != null) {
            m23356b(externalCacheDir);
        }
        File externalFilesDir = this.context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            m23356b(externalFilesDir);
        }
        f19664d.info("Clean slate finished, kept: " + this.protectedNames);
    }

    /* JADX INFO: renamed from: b */
    public final void m23356b(File entry) {
        if (Utils4.m26241l(entry)) {
            return;
        }
        f19664d.warn("Failed to remove " + entry.getAbsolutePath() + " entirely");
    }

    public /* synthetic */ AndroidCleanSlateExecutor(Context context, Set set, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i9 & 2) != 0 ? Sets2.m22029d() : set);
    }
}
