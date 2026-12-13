package p008A7;

import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: A7.l, reason: use source file name */
/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u000eJ\u000f\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H'¢\u0006\u0004\b\u0007\u0010\u0005R \u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\b8&X¦\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"LA7/l;", "V", "LA7/k;", "Lkotlin/Function0;", "get", "()Ljava/lang/Object;", "", "getDelegate", "LA7/l$a;", "getGetter", "()LA7/l$a;", "getGetter$annotations", "()V", "getter", "a", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface KProperty5<V> extends KProperty4<V>, InterfaceC10177a<V> {

    /* JADX INFO: renamed from: A7.l$a */
    /* JADX INFO: compiled from: KProperty.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003¨\u0006\u0004"}, m34209d2 = {"LA7/l$a;", "V", "LA7/k$b;", "Lkotlin/Function0;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface a<V> extends KProperty4.b<V>, InterfaceC10177a<V> {
    }

    V get();

    Object getDelegate();

    @Override // p008A7.KProperty4
    a<V> getGetter();
}
