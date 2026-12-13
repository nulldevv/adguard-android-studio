package p503z3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Stack;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z3.k, reason: use source file name */
/* JADX INFO: compiled from: NavigationBackStack.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"Lz3/k;", "", "Lz3/l;", "policy", "Lkotlin/Function0;", "Lm6/E;", "processEmptyStack", "<init>", "(Lz3/l;LB6/a;)V", "b", "()V", "", "id", "c", "(I)V", "a", "()Ljava/lang/Integer;", "Lz3/l;", "LB6/a;", "Ljava/lang/Object;", "SYNC", "Ljava/util/Stack;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/Stack;", "stack", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class NavigationBackStack {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final NavigationBackStack2 policy;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC0107a<Unit> processEmptyStack;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Object SYNC;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Stack<Integer> stack;

    /* JADX INFO: renamed from: z3.k$a */
    /* JADX INFO: compiled from: NavigationBackStack.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f21968a;

        static {
            int[] iArr = new int[NavigationBackStack2.values().length];
            try {
                iArr[NavigationBackStack2.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NavigationBackStack2.ClearTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f21968a = iArr;
        }
    }

    public NavigationBackStack(NavigationBackStack2 policy, InterfaceC0107a<Unit> processEmptyStack) {
        Intrinsics.m19859f(policy, "policy");
        Intrinsics.m19859f(processEmptyStack, "processEmptyStack");
        this.policy = policy;
        this.processEmptyStack = processEmptyStack;
        this.SYNC = new Object();
        this.stack = new Stack<>();
    }

    /* JADX INFO: renamed from: a */
    public final Integer m26364a() {
        Integer numPop;
        synchronized (this.SYNC) {
            try {
                if (this.stack.size() < 2) {
                    this.processEmptyStack.invoke();
                    numPop = null;
                } else {
                    this.stack.pop();
                    numPop = this.stack.pop();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return numPop;
    }

    /* JADX INFO: renamed from: b */
    public final void m26365b() {
        synchronized (this.SYNC) {
            this.stack.clear();
            Unit unit = Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m26366c(int id) {
        synchronized (this.SYNC) {
            try {
                int i9 = a.f21968a[this.policy.ordinal()];
                if (i9 == 1) {
                    this.stack.push(Integer.valueOf(id));
                } else if (i9 == 2) {
                    if (!this.stack.contains(Integer.valueOf(id))) {
                        this.stack.push(Integer.valueOf(id));
                    } else if (this.stack.isEmpty()) {
                        this.processEmptyStack.invoke();
                    } else {
                        while (true) {
                            Integer numPeek = this.stack.peek();
                            if (numPeek != null && numPeek.intValue() == id) {
                                break;
                            }
                            this.stack.pop();
                            if (this.stack.empty()) {
                                this.processEmptyStack.invoke();
                                break;
                            }
                        }
                    }
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
