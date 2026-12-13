package p008A7;

import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: A7.h, reason: use source file name */
/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u000eJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\b8&X¦\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"LA7/h;", "V", "LA7/l;", "LA7/g;", "value", "Le7/E;", "set", "(Ljava/lang/Object;)V", "LA7/h$a;", "getSetter", "()LA7/h$a;", "getSetter$annotations", "()V", "setter", "a", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface KProperty2<V> extends KProperty5<V>, KProperty<V> {

    /* JADX INFO: renamed from: A7.h$a */
    /* JADX INFO: compiled from: KProperty.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0005"}, m34209d2 = {"LA7/h$a;", "V", "LA7/g$a;", "Lkotlin/Function1;", "Le7/E;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface a<V> extends KProperty.a<V>, Function1<V, Unit> {
    }

    @Override // p008A7.KProperty
    a<V> getSetter();

    void set(V value);
}
