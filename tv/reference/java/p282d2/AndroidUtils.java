package p282d2;

import android.os.Build;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: d2.a, reason: use source file name */
/* JADX INFO: compiled from: AndroidUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m19802d2 = {"Ld2/a;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "deviceName", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AndroidUtils {

    /* JADX INFO: renamed from: a */
    public static final AndroidUtils f12103a = new AndroidUtils();

    /* JADX INFO: renamed from: a */
    public final String m14317a() {
        return Build.MANUFACTURER + " " + Build.MODEL;
    }
}
