package p079H8;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H8.e, reason: use source file name */
/* JADX INFO: compiled from: AttributeArrayOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AttributeArrayOwner<K, T> extends ArrayMapOwner<K, T> {

    /* JADX INFO: renamed from: e */
    public ArrayMap2<T> f3285e;

    public AttributeArrayOwner(ArrayMap2<T> arrayMap) {
        Intrinsics3.m34267g(arrayMap, "arrayMap");
        this.f3285e = arrayMap;
    }

    @Override // p079H8.ArrayMapOwner
    /* JADX INFO: renamed from: a */
    public final ArrayMap2<T> mo4462a() {
        return this.f3285e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p079H8.ArrayMapOwner
    /* JADX INFO: renamed from: c */
    public final void mo4463c(String keyQualifiedName, T value) {
        Intrinsics3.m34267g(keyQualifiedName, "keyQualifiedName");
        Intrinsics3.m34267g(value, "value");
        int iM4501d = mo402b().m4501d(keyQualifiedName);
        int iMo4468a = this.f3285e.mo4468a();
        if (iMo4468a == 0) {
            this.f3285e = new ArrayMap5(value, iM4501d);
            return;
        }
        if (iMo4468a == 1) {
            ArrayMap2<T> arrayMap2 = this.f3285e;
            Intrinsics3.m34265e(arrayMap2, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
            ArrayMap5 arrayMap5 = (ArrayMap5) arrayMap2;
            if (arrayMap5.m4488c() == iM4501d) {
                this.f3285e = new ArrayMap5(value, iM4501d);
                return;
            } else {
                ArrayMap3 arrayMap3 = new ArrayMap3();
                this.f3285e = arrayMap3;
                arrayMap3.mo4469b(arrayMap5.m4488c(), arrayMap5.m4489d());
            }
        }
        this.f3285e.mo4469b(iM4501d, value);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AttributeArrayOwner() {
        ArrayMap4 arrayMap4 = ArrayMap4.f3298e;
        Intrinsics3.m34265e(arrayMap4, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(arrayMap4);
    }
}
