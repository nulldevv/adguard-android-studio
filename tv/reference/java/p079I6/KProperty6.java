package p079I6;

import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: I6.m, reason: use source file name */
/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0006\b\u0001\u0010\u0002 \u00012\b\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u0010J\u0017\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00028\u0000H'¢\u0006\u0004\b\t\u0010\u0007R&\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n8&X¦\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, m19802d2 = {"LI6/m;", "T", "V", "LI6/k;", "Lkotlin/Function1;", "receiver", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "getDelegate", "LI6/m$a;", "getGetter", "()LI6/m$a;", "getGetter$annotations", "()V", "getter", "a", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface KProperty6<T, V> extends KProperty4<V>, Function1<T, V> {

    /* JADX INFO: renamed from: I6.m$a */
    /* JADX INFO: compiled from: KProperty.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0006\b\u0003\u0010\u0002 \u00012\b\u0012\u0004\u0012\u00028\u00030\u00032\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004¨\u0006\u0005"}, m19802d2 = {"LI6/m$a;", "T", "V", "LI6/k$b;", "Lkotlin/Function1;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface a<T, V> extends KProperty4.b<V>, Function1<T, V> {
    }

    V get(T receiver);

    Object getDelegate(T receiver);

    @Override // p079I6.KProperty4
    a<T, V> getGetter();
}
