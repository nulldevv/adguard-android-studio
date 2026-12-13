package com.adguard.corelibs.proxy;

import java.io.OutputStream;

@FunctionalInterface
public interface DownloadHelper {
    void download(String str, OutputStream outputStream);
}
