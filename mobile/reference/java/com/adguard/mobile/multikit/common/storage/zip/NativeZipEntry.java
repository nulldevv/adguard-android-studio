package com.adguard.mobile.multikit.common.storage.zip;

import java.util.Arrays;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: ZipperNative.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0017\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;", "", "", "type", "", "pathInZip", "filePath", "", "data", "<init>", "(ILjava/lang/String;Ljava/lang/String;[B)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "I", "getType", "Ljava/lang/String;", "getPathInZip", "getFilePath", "[B", "getData", "()[B", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class NativeZipEntry {
    private final byte[] data;
    private final String filePath;
    private final String pathInZip;
    private final int type;

    public NativeZipEntry(int i10, String pathInZip, String str, byte[] bArr) {
        Intrinsics3.m34267g(pathInZip, "pathInZip");
        this.type = i10;
        this.pathInZip = pathInZip;
        this.filePath = str;
        this.data = bArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics3.m34262b(NativeZipEntry.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics3.m34265e(other, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry");
        NativeZipEntry nativeZipEntry = (NativeZipEntry) other;
        if (this.type != nativeZipEntry.type || !Intrinsics3.m34262b(this.pathInZip, nativeZipEntry.pathInZip) || !Intrinsics3.m34262b(this.filePath, nativeZipEntry.filePath)) {
            return false;
        }
        byte[] bArr = this.data;
        if (bArr != null) {
            byte[] bArr2 = nativeZipEntry.data;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (nativeZipEntry.data != null) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = ((this.type * 31) + this.pathInZip.hashCode()) * 31;
        String str = this.filePath;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        byte[] bArr = this.data;
        return iHashCode2 + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public String toString() {
        return "NativeZipEntry(type=" + this.type + ", pathInZip=" + this.pathInZip + ", filePath=" + this.filePath + ", data=" + Arrays.toString(this.data) + ")";
    }
}
