package com.adguard.corelibs.proxy.userscripts;

import com.adguard.corelibs.logger.NativeLogger;
import com.adguard.corelibs.proxy.DownloadHelper;
import java.io.OutputStream;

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

    private int download(String str, long j) {
        try {
            DownloadTaskOutputStream downloadTaskOutputStream = new DownloadTaskOutputStream(j);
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

    public static native void processData(long j, byte[] bArr, int i, int i2);

    public native boolean isUpdateAvailable(String str, String str2);

    public native String makeMetaJson(String str, String str2, String str3, boolean z);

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
            UserscriptParser.processData(this.nativeCookie, bArr, i, i2);
        }

        @Override
        public void close() {
        }

        @Override
        public void flush() {
        }
    }
}
