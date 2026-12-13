package p308f8;

import androidx.concurrent.futures.C2335a;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p016B6.InterfaceC0121o;
import p215X7.CancellableContinuation2;
import p215X7.CancellableContinuationImpl3;
import p215X7.Job2;
import p215X7.Waiter2;
import p267c8.ConcurrentLinkedList;
import p376m6.Unit;
import p386n6.CollectionsJVM;
import p386n6._Collections;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f8.a, reason: use source file name */
/* JADX INFO: compiled from: Select.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0016J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u000e\u0018\u00010\tR\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R(\u0010'\u001a\u0014\u0012\u000e\u0012\f0\tR\b\u0012\u0004\u0012\u00028\u00000\u0000\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010)R\u0011\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030/8\u0002X\u0082\u0004¨\u00061"}, m19802d2 = {"Lf8/a;", "R", "LX7/j;", "", "clauseObject", "internalResult", "", "g", "(Ljava/lang/Object;Ljava/lang/Object;)I", "Lf8/a$a;", "e", "(Ljava/lang/Object;)Lf8/a$a;", "Lc8/C;", "segment", "index", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Lc8/C;I)V", "b", "(Ljava/lang/Object;)V", "result", "", "a", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Lf8/d;", "f", "(Ljava/lang/Object;Ljava/lang/Object;)Lf8/d;", "", "cause", "c", "(Ljava/lang/Throwable;)V", "Lr6/g;", "Lr6/g;", "getContext", "()Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "clauses", "j", "Ljava/lang/Object;", "disposableHandleOrSegment", "k", "I", "indexInSegment", "l", "Lkotlinx/atomicfu/AtomicRef;", "state", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public class Select<R> extends CancellableContinuationImpl3 implements Select2, Waiter2 {

    /* JADX INFO: renamed from: m */
    public static final AtomicReferenceFieldUpdater f13257m = AtomicReferenceFieldUpdater.newUpdater(Select.class, Object.class, "state");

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

    /* JADX INFO: renamed from: f8.a$a */
    /* JADX INFO: compiled from: Select.kt */
    @Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fRH\u0010\u0013\u001a6\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\b\u0018\u00010\u000fj\u0004\u0018\u0001`\u00108\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\fR\u0016\u0010\u0019\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m19802d2 = {"Lf8/a$a;", "", "Lm6/E;", "b", "()V", "Lf8/b;", "select", "internalResult", "Lkotlin/Function1;", "", "a", "(Lf8/b;Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;", "Ljava/lang/Object;", "clauseObject", "param", "Lkotlin/Function3;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "c", "LB6/o;", "onCancellationConstructor", DateTokenConverter.CONVERTER_KEY, "disposableHandleOrSegment", "", "e", "I", "indexInSegment", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Object clauseObject;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Object param;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final InterfaceC0121o<Select2<?>, Object, Object, Function1<Throwable, Unit>> onCancellationConstructor;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public Object disposableHandleOrSegment;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int indexInSegment;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Select<R> f13268f;

        /* JADX INFO: renamed from: a */
        public final Function1<Throwable, Unit> m14981a(Select2<?> select, Object internalResult) {
            InterfaceC0121o<Select2<?>, Object, Object, Function1<Throwable, Unit>> interfaceC0121o = this.onCancellationConstructor;
            if (interfaceC0121o != null) {
                return interfaceC0121o.invoke(select, this.param, internalResult);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final void m14982b() {
            Object obj = this.disposableHandleOrSegment;
            Select<R> select = this.f13268f;
            if (obj instanceof ConcurrentLinkedList) {
                ((ConcurrentLinkedList) obj).mo8636o(this.indexInSegment, null, select.getContext());
                return;
            }
            Job2 job2 = obj instanceof Job2 ? (Job2) obj : null;
            if (job2 != null) {
                job2.dispose();
            }
        }
    }

    @Override // p308f8.Select2
    /* JADX INFO: renamed from: a */
    public boolean mo14976a(Object clauseObject, Object result) {
        return m14980g(clauseObject, result) == 0;
    }

    @Override // p308f8.Select2
    /* JADX INFO: renamed from: b */
    public void mo14977b(Object internalResult) {
        this.internalResult = internalResult;
    }

    @Override // p215X7.CompletionHandler
    /* JADX INFO: renamed from: c */
    public void mo7878c(Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13257m;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == Select3.f13271c) {
                return;
            }
        } while (!C2335a.m9216a(atomicReferenceFieldUpdater, this, obj, Select3.f13272d));
        List<Select<R>.a> list = this.clauses;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((a) it.next()).m14982b();
        }
        this.internalResult = Select3.f13273e;
        this.clauses = null;
    }

    @Override // p215X7.Waiter2
    /* JADX INFO: renamed from: d */
    public void mo7858d(ConcurrentLinkedList<?> segment, int index) {
        this.disposableHandleOrSegment = segment;
        this.indexInSegment = index;
    }

    /* JADX INFO: renamed from: e */
    public final Select<R>.a m14978e(Object clauseObject) {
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
    public final Select4 m14979f(Object clauseObject, Object result) {
        return Select3.m14983a(m14980g(clauseObject, result));
    }

    /* JADX INFO: renamed from: g */
    public final int m14980g(Object clauseObject, Object internalResult) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13257m;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof CancellableContinuation2) {
                Select<R>.a aVarM14978e = m14978e(clauseObject);
                if (aVarM14978e == null) {
                    continue;
                } else {
                    Function1<Throwable, Unit> function1M14981a = aVarM14978e.m14981a(this, internalResult);
                    if (C2335a.m9216a(atomicReferenceFieldUpdater, this, obj, aVarM14978e)) {
                        this.internalResult = internalResult;
                        if (Select3.m14990h((CancellableContinuation2) obj, function1M14981a)) {
                            return 0;
                        }
                        this.internalResult = null;
                        return 2;
                    }
                }
            } else {
                if (Intrinsics.m19854a(obj, Select3.f13271c) || (obj instanceof a)) {
                    return 3;
                }
                if (Intrinsics.m19854a(obj, Select3.f13272d)) {
                    return 2;
                }
                if (Intrinsics.m19854a(obj, Select3.f13270b)) {
                    if (C2335a.m9216a(atomicReferenceFieldUpdater, this, obj, CollectionsJVM.m22317e(clauseObject))) {
                        return 1;
                    }
                } else {
                    if (!(obj instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj).toString());
                    }
                    if (C2335a.m9216a(atomicReferenceFieldUpdater, this, obj, _Collections.m21883I0((Collection) obj, clauseObject))) {
                        return 1;
                    }
                }
            }
        }
    }

    @Override // p308f8.Select2
    public CoroutineContext4 getContext() {
        return this.context;
    }

    @Override // p522kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        mo7878c(th);
        return Unit.f18551a;
    }
}
