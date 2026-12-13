package com.adguard.corelibs.proxy.userscripts;

import com.adguard.corelibs.logger.NativeLogger;
import com.adguard.corelibs.proxy.DownloadHelper;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class UserscriptParser {
    private static final NativeLogger.Facade LOG = NativeLogger.getFacade(UserscriptParser.class);
    private DownloadHelper downloadHelper;

    public static class UnsupportedUserstyleException extends Exception {
        public UnsupportedUserstyleException() {
        }

        public UnsupportedUserstyleException(String str) {
            super(str);
        }
    }

    static {
        init();
    }

    public UserscriptParser(DownloadHelper downloadHelper) {
        this.downloadHelper = downloadHelper;
    }

    private int download(String str, long j10) {
        try {
            DownloadTaskOutputStream downloadTaskOutputStream = new DownloadTaskOutputStream(j10);
            try {
                this.downloadHelper.download(str, downloadTaskOutputStream);
                downloadTaskOutputStream.close();
                return 0;
            } catch (Throwable th) {
                try {
                    downloadTaskOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            LOG.warn("Error downloading userscript: " + str, th3);
            return 1;
        }
    }

    private static native void init();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void processData(long j10, byte[] bArr, int i10, int i11);

    public native boolean isUpdateAvailable(String str, String str2);

    public native String makeMetaJson(String str, String str2, String str3, boolean z9);

    public static class DownloadTaskOutputStream extends OutputStream {
        private final long nativeCookie;

        public DownloadTaskOutputStream(long j10) {
            this.nativeCookie = j10;
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            write(new byte[]{(byte) i10}, 0, 1);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            write(bArr, 0, bArr.length);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            if (i10 < 0 || i11 < 0 || i10 + i11 > bArr.length) {
                throw new IndexOutOfBoundsException();
            }
            if (i11 == 0) {
                return;
            }
            UserscriptParser.processData(this.nativeCookie, bArr, i10, i11);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }
}
