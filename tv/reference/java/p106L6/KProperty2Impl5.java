package p106L6;

import java.lang.reflect.Member;
import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: L6.z, reason: use source file name */
/* JADX INFO: compiled from: KProperty2Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0006\b\u0002\u0010\u0002 \u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"D", "E", "V", "Ljava/lang/reflect/Member;", "a", "()Ljava/lang/reflect/Member;"}, m19803k = 3, m19804mv = {1, 9, 0})
public final class KProperty2Impl5 extends Lambda implements InterfaceC0107a<Member> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ KProperty2Impl3<Object, Object, Object> f3258e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty2Impl5(KProperty2Impl3<Object, Object, Object> kProperty2Impl3) {
        super(0);
        this.f3258e = kProperty2Impl3;
    }

    @Override // p016B6.InterfaceC0107a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Member invoke() {
        return this.f3258e.m3688J();
    }
}
