package com.adguard.corelibs.proxy;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
@FunctionalInterface
public interface DownloadHelper {
    void download(String str, OutputStream outputStream);
}
