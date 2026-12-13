package com.adguard.corelibs.proxy;

import androidx.annotation.NonNull;
import ch.qos.logback.core.CoreConstants;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class FilterlistProcessor {

    public static class Error {
        public final ErrorCode code;
        public final long line;
        public final String url;

        public Error(ErrorCode errorCode, String str, long j9) {
            this.code = errorCode;
            this.url = str;
            this.line = j9;
        }
    }

    public enum ErrorCode {
        URL,
        FETCH,
        INCLUDE_CYCLE,
        EXPRESSION,
        LINE_CONTINUATION,
        UNBALANCED_IF,
        UNBALANCED_ENDIF,
        UNBALANCED_ELSE
    }

    public static class Metadata {
        public final String description;
        public final long expiresInSeconds;
        public final String homepage;
        public final long lastModifiedSecondsUtc;
        public final String title;
        public final String version;

        public Metadata(String str, String str2, String str3, String str4, long j9, long j10) {
            this.title = str;
            this.description = str2;
            this.homepage = str3;
            this.version = str4;
            this.expiresInSeconds = j9;
            this.lastModifiedSecondsUtc = j10;
        }

        @NonNull
        public String toString() {
            return "Metadata{title='" + this.title + CoreConstants.SINGLE_QUOTE_CHAR + ", description='" + this.description + CoreConstants.SINGLE_QUOTE_CHAR + ", homepage='" + this.homepage + CoreConstants.SINGLE_QUOTE_CHAR + ", version='" + this.version + CoreConstants.SINGLE_QUOTE_CHAR + ", expiresInSeconds=" + this.expiresInSeconds + ", lastModifiedSecondsUtc=" + this.lastModifiedSecondsUtc + CoreConstants.CURLY_RIGHT;
        }
    }

    public static class Result {
        public final String content;
        public final Error error;
        public final Metadata metadata;

        public Result(String str, Metadata metadata, Error error) {
            this.content = str;
            this.metadata = metadata;
            this.error = error;
        }
    }

    public static Result downloadAndCompile(String str, DownloadHelper downloadHelper, Iterable<String> iterable) {
        Objects.requireNonNull(str);
        Objects.requireNonNull(downloadHelper);
        Objects.requireNonNull(iterable);
        return downloadAndCompile0(str, downloadHelper, iterable);
    }

    private static native Result downloadAndCompile0(String str, DownloadHelper downloadHelper, Iterable<String> iterable);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void processData(long j9, byte[] bArr, int i9, int i10);

    public static class DownloadTaskOutputStream extends OutputStream {
        private final long nativeCookie;

        public DownloadTaskOutputStream(long j9) {
            this.nativeCookie = j9;
        }

        @Override // java.io.OutputStream
        public void write(int i9) {
            write(new byte[]{(byte) i9}, 0, 1);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            write(bArr, 0, bArr.length);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i9, int i10) {
            bArr.getClass();
            if (i9 < 0 || i10 < 0 || i9 + i10 > bArr.length) {
                throw new IndexOutOfBoundsException();
            }
            if (i10 == 0) {
                return;
            }
            FilterlistProcessor.processData(this.nativeCookie, bArr, i9, i10);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }
}
