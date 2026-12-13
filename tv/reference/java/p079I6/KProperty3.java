package p079I6;

import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: I6.i, reason: use source file name */
/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u0010J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0001H&¢\u0006\u0004\b\b\u0010\tR&\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n8&X¦\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, m19802d2 = {"LI6/i;", "T", "V", "LI6/m;", "LI6/g;", "receiver", "value", "Lm6/E;", "set", "(Ljava/lang/Object;Ljava/lang/Object;)V", "LI6/i$a;", "getSetter", "()LI6/i$a;", "getSetter$annotations", "()V", "setter", "a", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface KProperty3<T, V> extends KProperty6<T, V>, KProperty<V> {

    /* JADX INFO: renamed from: I6.i$a */
    /* JADX INFO: compiled from: KProperty.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\b\u0012\u0004\u0012\u00028\u00030\u00032\u0014\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0006"}, m19802d2 = {"LI6/i$a;", "T", "V", "LI6/g$a;", "Lkotlin/Function2;", "Lm6/E;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface a<T, V> extends KProperty.a<V>, Function2<T, V, Unit> {
    }

    @Override // p079I6.KProperty
    a<T, V> getSetter();

    void set(T receiver, V value);
}
