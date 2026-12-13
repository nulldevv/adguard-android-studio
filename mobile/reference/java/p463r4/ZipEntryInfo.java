package p463r4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: r4.i, reason: use source file name and from toString */
/* JADX INFO: compiled from: ZipEntryInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, m34209d2 = {"Lr4/i;", "", "", "path", "", "isDirectory", "", "compressedSize", "uncompressedSize", "<init>", "(Ljava/lang/String;ZJJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Z", "()Z", "c", "J", "getCompressedSize", "()J", DateTokenConverter.CONVERTER_KEY, "getUncompressedSize", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ZipEntryInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String path;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isDirectory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long compressedSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long uncompressedSize;

    public ZipEntryInfo(String path, boolean z9, long j10, long j11) {
        Intrinsics3.m34267g(path, "path");
        this.path = path;
        this.isDirectory = z9;
        this.compressedSize = j10;
        this.uncompressedSize = j11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsDirectory() {
        return this.isDirectory;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZipEntryInfo)) {
            return false;
        }
        ZipEntryInfo zipEntryInfo = (ZipEntryInfo) other;
        return Intrinsics3.m34262b(this.path, zipEntryInfo.path) && this.isDirectory == zipEntryInfo.isDirectory && this.compressedSize == zipEntryInfo.compressedSize && this.uncompressedSize == zipEntryInfo.uncompressedSize;
    }

    public int hashCode() {
        return (((((this.path.hashCode() * 31) + Boolean.hashCode(this.isDirectory)) * 31) + Long.hashCode(this.compressedSize)) * 31) + Long.hashCode(this.uncompressedSize);
    }

    public String toString() {
        return "ZipEntryInfo(path=" + this.path + ", isDirectory=" + this.isDirectory + ", compressedSize=" + this.compressedSize + ", uncompressedSize=" + this.uncompressedSize + ")";
    }
}
