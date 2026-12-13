package com.fasterxml.jackson.datatype.jdk8;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class WrappedIOException extends RuntimeException {
    private static final long serialVersionUID = 1;

    public WrappedIOException(IOException iOException) {
        super(iOException);
    }

    @Override // java.lang.Throwable
    public IOException getCause() {
        return (IOException) super.getCause();
    }
}
