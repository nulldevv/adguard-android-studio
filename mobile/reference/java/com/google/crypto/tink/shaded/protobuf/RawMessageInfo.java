package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.f0, reason: use source file name */
/* JADX INFO: compiled from: RawMessageInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public final class RawMessageInfo implements MessageInfo {

    /* JADX INFO: renamed from: a */
    public final MessageLite f26198a;

    /* JADX INFO: renamed from: b */
    public final String f26199b;

    /* JADX INFO: renamed from: c */
    public final Object[] f26200c;

    /* JADX INFO: renamed from: d */
    public final int f26201d;

    public RawMessageInfo(MessageLite messageLite, String str, Object[] objArr) {
        this.f26198a = messageLite;
        this.f26199b = str;
        this.f26200c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f26201d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f26201d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    /* JADX INFO: renamed from: a */
    public boolean mo25055a() {
        return (this.f26201d & 2) == 2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    /* JADX INFO: renamed from: b */
    public MessageLite mo25056b() {
        return this.f26198a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    /* JADX INFO: renamed from: c */
    public ProtoSyntax mo25057c() {
        return (this.f26201d & 1) == 1 ? ProtoSyntax.PROTO2 : ProtoSyntax.PROTO3;
    }

    /* JADX INFO: renamed from: d */
    public Object[] m25249d() {
        return this.f26200c;
    }

    /* JADX INFO: renamed from: e */
    public String m25250e() {
        return this.f26199b;
    }
}
