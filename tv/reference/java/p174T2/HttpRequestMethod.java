package p174T2;

import androidx.browser.trusted.sharing.ShareTarget;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: T2.j, reason: use source file name */
/* JADX INFO: compiled from: HttpRequestMethod.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m19802d2 = {"LT2/j;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", ShareTarget.METHOD_GET, ShareTarget.METHOD_POST, "http_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum HttpRequestMethod {
    GET(ShareTarget.METHOD_GET),
    POST(ShareTarget.METHOD_POST);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    private final String value;

    HttpRequestMethod(String str) {
        this.value = str;
    }

    public static EnumEntries<HttpRequestMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
