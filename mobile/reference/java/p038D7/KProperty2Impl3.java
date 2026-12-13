package p038D7;

import java.lang.reflect.Member;
import p008A7.KProperty4;
import p098J7.PropertyDescriptor2;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D7.x, reason: use source file name */
/* JADX INFO: compiled from: KProperty2Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0006\b\u0002\u0010\u0003 \u00012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00042\b\u0012\u0004\u0012\u00028\u00020\u0005:\u0001\u001cB\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00028\u00022\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\u00028\u00022\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u000fR,\u0010\u0015\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R&\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m34209d2 = {"LD7/x;", "D", "E", "V", "", "LD7/A;", "LD7/n;", "container", "LJ7/V;", "descriptor", "<init>", "(LD7/n;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "receiver1", "receiver2", "Q", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "invoke", "Le7/g;", "LD7/x$a;", "v", "Le7/g;", "_getter", "Ljava/lang/reflect/Member;", "w", "delegateSource", "R", "()LD7/x$a;", "getter", "a", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public class KProperty2Impl3<D, E, V> extends KPropertyImpl<V> implements KProperty4, Function2 {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy5<a<D, E, V>> _getter;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy5<Member> delegateSource;

    /* JADX INFO: renamed from: D7.x$a */
    /* JADX INFO: compiled from: KProperty2Impl.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000*\u0004\b\u0003\u0010\u0001*\u0004\b\u0004\u0010\u0002*\u0006\b\u0005\u0010\u0003 \u00012\b\u0012\u0004\u0012\u00028\u00050\u00042\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0005B!\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\f\u001a\u00028\u00052\u0006\u0010\n\u001a\u00028\u00032\u0006\u0010\u000b\u001a\u00028\u0004H\u0096\u0002¢\u0006\u0004\b\f\u0010\rR,\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"LD7/x$a;", "D", "E", "V", "LD7/A$c;", "", "LD7/x;", "property", "<init>", "(LD7/x;)V", "receiver1", "receiver2", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "q", "LD7/x;", "M", "()LD7/x;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a<D, E, V> extends KPropertyImpl.c<V> implements KProperty4.b, Function2 {

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final KProperty2Impl3<D, E, V> property;

        /* JADX WARN: Multi-variable type inference failed */
        public a(KProperty2Impl3<D, E, ? extends V> property) {
            Intrinsics3.m34267g(property, "property");
            this.property = property;
        }

        @Override // p008A7.KProperty4.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public KProperty2Impl3<D, E, V> mo227b() {
            return this.property;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public V mo40893invoke(D receiver1, E receiver2) {
            return mo1852K().m2132Q(receiver1, receiver2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty2Impl3(KDeclarationContainerImpl container, PropertyDescriptor2 descriptor) {
        super(container, descriptor);
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(descriptor, "descriptor");
        Lazy7 lazy7 = Lazy7.PUBLICATION;
        this._getter = LazyJVM.m27661a(lazy7, new KProperty2Impl4(this));
        this.delegateSource = LazyJVM.m27661a(lazy7, new KProperty2Impl5(this));
    }

    /* JADX INFO: renamed from: Q */
    public V m2132Q(D receiver1, E receiver2) {
        return mo1848N().call(receiver1, receiver2);
    }

    @Override // p008A7.KProperty4
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a<D, E, V> getGetter() {
        return this._getter.getValue();
    }

    @Override // p568kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke */
    public V mo40893invoke(D receiver1, E receiver2) {
        return m2132Q(receiver1, receiver2);
    }
}
