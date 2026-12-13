package p143P7;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P7.e, reason: use source file name */
/* JADX INFO: compiled from: AttributeArrayOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AttributeArrayOwner<K, T> extends ArrayMapOwner<K, T> {

    /* JADX INFO: renamed from: e */
    public ArrayMap2<T> f4483e;

    public AttributeArrayOwner(ArrayMap2<T> arrayMap) {
        Intrinsics.m19859f(arrayMap, "arrayMap");
        this.f4483e = arrayMap;
    }

    @Override // p143P7.ArrayMapOwner
    /* JADX INFO: renamed from: a */
    public final ArrayMap2<T> mo5259a() {
        return this.f4483e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p143P7.ArrayMapOwner
    /* JADX INFO: renamed from: c */
    public final void mo5260c(String keyQualifiedName, T value) {
        Intrinsics.m19859f(keyQualifiedName, "keyQualifiedName");
        Intrinsics.m19859f(value, "value");
        int iM5297d = mo2631b().m5297d(keyQualifiedName);
        int iMo5265a = this.f4483e.mo5265a();
        if (iMo5265a == 0) {
            this.f4483e = new ArrayMap5(value, iM5297d);
            return;
        }
        if (iMo5265a == 1) {
            ArrayMap2<T> arrayMap2 = this.f4483e;
            Intrinsics.m19857d(arrayMap2, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
            ArrayMap5 arrayMap5 = (ArrayMap5) arrayMap2;
            if (arrayMap5.m5284c() == iM5297d) {
                this.f4483e = new ArrayMap5(value, iM5297d);
                return;
            } else {
                ArrayMap3 arrayMap3 = new ArrayMap3();
                this.f4483e = arrayMap3;
                arrayMap3.mo5266b(arrayMap5.m5284c(), arrayMap5.m5285d());
            }
        }
        this.f4483e.mo5266b(iM5297d, value);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AttributeArrayOwner() {
        ArrayMap4 arrayMap4 = ArrayMap4.f4496e;
        Intrinsics.m19857d(arrayMap4, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(arrayMap4);
    }
}
