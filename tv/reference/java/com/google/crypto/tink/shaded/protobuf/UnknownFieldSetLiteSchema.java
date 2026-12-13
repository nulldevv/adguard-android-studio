package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q0, reason: use source file name */
/* JADX INFO: compiled from: UnknownFieldSetLiteSchema.java */
/* JADX INFO: loaded from: classes2.dex */
public class UnknownFieldSetLiteSchema extends UnknownFieldSchema<UnknownFieldSetLite, UnknownFieldSetLite> {
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo13678g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int mo13679h(UnknownFieldSetLite unknownFieldSetLite) {
        return unknownFieldSetLite.m13704d();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int mo13680i(UnknownFieldSetLite unknownFieldSetLite) {
        return unknownFieldSetLite.m13705e();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo13682k(UnknownFieldSetLite unknownFieldSetLite, UnknownFieldSetLite unknownFieldSetLite2) {
        if (UnknownFieldSetLite.m13694c().equals(unknownFieldSetLite2)) {
            return unknownFieldSetLite;
        }
        return UnknownFieldSetLite.m13694c().equals(unknownFieldSetLite) ? UnknownFieldSetLite.m13697j(unknownFieldSetLite, unknownFieldSetLite2) : unknownFieldSetLite.m13707i(unknownFieldSetLite2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo13685n() {
        return UnknownFieldSetLite.m13698k();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo13686o(Object obj, UnknownFieldSetLite unknownFieldSetLite) {
        mo13687p(obj, unknownFieldSetLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo13687p(Object obj, UnknownFieldSetLite unknownFieldSetLite) {
        ((GeneratedMessageLite) obj).unknownFields = unknownFieldSetLite;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo13689r(UnknownFieldSetLite unknownFieldSetLite) {
        unknownFieldSetLite.m13706h();
        return unknownFieldSetLite;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo13690s(UnknownFieldSetLite unknownFieldSetLite, Writer writer) {
        unknownFieldSetLite.m13710p(writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void mo13691t(UnknownFieldSetLite unknownFieldSetLite, Writer writer) {
        unknownFieldSetLite.m13711r(writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: j */
    public void mo13681j(Object obj) {
        mo13678g(obj).m13706h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: q */
    public boolean mo13688q(Reader reader) {
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo13672a(UnknownFieldSetLite unknownFieldSetLite, int i9, int i10) {
        unknownFieldSetLite.m13709n(WireFormat.m13886c(i9, 5), Integer.valueOf(i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo13673b(UnknownFieldSetLite unknownFieldSetLite, int i9, long j9) {
        unknownFieldSetLite.m13709n(WireFormat.m13886c(i9, 1), Long.valueOf(j9));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo13674c(UnknownFieldSetLite unknownFieldSetLite, int i9, UnknownFieldSetLite unknownFieldSetLite2) {
        unknownFieldSetLite.m13709n(WireFormat.m13886c(i9, 3), unknownFieldSetLite2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo13675d(UnknownFieldSetLite unknownFieldSetLite, int i9, ByteString byteString) {
        unknownFieldSetLite.m13709n(WireFormat.m13886c(i9, 2), byteString);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo13676e(UnknownFieldSetLite unknownFieldSetLite, int i9, long j9) {
        unknownFieldSetLite.m13709n(WireFormat.m13886c(i9, 0), Long.valueOf(j9));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo13677f(Object obj) {
        UnknownFieldSetLite unknownFieldSetLiteMo13678g = mo13678g(obj);
        if (unknownFieldSetLiteMo13678g != UnknownFieldSetLite.m13694c()) {
            return unknownFieldSetLiteMo13678g;
        }
        UnknownFieldSetLite unknownFieldSetLiteM13698k = UnknownFieldSetLite.m13698k();
        mo13687p(obj, unknownFieldSetLiteM13698k);
        return unknownFieldSetLiteM13698k;
    }
}
