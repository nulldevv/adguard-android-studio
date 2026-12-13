package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q0, reason: use source file name */
/* JADX INFO: compiled from: UnknownFieldSetLiteSchema.java */
/* JADX INFO: loaded from: classes3.dex */
public class UnknownFieldSetLiteSchema extends UnknownFieldSchema<UnknownFieldSetLite, UnknownFieldSetLite> {
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo25657g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int mo25658h(UnknownFieldSetLite unknownFieldSetLite) {
        return unknownFieldSetLite.m25683d();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int mo25659i(UnknownFieldSetLite unknownFieldSetLite) {
        return unknownFieldSetLite.m25684e();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo25661k(UnknownFieldSetLite unknownFieldSetLite, UnknownFieldSetLite unknownFieldSetLite2) {
        if (UnknownFieldSetLite.m25673c().equals(unknownFieldSetLite2)) {
            return unknownFieldSetLite;
        }
        return UnknownFieldSetLite.m25673c().equals(unknownFieldSetLite) ? UnknownFieldSetLite.m25676j(unknownFieldSetLite, unknownFieldSetLite2) : unknownFieldSetLite.m25686i(unknownFieldSetLite2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo25664n() {
        return UnknownFieldSetLite.m25677k();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo25665o(Object obj, UnknownFieldSetLite unknownFieldSetLite) {
        mo25666p(obj, unknownFieldSetLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo25666p(Object obj, UnknownFieldSetLite unknownFieldSetLite) {
        ((GeneratedMessageLite) obj).unknownFields = unknownFieldSetLite;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo25668r(UnknownFieldSetLite unknownFieldSetLite) {
        unknownFieldSetLite.m25685h();
        return unknownFieldSetLite;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo25669s(UnknownFieldSetLite unknownFieldSetLite, Writer writer) {
        unknownFieldSetLite.m25689p(writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void mo25670t(UnknownFieldSetLite unknownFieldSetLite, Writer writer) {
        unknownFieldSetLite.m25690r(writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: j */
    public void mo25660j(Object obj) {
        mo25657g(obj).m25685h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: q */
    public boolean mo25667q(Reader reader) {
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo25651a(UnknownFieldSetLite unknownFieldSetLite, int i10, int i11) {
        unknownFieldSetLite.m25688n(WireFormat.m25865c(i10, 5), Integer.valueOf(i11));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo25652b(UnknownFieldSetLite unknownFieldSetLite, int i10, long j10) {
        unknownFieldSetLite.m25688n(WireFormat.m25865c(i10, 1), Long.valueOf(j10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo25653c(UnknownFieldSetLite unknownFieldSetLite, int i10, UnknownFieldSetLite unknownFieldSetLite2) {
        unknownFieldSetLite.m25688n(WireFormat.m25865c(i10, 3), unknownFieldSetLite2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo25654d(UnknownFieldSetLite unknownFieldSetLite, int i10, ByteString3 byteString3) {
        unknownFieldSetLite.m25688n(WireFormat.m25865c(i10, 2), byteString3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo25655e(UnknownFieldSetLite unknownFieldSetLite, int i10, long j10) {
        unknownFieldSetLite.m25688n(WireFormat.m25865c(i10, 0), Long.valueOf(j10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public UnknownFieldSetLite mo25656f(Object obj) {
        UnknownFieldSetLite unknownFieldSetLiteMo25657g = mo25657g(obj);
        if (unknownFieldSetLiteMo25657g != UnknownFieldSetLite.m25673c()) {
            return unknownFieldSetLiteMo25657g;
        }
        UnknownFieldSetLite unknownFieldSetLiteM25677k = UnknownFieldSetLite.m25677k();
        mo25666p(obj, unknownFieldSetLiteM25677k);
        return unknownFieldSetLiteM25677k;
    }
}
