package p282b6;

import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p432o6.EncryptedKeyset;
import p432o6.Keyset;

/* JADX INFO: renamed from: b6.b, reason: use source file name */
/* JADX INFO: compiled from: BinaryKeysetReader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class BinaryKeysetReader implements KeysetReader {

    /* JADX INFO: renamed from: a */
    public final InputStream f14262a;

    public BinaryKeysetReader(InputStream inputStream) {
        this.f14262a = inputStream;
    }

    /* JADX INFO: renamed from: b */
    public static KeysetReader m15559b(byte[] bArr) {
        return new BinaryKeysetReader(new ByteArrayInputStream(bArr));
    }

    @Override // p282b6.KeysetReader
    /* JADX INFO: renamed from: a */
    public EncryptedKeyset mo15560a() throws IOException {
        try {
            return EncryptedKeyset.m36782a0(this.f14262a, ExtensionRegistryLite.m25671b());
        } finally {
            this.f14262a.close();
        }
    }

    @Override // p282b6.KeysetReader
    public Keyset read() throws IOException {
        try {
            return Keyset.m36390g0(this.f14262a, ExtensionRegistryLite.m25671b());
        } finally {
            this.f14262a.close();
        }
    }
}
