package p106L6;

import ch.qos.logback.core.joran.action.Action;
import java.lang.reflect.Member;
import p016B6.InterfaceC0107a;
import p079I6.KProperty6;
import p160R6.PropertyDescriptor2;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: L6.w, reason: use source file name */
/* JADX INFO: compiled from: KProperty1Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0006\b\u0001\u0010\u0002 \u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004:\u0001!B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u0010J\u0017\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0018\u0010\u0015\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0013R&\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R \u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, m19802d2 = {"LL6/w;", "T", "V", "LI6/m;", "LL6/A;", "LL6/n;", "container", "LR6/V;", "descriptor", "<init>", "(LL6/n;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", Action.NAME_ATTRIBUTE, "signature", "", "boundReceiver", "(LL6/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "receiver", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "getDelegate", "invoke", "Lm6/g;", "LL6/w$a;", "v", "Lm6/g;", "_getter", "Ljava/lang/reflect/Member;", "w", "delegateSource", "Q", "()LL6/w$a;", "getter", "a", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public class KProperty1Impl2<T, V> extends KPropertyImpl<V> implements KProperty6<T, V> {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy5<a<T, V>> _getter;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy5<Member> delegateSource;

    /* JADX INFO: renamed from: L6.w$a */
    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0006\b\u0003\u0010\u0002 \u00012\b\u0012\u0004\u0012\u00028\u00030\u00032\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00028\u00032\u0006\u0010\t\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"LL6/w$a;", "T", "V", "LL6/A$c;", "LI6/m$a;", "LL6/w;", "property", "<init>", "(LL6/w;)V", "receiver", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;", "q", "LL6/w;", "M", "()LL6/w;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a<T, V> extends KPropertyImpl.c<V> implements KProperty6.a<T, V> {

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final KProperty1Impl2<T, V> property;

        /* JADX WARN: Multi-variable type inference failed */
        public a(KProperty1Impl2<T, ? extends V> property) {
            Intrinsics.m19859f(property, "property");
            this.property = property;
        }

        @Override // p079I6.KProperty4.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public KProperty1Impl2<T, V> mo2459n() {
            return this.property;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public V invoke(T receiver) {
            return mo2459n().get(receiver);
        }
    }

    /* JADX INFO: renamed from: L6.w$b */
    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"T", "V", "LL6/w$a;", "a", "()LL6/w$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<a<T, ? extends V>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KProperty1Impl2<T, V> f3252e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(KProperty1Impl2<T, ? extends V> kProperty1Impl2) {
            super(0);
            this.f3252e = kProperty1Impl2;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a<T, V> invoke() {
            return new a<>(this.f3252e);
        }
    }

    /* JADX INFO: renamed from: L6.w$c */
    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"T", "V", "Ljava/lang/reflect/Member;", "a", "()Ljava/lang/reflect/Member;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Member> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KProperty1Impl2<T, V> f3253e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(KProperty1Impl2<T, ? extends V> kProperty1Impl2) {
            super(0);
            this.f3253e = kProperty1Impl2;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Member invoke() {
            return this.f3253e.m3688J();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty1Impl2(KDeclarationContainerImpl container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(signature, "signature");
        Lazy7 lazy7 = Lazy7.PUBLICATION;
        this._getter = LazyJVM.m21606b(lazy7, new b(this));
        this.delegateSource = LazyJVM.m21606b(lazy7, new c(this));
    }

    @Override // p079I6.KProperty4
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public a<T, V> getGetter() {
        return this._getter.getValue();
    }

    @Override // p079I6.KProperty6
    public V get(T receiver) {
        return getGetter().call(receiver);
    }

    @Override // p079I6.KProperty6
    public Object getDelegate(T receiver) {
        return m3690L(this.delegateSource.getValue(), receiver, null);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public V invoke(T receiver) {
        return get(receiver);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty1Impl2(KDeclarationContainerImpl container, PropertyDescriptor2 descriptor) {
        super(container, descriptor);
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(descriptor, "descriptor");
        Lazy7 lazy7 = Lazy7.PUBLICATION;
        this._getter = LazyJVM.m21606b(lazy7, new b(this));
        this.delegateSource = LazyJVM.m21606b(lazy7, new c(this));
    }
}
