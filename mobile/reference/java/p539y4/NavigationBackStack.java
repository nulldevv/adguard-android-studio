package p539y4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Stack;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y4.m, reason: use source file name */
/* JADX INFO: compiled from: NavigationBackStack.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"Ly4/m;", "", "Ly4/n;", "policy", "Lkotlin/Function0;", "Le7/E;", "processEmptyStack", "<init>", "(Ly4/n;Lt7/a;)V", "b", "()V", "", "id", "c", "(I)V", "a", "()Ljava/lang/Integer;", "Ly4/n;", "Lt7/a;", "Ljava/lang/Object;", "SYNC", "Ljava/util/Stack;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/Stack;", "stack", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NavigationBackStack {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final NavigationBackStack2 policy;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC10177a<Unit> processEmptyStack;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Object SYNC;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Stack<Integer> stack;

    /* JADX INFO: renamed from: y4.m$a */
    /* JADX INFO: compiled from: NavigationBackStack.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42071a;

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
            f42071a = iArr;
        }
    }

    public NavigationBackStack(NavigationBackStack2 policy, InterfaceC10177a<Unit> processEmptyStack) {
        Intrinsics3.m34267g(policy, "policy");
        Intrinsics3.m34267g(processEmptyStack, "processEmptyStack");
        this.policy = policy;
        this.processEmptyStack = processEmptyStack;
        this.SYNC = new Object();
        this.stack = new Stack<>();
    }

    /* JADX INFO: renamed from: a */
    public final Integer m40418a() {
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
    public final void m40419b() {
        synchronized (this.SYNC) {
            this.stack.clear();
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m40420c(int id) {
        synchronized (this.SYNC) {
            try {
                int i10 = a.f42071a[this.policy.ordinal()];
                if (i10 == 1) {
                    this.stack.push(Integer.valueOf(id));
                } else if (i10 == 2) {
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
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
