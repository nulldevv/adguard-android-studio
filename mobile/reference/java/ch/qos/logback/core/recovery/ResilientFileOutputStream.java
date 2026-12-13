package ch.qos.logback.core.recovery;

import io.sentry.instrumentation.file.SentryFileOutputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes.dex */
public class ResilientFileOutputStream extends ResilientOutputStreamBase {
    private File file;
    private FileOutputStream fos;

    public ResilientFileOutputStream(File file, boolean z9, long j10) {
        this.file = file;
        this.fos = SentryFileOutputStream.b.m31790b(new FileOutputStream(file, z9), file, z9);
        this.f14945os = new BufferedOutputStream(this.fos, (int) j10);
        this.presumedClean = true;
    }

    public FileChannel getChannel() {
        if (this.f14945os == null) {
            return null;
        }
        return this.fos.getChannel();
    }

    @Override // ch.qos.logback.core.recovery.ResilientOutputStreamBase
    public String getDescription() {
        return "file [" + this.file + "]";
    }

    public File getFile() {
        return this.file;
    }

    @Override // ch.qos.logback.core.recovery.ResilientOutputStreamBase
    public OutputStream openNewOutputStream() {
        File file = this.file;
        this.fos = SentryFileOutputStream.b.m31790b(new FileOutputStream(file, true), file, true);
        return new BufferedOutputStream(this.fos);
    }

    public String toString() {
        return "c.q.l.c.recovery.ResilientFileOutputStream@" + System.identityHashCode(this);
    }
}
