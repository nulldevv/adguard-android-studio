package p212X4;

import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p355k5.EncryptedKeyset;
import p355k5.Keyset;

/* JADX INFO: renamed from: X4.b, reason: use source file name */
/* JADX INFO: compiled from: BinaryKeysetReader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class BinaryKeysetReader implements KeysetReader {

    /* JADX INFO: renamed from: a */
    public final InputStream f6289a;

    public BinaryKeysetReader(InputStream inputStream) {
        this.f6289a = inputStream;
    }

    /* JADX INFO: renamed from: b */
    public static KeysetReader m7551b(byte[] bArr) {
        return new BinaryKeysetReader(new ByteArrayInputStream(bArr));
    }

    @Override // p212X4.KeysetReader
    /* JADX INFO: renamed from: a */
    public EncryptedKeyset mo7552a() throws IOException {
        try {
            return EncryptedKeyset.m19748a0(this.f6289a, ExtensionRegistryLite.m13692b());
        } finally {
            this.f6289a.close();
        }
    }

    @Override // p212X4.KeysetReader
    public Keyset read() throws IOException {
        try {
            return Keyset.m19356f0(this.f6289a, ExtensionRegistryLite.m13692b());
        } finally {
            this.f6289a.close();
        }
    }
}
