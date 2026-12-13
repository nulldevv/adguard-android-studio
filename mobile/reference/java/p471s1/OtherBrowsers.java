package p471s1;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: s1.c, reason: use source file name */
/* JADX INFO: compiled from: OtherBrowsers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m34209d2 = {"Ls1/c;", "", "", "packageName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getPackageName", "()Ljava/lang/String;", "Chrome", "Firefox", "Brave", "Opera", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum OtherBrowsers {
    Chrome("com.android.chrome"),
    Firefox("org.mozilla.firefox"),
    Brave("com.brave.browser"),
    Opera("com.opera.browser");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    private final String packageName;

    OtherBrowsers(String str) {
        this.packageName = str;
    }

    public static EnumEntries<OtherBrowsers> getEntries() {
        return $ENTRIES;
    }

    public final String getPackageName() {
        return this.packageName;
    }
}
