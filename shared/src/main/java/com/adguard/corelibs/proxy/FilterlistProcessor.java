package com.adguard.corelibs.proxy;

import androidx.annotation.NonNull;
import java.io.OutputStream;
import java.util.Objects;

public class FilterlistProcessor {

    public static class Error {
        public final ErrorCode code;
        public final long line;
        public final String url;

        public Error(ErrorCode code, String url, long line) {
            this.code = code;
            this.url = url;
            this.line = line;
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

        public Metadata(String title, String description, String homepage, String version, long expiresInSeconds, long lastModifiedSecondsUtc) {
            this.title = title;
            this.description = description;
            this.homepage = homepage;
            this.version = version;
            this.expiresInSeconds = expiresInSeconds;
            this.lastModifiedSecondsUtc = lastModifiedSecondsUtc;
        }

        @NonNull
        public String toString() {
            return "Metadata{title='" + this.title + "', description='" + this.description + "', homepage='" + this.homepage + "', version='" + this.version + "', expiresInSeconds=" + this.expiresInSeconds + ", lastModifiedSecondsUtc=" + this.lastModifiedSecondsUtc + '}';
        }
    }

    public static class Result {
        public final String content;
        public final Error error;
        public final Metadata metadata;

        public Result(String content, Metadata metadata, Error error) {
            this.content = content;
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

    public static native void processData(long j, byte[] bArr, int i, int i2);

    public static class DownloadTaskOutputStream extends OutputStream {
        private final long nativeCookie;

        public DownloadTaskOutputStream(long nativeCookie) {
            this.nativeCookie = nativeCookie;
        }

        @Override
        public void write(int i) {
            write(new byte[]{(byte) i}, 0, 1);
        }

        @Override
        public void write(byte[] bArr) {
            write(bArr, 0, bArr.length);
        }

        @Override
        public void write(byte[] bArr, int i, int i2) {
            bArr.getClass();
            if (i < 0 || i2 < 0 || i + i2 > bArr.length) {
                throw new IndexOutOfBoundsException();
            }
            if (i2 == 0) {
                return;
            }
            FilterlistProcessor.processData(this.nativeCookie, bArr, i, i2);
        }

        @Override
        public void close() {
        }

        @Override
        public void flush() {
        }
    }
}
