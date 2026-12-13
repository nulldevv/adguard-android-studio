package p342j2;

import p007A6.JvmPlatformAnnotations;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: j2.i, reason: use source file name */
/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lj2/i;", "", "<init>", "()V", "", "query", "", "a", "(Ljava/lang/Byte;)Ljava/lang/String;", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Utils3 {

    /* JADX INFO: renamed from: a */
    public static final Utils3 f16178a = new Utils3();

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: a */
    public static final String m18776a(Byte query) {
        if (query != null && query.byteValue() == 0) {
            return "integration info";
        }
        if (query == null || query.byteValue() != 1) {
            return query == null ? "null" : "unknown value";
        }
        return "core functionality state'";
    }
}
