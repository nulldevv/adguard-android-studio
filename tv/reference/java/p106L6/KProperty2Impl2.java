package p106L6;

import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: L6.s, reason: use source file name */
/* JADX INFO: compiled from: KProperty2Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"D", "E", "V", "LL6/r$a;", "a", "()LL6/r$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
public final class KProperty2Impl2 extends Lambda implements InterfaceC0107a<KProperty2Impl.a<Object, Object, Object>> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ KProperty2Impl<Object, Object, Object> f3215e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty2Impl2(KProperty2Impl<Object, Object, Object> kProperty2Impl) {
        super(0);
        this.f3215e = kProperty2Impl;
    }

    @Override // p016B6.InterfaceC0107a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final KProperty2Impl.a<Object, Object, Object> invoke() {
        return new KProperty2Impl.a<>(this.f3215e);
    }
}
