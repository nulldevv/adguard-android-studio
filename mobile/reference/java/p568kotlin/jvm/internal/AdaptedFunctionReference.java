package p568kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: renamed from: kotlin.jvm.internal.a, reason: use source file name */
/* JADX INFO: compiled from: AdaptedFunctionReference.java */
/* JADX INFO: loaded from: classes3.dex */
public class AdaptedFunctionReference implements FunctionBase, Serializable {

    /* JADX INFO: renamed from: e */
    public final Object f36714e;

    /* JADX INFO: renamed from: i */
    public final Class f36715i;

    /* JADX INFO: renamed from: j */
    public final String f36716j;

    /* JADX INFO: renamed from: k */
    public final String f36717k;

    /* JADX INFO: renamed from: l */
    public final boolean f36718l;

    /* JADX INFO: renamed from: m */
    public final int f36719m;

    /* JADX INFO: renamed from: n */
    public final int f36720n;

    public AdaptedFunctionReference(int i10, Object obj, Class cls, String str, String str2, int i11) {
        this.f36714e = obj;
        this.f36715i = cls;
        this.f36716j = str;
        this.f36717k = str2;
        this.f36718l = (i11 & 1) == 1;
        this.f36719m = i10;
        this.f36720n = i11 >> 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdaptedFunctionReference)) {
            return false;
        }
        AdaptedFunctionReference adaptedFunctionReference = (AdaptedFunctionReference) obj;
        return this.f36718l == adaptedFunctionReference.f36718l && this.f36719m == adaptedFunctionReference.f36719m && this.f36720n == adaptedFunctionReference.f36720n && Intrinsics3.m34262b(this.f36714e, adaptedFunctionReference.f36714e) && Intrinsics3.m34262b(this.f36715i, adaptedFunctionReference.f36715i) && this.f36716j.equals(adaptedFunctionReference.f36716j) && this.f36717k.equals(adaptedFunctionReference.f36717k);
    }

    @Override // p568kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.f36719m;
    }

    public int hashCode() {
        Object obj = this.f36714e;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f36715i;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.f36716j.hashCode()) * 31) + this.f36717k.hashCode()) * 31) + (this.f36718l ? 1231 : 1237)) * 31) + this.f36719m) * 31) + this.f36720n;
    }

    public String toString() {
        return Reflection.m34223i(this);
    }
}
