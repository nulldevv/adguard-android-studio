package p419n4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import java.io.File;
import java.nio.file.Files;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p334f7.Sets2;
import p455q7.Utils4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: n4.c, reason: use source file name */
/* JADX INFO: compiled from: AndroidCleanSlateExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\nB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"Ln4/c;", "Ln4/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "", "protectedNames", "<init>", "(Landroid/content/Context;Ljava/util/Set;)V", "Le7/E;", "a", "()V", "Ljava/io/File;", "entry", "b", "(Ljava/io/File;)V", "Landroid/content/Context;", "Ljava/util/Set;", "c", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AndroidCleanSlateExecutor implements CleanSlateExecutor {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f37566d = LoggerFactory.f756a.m1215b(Reflection.m34216b(AndroidCleanSlateExecutor.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Set<String> protectedNames;

    public AndroidCleanSlateExecutor(Context context, Set<String> protectedNames) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(protectedNames, "protectedNames");
        this.context = context;
        this.protectedNames = protectedNames;
    }

    @Override // p419n4.CleanSlateExecutor
    /* JADX INFO: renamed from: a */
    public void mo35387a() {
        File[] fileArrListFiles = this.context.getDataDir().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (this.protectedNames.contains(file.getName())) {
                    f37566d.info("Keeping " + file.getName());
                } else if (Files.isSymbolicLink(file.toPath())) {
                    f37566d.info("Leaving the symlink " + file.getName() + " alone");
                } else {
                    Intrinsics3.m34264d(file);
                    m35388b(file);
                }
            }
        }
        File externalCacheDir = this.context.getExternalCacheDir();
        if (externalCacheDir != null) {
            m35388b(externalCacheDir);
        }
        File externalFilesDir = this.context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            m35388b(externalFilesDir);
        }
        f37566d.info("Clean slate finished, kept: " + this.protectedNames);
    }

    /* JADX INFO: renamed from: b */
    public final void m35388b(File entry) {
        if (Utils4.m37616l(entry)) {
            return;
        }
        f37566d.warn("Failed to remove " + entry.getAbsolutePath() + " entirely");
    }

    public /* synthetic */ AndroidCleanSlateExecutor(Context context, Set set, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? Sets2.m28321d() : set);
    }
}
