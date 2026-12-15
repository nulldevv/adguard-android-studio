package androidx.security.crypto;

import X4.z;
import android.content.Context;
import androidx.security.crypto.EncryptedFile$EncryptedFileInputStream;
import androidx.security.crypto.EncryptedFile$EncryptedFileOutputStream;
import io.sentry.instrumentation.file.h$b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public final class EncryptedFile {
    private static final String KEYSET_ALIAS = "__androidx_security_crypto_encrypted_file_keyset__";
    private static final String KEYSET_PREF_NAME = "__androidx_security_crypto_encrypted_file_pref__";
    final Context mContext;
    final File mFile;
    final String mMasterKeyAlias;
    final z mStreamingAead;

    public EncryptedFile(File mFile, String mMasterKeyAlias, z mStreamingAead, Context mContext) {
        this.mFile = mFile;
        this.mContext = mContext;
        this.mMasterKeyAlias = mMasterKeyAlias;
        this.mStreamingAead = mStreamingAead;
    }

    public FileInputStream openFileInput() throws java.io.FileNotFoundException, java.io.IOException {
        if (this.mFile.exists()) {
            File mFile = this.mFile;
            FileInputStream fileInputStream = h$b.a(new FileInputStream(mFile), mFile);
            InputStream inputStream = this.mStreamingAead.b(fileInputStream, this.mFile.getName().getBytes(StandardCharsets.UTF_8));
            return new EncryptedFile$EncryptedFileInputStream(fileInputStream.getFD(), inputStream);
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("file doesn't exist: ");
            builder.append(this.mFile.getName());
            throw new FileNotFoundException(builder.toString());
        }
    }

    public FileOutputStream openFileOutput() throws java.io.FileNotFoundException, java.io.IOException {
        if (!this.mFile.exists()) {
            File mFile = this.mFile;
            FileOutputStream fileOutputStream = io.sentry.instrumentation.file.l$b.a(new FileOutputStream(mFile), mFile);
            OutputStream outputStream = this.mStreamingAead.a(fileOutputStream, this.mFile.getName().getBytes(StandardCharsets.UTF_8));
            return new EncryptedFile$EncryptedFileOutputStream(fileOutputStream.getFD(), outputStream);
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("output file already exists, please use a new file: ");
            builder.append(this.mFile.getName());
            throw new IOException(builder.toString());
        }
    }
}
