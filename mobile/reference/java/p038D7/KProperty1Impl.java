package p038D7;

import ch.qos.logback.core.joran.action.Action;
import p008A7.KProperty3;
import p018B7.exceptions;
import p098J7.PropertyDescriptor2;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: D7.q, reason: use source file name */
/* JADX INFO: compiled from: KProperty1Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u001eB\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R&\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m34209d2 = {"LD7/q;", "T", "V", "LD7/w;", "LA7/i;", "LD7/n;", "container", "LJ7/V;", "descriptor", "<init>", "(LD7/n;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", Action.NAME_ATTRIBUTE, "signature", "", "boundReceiver", "(LD7/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "receiver", "value", "Le7/E;", "set", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Le7/g;", "LD7/q$a;", "x", "Le7/g;", "_setter", "R", "()LD7/q$a;", "setter", "a", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class KProperty1Impl<T, V> extends KProperty1Impl2<T, V> implements KProperty3<T, V> {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Lazy5<a<T, V>> _setter;

    /* JADX INFO: renamed from: D7.q$a */
    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\b\u0012\u0004\u0012\u00028\u00030\u00032\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00028\u00022\u0006\u0010\n\u001a\u00028\u0003H\u0096\u0002¢\u0006\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"LD7/q$a;", "T", "V", "LD7/A$d;", "LA7/i$a;", "LD7/q;", "property", "<init>", "(LD7/q;)V", "receiver", "value", "Le7/E;", "N", "(Ljava/lang/Object;Ljava/lang/Object;)V", "q", "LD7/q;", "M", "()LD7/q;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a<T, V> extends KPropertyImpl.d<V> implements KProperty3.a<T, V> {

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final KProperty1Impl<T, V> property;

        public a(KProperty1Impl<T, V> property) {
            Intrinsics3.m34267g(property, "property");
            this.property = property;
        }

        @Override // p008A7.KProperty4.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public KProperty1Impl<T, V> mo227b() {
            return this.property;
        }

        /* JADX INFO: renamed from: N */
        public void m2098N(T receiver, V value) throws exceptions {
            mo227b().set(receiver, value);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Object obj, Object obj2) throws exceptions {
            m2098N(obj, obj2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: D7.q$b */
    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "V", "LD7/q$a;", "a", "()LD7/q$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<a<T, V>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KProperty1Impl<T, V> f1324e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(KProperty1Impl<T, V> kProperty1Impl) {
            super(0);
            this.f1324e = kProperty1Impl;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a<T, V> invoke() {
            return new a<>(this.f1324e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty1Impl(KDeclarationContainerImpl container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(signature, "signature");
        this._setter = LazyJVM.m27661a(Lazy7.PUBLICATION, new b(this));
    }

    @Override // p008A7.KProperty3, p008A7.KProperty
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public a<T, V> getSetter() {
        return this._setter.getValue();
    }

    @Override // p008A7.KProperty3
    public void set(T receiver, V value) throws exceptions {
        getSetter().call(receiver, value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty1Impl(KDeclarationContainerImpl container, PropertyDescriptor2 descriptor) {
        super(container, descriptor);
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(descriptor, "descriptor");
        this._setter = LazyJVM.m27661a(Lazy7.PUBLICATION, new b(this));
    }
}
