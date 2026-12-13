package p212X4;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import p355k5.KeyData;

/* JADX INFO: renamed from: X4.h, reason: use source file name */
/* JADX INFO: compiled from: KeyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public interface KeyManager<P> {
    /* JADX INFO: renamed from: a */
    MessageLite mo7559a(ByteString byteString);

    /* JADX INFO: renamed from: b */
    KeyData mo7560b(ByteString byteString);

    /* JADX INFO: renamed from: c */
    String mo7561c();

    /* JADX INFO: renamed from: d */
    P mo7562d(ByteString byteString);
}
