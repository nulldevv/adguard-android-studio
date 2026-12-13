package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.f0, reason: use source file name */
/* JADX INFO: compiled from: RawMessageInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public final class RawMessageInfo implements MessageInfo {

    /* JADX INFO: renamed from: a */
    public final MessageLite f11811a;

    /* JADX INFO: renamed from: b */
    public final String f11812b;

    /* JADX INFO: renamed from: c */
    public final Object[] f11813c;

    /* JADX INFO: renamed from: d */
    public final int f11814d;

    public RawMessageInfo(MessageLite messageLite, String str, Object[] objArr) {
        this.f11811a = messageLite;
        this.f11812b = str;
        this.f11813c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f11814d = cCharAt;
            return;
        }
        int i9 = cCharAt & 8191;
        int i10 = 13;
        int i11 = 1;
        while (true) {
            int i12 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f11814d = i9 | (cCharAt2 << i10);
                return;
            } else {
                i9 |= (cCharAt2 & 8191) << i10;
                i10 += 13;
                i11 = i12;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    /* JADX INFO: renamed from: a */
    public boolean mo13076a() {
        return (this.f11814d & 2) == 2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    /* JADX INFO: renamed from: b */
    public MessageLite mo13077b() {
        return this.f11811a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    /* JADX INFO: renamed from: c */
    public ProtoSyntax mo13078c() {
        return (this.f11814d & 1) == 1 ? ProtoSyntax.PROTO2 : ProtoSyntax.PROTO3;
    }

    /* JADX INFO: renamed from: d */
    public Object[] m13270d() {
        return this.f11813c;
    }

    /* JADX INFO: renamed from: e */
    public String m13271e() {
        return this.f11812b;
    }
}
