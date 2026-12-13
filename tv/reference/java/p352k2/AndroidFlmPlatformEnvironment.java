package p352k2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.File;
import java.util.List;
import p386n6.Collections5;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k2.c, reason: use source file name */
/* JADX INFO: compiled from: AndroidFlmPlatformEnvironment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\u0016"}, m19802d2 = {"Lk2/c;", "Lk2/f;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "workingDirectory", "b", DateTokenConverter.CONVERTER_KEY, "appName", "", "c", "Ljava/util/List;", "e", "()Ljava/util/List;", "compilerConditionalConstants", "appVersion", "adguard_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AndroidFlmPlatformEnvironment implements FlmPlatformEnvironment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String workingDirectory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String appName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List<String> compilerConditionalConstants;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String appVersion;

    /* JADX WARN: Code duplicated, block: B:11:0x005f A[PHI: r5
  0x005f: PHI (r5v5 java.lang.String) = (r5v4 java.lang.String), (r5v8 java.lang.String) binds: [B:13:0x0070, B:9:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    public AndroidFlmPlatformEnvironment(Context context) {
        String str;
        String str2 = "";
        Intrinsics.m19859f(context, "context");
        File file = new File(context.getFilesDir(), "flm");
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        Intrinsics.m19858e(absolutePath, "getAbsolutePath(...)");
        this.workingDirectory = absolutePath;
        String packageName = context.getPackageName();
        Intrinsics.m19858e(packageName, "getPackageName(...)");
        this.appName = packageName;
        this.compilerConditionalConstants = Collections5.m22328p("adguard", "adguard_app_android");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                str = context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L)).versionName;
                if (str != null) {
                    str2 = str;
                }
            } else {
                str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                if (str != null) {
                    str2 = str;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        Intrinsics.m19858e(str2, "run(...)");
        this.appVersion = str2;
    }

    @Override // p352k2.FlmPlatformEnvironment
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getAppVersion() {
        return this.appVersion;
    }

    @Override // p352k2.FlmPlatformEnvironment
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getAppName() {
        return this.appName;
    }

    @Override // p352k2.FlmPlatformEnvironment
    /* JADX INFO: renamed from: e */
    public List<String> mo19220e() {
        return this.compilerConditionalConstants;
    }

    @Override // p352k2.FlmPlatformEnvironment
    /* JADX INFO: renamed from: f, reason: from getter */
    public String getWorkingDirectory() {
        return this.workingDirectory;
    }
}
