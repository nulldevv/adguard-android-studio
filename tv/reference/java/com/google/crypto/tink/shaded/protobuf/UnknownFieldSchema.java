package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o0, reason: use source file name */
/* JADX INFO: compiled from: UnknownFieldSchema.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class UnknownFieldSchema<T, B> {
    /* JADX INFO: renamed from: a */
    public abstract void mo13672a(B b9, int i9, int i10);

    /* JADX INFO: renamed from: b */
    public abstract void mo13673b(B b9, int i9, long j9);

    /* JADX INFO: renamed from: c */
    public abstract void mo13674c(B b9, int i9, T t9);

    /* JADX INFO: renamed from: d */
    public abstract void mo13675d(B b9, int i9, ByteString byteString);

    /* JADX INFO: renamed from: e */
    public abstract void mo13676e(B b9, int i9, long j9);

    /* JADX INFO: renamed from: f */
    public abstract B mo13677f(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract T mo13678g(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract int mo13679h(T t9);

    /* JADX INFO: renamed from: i */
    public abstract int mo13680i(T t9);

    /* JADX INFO: renamed from: j */
    public abstract void mo13681j(Object obj);

    /* JADX INFO: renamed from: k */
    public abstract T mo13682k(T t9, T t10);

    /* JADX INFO: renamed from: l */
    public final void m13683l(B b9, Reader reader) {
        while (reader.mo13273A() != Integer.MAX_VALUE && m13684m(b9, reader)) {
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m13684m(B b9, Reader reader) throws InvalidProtocolBufferException {
        int tag = reader.getTag();
        int iM13884a = WireFormat.m13884a(tag);
        int iM13885b = WireFormat.m13885b(tag);
        if (iM13885b == 0) {
            mo13676e(b9, iM13884a, reader.mo13285M());
            return true;
        }
        if (iM13885b == 1) {
            mo13673b(b9, iM13884a, reader.mo13291d());
            return true;
        }
        if (iM13885b == 2) {
            mo13675d(b9, iM13884a, reader.mo13276D());
            return true;
        }
        if (iM13885b != 3) {
            if (iM13885b == 4) {
                return false;
            }
            if (iM13885b != 5) {
                throw InvalidProtocolBufferException.m12993e();
            }
            mo13672a(b9, iM13884a, reader.mo13296i());
            return true;
        }
        B bMo13685n = mo13685n();
        int iM13886c = WireFormat.m13886c(iM13884a, 4);
        m13683l(bMo13685n, reader);
        if (iM13886c != reader.getTag()) {
            throw InvalidProtocolBufferException.m12990b();
        }
        mo13674c(b9, iM13884a, mo13689r(bMo13685n));
        return true;
    }

    /* JADX INFO: renamed from: n */
    public abstract B mo13685n();

    /* JADX INFO: renamed from: o */
    public abstract void mo13686o(Object obj, B b9);

    /* JADX INFO: renamed from: p */
    public abstract void mo13687p(Object obj, T t9);

    /* JADX INFO: renamed from: q */
    public abstract boolean mo13688q(Reader reader);

    /* JADX INFO: renamed from: r */
    public abstract T mo13689r(B b9);

    /* JADX INFO: renamed from: s */
    public abstract void mo13690s(T t9, Writer writer);

    /* JADX INFO: renamed from: t */
    public abstract void mo13691t(T t9, Writer writer);
}
