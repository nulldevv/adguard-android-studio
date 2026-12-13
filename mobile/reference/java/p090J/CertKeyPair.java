package p090J;

import p334f7.Arrays;
import p334f7.ArraysJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J.a, reason: use source file name */
/* JADX INFO: compiled from: CertKeyPair.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0016"}, m34209d2 = {"LJ/a;", "", "", "", "pair", "<init>", "([[B)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "[[B", "b", "()[[B", "()[B", "certificate", "c", "privateKey", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CertKeyPair {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final byte[][] pair;

    public CertKeyPair(byte[][] pair) {
        Intrinsics3.m34267g(pair, "pair");
        this.pair = pair;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m6483a() {
        return this.pair[0];
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[][] getPair() {
        return this.pair;
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m6485c() {
        return this.pair[1];
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CertKeyPair) && Arrays.m28428d(this.pair, ((CertKeyPair) other).pair);
    }

    public int hashCode() {
        return ArraysJVM.m28426b(this.pair);
    }
}
