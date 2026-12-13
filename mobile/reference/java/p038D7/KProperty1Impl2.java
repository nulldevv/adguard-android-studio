package p038D7;

import ch.qos.logback.core.joran.action.Action;
import java.lang.reflect.Member;
import p008A7.KProperty6;
import p098J7.PropertyDescriptor2;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: D7.w, reason: use source file name */
/* JADX INFO: compiled from: KProperty1Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0006\b\u0001\u0010\u0002 \u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004:\u0001!B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u0010J\u0017\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0018\u0010\u0015\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0013R&\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R \u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, m34209d2 = {"LD7/w;", "T", "V", "LA7/m;", "LD7/A;", "LD7/n;", "container", "LJ7/V;", "descriptor", "<init>", "(LD7/n;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", Action.NAME_ATTRIBUTE, "signature", "", "boundReceiver", "(LD7/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "receiver", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "getDelegate", "invoke", "Le7/g;", "LD7/w$a;", "v", "Le7/g;", "_getter", "Ljava/lang/reflect/Member;", "w", "delegateSource", "Q", "()LD7/w$a;", "getter", "a", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public class KProperty1Impl2<T, V> extends KPropertyImpl<V> implements KProperty6<T, V> {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy5<a<T, V>> _getter;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy5<Member> delegateSource;

    /* JADX INFO: renamed from: D7.w$a */
    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0006\b\u0003\u0010\u0002 \u00012\b\u0012\u0004\u0012\u00028\u00030\u00032\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00028\u00032\u0006\u0010\t\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"LD7/w$a;", "T", "V", "LD7/A$c;", "LA7/m$a;", "LD7/w;", "property", "<init>", "(LD7/w;)V", "receiver", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;", "q", "LD7/w;", "M", "()LD7/w;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a<T, V> extends KPropertyImpl.c<V> implements KProperty6.a<T, V> {

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final KProperty1Impl2<T, V> property;

        /* JADX WARN: Multi-variable type inference failed */
        public a(KProperty1Impl2<T, ? extends V> property) {
            Intrinsics3.m34267g(property, "property");
            this.property = property;
        }

        @Override // p008A7.KProperty4.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public KProperty1Impl2<T, V> mo227b() {
            return this.property;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public V invoke(T receiver) {
            return mo227b().get(receiver);
        }
    }

    /* JADX INFO: renamed from: D7.w$b */
    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "V", "LD7/w$a;", "a", "()LD7/w$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<a<T, ? extends V>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KProperty1Impl2<T, V> f1364e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(KProperty1Impl2<T, ? extends V> kProperty1Impl2) {
            super(0);
            this.f1364e = kProperty1Impl2;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a<T, V> invoke() {
            return new a<>(this.f1364e);
        }
    }

    /* JADX INFO: renamed from: D7.w$c */
    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "V", "Ljava/lang/reflect/Member;", "a", "()Ljava/lang/reflect/Member;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Member> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KProperty1Impl2<T, V> f1365e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(KProperty1Impl2<T, ? extends V> kProperty1Impl2) {
            super(0);
            this.f1365e = kProperty1Impl2;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Member invoke() {
            return this.f1365e.m1844J();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty1Impl2(KDeclarationContainerImpl container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(signature, "signature");
        Lazy7 lazy7 = Lazy7.PUBLICATION;
        this._getter = LazyJVM.m27661a(lazy7, new b(this));
        this.delegateSource = LazyJVM.m27661a(lazy7, new c(this));
    }

    @Override // p008A7.KProperty4
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public a<T, V> getGetter() {
        return this._getter.getValue();
    }

    @Override // p008A7.KProperty6
    public V get(T receiver) {
        return getGetter().call(receiver);
    }

    @Override // p008A7.KProperty6
    public Object getDelegate(T receiver) {
        return m1846L(this.delegateSource.getValue(), receiver, null);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public V invoke(T receiver) {
        return get(receiver);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty1Impl2(KDeclarationContainerImpl container, PropertyDescriptor2 descriptor) {
        super(container, descriptor);
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(descriptor, "descriptor");
        Lazy7 lazy7 = Lazy7.PUBLICATION;
        this._getter = LazyJVM.m27661a(lazy7, new b(this));
        this.delegateSource = LazyJVM.m27661a(lazy7, new c(this));
    }
}
