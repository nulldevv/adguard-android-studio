package com.adguard.corelibs;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public interface HttpRequestHelper {
    default int get(String str, OutputStream outputStream) throws IOException {
        throw new IOException("GET not implemented");
    }

    default int post(String str, byte[] bArr, OutputStream outputStream) throws IOException {
        throw new IOException("POST not implenented");
    }
}
