package p559T8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Arrays;
import p323e7.Result2;
import p323e7.Unit;
import p378j7.Continuation;
import p559T8.AbstractSharedFlow3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T8.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractSharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00060\u0003j\u0002`\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H$¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b2\u0006\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0011\u0010\u0012R8\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, m34209d2 = {"LT8/a;", "LT8/c;", "S", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "f", "()LT8/c;", "", "size", "", "g", "(I)[LT8/c;", "e", "slot", "Le7/E;", "h", "(LT8/c;)V", "<set-?>", "[LT8/c;", "j", "()[LT8/c;", "slots", IntegerTokenConverter.CONVERTER_KEY, "I", "()I", "nCollectors", "nextIndex", "LT8/u;", "k", "LT8/u;", "_subscriptionCount", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class AbstractSharedFlow<S extends AbstractSharedFlow3<?>> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public S[] slots;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int nCollectors;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int nextIndex;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public AbstractSharedFlow4 _subscriptionCount;

    /* JADX INFO: renamed from: e */
    public final S m11671e() {
        S s10;
        AbstractSharedFlow4 abstractSharedFlow4;
        synchronized (this) {
            try {
                S[] sArr = this.slots;
                if (sArr == null) {
                    sArr = (S[]) mo11092g(2);
                    this.slots = sArr;
                } else if (this.nCollectors >= sArr.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                    Intrinsics3.m34266f(objArrCopyOf, "copyOf(this, newSize)");
                    this.slots = (S[]) ((AbstractSharedFlow3[]) objArrCopyOf);
                    sArr = (S[]) ((AbstractSharedFlow3[]) objArrCopyOf);
                }
                int i10 = this.nextIndex;
                do {
                    s10 = sArr[i10];
                    if (s10 == null) {
                        s10 = (S) mo11091f();
                        sArr[i10] = s10;
                    }
                    i10++;
                    if (i10 >= sArr.length) {
                        i10 = 0;
                    }
                    Intrinsics3.m34265e(s10, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!s10.mo11105a(this));
                this.nextIndex = i10;
                this.nCollectors++;
                abstractSharedFlow4 = this._subscriptionCount;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (abstractSharedFlow4 != null) {
            abstractSharedFlow4.m11701W(1);
        }
        return s10;
    }

    /* JADX INFO: renamed from: f */
    public abstract S mo11091f();

    /* JADX INFO: renamed from: g */
    public abstract S[] mo11092g(int size);

    /* JADX INFO: renamed from: h */
    public final void m11672h(S slot) {
        AbstractSharedFlow4 abstractSharedFlow4;
        int i10;
        Continuation<Unit>[] continuationArrMo11106b;
        synchronized (this) {
            try {
                int i11 = this.nCollectors - 1;
                this.nCollectors = i11;
                abstractSharedFlow4 = this._subscriptionCount;
                if (i11 == 0) {
                    this.nextIndex = 0;
                }
                Intrinsics3.m34265e(slot, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                continuationArrMo11106b = slot.mo11106b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation<Unit> continuation : continuationArrMo11106b) {
            if (continuation != null) {
                Result2.Companion companion = Result2.INSTANCE;
                continuation.resumeWith(Result2.m27668a(Unit.f31232a));
            }
        }
        if (abstractSharedFlow4 != null) {
            abstractSharedFlow4.m11701W(-1);
        }
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getNCollectors() {
        return this.nCollectors;
    }

    /* JADX INFO: renamed from: j */
    public final S[] m11674j() {
        return this.slots;
    }
}
