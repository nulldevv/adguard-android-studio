package p090J;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import ch.qos.logback.core.CoreConstants;
import p139N8.Regex4;
import p139N8.StringNumberConversions;
import p139N8.Strings2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J.o, reason: use source file name */
/* JADX INFO: compiled from: MagiskHelperImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"LJ/o;", "LJ/n;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "c", "()Ljava/lang/String;", "", "b", "()I", "Landroid/content/Intent;", "a", "()Landroid/content/Intent;", "Landroid/content/Context;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MagiskHelperImpl implements MagiskHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public MagiskHelperImpl(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    @Override // p090J.MagiskHelper
    /* JADX INFO: renamed from: a */
    public Intent mo6687a() {
        return this.context.getPackageManager().getLaunchIntentForPackage("com.topjohnwu.magisk");
    }

    @Override // p090J.MagiskHelper
    /* JADX INFO: renamed from: b */
    public int mo6688b() {
        String strM8872f;
        String strM9037Y0;
        Integer numM8974m;
        String strM6689c = m6689c();
        if (strM6689c == null || (strM8872f = new Regex4("[^0-9.]").m8872f(strM6689c, "")) == null || (strM9037Y0 = Strings2.m9037Y0(strM8872f, ".", null, 2, null)) == null || (numM8974m = StringNumberConversions.m8974m(strM9037Y0)) == null) {
            return -1;
        }
        return numM8974m.intValue();
    }

    /* JADX INFO: renamed from: c */
    public String m6689c() {
        try {
            PackageInfo packageInfo = this.context.getPackageManager().getPackageInfo("com.topjohnwu.magisk", 0);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
