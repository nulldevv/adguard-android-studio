package p038D7;

import java.lang.reflect.Member;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: D7.z, reason: use source file name */
/* JADX INFO: compiled from: KProperty2Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0006\b\u0002\u0010\u0002 \u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"D", "E", "V", "Ljava/lang/reflect/Member;", "a", "()Ljava/lang/reflect/Member;"}, m34210k = 3, m34211mv = {1, 9, 0})
public final class KProperty2Impl5 extends Lambda implements InterfaceC10177a<Member> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ KProperty2Impl3<Object, Object, Object> f1370e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty2Impl5(KProperty2Impl3<Object, Object, Object> kProperty2Impl3) {
        super(0);
        this.f1370e = kProperty2Impl3;
    }

    @Override // p488t7.InterfaceC10177a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Member invoke() {
        return this.f1370e.m1844J();
    }
}
