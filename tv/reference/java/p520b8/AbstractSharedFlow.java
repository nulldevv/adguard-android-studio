package p520b8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Arrays;
import p376m6.Result2;
import p376m6.Unit;
import p426r6.Continuation;
import p520b8.AbstractSharedFlow3;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b8.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractSharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00060\u0003j\u0002`\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H$¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b2\u0006\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0011\u0010\u0012R8\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, m19802d2 = {"Lb8/a;", "Lb8/c;", "S", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "f", "()Lb8/c;", "", "size", "", "g", "(I)[Lb8/c;", "e", "slot", "Lm6/E;", "h", "(Lb8/c;)V", "<set-?>", "[Lb8/c;", "j", "()[Lb8/c;", "slots", IntegerTokenConverter.CONVERTER_KEY, "I", "()I", "nCollectors", "nextIndex", "Lb8/u;", "k", "Lb8/u;", "_subscriptionCount", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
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
    public final S m10070e() {
        S s9;
        AbstractSharedFlow4 abstractSharedFlow4;
        synchronized (this) {
            try {
                S[] sArr = this.slots;
                if (sArr == null) {
                    sArr = (S[]) mo8963g(2);
                    this.slots = sArr;
                } else if (this.nCollectors >= sArr.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                    Intrinsics.m19858e(objArrCopyOf, "copyOf(this, newSize)");
                    this.slots = (S[]) ((AbstractSharedFlow3[]) objArrCopyOf);
                    sArr = (S[]) ((AbstractSharedFlow3[]) objArrCopyOf);
                }
                int i9 = this.nextIndex;
                do {
                    s9 = sArr[i9];
                    if (s9 == null) {
                        s9 = (S) mo8962f();
                        sArr[i9] = s9;
                    }
                    i9++;
                    if (i9 >= sArr.length) {
                        i9 = 0;
                    }
                    Intrinsics.m19857d(s9, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!s9.mo8976a(this));
                this.nextIndex = i9;
                this.nCollectors++;
                abstractSharedFlow4 = this._subscriptionCount;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (abstractSharedFlow4 != null) {
            abstractSharedFlow4.m10100W(1);
        }
        return s9;
    }

    /* JADX INFO: renamed from: f */
    public abstract S mo8962f();

    /* JADX INFO: renamed from: g */
    public abstract S[] mo8963g(int size);

    /* JADX INFO: renamed from: h */
    public final void m10071h(S slot) {
        AbstractSharedFlow4 abstractSharedFlow4;
        int i9;
        Continuation<Unit>[] continuationArrMo8977b;
        synchronized (this) {
            try {
                int i10 = this.nCollectors - 1;
                this.nCollectors = i10;
                abstractSharedFlow4 = this._subscriptionCount;
                if (i10 == 0) {
                    this.nextIndex = 0;
                }
                Intrinsics.m19857d(slot, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                continuationArrMo8977b = slot.mo8977b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation<Unit> continuation : continuationArrMo8977b) {
            if (continuation != null) {
                Result2.Companion companion = Result2.INSTANCE;
                continuation.resumeWith(Result2.m21612a(Unit.f18551a));
            }
        }
        if (abstractSharedFlow4 != null) {
            abstractSharedFlow4.m10100W(-1);
        }
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getNCollectors() {
        return this.nCollectors;
    }

    /* JADX INFO: renamed from: j */
    public final S[] m10073j() {
        return this.slots;
    }
}
