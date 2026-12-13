package p079I6;

import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: I6.h, reason: use source file name */
/* JADX INFO: compiled from: KProperty.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u000eJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\b8&X¦\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m19802d2 = {"LI6/h;", "V", "LI6/l;", "LI6/g;", "value", "Lm6/E;", "set", "(Ljava/lang/Object;)V", "LI6/h$a;", "getSetter", "()LI6/h$a;", "getSetter$annotations", "()V", "setter", "a", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface KProperty2<V> extends KProperty5<V>, KProperty<V> {

    /* JADX INFO: renamed from: I6.h$a */
    /* JADX INFO: compiled from: KProperty.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0005"}, m19802d2 = {"LI6/h$a;", "V", "LI6/g$a;", "Lkotlin/Function1;", "Lm6/E;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface a<V> extends KProperty.a<V>, Function1<V, Unit> {
    }

    @Override // p079I6.KProperty
    a<V> getSetter();

    void set(V value);
}
