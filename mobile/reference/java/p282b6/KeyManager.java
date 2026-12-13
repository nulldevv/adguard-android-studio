package p282b6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import p432o6.KeyData;

/* JADX INFO: renamed from: b6.h, reason: use source file name */
/* JADX INFO: compiled from: KeyManager.java */
/* JADX INFO: loaded from: classes3.dex */
public interface KeyManager<P> {
    /* JADX INFO: renamed from: a */
    MessageLite mo15567a(ByteString3 byteString3);

    /* JADX INFO: renamed from: b */
    KeyData mo15568b(ByteString3 byteString3);

    /* JADX INFO: renamed from: c */
    String mo15569c();

    /* JADX INFO: renamed from: d */
    P mo15570d(ByteString3 byteString3);
}
