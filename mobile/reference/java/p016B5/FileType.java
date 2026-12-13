package p016B5;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: B5.a, reason: use source file name */
/* JADX INFO: compiled from: FileType.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\n\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\t\u0010\bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m34209d2 = {"LB5/a;", "", "", "extension", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getExtension", "()Ljava/lang/String;", "getExtensionWithDot", "extensionWithDot", "Companion", "a", "Zip", "Txt", "Json", "Binary", "Manifest", "Db", "Plist", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum FileType {
    Zip("zip"),
    Txt("txt"),
    Json("json"),
    Binary("bin"),
    Manifest("mf"),
    Db("db"),
    Plist("plist");

    private final String extension;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    FileType(String str) {
        this.extension = str;
    }

    public static EnumEntries<FileType> getEntries() {
        return $ENTRIES;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final String getExtensionWithDot() {
        return "." + this.extension;
    }
}
