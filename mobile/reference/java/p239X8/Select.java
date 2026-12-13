package p239X8;

import androidx.concurrent.futures.C3056a;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p159P8.CancellableContinuation2;
import p159P8.CancellableContinuationImpl3;
import p159P8.Job2;
import p159P8.Waiter2;
import p209U8.ConcurrentLinkedList;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p378j7.CoroutineContext4;
import p488t7.InterfaceC10191o;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: X8.a, reason: use source file name */
/* JADX INFO: compiled from: Select.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0016J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u000e\u0018\u00010\tR\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R(\u0010'\u001a\u0014\u0012\u000e\u0012\f0\tR\b\u0012\u0004\u0012\u00028\u00000\u0000\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010)R\u0011\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030/8\u0002X\u0082\u0004¨\u00061"}, m34209d2 = {"LX8/a;", "R", "LP8/j;", "", "clauseObject", "internalResult", "", "g", "(Ljava/lang/Object;Ljava/lang/Object;)I", "LX8/a$a;", "e", "(Ljava/lang/Object;)LX8/a$a;", "LU8/C;", "segment", "index", "Le7/E;", "b", "(LU8/C;I)V", "c", "(Ljava/lang/Object;)V", "result", "", "a", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "LX8/d;", "f", "(Ljava/lang/Object;Ljava/lang/Object;)LX8/d;", "", "cause", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;)V", "Lj7/g;", "Lj7/g;", "getContext", "()Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "clauses", "j", "Ljava/lang/Object;", "disposableHandleOrSegment", "k", "I", "indexInSegment", "l", "Lkotlinx/atomicfu/AtomicRef;", "state", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public class Select<R> extends CancellableContinuationImpl3 implements Select2, Waiter2 {

    /* JADX INFO: renamed from: m */
    public static final AtomicReferenceFieldUpdater f12249m = AtomicReferenceFieldUpdater.newUpdater(Select.class, Object.class, "state");

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CoroutineContext4 context;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public List<Select<R>.a> clauses;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Object disposableHandleOrSegment;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int indexInSegment;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Object internalResult;
    private volatile Object state;

    /* JADX INFO: renamed from: X8.a$a */
    /* JADX INFO: compiled from: Select.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fRH\u0010\u0013\u001a6\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\b\u0018\u00010\u000fj\u0004\u0018\u0001`\u00108\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\fR\u0016\u0010\u0019\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"LX8/a$a;", "", "Le7/E;", "b", "()V", "LX8/b;", "select", "internalResult", "Lkotlin/Function1;", "", "a", "(LX8/b;Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;", "Ljava/lang/Object;", "clauseObject", "param", "Lkotlin/Function3;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "c", "Lt7/o;", "onCancellationConstructor", DateTokenConverter.CONVERTER_KEY, "disposableHandleOrSegment", "", "e", "I", "indexInSegment", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Object clauseObject;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Object param;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final InterfaceC10191o<Select2<?>, Object, Object, Function1<Throwable, Unit>> onCancellationConstructor;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public Object disposableHandleOrSegment;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int indexInSegment;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Select<R> f12260f;

        /* JADX INFO: renamed from: a */
        public final Function1<Throwable, Unit> m13622a(Select2<?> select, Object internalResult) {
            InterfaceC10191o<Select2<?>, Object, Object, Function1<Throwable, Unit>> interfaceC10191o = this.onCancellationConstructor;
            if (interfaceC10191o != null) {
                return interfaceC10191o.invoke(select, this.param, internalResult);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final void m13623b() {
            Object obj = this.disposableHandleOrSegment;
            Select<R> select = this.f12260f;
            if (obj instanceof ConcurrentLinkedList) {
                ((ConcurrentLinkedList) obj).mo10523o(this.indexInSegment, null, select.getContext());
                return;
            }
            Job2 job2 = obj instanceof Job2 ? (Job2) obj : null;
            if (job2 != null) {
                job2.dispose();
            }
        }
    }

    @Override // p239X8.Select2
    /* JADX INFO: renamed from: a */
    public boolean mo13617a(Object clauseObject, Object result) {
        return m13621g(clauseObject, result) == 0;
    }

    @Override // p159P8.Waiter2
    /* JADX INFO: renamed from: b */
    public void mo9869b(ConcurrentLinkedList<?> segment, int index) {
        this.disposableHandleOrSegment = segment;
        this.indexInSegment = index;
    }

    @Override // p239X8.Select2
    /* JADX INFO: renamed from: c */
    public void mo13618c(Object internalResult) {
        this.internalResult = internalResult;
    }

    @Override // p159P8.CompletionHandler
    /* JADX INFO: renamed from: d */
    public void mo9889d(Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12249m;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == Select3.f12263c) {
                return;
            }
        } while (!C3056a.m14866a(atomicReferenceFieldUpdater, this, obj, Select3.f12264d));
        List<Select<R>.a> list = this.clauses;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((a) it.next()).m13623b();
        }
        this.internalResult = Select3.f12265e;
        this.clauses = null;
    }

    /* JADX INFO: renamed from: e */
    public final Select<R>.a m13619e(Object clauseObject) {
        List<Select<R>.a> list = this.clauses;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (((a) obj2).clauseObject == clauseObject) {
                obj = obj2;
                break;
            }
        }
        Select<R>.a aVar = (a) obj;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("Clause with object " + clauseObject + " is not found").toString());
    }

    /* JADX INFO: renamed from: f */
    public final Select4 m13620f(Object clauseObject, Object result) {
        return Select3.m13624a(m13621g(clauseObject, result));
    }

    /* JADX INFO: renamed from: g */
    public final int m13621g(Object clauseObject, Object internalResult) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12249m;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof CancellableContinuation2) {
                Select<R>.a aVarM13619e = m13619e(clauseObject);
                if (aVarM13619e == null) {
                    continue;
                } else {
                    Function1<Throwable, Unit> function1M13622a = aVarM13619e.m13622a(this, internalResult);
                    if (C3056a.m14866a(atomicReferenceFieldUpdater, this, obj, aVarM13619e)) {
                        this.internalResult = internalResult;
                        if (Select3.m13631h((CancellableContinuation2) obj, function1M13622a)) {
                            return 0;
                        }
                        this.internalResult = null;
                        return 2;
                    }
                }
            } else {
                if (Intrinsics3.m34262b(obj, Select3.f12263c) || (obj instanceof a)) {
                    return 3;
                }
                if (Intrinsics3.m34262b(obj, Select3.f12264d)) {
                    return 2;
                }
                if (Intrinsics3.m34262b(obj, Select3.f12262b)) {
                    if (C3056a.m14866a(atomicReferenceFieldUpdater, this, obj, CollectionsJVM.m28616e(clauseObject))) {
                        return 1;
                    }
                } else {
                    if (!(obj instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj).toString());
                    }
                    if (C3056a.m14866a(atomicReferenceFieldUpdater, this, obj, _Collections.m28175I0((Collection) obj, clauseObject))) {
                        return 1;
                    }
                }
            }
        }
    }

    @Override // p239X8.Select2
    public CoroutineContext4 getContext() {
        return this.context;
    }

    @Override // p568kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        mo9889d(th);
        return Unit.f31232a;
    }
}
