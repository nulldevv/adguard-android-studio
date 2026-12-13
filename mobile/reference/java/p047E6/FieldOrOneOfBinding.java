package p047E6;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.squareup.wire.AbstractC7871q;
import com.squareup.wire.WireField;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E6.b, reason: use source file name */
/* JADX INFO: compiled from: FieldOrOneOfBinding.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u0007\u001a\u00020\u0003H&¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\u000b\u0010\nJ\u001a\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00028\u0000H¦\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00028\u0001H&¢\u0006\u0004\b\u000f\u0010\u000eR'\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u0011\u0012\u0004\b\u0014\u0010\u0005\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0014\u0010%\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010 R\u0014\u0010)\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010(R\u0014\u0010-\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010(R\u0018\u0010/\u001a\u0006\u0012\u0002\b\u00030\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0013R\u0018\u00101\u001a\u0006\u0012\u0002\b\u00030\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0013¨\u00062"}, m34209d2 = {"LE6/b;", "M", "B", "", "<init>", "()V", "builder", "value", "Le7/E;", "o", "(Ljava/lang/Object;Ljava/lang/Object;)V", "n", "message", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", DateTokenConverter.CONVERTER_KEY, "Lcom/squareup/wire/q;", "Le7/g;", "b", "()Lcom/squareup/wire/q;", "getAdapter$annotations", "adapter", "", "j", "()I", "tag", "Lcom/squareup/wire/A$a;", "f", "()Lcom/squareup/wire/A$a;", "label", "", "h", "()Z", "redacted", "l", "isMap", "m", "isMessage", "", "g", "()Ljava/lang/String;", Action.NAME_ATTRIBUTE, "c", "declaredName", "k", "wireFieldJsonName", "e", "keyAdapter", IntegerTokenConverter.CONVERTER_KEY, "singleAdapter", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class FieldOrOneOfBinding<M, B> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy5 adapter = LazyJVM.m27662b(new a(this));

    /* JADX INFO: renamed from: E6.b$a */
    /* JADX INFO: compiled from: FieldOrOneOfBinding.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"M", "B", "Lcom/squareup/wire/q;", "", "a", "()Lcom/squareup/wire/q;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<AbstractC7871q<Object>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FieldOrOneOfBinding<M, B> f1882e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FieldOrOneOfBinding<M, B> fieldOrOneOfBinding) {
            super(0);
            this.f1882e = fieldOrOneOfBinding;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC7871q<Object> invoke() {
            if (!this.f1882e.mo2928l()) {
                AbstractC7871q<?> abstractC7871qWithLabel$wire_runtime = this.f1882e.mo2925i().withLabel$wire_runtime(this.f1882e.mo2922f());
                Intrinsics3.m34265e(abstractC7871qWithLabel$wire_runtime, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
                return abstractC7871qWithLabel$wire_runtime;
            }
            AbstractC7871q.Companion companion = AbstractC7871q.INSTANCE;
            AbstractC7871q<?> abstractC7871qMo2921e = this.f1882e.mo2921e();
            Intrinsics3.m34265e(abstractC7871qMo2921e, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
            AbstractC7871q<?> abstractC7871qMo2925i = this.f1882e.mo2925i();
            Intrinsics3.m34265e(abstractC7871qMo2925i, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
            AbstractC7871q<Object> abstractC7871qM26137f = companion.m26137f(abstractC7871qMo2921e, abstractC7871qMo2925i);
            Intrinsics3.m34265e(abstractC7871qM26137f, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
            return abstractC7871qM26137f;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo2918a(M message);

    /* JADX INFO: renamed from: b */
    public final AbstractC7871q<Object> m2946b() {
        return (AbstractC7871q) this.adapter.getValue();
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo2919c();

    /* JADX INFO: renamed from: d */
    public abstract Object mo2920d(B builder);

    /* JADX INFO: renamed from: e */
    public abstract AbstractC7871q<?> mo2921e();

    /* JADX INFO: renamed from: f */
    public abstract WireField.a mo2922f();

    /* JADX INFO: renamed from: g */
    public abstract String mo2923g();

    /* JADX INFO: renamed from: h */
    public abstract boolean mo2924h();

    /* JADX INFO: renamed from: i */
    public abstract AbstractC7871q<?> mo2925i();

    /* JADX INFO: renamed from: j */
    public abstract int mo2926j();

    /* JADX INFO: renamed from: k */
    public abstract String mo2927k();

    /* JADX INFO: renamed from: l */
    public abstract boolean mo2928l();

    /* JADX INFO: renamed from: m */
    public abstract boolean mo2929m();

    /* JADX INFO: renamed from: n */
    public abstract void mo2930n(B builder, Object value);

    /* JADX INFO: renamed from: o */
    public abstract void mo2931o(B builder, Object value);
}
