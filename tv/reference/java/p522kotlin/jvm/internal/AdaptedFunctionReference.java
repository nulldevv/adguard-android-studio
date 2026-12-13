package p522kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: renamed from: kotlin.jvm.internal.a, reason: use source file name */
/* JADX INFO: compiled from: AdaptedFunctionReference.java */
/* JADX INFO: loaded from: classes2.dex */
public class AdaptedFunctionReference implements FunctionBase, Serializable {

    /* JADX INFO: renamed from: e */
    public final Object f16752e;

    /* JADX INFO: renamed from: i */
    public final Class f16753i;

    /* JADX INFO: renamed from: j */
    public final String f16754j;

    /* JADX INFO: renamed from: k */
    public final String f16755k;

    /* JADX INFO: renamed from: l */
    public final boolean f16756l;

    /* JADX INFO: renamed from: m */
    public final int f16757m;

    /* JADX INFO: renamed from: n */
    public final int f16758n;

    public AdaptedFunctionReference(int i9, Object obj, Class cls, String str, String str2, int i10) {
        this.f16752e = obj;
        this.f16753i = cls;
        this.f16754j = str;
        this.f16755k = str2;
        this.f16756l = (i10 & 1) == 1;
        this.f16757m = i9;
        this.f16758n = i10 >> 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdaptedFunctionReference)) {
            return false;
        }
        AdaptedFunctionReference adaptedFunctionReference = (AdaptedFunctionReference) obj;
        return this.f16756l == adaptedFunctionReference.f16756l && this.f16757m == adaptedFunctionReference.f16757m && this.f16758n == adaptedFunctionReference.f16758n && Intrinsics.m19854a(this.f16752e, adaptedFunctionReference.f16752e) && Intrinsics.m19854a(this.f16753i, adaptedFunctionReference.f16753i) && this.f16754j.equals(adaptedFunctionReference.f16754j) && this.f16755k.equals(adaptedFunctionReference.f16755k);
    }

    @Override // p522kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.f16757m;
    }

    public int hashCode() {
        Object obj = this.f16752e;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f16753i;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.f16754j.hashCode()) * 31) + this.f16755k.hashCode()) * 31) + (this.f16756l ? 1231 : 1237)) * 31) + this.f16757m) * 31) + this.f16758n;
    }

    public String toString() {
        return Reflection.m19816i(this);
    }
}
