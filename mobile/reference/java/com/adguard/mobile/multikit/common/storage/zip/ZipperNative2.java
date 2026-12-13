package com.adguard.mobile.multikit.common.storage.zip;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.zip.EntryInfoCallback, reason: use source file name */
/* JADX INFO: compiled from: ZipperNative.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H&¨\u0006\n"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/storage/zip/EntryInfoCallback;", "", "onEntry", "", "path", "", "compressedSize", "", "uncompressedSize", "isDirectory", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public interface ZipperNative2 {
    boolean onEntry(String path, long compressedSize, long uncompressedSize, boolean isDirectory);
}
