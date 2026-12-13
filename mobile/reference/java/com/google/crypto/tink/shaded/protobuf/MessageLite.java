package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.S, reason: use source file name */
/* JADX INFO: compiled from: MessageLite.java */
/* JADX INFO: loaded from: classes3.dex */
public interface MessageLite extends MessageLiteOrBuilder {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.S$a */
    /* JADX INFO: compiled from: MessageLite.java */
    public interface a extends MessageLiteOrBuilder, Cloneable {
        /* JADX INFO: renamed from: N */
        a mo25174k(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite);

        MessageLite build();

        /* JADX INFO: renamed from: f0 */
        a mo25066f0(MessageLite messageLite);

        /* JADX INFO: renamed from: p0 */
        MessageLite mo25067p0();
    }

    /* JADX INFO: renamed from: b */
    a mo25058b();

    /* JADX INFO: renamed from: c */
    int mo25059c();

    /* JADX INFO: renamed from: d */
    a mo25060d();

    /* JADX INFO: renamed from: e */
    InterfaceC7789a0<? extends MessageLite> mo25061e();

    /* JADX INFO: renamed from: f */
    void mo25062f(CodedOutputStream codedOutputStream);

    /* JADX INFO: renamed from: g */
    ByteString3 mo25063g();

    /* JADX INFO: renamed from: h */
    byte[] mo25064h();
}
