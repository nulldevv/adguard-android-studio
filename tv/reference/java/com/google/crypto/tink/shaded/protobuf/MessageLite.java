package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.S, reason: use source file name */
/* JADX INFO: compiled from: MessageLite.java */
/* JADX INFO: loaded from: classes2.dex */
public interface MessageLite extends MessageLiteOrBuilder {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.S$a */
    /* JADX INFO: compiled from: MessageLite.java */
    public interface a extends MessageLiteOrBuilder, Cloneable {
        /* JADX INFO: renamed from: N */
        a mo13195k(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite);

        MessageLite build();

        /* JADX INFO: renamed from: g0 */
        a mo13087g0(MessageLite messageLite);

        /* JADX INFO: renamed from: o0 */
        MessageLite mo13088o0();
    }

    /* JADX INFO: renamed from: b */
    a mo13079b();

    /* JADX INFO: renamed from: c */
    int mo13080c();

    /* JADX INFO: renamed from: d */
    a mo13081d();

    /* JADX INFO: renamed from: e */
    Parser2<? extends MessageLite> mo13082e();

    /* JADX INFO: renamed from: f */
    void mo13083f(CodedOutputStream codedOutputStream);

    /* JADX INFO: renamed from: g */
    ByteString mo13084g();

    /* JADX INFO: renamed from: h */
    byte[] mo13085h();
}
