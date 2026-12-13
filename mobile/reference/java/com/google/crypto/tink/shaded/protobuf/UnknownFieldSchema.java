package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o0, reason: use source file name */
/* JADX INFO: compiled from: UnknownFieldSchema.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class UnknownFieldSchema<T, B> {
    /* JADX INFO: renamed from: a */
    public abstract void mo25651a(B b10, int i10, int i11);

    /* JADX INFO: renamed from: b */
    public abstract void mo25652b(B b10, int i10, long j10);

    /* JADX INFO: renamed from: c */
    public abstract void mo25653c(B b10, int i10, T t10);

    /* JADX INFO: renamed from: d */
    public abstract void mo25654d(B b10, int i10, ByteString3 byteString3);

    /* JADX INFO: renamed from: e */
    public abstract void mo25655e(B b10, int i10, long j10);

    /* JADX INFO: renamed from: f */
    public abstract B mo25656f(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract T mo25657g(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract int mo25658h(T t10);

    /* JADX INFO: renamed from: i */
    public abstract int mo25659i(T t10);

    /* JADX INFO: renamed from: j */
    public abstract void mo25660j(Object obj);

    /* JADX INFO: renamed from: k */
    public abstract T mo25661k(T t10, T t11);

    /* JADX INFO: renamed from: l */
    public final void m25662l(B b10, Reader reader) {
        while (reader.mo25252A() != Integer.MAX_VALUE && m25663m(b10, reader)) {
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m25663m(B b10, Reader reader) throws InvalidProtocolBufferException {
        int tag = reader.getTag();
        int iM25863a = WireFormat.m25863a(tag);
        int iM25864b = WireFormat.m25864b(tag);
        if (iM25864b == 0) {
            mo25655e(b10, iM25863a, reader.mo25264M());
            return true;
        }
        if (iM25864b == 1) {
            mo25652b(b10, iM25863a, reader.mo25270d());
            return true;
        }
        if (iM25864b == 2) {
            mo25654d(b10, iM25863a, reader.mo25255D());
            return true;
        }
        if (iM25864b != 3) {
            if (iM25864b == 4) {
                return false;
            }
            if (iM25864b != 5) {
                throw InvalidProtocolBufferException.m24972e();
            }
            mo25651a(b10, iM25863a, reader.mo25275i());
            return true;
        }
        B bMo25664n = mo25664n();
        int iM25865c = WireFormat.m25865c(iM25863a, 4);
        m25662l(bMo25664n, reader);
        if (iM25865c != reader.getTag()) {
            throw InvalidProtocolBufferException.m24969b();
        }
        mo25653c(b10, iM25863a, mo25668r(bMo25664n));
        return true;
    }

    /* JADX INFO: renamed from: n */
    public abstract B mo25664n();

    /* JADX INFO: renamed from: o */
    public abstract void mo25665o(Object obj, B b10);

    /* JADX INFO: renamed from: p */
    public abstract void mo25666p(Object obj, T t10);

    /* JADX INFO: renamed from: q */
    public abstract boolean mo25667q(Reader reader);

    /* JADX INFO: renamed from: r */
    public abstract T mo25668r(B b10);

    /* JADX INFO: renamed from: s */
    public abstract void mo25669s(T t10, Writer writer);

    /* JADX INFO: renamed from: t */
    public abstract void mo25670t(T t10, Writer writer);
}
