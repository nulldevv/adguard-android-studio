package p319e3;

import p477s7.JvmPlatformAnnotations;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: e3.i, reason: use source file name */
/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Le3/i;", "", "<init>", "()V", "", "query", "", "a", "(Ljava/lang/Byte;)Ljava/lang/String;", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Utils3 {

    /* JADX INFO: renamed from: a */
    public static final Utils3 f31202a = new Utils3();

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: a */
    public static final String m27607a(Byte query) {
        if (query != null && query.byteValue() == 0) {
            return "integration info";
        }
        if (query == null || query.byteValue() != 1) {
            return query == null ? "null" : "unknown value";
        }
        return "core functionality state'";
    }
}
