package p016B5;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: B5.b, reason: use source file name */
/* JADX INFO: compiled from: MimeType.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m34209d2 = {"LB5/b;", "", "", "mime", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getMime", "()Ljava/lang/String;", "Application_Json", "Application_OctetStream", "Application_Zip", "Text_Plain", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum MimeType2 {
    Application_Json("application/json"),
    Application_OctetStream("application/octet-stream"),
    Application_Zip("application/zip"),
    Text_Plain("text/plain");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    private final String mime;

    MimeType2(String str) {
        this.mime = str;
    }

    public static EnumEntries<MimeType2> getEntries() {
        return $ENTRIES;
    }

    public final String getMime() {
        return this.mime;
    }
}
