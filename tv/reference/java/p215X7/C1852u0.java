package p215X7;

import androidx.concurrent.futures.C2335a;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p267c8.Atomic3;
import p267c8.LockFreeLinkedList2;
import p267c8.LockFreeLinkedList3;
import p376m6.C6618b;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p436s6.IntrinsicsJvm;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: X7.u0 */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0004¨\u0001©\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u0014*\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010!J\u0019\u0010&\u001a\u00020%2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b&\u0010'J1\u0010-\u001a\u00020,2\u0018\u0010*\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140(j\u0002`)2\u0006\u0010+\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010.J'\u00101\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u00100\u001a\u00020,H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00142\u0006\u0010\t\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020,H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0004H\u0002¢\u0006\u0004\b8\u00109J\u0013\u0010:\u001a\u00020\u0014H\u0082@ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u001b\u0010<\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b>\u0010?J\u001b\u0010@\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b@\u0010=J\u0019\u0010A\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\t\u001a\u00020\u0017H\u0002¢\u0006\u0004\bA\u0010BJ\u001f\u0010C\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\bC\u0010DJ%\u0010E\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bE\u0010FJ#\u0010G\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010\t\u001a\u00020\u0017H\u0002¢\u0006\u0004\bJ\u0010KJ*\u0010M\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010L\u001a\u00020I2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082\u0010¢\u0006\u0004\bM\u0010NJ)\u0010P\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010O\u001a\u00020I2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bP\u0010QJ\u0015\u0010S\u001a\u0004\u0018\u00010I*\u00020RH\u0002¢\u0006\u0004\bS\u0010TJ\u0019\u0010V\u001a\u00020U2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bV\u0010WJ\u0019\u0010Y\u001a\u00020\u00142\b\u0010X\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020\u0004¢\u0006\u0004\b[\u00109J\u000f\u0010\\\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\\\u0010]J\u0011\u0010`\u001a\u00060^j\u0002`_¢\u0006\u0004\b`\u0010aJ#\u0010c\u001a\u00060^j\u0002`_*\u00020\u000f2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010UH\u0004¢\u0006\u0004\bc\u0010dJ'\u0010f\u001a\u00020e2\u0018\u0010*\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140(j\u0002`)¢\u0006\u0004\bf\u0010gJ7\u0010i\u001a\u00020e2\u0006\u0010+\u001a\u00020\u00042\u0006\u0010h\u001a\u00020\u00042\u0018\u0010*\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140(j\u0002`)¢\u0006\u0004\bi\u0010jJ\u0013\u0010k\u001a\u00020\u0014H\u0086@ø\u0001\u0000¢\u0006\u0004\bk\u0010;J\u0017\u0010l\u001a\u00020\u00142\u0006\u00100\u001a\u00020,H\u0000¢\u0006\u0004\bl\u00107J\u001f\u0010m\u001a\u00020\u00142\u000e\u0010\u001f\u001a\n\u0018\u00010^j\u0004\u0018\u0001`_H\u0016¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020UH\u0014¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\bq\u0010rJ\u0015\u0010t\u001a\u00020\u00142\u0006\u0010s\u001a\u00020\u0003¢\u0006\u0004\bt\u0010uJ\u0017\u0010v\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\bv\u0010#J\u0017\u0010w\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bw\u0010#J\u0019\u0010x\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bx\u0010yJ\u0013\u0010z\u001a\u00060^j\u0002`_H\u0016¢\u0006\u0004\bz\u0010aJ\u001b\u0010{\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b{\u0010=J\u0015\u0010}\u001a\u00020|2\u0006\u0010L\u001a\u00020\u0002¢\u0006\u0004\b}\u0010~J\u0019\u0010\u0080\u0001\u001a\u00020\u00142\u0006\u0010\u007f\u001a\u00020\u000fH\u0010¢\u0006\u0005\b\u0080\u0001\u0010rJ\u001b\u0010\u0081\u0001\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0005\b\u0081\u0001\u0010rJ\u0019\u0010\u0082\u0001\u001a\u00020\u00042\u0006\u0010\u007f\u001a\u00020\u000fH\u0014¢\u0006\u0005\b\u0082\u0001\u0010#J\u001c\u0010\u0083\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001c\u0010\u0085\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0085\u0001\u0010\u0084\u0001J\u0011\u0010\u0086\u0001\u001a\u00020UH\u0016¢\u0006\u0005\b\u0086\u0001\u0010pJ\u0011\u0010\u0087\u0001\u001a\u00020UH\u0007¢\u0006\u0005\b\u0087\u0001\u0010pJ\u0011\u0010\u0088\u0001\u001a\u00020UH\u0010¢\u0006\u0005\b\u0088\u0001\u0010pR\u001e\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010?R\u0019\u0010\u008e\u0001\u001a\u0007\u0012\u0002\b\u00030\u008b\u00018F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R.\u0010\u0094\u0001\u001a\u0004\u0018\u00010|2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010|8@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010X\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u009a\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u00109R\u0013\u0010\u009c\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u00109R\u0013\u0010\u009e\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u00109R\u0016\u0010 \u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u00109R\u0016\u0010¢\u0001\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b¡\u0001\u00109R\u0016\u0010¤\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u00109R\u0015\u0010¦\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010|0¥\u00018\u0002X\u0082\u0004R\u0015\u0010§\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\n0¥\u00018\u0002X\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006ª\u0001"}, m19802d2 = {"LX7/u0;", "LX7/n0;", "LX7/t;", "LX7/B0;", "", "active", "<init>", "(Z)V", "LX7/u0$b;", "state", "", "proposedUpdate", "H", "(LX7/u0$b;Ljava/lang/Object;)Ljava/lang/Object;", "", "", "exceptions", "L", "(LX7/u0$b;Ljava/util/List;)Ljava/lang/Throwable;", "rootCause", "Lm6/E;", "t", "(Ljava/lang/Throwable;Ljava/util/List;)V", "LX7/i0;", "update", "A0", "(LX7/i0;Ljava/lang/Object;)Z", "E", "(LX7/i0;Ljava/lang/Object;)V", "LX7/y0;", "list", "cause", "j0", "(LX7/y0;Ljava/lang/Throwable;)V", "A", "(Ljava/lang/Throwable;)Z", "k0", "", "u0", "(Ljava/lang/Object;)I", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "onCancelling", "LX7/t0;", "f0", "(Lkotlin/jvm/functions/Function1;Z)LX7/t0;", "expect", "node", "s", "(Ljava/lang/Object;LX7/y0;LX7/t0;)Z", "LX7/W;", "p0", "(LX7/W;)V", "q0", "(LX7/t0;)V", "b0", "()Z", "c0", "(Lr6/d;)Ljava/lang/Object;", "z", "(Ljava/lang/Object;)Ljava/lang/Object;", "G", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "d0", "P", "(LX7/i0;)LX7/y0;", "B0", "(LX7/i0;Ljava/lang/Throwable;)Z", "C0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "D0", "(LX7/i0;Ljava/lang/Object;)Ljava/lang/Object;", "LX7/s;", "I", "(LX7/i0;)LX7/s;", "child", "E0", "(LX7/u0$b;LX7/s;Ljava/lang/Object;)Z", "lastChild", "F", "(LX7/u0$b;LX7/s;Ljava/lang/Object;)V", "Lc8/q;", "i0", "(Lc8/q;)LX7/s;", "", "w0", "(Ljava/lang/Object;)Ljava/lang/String;", "parent", "X", "(LX7/n0;)V", "start", "n0", "()V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "B", "()Ljava/util/concurrent/CancellationException;", "message", "x0", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "LX7/U;", "T", "(Lkotlin/jvm/functions/Function1;)LX7/U;", "invokeImmediately", "u", "(ZZLkotlin/jvm/functions/Function1;)LX7/U;", "s0", "r0", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/concurrent/CancellationException;)V", "C", "()Ljava/lang/String;", "y", "(Ljava/lang/Throwable;)V", "parentJob", "o", "(LX7/B0;)V", "D", "w", "x", "(Ljava/lang/Object;)Z", "g0", "e0", "LX7/r;", "o0", "(LX7/t;)LX7/r;", "exception", "V", "l0", "U", "m0", "(Ljava/lang/Object;)V", "v", "toString", "z0", "h0", "K", "exceptionOrNull", "Lr6/g$c;", "getKey", "()Lr6/g$c;", Action.KEY_ATTRIBUTE, "value", "Q", "()LX7/r;", "t0", "(LX7/r;)V", "parentHandle", "getParent", "()LX7/n0;", "R", "()Ljava/lang/Object;", "f", "isActive", "Z", "isCompleted", "Y", "isCancelled", "O", "onCancelComplete", "a0", "isScopedCoroutine", "M", "handlesException", "Lkotlinx/atomicfu/AtomicRef;", "_parentHandle", "_state", "a", "b", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public class C1852u0 implements Job3, Job6, Job {

    /* JADX INFO: renamed from: e */
    public static final AtomicReferenceFieldUpdater f6477e = AtomicReferenceFieldUpdater.newUpdater(C1852u0.class, Object.class, "_state");

    /* JADX INFO: renamed from: i */
    public static final AtomicReferenceFieldUpdater f6478i = AtomicReferenceFieldUpdater.newUpdater(C1852u0.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX INFO: renamed from: X7.u0$a */
    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m19802d2 = {"LX7/u0$a;", "LX7/t0;", "LX7/u0;", "parent", "LX7/u0$b;", "state", "LX7/s;", "child", "", "proposedUpdate", "<init>", "(LX7/u0;LX7/u0$b;LX7/s;Ljava/lang/Object;)V", "", "cause", "Lm6/E;", "t", "(Ljava/lang/Throwable;)V", "l", "LX7/u0;", "m", "LX7/u0$b;", "n", "LX7/s;", "o", "Ljava/lang/Object;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class a extends AbstractC1850t0 {

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final C1852u0 parent;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final b state;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final C1847s child;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final Object proposedUpdate;

        public a(C1852u0 c1852u0, b bVar, C1847s c1847s, Object obj) {
            this.parent = c1852u0;
            this.state = bVar;
            this.child = c1847s;
            this.proposedUpdate = obj;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            mo7821t(th);
            return Unit.f18551a;
        }

        @Override // p215X7.CompletionHandler2
        /* JADX INFO: renamed from: t */
        public void mo7821t(Throwable cause) {
            this.parent.m8029F(this.state, this.child, this.proposedUpdate);
        }
    }

    /* JADX INFO: renamed from: X7.u0$b */
    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(m19801d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r2\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0017j\b\u0012\u0004\u0012\u00020\b`\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010$\"\u0004\b%\u0010\u0013R\u0011\u0010'\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b&\u0010!R\u0011\u0010)\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b(\u0010!R\u0014\u0010+\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010!R(\u00100\u001a\u0004\u0018\u00010\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0013\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001018\u0002X\u0082\u0004R\u000b\u00104\u001a\u0002038\u0002X\u0082\u0004R\u0013\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b018\u0002X\u0082\u0004¨\u00066"}, m19802d2 = {"LX7/u0$b;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "LX7/i0;", "LX7/y0;", "list", "", "isCompleting", "", "rootCause", "<init>", "(LX7/y0;ZLjava/lang/Throwable;)V", "proposedException", "", "j", "(Ljava/lang/Throwable;)Ljava/util/List;", "exception", "Lm6/E;", "a", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "()Ljava/util/ArrayList;", "e", "LX7/y0;", "b", "()LX7/y0;", "value", "h", "()Z", "k", "(Z)V", "()Ljava/lang/Throwable;", "m", IntegerTokenConverter.CONVERTER_KEY, "isSealed", "g", "isCancelling", "f", "isActive", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Object;", "l", "(Ljava/lang/Object;)V", "exceptionsHolder", "Lkotlinx/atomicfu/AtomicRef;", "_exceptionsHolder", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleting", "_rootCause", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class b implements InterfaceC1828i0 {

        /* JADX INFO: renamed from: i */
        public static final AtomicIntegerFieldUpdater f6483i = AtomicIntegerFieldUpdater.newUpdater(b.class, "_isCompleting");

        /* JADX INFO: renamed from: j */
        public static final AtomicReferenceFieldUpdater f6484j = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_rootCause");

        /* JADX INFO: renamed from: k */
        public static final AtomicReferenceFieldUpdater f6485k = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_exceptionsHolder");
        private volatile Object _exceptionsHolder;
        private volatile int _isCompleting;
        private volatile Object _rootCause;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final C1860y0 list;

        public b(C1860y0 c1860y0, boolean z9, Throwable th) {
            this.list = c1860y0;
            this._isCompleting = z9 ? 1 : 0;
            this._rootCause = th;
        }

        /* JADX INFO: renamed from: a */
        public final void m8065a(Throwable exception) {
            Throwable thM8068e = m8068e();
            if (thM8068e == null) {
                m8075m(exception);
                return;
            }
            if (exception == thM8068e) {
                return;
            }
            Object objM8067d = m8067d();
            if (objM8067d == null) {
                m8074l(exception);
                return;
            }
            if (objM8067d instanceof Throwable) {
                if (exception == objM8067d) {
                    return;
                }
                ArrayList<Throwable> arrayListM8066c = m8066c();
                arrayListM8066c.add(objM8067d);
                arrayListM8066c.add(exception);
                m8074l(arrayListM8066c);
                return;
            }
            if (objM8067d instanceof ArrayList) {
                ((ArrayList) objM8067d).add(exception);
                return;
            }
            throw new IllegalStateException(("State is " + objM8067d).toString());
        }

        @Override // p215X7.InterfaceC1828i0
        /* JADX INFO: renamed from: b, reason: from getter */
        public C1860y0 getList() {
            return this.list;
        }

        /* JADX INFO: renamed from: c */
        public final ArrayList<Throwable> m8066c() {
            return new ArrayList<>(4);
        }

        /* JADX INFO: renamed from: d */
        public final Object m8067d() {
            return f6485k.get(this);
        }

        /* JADX INFO: renamed from: e */
        public final Throwable m8068e() {
            return (Throwable) f6484j.get(this);
        }

        @Override // p215X7.InterfaceC1828i0
        /* JADX INFO: renamed from: f */
        public boolean getIsActive() {
            return m8068e() == null;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m8069g() {
            return m8068e() != null;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m8070h() {
            return f6483i.get(this) != 0;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m8071i() {
            return m8067d() == C1854v0.f6498e;
        }

        /* JADX INFO: renamed from: j */
        public final List<Throwable> m8072j(Throwable proposedException) {
            ArrayList<Throwable> arrayListM8066c;
            Object objM8067d = m8067d();
            if (objM8067d == null) {
                arrayListM8066c = m8066c();
            } else if (objM8067d instanceof Throwable) {
                ArrayList<Throwable> arrayListM8066c2 = m8066c();
                arrayListM8066c2.add(objM8067d);
                arrayListM8066c = arrayListM8066c2;
            } else {
                if (!(objM8067d instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objM8067d).toString());
                }
                arrayListM8066c = (ArrayList) objM8067d;
            }
            Throwable thM8068e = m8068e();
            if (thM8068e != null) {
                arrayListM8066c.add(0, thM8068e);
            }
            if (proposedException != null && !Intrinsics.m19854a(proposedException, thM8068e)) {
                arrayListM8066c.add(proposedException);
            }
            m8074l(C1854v0.f6498e);
            return arrayListM8066c;
        }

        /* JADX INFO: renamed from: k */
        public final void m8073k(boolean z9) {
            f6483i.set(this, z9 ? 1 : 0);
        }

        /* JADX INFO: renamed from: l */
        public final void m8074l(Object obj) {
            f6485k.set(this, obj);
        }

        /* JADX INFO: renamed from: m */
        public final void m8075m(Throwable th) {
            f6484j.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + m8069g() + ", completing=" + m8070h() + ", rootCause=" + m8068e() + ", exceptions=" + m8067d() + ", list=" + getList() + ']';
        }
    }

    /* JADX INFO: renamed from: X7.u0$c */
    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    @Metadata(m19801d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"X7/u0$c", "Lc8/q$a;", "Lc8/q;", "Lkotlinx/coroutines/internal/Node;", "affected", "", "f", "(Lc8/q;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class c extends LockFreeLinkedList3.a {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C1852u0 f6487d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Object f6488e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LockFreeLinkedList3 lockFreeLinkedList3, C1852u0 c1852u0, Object obj) {
            super(lockFreeLinkedList3);
            this.f6487d = c1852u0;
            this.f6488e = obj;
        }

        @Override // p267c8.Atomic2
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Object mo8076d(LockFreeLinkedList3 affected) {
            if (this.f6487d.m8037R() == this.f6488e) {
                return null;
            }
            return LockFreeLinkedList2.m10398a();
        }
    }

    public C1852u0(boolean z9) {
        this._state = z9 ? C1854v0.f6500g : C1854v0.f6499f;
    }

    /* JADX INFO: renamed from: y0 */
    public static /* synthetic */ CancellationException m8021y0(C1852u0 c1852u0, Throwable th, String str, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i9 & 1) != 0) {
            str = null;
        }
        return c1852u0.m8061x0(th, str);
    }

    /* JADX INFO: renamed from: A */
    public final boolean m8022A(Throwable cause) {
        if (mo7936a0()) {
            return true;
        }
        boolean z9 = cause instanceof CancellationException;
        Job4 job4M8036Q = m8036Q();
        if (job4M8036Q == null || job4M8036Q == Job7.f6506e) {
            return z9;
        }
        return job4M8036Q.mo8003d(cause) || z9;
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m8023A0(InterfaceC1828i0 state, Object update) throws Throwable {
        if (!C2335a.m9216a(f6477e, this, state, C1854v0.m8088g(update))) {
            return false;
        }
        m8049l0(null);
        mo7920m0(update);
        m8027E(state, update);
        return true;
    }

    @Override // p215X7.Job3
    /* JADX INFO: renamed from: B */
    public final CancellationException mo7985B() {
        Object objM8037R = m8037R();
        if (!(objM8037R instanceof b)) {
            if (objM8037R instanceof InterfaceC1828i0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objM8037R instanceof CompletionState3) {
                return m8021y0(this, ((CompletionState3) objM8037R).cause, null, 1, null);
            }
            return new C1840o0(DebugStrings.m7841a(this) + " has completed normally", null, this);
        }
        Throwable thM8068e = ((b) objM8037R).m8068e();
        if (thM8068e != null) {
            CancellationException cancellationExceptionM8061x0 = m8061x0(thM8068e, DebugStrings.m7841a(this) + " is cancelling");
            if (cancellationExceptionM8061x0 != null) {
                return cancellationExceptionM8061x0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m8024B0(InterfaceC1828i0 state, Throwable rootCause) throws Throwable {
        C1860y0 c1860y0M8035P = m8035P(state);
        if (c1860y0M8035P == null) {
            return false;
        }
        if (!C2335a.m9216a(f6477e, this, state, new b(c1860y0M8035P, false, rootCause))) {
            return false;
        }
        m8047j0(c1860y0M8035P, rootCause);
        return true;
    }

    /* JADX INFO: renamed from: C */
    public String mo7913C() {
        return "Job was cancelled";
    }

    /* JADX INFO: renamed from: C0 */
    public final Object m8025C0(Object state, Object proposedUpdate) {
        if (!(state instanceof InterfaceC1828i0)) {
            return C1854v0.f6494a;
        }
        if ((!(state instanceof C1807W) && !(state instanceof AbstractC1850t0)) || (state instanceof C1847s) || (proposedUpdate instanceof CompletionState3)) {
            return m8026D0((InterfaceC1828i0) state, proposedUpdate);
        }
        return m8023A0((InterfaceC1828i0) state, proposedUpdate) ? proposedUpdate : C1854v0.f6496c;
    }

    /* JADX INFO: renamed from: D */
    public boolean mo7825D(Throwable cause) {
        if (cause instanceof CancellationException) {
            return true;
        }
        return m8060x(cause) && getHandlesException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX INFO: renamed from: D0 */
    public final Object m8026D0(InterfaceC1828i0 state, Object proposedUpdate) throws Throwable {
        C1860y0 c1860y0M8035P = m8035P(state);
        if (c1860y0M8035P == null) {
            return C1854v0.f6496c;
        }
        b bVar = state instanceof b ? (b) state : null;
        if (bVar == null) {
            bVar = new b(c1860y0M8035P, false, null);
        }
        Ref3 ref3 = new Ref3();
        synchronized (bVar) {
            if (bVar.m8070h()) {
                return C1854v0.f6494a;
            }
            bVar.m8073k(true);
            if (bVar != state && !C2335a.m9216a(f6477e, this, state, bVar)) {
                return C1854v0.f6496c;
            }
            boolean zM8069g = bVar.m8069g();
            CompletionState3 completionState3 = proposedUpdate instanceof CompletionState3 ? (CompletionState3) proposedUpdate : null;
            if (completionState3 != null) {
                bVar.m8065a(completionState3.cause);
            }
            ?? M8068e = true ^ zM8069g ? bVar.m8068e() : 0;
            ref3.f16745e = M8068e;
            Unit unit = Unit.f18551a;
            if (M8068e != 0) {
                m8047j0(c1860y0M8035P, M8068e);
            }
            C1847s c1847sM8032I = m8032I(state);
            return (c1847sM8032I == null || !m8028E0(bVar, c1847sM8032I, proposedUpdate)) ? m8031H(bVar, proposedUpdate) : C1854v0.f6495b;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m8027E(InterfaceC1828i0 state, Object update) throws Throwable {
        Job4 job4M8036Q = m8036Q();
        if (job4M8036Q != null) {
            job4M8036Q.dispose();
            m8056t0(Job7.f6506e);
        }
        CompletionState3 completionState3 = update instanceof CompletionState3 ? (CompletionState3) update : null;
        Throwable th = completionState3 != null ? completionState3.cause : null;
        if (!(state instanceof AbstractC1850t0)) {
            C1860y0 list = state.getList();
            if (list != null) {
                m8048k0(list, th);
                return;
            }
            return;
        }
        try {
            ((AbstractC1850t0) state).mo7821t(th);
        } catch (Throwable th2) {
            mo7917V(new C1861z("Exception in completion handler " + state + " for " + this, th2));
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final boolean m8028E0(b state, C1847s child, Object proposedUpdate) {
        while (Job3.a.m7994d(child.childJob, false, false, new a(this, state, child, proposedUpdate), 1, null) == Job7.f6506e) {
            child = m8046i0(child);
            if (child == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: F */
    public final void m8029F(b state, C1847s lastChild, Object proposedUpdate) {
        C1847s c1847sM8046i0 = m8046i0(lastChild);
        if (c1847sM8046i0 == null || !m8028E0(state, c1847sM8046i0, proposedUpdate)) {
            mo7862v(m8031H(state, proposedUpdate));
        }
    }

    /* JADX INFO: renamed from: G */
    public final Throwable m8030G(Object cause) {
        if (cause == null || (cause instanceof Throwable)) {
            Throwable th = (Throwable) cause;
            return th == null ? new C1840o0(mo7913C(), null, this) : th;
        }
        Intrinsics.m19857d(cause, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((Job) cause).mo7810g0();
    }

    /* JADX INFO: renamed from: H */
    public final Object m8031H(b state, Object proposedUpdate) throws Throwable {
        boolean zM8069g;
        Throwable thM8034L;
        CompletionState3 completionState3 = proposedUpdate instanceof CompletionState3 ? (CompletionState3) proposedUpdate : null;
        Throwable th = completionState3 != null ? completionState3.cause : null;
        synchronized (state) {
            zM8069g = state.m8069g();
            List<Throwable> listM8072j = state.m8072j(th);
            thM8034L = m8034L(state, listM8072j);
            if (thM8034L != null) {
                m8055t(thM8034L, listM8072j);
            }
        }
        if (thM8034L != null && thM8034L != th) {
            proposedUpdate = new CompletionState3(thM8034L, false, 2, null);
        }
        if (thM8034L != null && (m8022A(thM8034L) || mo7823U(thM8034L))) {
            Intrinsics.m19857d(proposedUpdate, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((CompletionState3) proposedUpdate).m8091b();
        }
        if (!zM8069g) {
            m8049l0(thM8034L);
        }
        mo7920m0(proposedUpdate);
        C2335a.m9216a(f6477e, this, state, C1854v0.m8088g(proposedUpdate));
        m8027E(state, proposedUpdate);
        return proposedUpdate;
    }

    /* JADX INFO: renamed from: I */
    public final C1847s m8032I(InterfaceC1828i0 state) {
        C1847s c1847s = state instanceof C1847s ? (C1847s) state : null;
        if (c1847s != null) {
            return c1847s;
        }
        C1860y0 list = state.getList();
        if (list != null) {
            return m8046i0(list);
        }
        return null;
    }

    /* JADX INFO: renamed from: K */
    public final Throwable m8033K(Object obj) {
        CompletionState3 completionState3 = obj instanceof CompletionState3 ? (CompletionState3) obj : null;
        if (completionState3 != null) {
            return completionState3.cause;
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    public final Throwable m8034L(b state, List<? extends Throwable> exceptions) {
        Object obj = null;
        if (exceptions.isEmpty()) {
            if (state.m8069g()) {
                return new C1840o0(mo7913C(), null, this);
            }
            return null;
        }
        for (Object obj2 : exceptions) {
            if (!(((Throwable) obj2) instanceof CancellationException)) {
                obj = obj2;
                break;
            }
        }
        Throwable th = (Throwable) obj;
        return th != null ? th : exceptions.get(0);
    }

    /* JADX INFO: renamed from: M */
    public boolean getHandlesException() {
        return true;
    }

    /* JADX INFO: renamed from: O */
    public boolean mo8002O() {
        return false;
    }

    /* JADX INFO: renamed from: P */
    public final C1860y0 m8035P(InterfaceC1828i0 state) {
        C1860y0 list = state.getList();
        if (list != null) {
            return list;
        }
        if (state instanceof C1807W) {
            return new C1860y0();
        }
        if (state instanceof AbstractC1850t0) {
            m8052q0((AbstractC1850t0) state);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + state).toString());
    }

    /* JADX INFO: renamed from: Q */
    public final Job4 m8036Q() {
        return (Job4) f6478i.get(this);
    }

    /* JADX INFO: renamed from: R */
    public final Object m8037R() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6477e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof Atomic3)) {
                return obj;
            }
            ((Atomic3) obj).mo10356a(this);
        }
    }

    @Override // p215X7.Job3
    /* JADX INFO: renamed from: T */
    public final Job2 mo7986T(Function1<? super Throwable, Unit> handler) {
        return mo7990u(false, true, handler);
    }

    /* JADX INFO: renamed from: U */
    public boolean mo7823U(Throwable exception) {
        return false;
    }

    /* JADX INFO: renamed from: X */
    public final void m8038X(Job3 parent) {
        if (parent == null) {
            m8056t0(Job7.f6506e);
            return;
        }
        parent.start();
        Job4 job4Mo7988o0 = parent.mo7988o0(this);
        m8056t0(job4Mo7988o0);
        if (m8040Z()) {
            job4Mo7988o0.dispose();
            m8056t0(Job7.f6506e);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m8039Y() {
        Object objM8037R = m8037R();
        return (objM8037R instanceof CompletionState3) || ((objM8037R instanceof b) && ((b) objM8037R).m8069g());
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m8040Z() {
        return !(m8037R() instanceof InterfaceC1828i0);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean mo7936a0() {
        return false;
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m8041b0() {
        Object objM8037R;
        do {
            objM8037R = m8037R();
            if (!(objM8037R instanceof InterfaceC1828i0)) {
                return false;
            }
        } while (m8057u0(objM8037R) < 0);
        return true;
    }

    /* JADX INFO: renamed from: c0 */
    public final Object m8042c0(Continuation<? super Unit> continuation) {
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(continuation), 1);
        cancellableContinuationImpl5.m7984z();
        CancellableContinuation3.m7997a(cancellableContinuationImpl5, mo7986T(new C1776C0(cancellableContinuationImpl5)));
        Object objM7981w = cancellableContinuationImpl5.m7981w();
        if (objM7981w == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        return objM7981w == Intrinsics3.m23916d() ? objM7981w : Unit.f18551a;
    }

    /* JADX INFO: renamed from: d0 */
    public final Object m8043d0(Object cause) throws Throwable {
        Throwable thM8030G = null;
        while (true) {
            Object objM8037R = m8037R();
            if (objM8037R instanceof b) {
                synchronized (objM8037R) {
                    if (((b) objM8037R).m8071i()) {
                        return C1854v0.f6497d;
                    }
                    boolean zM8069g = ((b) objM8037R).m8069g();
                    if (cause != null || !zM8069g) {
                        if (thM8030G == null) {
                            thM8030G = m8030G(cause);
                        }
                        ((b) objM8037R).m8065a(thM8030G);
                    }
                    Throwable thM8068e = zM8069g ^ true ? ((b) objM8037R).m8068e() : null;
                    if (thM8068e != null) {
                        m8047j0(((b) objM8037R).getList(), thM8068e);
                    }
                    return C1854v0.f6494a;
                }
            }
            if (!(objM8037R instanceof InterfaceC1828i0)) {
                return C1854v0.f6497d;
            }
            if (thM8030G == null) {
                thM8030G = m8030G(cause);
            }
            InterfaceC1828i0 interfaceC1828i0 = (InterfaceC1828i0) objM8037R;
            if (!interfaceC1828i0.getIsActive()) {
                Object objM8025C0 = m8025C0(objM8037R, new CompletionState3(thM8030G, false, 2, null));
                if (objM8025C0 == C1854v0.f6494a) {
                    throw new IllegalStateException(("Cannot happen in " + objM8037R).toString());
                }
                if (objM8025C0 != C1854v0.f6496c) {
                    return objM8025C0;
                }
            } else if (m8024B0(interfaceC1828i0, thM8030G)) {
                return C1854v0.f6494a;
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final Object m8044e0(Object proposedUpdate) {
        Object objM8025C0;
        do {
            objM8025C0 = m8025C0(m8037R(), proposedUpdate);
            if (objM8025C0 == C1854v0.f6494a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + proposedUpdate, m8033K(proposedUpdate));
            }
        } while (objM8025C0 == C1854v0.f6496c);
        return objM8025C0;
    }

    @Override // p215X7.Job3
    /* JADX INFO: renamed from: f */
    public boolean mo7918f() {
        Object objM8037R = m8037R();
        return (objM8037R instanceof InterfaceC1828i0) && ((InterfaceC1828i0) objM8037R).getIsActive();
    }

    /* JADX INFO: renamed from: f0 */
    public final AbstractC1850t0 m8045f0(Function1<? super Throwable, Unit> handler, boolean onCancelling) {
        AbstractC1850t0 c1836m0;
        if (onCancelling) {
            c1836m0 = handler instanceof AbstractC1842p0 ? (AbstractC1842p0) handler : null;
            if (c1836m0 == null) {
                c1836m0 = new C1834l0(handler);
            }
        } else {
            c1836m0 = handler instanceof AbstractC1850t0 ? (AbstractC1850t0) handler : null;
            if (c1836m0 == null) {
                c1836m0 = new C1836m0(handler);
            }
        }
        c1836m0.m8018v(this);
        return c1836m0;
    }

    @Override // p426r6.CoroutineContext4
    public <R> R fold(R r9, Function2<? super R, ? super CoroutineContext4.b, ? extends R> function2) {
        return (R) Job3.a.m7992b(this, r9, function2);
    }

    @Override // p215X7.Job
    /* JADX INFO: renamed from: g0 */
    public CancellationException mo7810g0() {
        Throwable thM8068e;
        Object objM8037R = m8037R();
        if (objM8037R instanceof b) {
            thM8068e = ((b) objM8037R).m8068e();
        } else if (objM8037R instanceof CompletionState3) {
            thM8068e = ((CompletionState3) objM8037R).cause;
        } else {
            if (objM8037R instanceof InterfaceC1828i0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objM8037R).toString());
            }
            thM8068e = null;
        }
        CancellationException cancellationException = thM8068e instanceof CancellationException ? (CancellationException) thM8068e : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new C1840o0("Parent job is " + m8059w0(objM8037R), thM8068e, this);
    }

    @Override // p426r6.CoroutineContext4.b, p426r6.CoroutineContext4
    public <E extends CoroutineContext4.b> E get(CoroutineContext4.c<E> cVar) {
        return (E) Job3.a.m7993c(this, cVar);
    }

    @Override // p426r6.CoroutineContext4.b
    public final CoroutineContext4.c<?> getKey() {
        return Job3.INSTANCE;
    }

    @Override // p215X7.Job3
    public Job3 getParent() {
        Job4 job4M8036Q = m8036Q();
        if (job4M8036Q != null) {
            return job4M8036Q.getParent();
        }
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public String mo7919h0() {
        return DebugStrings.m7841a(this);
    }

    @Override // p215X7.Job3
    /* JADX INFO: renamed from: i */
    public void mo7987i(CancellationException cause) throws Throwable {
        if (cause == null) {
            cause = new C1840o0(mo7913C(), null, this);
        }
        mo8062y(cause);
    }

    /* JADX INFO: renamed from: i0 */
    public final C1847s m8046i0(LockFreeLinkedList3 lockFreeLinkedList3) {
        while (lockFreeLinkedList3.mo10397o()) {
            lockFreeLinkedList3 = lockFreeLinkedList3.m10408n();
        }
        while (true) {
            lockFreeLinkedList3 = lockFreeLinkedList3.m10407l();
            if (!lockFreeLinkedList3.mo10397o()) {
                if (lockFreeLinkedList3 instanceof C1847s) {
                    return (C1847s) lockFreeLinkedList3;
                }
                if (lockFreeLinkedList3 instanceof C1860y0) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m8047j0(C1860y0 list, Throwable cause) throws Throwable {
        m8049l0(cause);
        Object objM10406k = list.m10406k();
        Intrinsics.m19857d(objM10406k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        C1861z c1861z = null;
        for (LockFreeLinkedList3 lockFreeLinkedList3M10407l = (LockFreeLinkedList3) objM10406k; !Intrinsics.m19854a(lockFreeLinkedList3M10407l, list); lockFreeLinkedList3M10407l = lockFreeLinkedList3M10407l.m10407l()) {
            if (lockFreeLinkedList3M10407l instanceof AbstractC1842p0) {
                AbstractC1850t0 abstractC1850t0 = (AbstractC1850t0) lockFreeLinkedList3M10407l;
                try {
                    abstractC1850t0.mo7821t(cause);
                } catch (Throwable th) {
                    if (c1861z != null) {
                        C6618b.m21597a(c1861z, th);
                    } else {
                        c1861z = new C1861z("Exception in completion handler " + abstractC1850t0 + " for " + this, th);
                        Unit unit = Unit.f18551a;
                    }
                }
            }
        }
        if (c1861z != null) {
            mo7917V(c1861z);
        }
        m8022A(cause);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m8048k0(C1860y0 c1860y0, Throwable th) throws Throwable {
        Object objM10406k = c1860y0.m10406k();
        Intrinsics.m19857d(objM10406k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        C1861z c1861z = null;
        for (LockFreeLinkedList3 lockFreeLinkedList3M10407l = (LockFreeLinkedList3) objM10406k; !Intrinsics.m19854a(lockFreeLinkedList3M10407l, c1860y0); lockFreeLinkedList3M10407l = lockFreeLinkedList3M10407l.m10407l()) {
            if (lockFreeLinkedList3M10407l instanceof AbstractC1850t0) {
                AbstractC1850t0 abstractC1850t0 = (AbstractC1850t0) lockFreeLinkedList3M10407l;
                try {
                    abstractC1850t0.mo7821t(th);
                } catch (Throwable th2) {
                    if (c1861z != null) {
                        C6618b.m21597a(c1861z, th2);
                    } else {
                        c1861z = new C1861z("Exception in completion handler " + abstractC1850t0 + " for " + this, th2);
                        Unit unit = Unit.f18551a;
                    }
                }
            }
        }
        if (c1861z != null) {
            mo7917V(c1861z);
        }
    }

    @Override // p426r6.CoroutineContext4
    public CoroutineContext4 minusKey(CoroutineContext4.c<?> cVar) {
        return Job3.a.m7995e(this, cVar);
    }

    @Override // p215X7.Job6
    /* JADX INFO: renamed from: o */
    public final void mo8016o(Job parentJob) throws Throwable {
        m8060x(parentJob);
    }

    @Override // p215X7.Job3
    /* JADX INFO: renamed from: o0 */
    public final Job4 mo7988o0(Job6 child) {
        Job2 job2M7994d = Job3.a.m7994d(this, true, false, new C1847s(child), 2, null);
        Intrinsics.m19857d(job2M7994d, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (Job4) job2M7994d;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m8051p0(C1807W state) {
        C1860y0 c1860y0 = new C1860y0();
        Object c1826h0 = c1860y0;
        if (!state.getIsActive()) {
            c1826h0 = new C1826h0(c1860y0);
        }
        C2335a.m9216a(f6477e, this, state, c1826h0);
    }

    @Override // p426r6.CoroutineContext4
    public CoroutineContext4 plus(CoroutineContext4 coroutineContext4) {
        return Job3.a.m7996f(this, coroutineContext4);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m8052q0(AbstractC1850t0 state) {
        state.m10402e(new C1860y0());
        C2335a.m9216a(f6477e, this, state, state.m10407l());
    }

    /* JADX INFO: renamed from: r0 */
    public final void m8053r0(AbstractC1850t0 node) {
        Object objM8037R;
        do {
            objM8037R = m8037R();
            if (!(objM8037R instanceof AbstractC1850t0)) {
                if (!(objM8037R instanceof InterfaceC1828i0) || ((InterfaceC1828i0) objM8037R).getList() == null) {
                    return;
                }
                node.m10409p();
                return;
            }
            if (objM8037R != node) {
                return;
            }
        } while (!C2335a.m9216a(f6477e, this, objM8037R, C1854v0.f6500g));
    }

    /* JADX INFO: renamed from: s */
    public final boolean m8054s(Object expect, C1860y0 list, AbstractC1850t0 node) {
        int iM10412s;
        c cVar = new c(node, this, expect);
        do {
            iM10412s = list.m10408n().m10412s(node, list, cVar);
            if (iM10412s == 1) {
                return true;
            }
        } while (iM10412s != 2);
        return false;
    }

    @Override // p215X7.Job3
    /* JADX INFO: renamed from: s0 */
    public final Object mo7989s0(Continuation<? super Unit> continuation) {
        if (m8041b0()) {
            Object objM8042c0 = m8042c0(continuation);
            return objM8042c0 == Intrinsics3.m23916d() ? objM8042c0 : Unit.f18551a;
        }
        C1846r0.m8009f(continuation.getContext());
        return Unit.f18551a;
    }

    @Override // p215X7.Job3
    public final boolean start() {
        int iM8057u0;
        do {
            iM8057u0 = m8057u0(m8037R());
            if (iM8057u0 == 0) {
                return false;
            }
        } while (iM8057u0 != 1);
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final void m8055t(Throwable rootCause, List<? extends Throwable> exceptions) {
        if (exceptions.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(exceptions.size()));
        for (Throwable th : exceptions) {
            if (th != rootCause && th != rootCause && !(th instanceof CancellationException) && setNewSetFromMap.add(th)) {
                C6618b.m21597a(rootCause, th);
            }
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m8056t0(Job4 job4) {
        f6478i.set(this, job4);
    }

    public String toString() {
        return m8064z0() + '@' + DebugStrings.m7842b(this);
    }

    @Override // p215X7.Job3
    /* JADX INFO: renamed from: u */
    public final Job2 mo7990u(boolean onCancelling, boolean invokeImmediately, Function1<? super Throwable, Unit> handler) {
        AbstractC1850t0 abstractC1850t0M8045f0 = m8045f0(handler, onCancelling);
        while (true) {
            Object objM8037R = m8037R();
            if (objM8037R instanceof C1807W) {
                C1807W c1807w = (C1807W) objM8037R;
                if (!c1807w.getIsActive()) {
                    m8051p0(c1807w);
                } else if (C2335a.m9216a(f6477e, this, objM8037R, abstractC1850t0M8045f0)) {
                    return abstractC1850t0M8045f0;
                }
            } else {
                Throwable thM8068e = null;
                if (!(objM8037R instanceof InterfaceC1828i0)) {
                    if (invokeImmediately) {
                        CompletionState3 completionState3 = objM8037R instanceof CompletionState3 ? (CompletionState3) objM8037R : null;
                        handler.invoke(completionState3 != null ? completionState3.cause : null);
                    }
                    return Job7.f6506e;
                }
                C1860y0 list = ((InterfaceC1828i0) objM8037R).getList();
                if (list == null) {
                    Intrinsics.m19857d(objM8037R, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    m8052q0((AbstractC1850t0) objM8037R);
                } else {
                    Job2 job2 = Job7.f6506e;
                    if (onCancelling && (objM8037R instanceof b)) {
                        synchronized (objM8037R) {
                            try {
                                thM8068e = ((b) objM8037R).m8068e();
                                if (thM8068e == null || ((handler instanceof C1847s) && !((b) objM8037R).m8070h())) {
                                    if (m8054s(objM8037R, list, abstractC1850t0M8045f0)) {
                                        if (thM8068e == null) {
                                            return abstractC1850t0M8045f0;
                                        }
                                        job2 = abstractC1850t0M8045f0;
                                    }
                                }
                                Unit unit = Unit.f18551a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (thM8068e != null) {
                        if (invokeImmediately) {
                            handler.invoke(thM8068e);
                        }
                        return job2;
                    }
                    if (m8054s(objM8037R, list, abstractC1850t0M8045f0)) {
                        return abstractC1850t0M8045f0;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final int m8057u0(Object state) {
        if (state instanceof C1807W) {
            if (((C1807W) state).getIsActive()) {
                return 0;
            }
            if (!C2335a.m9216a(f6477e, this, state, C1854v0.f6500g)) {
                return -1;
            }
            mo8050n0();
            return 1;
        }
        if (!(state instanceof C1826h0)) {
            return 0;
        }
        if (!C2335a.m9216a(f6477e, this, state, ((C1826h0) state).getList())) {
            return -1;
        }
        mo8050n0();
        return 1;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m8058w(Throwable cause) {
        return m8060x(cause);
    }

    /* JADX INFO: renamed from: w0 */
    public final String m8059w0(Object state) {
        if (!(state instanceof b)) {
            if (state instanceof InterfaceC1828i0) {
                return ((InterfaceC1828i0) state).getIsActive() ? "Active" : "New";
            }
            return state instanceof CompletionState3 ? "Cancelled" : "Completed";
        }
        b bVar = (b) state;
        if (bVar.m8069g()) {
            return "Cancelling";
        }
        return bVar.m8070h() ? "Completing" : "Active";
    }

    /* JADX INFO: renamed from: x */
    public final boolean m8060x(Object cause) throws Throwable {
        Object objM8043d0 = C1854v0.f6494a;
        if (mo8002O() && (objM8043d0 = m8063z(cause)) == C1854v0.f6495b) {
            return true;
        }
        if (objM8043d0 == C1854v0.f6494a) {
            objM8043d0 = m8043d0(cause);
        }
        if (objM8043d0 == C1854v0.f6494a || objM8043d0 == C1854v0.f6495b) {
            return true;
        }
        if (objM8043d0 == C1854v0.f6497d) {
            return false;
        }
        mo7862v(objM8043d0);
        return true;
    }

    /* JADX INFO: renamed from: x0 */
    public final CancellationException m8061x0(Throwable th, String str) {
        CancellationException c1840o0 = th instanceof CancellationException ? (CancellationException) th : null;
        if (c1840o0 == null) {
            if (str == null) {
                str = mo7913C();
            }
            c1840o0 = new C1840o0(str, th, this);
        }
        return c1840o0;
    }

    /* JADX INFO: renamed from: y */
    public void mo8062y(Throwable cause) throws Throwable {
        m8060x(cause);
    }

    /* JADX INFO: renamed from: z */
    public final Object m8063z(Object cause) {
        Object objM8025C0;
        do {
            Object objM8037R = m8037R();
            if (!(objM8037R instanceof InterfaceC1828i0) || ((objM8037R instanceof b) && ((b) objM8037R).m8070h())) {
                return C1854v0.f6494a;
            }
            objM8025C0 = m8025C0(objM8037R, new CompletionState3(m8030G(cause), false, 2, null));
        } while (objM8025C0 == C1854v0.f6496c);
        return objM8025C0;
    }

    /* JADX INFO: renamed from: z0 */
    public final String m8064z0() {
        return mo7919h0() + CoreConstants.CURLY_LEFT + m8059w0(m8037R()) + CoreConstants.CURLY_RIGHT;
    }

    /* JADX INFO: renamed from: n0 */
    public void mo8050n0() {
    }

    /* JADX INFO: renamed from: V */
    public void mo7917V(Throwable exception) throws Throwable {
        throw exception;
    }

    /* JADX INFO: renamed from: l0 */
    public void m8049l0(Throwable cause) {
    }

    /* JADX INFO: renamed from: m0 */
    public void mo7920m0(Object state) {
    }

    /* JADX INFO: renamed from: v */
    public void mo7862v(Object state) {
    }
}
