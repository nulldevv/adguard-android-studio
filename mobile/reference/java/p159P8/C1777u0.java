package p159P8;

import androidx.concurrent.futures.C3056a;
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
import p209U8.Atomic3;
import p209U8.LockFreeLinkedList2;
import p209U8.LockFreeLinkedList3;
import p323e7.C8050b;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p389k7.IntrinsicsJvm;
import p400l7.DebugProbes2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: P8.u0 */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0004¨\u0001©\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u0014*\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010!J\u0019\u0010&\u001a\u00020%2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b&\u0010'J1\u0010-\u001a\u00020,2\u0018\u0010*\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140(j\u0002`)2\u0006\u0010+\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010.J'\u00101\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u00100\u001a\u00020,H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00142\u0006\u0010\t\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020,H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0004H\u0002¢\u0006\u0004\b8\u00109J\u0013\u0010:\u001a\u00020\u0014H\u0082@ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u001b\u0010<\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b>\u0010?J\u001b\u0010@\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b@\u0010=J\u0019\u0010A\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\t\u001a\u00020\u0017H\u0002¢\u0006\u0004\bA\u0010BJ\u001f\u0010C\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\bC\u0010DJ%\u0010E\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bE\u0010FJ#\u0010G\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010\t\u001a\u00020\u0017H\u0002¢\u0006\u0004\bJ\u0010KJ*\u0010M\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010L\u001a\u00020I2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082\u0010¢\u0006\u0004\bM\u0010NJ)\u0010P\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010O\u001a\u00020I2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bP\u0010QJ\u0015\u0010S\u001a\u0004\u0018\u00010I*\u00020RH\u0002¢\u0006\u0004\bS\u0010TJ\u0019\u0010V\u001a\u00020U2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bV\u0010WJ\u0019\u0010Y\u001a\u00020\u00142\b\u0010X\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020\u0004¢\u0006\u0004\b[\u00109J\u000f\u0010\\\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\\\u0010]J\u0011\u0010`\u001a\u00060^j\u0002`_¢\u0006\u0004\b`\u0010aJ#\u0010c\u001a\u00060^j\u0002`_*\u00020\u000f2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010UH\u0004¢\u0006\u0004\bc\u0010dJ'\u0010f\u001a\u00020e2\u0018\u0010*\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140(j\u0002`)¢\u0006\u0004\bf\u0010gJ7\u0010i\u001a\u00020e2\u0006\u0010+\u001a\u00020\u00042\u0006\u0010h\u001a\u00020\u00042\u0018\u0010*\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140(j\u0002`)¢\u0006\u0004\bi\u0010jJ\u0013\u0010k\u001a\u00020\u0014H\u0086@ø\u0001\u0000¢\u0006\u0004\bk\u0010;J\u0017\u0010l\u001a\u00020\u00142\u0006\u00100\u001a\u00020,H\u0000¢\u0006\u0004\bl\u00107J\u001f\u0010m\u001a\u00020\u00142\u000e\u0010\u001f\u001a\n\u0018\u00010^j\u0004\u0018\u0001`_H\u0016¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020UH\u0014¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\bq\u0010rJ\u0015\u0010t\u001a\u00020\u00142\u0006\u0010s\u001a\u00020\u0003¢\u0006\u0004\bt\u0010uJ\u0017\u0010v\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\bv\u0010#J\u0017\u0010w\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bw\u0010#J\u0019\u0010x\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bx\u0010yJ\u0013\u0010z\u001a\u00060^j\u0002`_H\u0016¢\u0006\u0004\bz\u0010aJ\u001b\u0010{\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b{\u0010=J\u0015\u0010}\u001a\u00020|2\u0006\u0010L\u001a\u00020\u0002¢\u0006\u0004\b}\u0010~J\u0019\u0010\u0080\u0001\u001a\u00020\u00142\u0006\u0010\u007f\u001a\u00020\u000fH\u0010¢\u0006\u0005\b\u0080\u0001\u0010rJ\u001b\u0010\u0081\u0001\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0005\b\u0081\u0001\u0010rJ\u0019\u0010\u0082\u0001\u001a\u00020\u00042\u0006\u0010\u007f\u001a\u00020\u000fH\u0014¢\u0006\u0005\b\u0082\u0001\u0010#J\u001c\u0010\u0083\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001c\u0010\u0085\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0085\u0001\u0010\u0084\u0001J\u0011\u0010\u0086\u0001\u001a\u00020UH\u0016¢\u0006\u0005\b\u0086\u0001\u0010pJ\u0011\u0010\u0087\u0001\u001a\u00020UH\u0007¢\u0006\u0005\b\u0087\u0001\u0010pJ\u0011\u0010\u0088\u0001\u001a\u00020UH\u0010¢\u0006\u0005\b\u0088\u0001\u0010pR\u001e\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010?R\u0019\u0010\u008e\u0001\u001a\u0007\u0012\u0002\b\u00030\u008b\u00018F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R.\u0010\u0094\u0001\u001a\u0004\u0018\u00010|2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010|8@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010X\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u009a\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u00109R\u0013\u0010\u009c\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u00109R\u0013\u0010\u009e\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u00109R\u0016\u0010 \u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u00109R\u0016\u0010¢\u0001\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b¡\u0001\u00109R\u0016\u0010¤\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u00109R\u0015\u0010¦\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010|0¥\u00018\u0002X\u0082\u0004R\u0015\u0010§\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\n0¥\u00018\u0002X\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006ª\u0001"}, m34209d2 = {"LP8/u0;", "LP8/n0;", "LP8/t;", "LP8/B0;", "", "active", "<init>", "(Z)V", "LP8/u0$b;", "state", "", "proposedUpdate", "H", "(LP8/u0$b;Ljava/lang/Object;)Ljava/lang/Object;", "", "", "exceptions", "L", "(LP8/u0$b;Ljava/util/List;)Ljava/lang/Throwable;", "rootCause", "Le7/E;", "t", "(Ljava/lang/Throwable;Ljava/util/List;)V", "LP8/i0;", "update", "A0", "(LP8/i0;Ljava/lang/Object;)Z", "E", "(LP8/i0;Ljava/lang/Object;)V", "LP8/y0;", "list", "cause", "i0", "(LP8/y0;Ljava/lang/Throwable;)V", "A", "(Ljava/lang/Throwable;)Z", "j0", "", "u0", "(Ljava/lang/Object;)I", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "onCancelling", "LP8/t0;", "e0", "(Lkotlin/jvm/functions/Function1;Z)LP8/t0;", "expect", "node", "s", "(Ljava/lang/Object;LP8/y0;LP8/t0;)Z", "LP8/W;", "o0", "(LP8/W;)V", "q0", "(LP8/t0;)V", "a0", "()Z", "b0", "(Lj7/d;)Ljava/lang/Object;", "z", "(Ljava/lang/Object;)Ljava/lang/Object;", "G", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "c0", "P", "(LP8/i0;)LP8/y0;", "B0", "(LP8/i0;Ljava/lang/Throwable;)Z", "C0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "D0", "(LP8/i0;Ljava/lang/Object;)Ljava/lang/Object;", "LP8/s;", "I", "(LP8/i0;)LP8/s;", "child", "E0", "(LP8/u0$b;LP8/s;Ljava/lang/Object;)Z", "lastChild", "F", "(LP8/u0$b;LP8/s;Ljava/lang/Object;)V", "LU8/q;", "h0", "(LU8/q;)LP8/s;", "", "v0", "(Ljava/lang/Object;)Ljava/lang/String;", "parent", "V", "(LP8/n0;)V", "start", "n0", "()V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "D", "()Ljava/util/concurrent/CancellationException;", "message", "w0", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "LP8/U;", "X", "(Lkotlin/jvm/functions/Function1;)LP8/U;", "invokeImmediately", "v", "(ZZLkotlin/jvm/functions/Function1;)LP8/U;", "p0", "r0", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/concurrent/CancellationException;)V", "B", "()Ljava/lang/String;", "y", "(Ljava/lang/Throwable;)V", "parentJob", "n", "(LP8/B0;)V", "C", "w", "x", "(Ljava/lang/Object;)Z", "x0", "d0", "LP8/r;", "l0", "(LP8/t;)LP8/r;", "exception", "U", "k0", "T", "m0", "(Ljava/lang/Object;)V", "u", "toString", "z0", "g0", "J", "exceptionOrNull", "Lj7/g$c;", "getKey", "()Lj7/g$c;", Action.KEY_ATTRIBUTE, "value", "Q", "()LP8/r;", "t0", "(LP8/r;)V", "parentHandle", "getParent", "()LP8/n0;", "S", "()Ljava/lang/Object;", "f", "isActive", "Y", "isCompleted", "W", "isCancelled", "O", "onCancelComplete", "Z", "isScopedCoroutine", "M", "handlesException", "Lkotlinx/atomicfu/AtomicRef;", "_parentHandle", "_state", "a", "b", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public class C1777u0 implements Job3, Job6, Job {

    /* JADX INFO: renamed from: e */
    public static final AtomicReferenceFieldUpdater f8530e = AtomicReferenceFieldUpdater.newUpdater(C1777u0.class, Object.class, "_state");

    /* JADX INFO: renamed from: i */
    public static final AtomicReferenceFieldUpdater f8531i = AtomicReferenceFieldUpdater.newUpdater(C1777u0.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX INFO: renamed from: P8.u0$a */
    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"LP8/u0$a;", "LP8/t0;", "LP8/u0;", "parent", "LP8/u0$b;", "state", "LP8/s;", "child", "", "proposedUpdate", "<init>", "(LP8/u0;LP8/u0$b;LP8/s;Ljava/lang/Object;)V", "", "cause", "Le7/E;", "t", "(Ljava/lang/Throwable;)V", "l", "LP8/u0;", "m", "LP8/u0$b;", "n", "LP8/s;", "o", "Ljava/lang/Object;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class a extends AbstractC1775t0 {

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final C1777u0 parent;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final b state;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final C1772s child;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final Object proposedUpdate;

        public a(C1777u0 c1777u0, b bVar, C1772s c1772s, Object obj) {
            this.parent = c1777u0;
            this.state = bVar;
            this.child = c1772s;
            this.proposedUpdate = obj;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            mo9832t(th);
            return Unit.f31232a;
        }

        @Override // p159P8.CompletionHandler2
        /* JADX INFO: renamed from: t */
        public void mo9832t(Throwable cause) {
            this.parent.m10040F(this.state, this.child, this.proposedUpdate);
        }
    }

    /* JADX INFO: renamed from: P8.u0$b */
    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r2\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0017j\b\u0012\u0004\u0012\u00020\b`\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010$\"\u0004\b%\u0010\u0013R\u0011\u0010'\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b&\u0010!R\u0011\u0010)\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b(\u0010!R\u0014\u0010+\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010!R(\u00100\u001a\u0004\u0018\u00010\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0013\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001018\u0002X\u0082\u0004R\u000b\u00104\u001a\u0002038\u0002X\u0082\u0004R\u0013\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b018\u0002X\u0082\u0004¨\u00066"}, m34209d2 = {"LP8/u0$b;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "LP8/i0;", "LP8/y0;", "list", "", "isCompleting", "", "rootCause", "<init>", "(LP8/y0;ZLjava/lang/Throwable;)V", "proposedException", "", "j", "(Ljava/lang/Throwable;)Ljava/util/List;", "exception", "Le7/E;", "a", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "()Ljava/util/ArrayList;", "e", "LP8/y0;", "b", "()LP8/y0;", "value", "h", "()Z", "k", "(Z)V", "()Ljava/lang/Throwable;", "m", IntegerTokenConverter.CONVERTER_KEY, "isSealed", "g", "isCancelling", "f", "isActive", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Object;", "l", "(Ljava/lang/Object;)V", "exceptionsHolder", "Lkotlinx/atomicfu/AtomicRef;", "_exceptionsHolder", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleting", "_rootCause", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class b implements InterfaceC1753i0 {

        /* JADX INFO: renamed from: i */
        public static final AtomicIntegerFieldUpdater f8536i = AtomicIntegerFieldUpdater.newUpdater(b.class, "_isCompleting");

        /* JADX INFO: renamed from: j */
        public static final AtomicReferenceFieldUpdater f8537j = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_rootCause");

        /* JADX INFO: renamed from: k */
        public static final AtomicReferenceFieldUpdater f8538k = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_exceptionsHolder");
        private volatile Object _exceptionsHolder;
        private volatile int _isCompleting;
        private volatile Object _rootCause;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final C1785y0 list;

        public b(C1785y0 c1785y0, boolean z9, Throwable th) {
            this.list = c1785y0;
            this._isCompleting = z9 ? 1 : 0;
            this._rootCause = th;
        }

        /* JADX INFO: renamed from: a */
        public final void m10076a(Throwable exception) {
            Throwable thM10079e = m10079e();
            if (thM10079e == null) {
                m10086m(exception);
                return;
            }
            if (exception == thM10079e) {
                return;
            }
            Object objM10078d = m10078d();
            if (objM10078d == null) {
                m10085l(exception);
                return;
            }
            if (objM10078d instanceof Throwable) {
                if (exception == objM10078d) {
                    return;
                }
                ArrayList<Throwable> arrayListM10077c = m10077c();
                arrayListM10077c.add(objM10078d);
                arrayListM10077c.add(exception);
                m10085l(arrayListM10077c);
                return;
            }
            if (objM10078d instanceof ArrayList) {
                ((ArrayList) objM10078d).add(exception);
                return;
            }
            throw new IllegalStateException(("State is " + objM10078d).toString());
        }

        @Override // p159P8.InterfaceC1753i0
        /* JADX INFO: renamed from: b, reason: from getter */
        public C1785y0 getList() {
            return this.list;
        }

        /* JADX INFO: renamed from: c */
        public final ArrayList<Throwable> m10077c() {
            return new ArrayList<>(4);
        }

        /* JADX INFO: renamed from: d */
        public final Object m10078d() {
            return f8538k.get(this);
        }

        /* JADX INFO: renamed from: e */
        public final Throwable m10079e() {
            return (Throwable) f8537j.get(this);
        }

        @Override // p159P8.InterfaceC1753i0
        /* JADX INFO: renamed from: f */
        public boolean getIsActive() {
            return m10079e() == null;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m10080g() {
            return m10079e() != null;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m10081h() {
            return f8536i.get(this) != 0;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m10082i() {
            return m10078d() == C1779v0.f8551e;
        }

        /* JADX INFO: renamed from: j */
        public final List<Throwable> m10083j(Throwable proposedException) {
            ArrayList<Throwable> arrayListM10077c;
            Object objM10078d = m10078d();
            if (objM10078d == null) {
                arrayListM10077c = m10077c();
            } else if (objM10078d instanceof Throwable) {
                ArrayList<Throwable> arrayListM10077c2 = m10077c();
                arrayListM10077c2.add(objM10078d);
                arrayListM10077c = arrayListM10077c2;
            } else {
                if (!(objM10078d instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objM10078d).toString());
                }
                arrayListM10077c = (ArrayList) objM10078d;
            }
            Throwable thM10079e = m10079e();
            if (thM10079e != null) {
                arrayListM10077c.add(0, thM10079e);
            }
            if (proposedException != null && !Intrinsics3.m34262b(proposedException, thM10079e)) {
                arrayListM10077c.add(proposedException);
            }
            m10085l(C1779v0.f8551e);
            return arrayListM10077c;
        }

        /* JADX INFO: renamed from: k */
        public final void m10084k(boolean z9) {
            f8536i.set(this, z9 ? 1 : 0);
        }

        /* JADX INFO: renamed from: l */
        public final void m10085l(Object obj) {
            f8538k.set(this, obj);
        }

        /* JADX INFO: renamed from: m */
        public final void m10086m(Throwable th) {
            f8537j.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + m10080g() + ", completing=" + m10081h() + ", rootCause=" + m10079e() + ", exceptions=" + m10078d() + ", list=" + getList() + ']';
        }
    }

    /* JADX INFO: renamed from: P8.u0$c */
    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    @Metadata(m34208d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"P8/u0$c", "LU8/q$a;", "LU8/q;", "Lkotlinx/coroutines/internal/Node;", "affected", "", "f", "(LU8/q;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class c extends LockFreeLinkedList3.a {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C1777u0 f8540d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Object f8541e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LockFreeLinkedList3 lockFreeLinkedList3, C1777u0 c1777u0, Object obj) {
            super(lockFreeLinkedList3);
            this.f8540d = c1777u0;
            this.f8541e = obj;
        }

        @Override // p209U8.Atomic2
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Object mo10087d(LockFreeLinkedList3 affected) {
            if (this.f8540d.m10048S() == this.f8541e) {
                return null;
            }
            return LockFreeLinkedList2.m11976a();
        }
    }

    public C1777u0(boolean z9) {
        this._state = z9 ? C1779v0.f8553g : C1779v0.f8552f;
    }

    /* JADX INFO: renamed from: y0 */
    public static /* synthetic */ CancellationException m10032y0(C1777u0 c1777u0, Throwable th, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return c1777u0.m10071w0(th, str);
    }

    /* JADX INFO: renamed from: A */
    public final boolean m10033A(Throwable cause) {
        if (mo9947Z()) {
            return true;
        }
        boolean z9 = cause instanceof CancellationException;
        Job4 job4M10047Q = m10047Q();
        if (job4M10047Q == null || job4M10047Q == Job7.f8559e) {
            return z9;
        }
        return job4M10047Q.mo10014d(cause) || z9;
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m10034A0(InterfaceC1753i0 state, Object update) throws Throwable {
        if (!C3056a.m14866a(f8530e, this, state, C1779v0.m10099g(update))) {
            return false;
        }
        m10060k0(null);
        mo9931m0(update);
        m10038E(state, update);
        return true;
    }

    /* JADX INFO: renamed from: B */
    public String mo9924B() {
        return "Job was cancelled";
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m10035B0(InterfaceC1753i0 state, Throwable rootCause) throws Throwable {
        C1785y0 c1785y0M10046P = m10046P(state);
        if (c1785y0M10046P == null) {
            return false;
        }
        if (!C3056a.m14866a(f8530e, this, state, new b(c1785y0M10046P, false, rootCause))) {
            return false;
        }
        m10058i0(c1785y0M10046P, rootCause);
        return true;
    }

    /* JADX INFO: renamed from: C */
    public boolean mo9836C(Throwable cause) {
        if (cause instanceof CancellationException) {
            return true;
        }
        return m10072x(cause) && getHandlesException();
    }

    /* JADX INFO: renamed from: C0 */
    public final Object m10036C0(Object state, Object proposedUpdate) {
        if (!(state instanceof InterfaceC1753i0)) {
            return C1779v0.f8547a;
        }
        if ((!(state instanceof C1732W) && !(state instanceof AbstractC1775t0)) || (state instanceof C1772s) || (proposedUpdate instanceof CompletionState3)) {
            return m10037D0((InterfaceC1753i0) state, proposedUpdate);
        }
        return m10034A0((InterfaceC1753i0) state, proposedUpdate) ? proposedUpdate : C1779v0.f8549c;
    }

    @Override // p159P8.Job3
    /* JADX INFO: renamed from: D */
    public final CancellationException mo9996D() {
        Object objM10048S = m10048S();
        if (!(objM10048S instanceof b)) {
            if (objM10048S instanceof InterfaceC1753i0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objM10048S instanceof CompletionState3) {
                return m10032y0(this, ((CompletionState3) objM10048S).cause, null, 1, null);
            }
            return new C1765o0(DebugStrings.m9852a(this) + " has completed normally", null, this);
        }
        Throwable thM10079e = ((b) objM10048S).m10079e();
        if (thM10079e != null) {
            CancellationException cancellationExceptionM10071w0 = m10071w0(thM10079e, DebugStrings.m9852a(this) + " is cancelling");
            if (cancellationExceptionM10071w0 != null) {
                return cancellationExceptionM10071w0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX INFO: renamed from: D0 */
    public final Object m10037D0(InterfaceC1753i0 state, Object proposedUpdate) throws Throwable {
        C1785y0 c1785y0M10046P = m10046P(state);
        if (c1785y0M10046P == null) {
            return C1779v0.f8549c;
        }
        b bVar = state instanceof b ? (b) state : null;
        if (bVar == null) {
            bVar = new b(c1785y0M10046P, false, null);
        }
        Ref4 ref4 = new Ref4();
        synchronized (bVar) {
            if (bVar.m10081h()) {
                return C1779v0.f8547a;
            }
            bVar.m10084k(true);
            if (bVar != state && !C3056a.m14866a(f8530e, this, state, bVar)) {
                return C1779v0.f8549c;
            }
            boolean zM10080g = bVar.m10080g();
            CompletionState3 completionState3 = proposedUpdate instanceof CompletionState3 ? (CompletionState3) proposedUpdate : null;
            if (completionState3 != null) {
                bVar.m10076a(completionState3.cause);
            }
            ?? M10079e = true ^ zM10080g ? bVar.m10079e() : 0;
            ref4.f36707e = M10079e;
            Unit unit = Unit.f31232a;
            if (M10079e != 0) {
                m10058i0(c1785y0M10046P, M10079e);
            }
            C1772s c1772sM10043I = m10043I(state);
            return (c1772sM10043I == null || !m10039E0(bVar, c1772sM10043I, proposedUpdate)) ? m10042H(bVar, proposedUpdate) : C1779v0.f8548b;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m10038E(InterfaceC1753i0 state, Object update) throws Throwable {
        Job4 job4M10047Q = m10047Q();
        if (job4M10047Q != null) {
            job4M10047Q.dispose();
            m10067t0(Job7.f8559e);
        }
        CompletionState3 completionState3 = update instanceof CompletionState3 ? (CompletionState3) update : null;
        Throwable th = completionState3 != null ? completionState3.cause : null;
        if (!(state instanceof AbstractC1775t0)) {
            C1785y0 list = state.getList();
            if (list != null) {
                m10059j0(list, th);
                return;
            }
            return;
        }
        try {
            ((AbstractC1775t0) state).mo9832t(th);
        } catch (Throwable th2) {
            mo9928U(new C1786z("Exception in completion handler " + state + " for " + this, th2));
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final boolean m10039E0(b state, C1772s child, Object proposedUpdate) {
        while (Job3.a.m10005d(child.childJob, false, false, new a(this, state, child, proposedUpdate), 1, null) == Job7.f8559e) {
            child = m10057h0(child);
            if (child == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: F */
    public final void m10040F(b state, C1772s lastChild, Object proposedUpdate) {
        C1772s c1772sM10057h0 = m10057h0(lastChild);
        if (c1772sM10057h0 == null || !m10039E0(state, c1772sM10057h0, proposedUpdate)) {
            mo9873u(m10042H(state, proposedUpdate));
        }
    }

    /* JADX INFO: renamed from: G */
    public final Throwable m10041G(Object cause) {
        if (cause == null || (cause instanceof Throwable)) {
            Throwable th = (Throwable) cause;
            return th == null ? new C1765o0(mo9924B(), null, this) : th;
        }
        Intrinsics3.m34265e(cause, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((Job) cause).mo9821x0();
    }

    /* JADX INFO: renamed from: H */
    public final Object m10042H(b state, Object proposedUpdate) throws Throwable {
        boolean zM10080g;
        Throwable thM10045L;
        CompletionState3 completionState3 = proposedUpdate instanceof CompletionState3 ? (CompletionState3) proposedUpdate : null;
        Throwable th = completionState3 != null ? completionState3.cause : null;
        synchronized (state) {
            zM10080g = state.m10080g();
            List<Throwable> listM10083j = state.m10083j(th);
            thM10045L = m10045L(state, listM10083j);
            if (thM10045L != null) {
                m10066t(thM10045L, listM10083j);
            }
        }
        if (thM10045L != null && thM10045L != th) {
            proposedUpdate = new CompletionState3(thM10045L, false, 2, null);
        }
        if (thM10045L != null && (m10033A(thM10045L) || mo9834T(thM10045L))) {
            Intrinsics3.m34265e(proposedUpdate, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((CompletionState3) proposedUpdate).m10102b();
        }
        if (!zM10080g) {
            m10060k0(thM10045L);
        }
        mo9931m0(proposedUpdate);
        C3056a.m14866a(f8530e, this, state, C1779v0.m10099g(proposedUpdate));
        m10038E(state, proposedUpdate);
        return proposedUpdate;
    }

    /* JADX INFO: renamed from: I */
    public final C1772s m10043I(InterfaceC1753i0 state) {
        C1772s c1772s = state instanceof C1772s ? (C1772s) state : null;
        if (c1772s != null) {
            return c1772s;
        }
        C1785y0 list = state.getList();
        if (list != null) {
            return m10057h0(list);
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    public final Throwable m10044J(Object obj) {
        CompletionState3 completionState3 = obj instanceof CompletionState3 ? (CompletionState3) obj : null;
        if (completionState3 != null) {
            return completionState3.cause;
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    public final Throwable m10045L(b state, List<? extends Throwable> exceptions) {
        Object obj = null;
        if (exceptions.isEmpty()) {
            if (state.m10080g()) {
                return new C1765o0(mo9924B(), null, this);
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
    public boolean mo10013O() {
        return false;
    }

    /* JADX INFO: renamed from: P */
    public final C1785y0 m10046P(InterfaceC1753i0 state) {
        C1785y0 list = state.getList();
        if (list != null) {
            return list;
        }
        if (state instanceof C1732W) {
            return new C1785y0();
        }
        if (state instanceof AbstractC1775t0) {
            m10063q0((AbstractC1775t0) state);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + state).toString());
    }

    /* JADX INFO: renamed from: Q */
    public final Job4 m10047Q() {
        return (Job4) f8531i.get(this);
    }

    /* JADX INFO: renamed from: S */
    public final Object m10048S() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8530e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof Atomic3)) {
                return obj;
            }
            ((Atomic3) obj).mo11934a(this);
        }
    }

    /* JADX INFO: renamed from: T */
    public boolean mo9834T(Throwable exception) {
        return false;
    }

    /* JADX INFO: renamed from: V */
    public final void m10049V(Job3 parent) {
        if (parent == null) {
            m10067t0(Job7.f8559e);
            return;
        }
        parent.start();
        Job4 job4Mo9999l0 = parent.mo9999l0(this);
        m10067t0(job4Mo9999l0);
        if (m10051Y()) {
            job4Mo9999l0.dispose();
            m10067t0(Job7.f8559e);
        }
    }

    /* JADX INFO: renamed from: W */
    public final boolean m10050W() {
        Object objM10048S = m10048S();
        return (objM10048S instanceof CompletionState3) || ((objM10048S instanceof b) && ((b) objM10048S).m10080g());
    }

    @Override // p159P8.Job3
    /* JADX INFO: renamed from: X */
    public final Job2 mo9997X(Function1<? super Throwable, Unit> handler) {
        return mo10001v(false, true, handler);
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m10051Y() {
        return !(m10048S() instanceof InterfaceC1753i0);
    }

    /* JADX INFO: renamed from: Z */
    public boolean mo9947Z() {
        return false;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m10052a0() {
        Object objM10048S;
        do {
            objM10048S = m10048S();
            if (!(objM10048S instanceof InterfaceC1753i0)) {
                return false;
            }
        } while (m10068u0(objM10048S) < 0);
        return true;
    }

    /* JADX INFO: renamed from: b0 */
    public final Object m10053b0(Continuation<? super Unit> continuation) {
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m33855c(continuation), 1);
        cancellableContinuationImpl5.m9995z();
        CancellableContinuation3.m10008a(cancellableContinuationImpl5, mo9997X(new C1701C0(cancellableContinuationImpl5)));
        Object objM9992w = cancellableContinuationImpl5.m9992w();
        if (objM9992w == Intrinsics2.m33856d()) {
            DebugProbes2.m34396c(continuation);
        }
        return objM9992w == Intrinsics2.m33856d() ? objM9992w : Unit.f31232a;
    }

    /* JADX INFO: renamed from: c0 */
    public final Object m10054c0(Object cause) throws Throwable {
        Throwable thM10041G = null;
        while (true) {
            Object objM10048S = m10048S();
            if (objM10048S instanceof b) {
                synchronized (objM10048S) {
                    if (((b) objM10048S).m10082i()) {
                        return C1779v0.f8550d;
                    }
                    boolean zM10080g = ((b) objM10048S).m10080g();
                    if (cause != null || !zM10080g) {
                        if (thM10041G == null) {
                            thM10041G = m10041G(cause);
                        }
                        ((b) objM10048S).m10076a(thM10041G);
                    }
                    Throwable thM10079e = zM10080g ^ true ? ((b) objM10048S).m10079e() : null;
                    if (thM10079e != null) {
                        m10058i0(((b) objM10048S).getList(), thM10079e);
                    }
                    return C1779v0.f8547a;
                }
            }
            if (!(objM10048S instanceof InterfaceC1753i0)) {
                return C1779v0.f8550d;
            }
            if (thM10041G == null) {
                thM10041G = m10041G(cause);
            }
            InterfaceC1753i0 interfaceC1753i0 = (InterfaceC1753i0) objM10048S;
            if (!interfaceC1753i0.getIsActive()) {
                Object objM10036C0 = m10036C0(objM10048S, new CompletionState3(thM10041G, false, 2, null));
                if (objM10036C0 == C1779v0.f8547a) {
                    throw new IllegalStateException(("Cannot happen in " + objM10048S).toString());
                }
                if (objM10036C0 != C1779v0.f8549c) {
                    return objM10036C0;
                }
            } else if (m10035B0(interfaceC1753i0, thM10041G)) {
                return C1779v0.f8547a;
            }
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final Object m10055d0(Object proposedUpdate) {
        Object objM10036C0;
        do {
            objM10036C0 = m10036C0(m10048S(), proposedUpdate);
            if (objM10036C0 == C1779v0.f8547a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + proposedUpdate, m10044J(proposedUpdate));
            }
        } while (objM10036C0 == C1779v0.f8549c);
        return objM10036C0;
    }

    /* JADX INFO: renamed from: e0 */
    public final AbstractC1775t0 m10056e0(Function1<? super Throwable, Unit> handler, boolean onCancelling) {
        AbstractC1775t0 c1761m0;
        if (onCancelling) {
            c1761m0 = handler instanceof AbstractC1767p0 ? (AbstractC1767p0) handler : null;
            if (c1761m0 == null) {
                c1761m0 = new C1759l0(handler);
            }
        } else {
            c1761m0 = handler instanceof AbstractC1775t0 ? (AbstractC1775t0) handler : null;
            if (c1761m0 == null) {
                c1761m0 = new C1761m0(handler);
            }
        }
        c1761m0.m10029v(this);
        return c1761m0;
    }

    @Override // p159P8.Job3
    /* JADX INFO: renamed from: f */
    public boolean mo9929f() {
        Object objM10048S = m10048S();
        return (objM10048S instanceof InterfaceC1753i0) && ((InterfaceC1753i0) objM10048S).getIsActive();
    }

    @Override // p378j7.CoroutineContext4
    public <R> R fold(R r10, Function2<? super R, ? super CoroutineContext4.b, ? extends R> function2) {
        return (R) Job3.a.m10003b(this, r10, function2);
    }

    /* JADX INFO: renamed from: g0 */
    public String mo9930g0() {
        return DebugStrings.m9852a(this);
    }

    @Override // p378j7.CoroutineContext4.b, p378j7.CoroutineContext4
    public <E extends CoroutineContext4.b> E get(CoroutineContext4.c<E> cVar) {
        return (E) Job3.a.m10004c(this, cVar);
    }

    @Override // p378j7.CoroutineContext4.b
    public final CoroutineContext4.c<?> getKey() {
        return Job3.INSTANCE;
    }

    @Override // p159P8.Job3
    public Job3 getParent() {
        Job4 job4M10047Q = m10047Q();
        if (job4M10047Q != null) {
            return job4M10047Q.getParent();
        }
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public final C1772s m10057h0(LockFreeLinkedList3 lockFreeLinkedList3) {
        while (lockFreeLinkedList3.mo11975o()) {
            lockFreeLinkedList3 = lockFreeLinkedList3.m11986m();
        }
        while (true) {
            lockFreeLinkedList3 = lockFreeLinkedList3.m11985l();
            if (!lockFreeLinkedList3.mo11975o()) {
                if (lockFreeLinkedList3 instanceof C1772s) {
                    return (C1772s) lockFreeLinkedList3;
                }
                if (lockFreeLinkedList3 instanceof C1785y0) {
                    return null;
                }
            }
        }
    }

    @Override // p159P8.Job3
    /* JADX INFO: renamed from: i */
    public void mo9998i(CancellationException cause) throws Throwable {
        if (cause == null) {
            cause = new C1765o0(mo9924B(), null, this);
        }
        mo10073y(cause);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m10058i0(C1785y0 list, Throwable cause) throws Throwable {
        m10060k0(cause);
        Object objM11984j = list.m11984j();
        Intrinsics3.m34265e(objM11984j, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        C1786z c1786z = null;
        for (LockFreeLinkedList3 lockFreeLinkedList3M11985l = (LockFreeLinkedList3) objM11984j; !Intrinsics3.m34262b(lockFreeLinkedList3M11985l, list); lockFreeLinkedList3M11985l = lockFreeLinkedList3M11985l.m11985l()) {
            if (lockFreeLinkedList3M11985l instanceof AbstractC1767p0) {
                AbstractC1775t0 abstractC1775t0 = (AbstractC1775t0) lockFreeLinkedList3M11985l;
                try {
                    abstractC1775t0.mo9832t(cause);
                } catch (Throwable th) {
                    if (c1786z != null) {
                        C8050b.m27653a(c1786z, th);
                    } else {
                        c1786z = new C1786z("Exception in completion handler " + abstractC1775t0 + " for " + this, th);
                        Unit unit = Unit.f31232a;
                    }
                }
            }
        }
        if (c1786z != null) {
            mo9928U(c1786z);
        }
        m10033A(cause);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m10059j0(C1785y0 c1785y0, Throwable th) throws Throwable {
        Object objM11984j = c1785y0.m11984j();
        Intrinsics3.m34265e(objM11984j, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        C1786z c1786z = null;
        for (LockFreeLinkedList3 lockFreeLinkedList3M11985l = (LockFreeLinkedList3) objM11984j; !Intrinsics3.m34262b(lockFreeLinkedList3M11985l, c1785y0); lockFreeLinkedList3M11985l = lockFreeLinkedList3M11985l.m11985l()) {
            if (lockFreeLinkedList3M11985l instanceof AbstractC1775t0) {
                AbstractC1775t0 abstractC1775t0 = (AbstractC1775t0) lockFreeLinkedList3M11985l;
                try {
                    abstractC1775t0.mo9832t(th);
                } catch (Throwable th2) {
                    if (c1786z != null) {
                        C8050b.m27653a(c1786z, th2);
                    } else {
                        c1786z = new C1786z("Exception in completion handler " + abstractC1775t0 + " for " + this, th2);
                        Unit unit = Unit.f31232a;
                    }
                }
            }
        }
        if (c1786z != null) {
            mo9928U(c1786z);
        }
    }

    @Override // p159P8.Job3
    /* JADX INFO: renamed from: l0 */
    public final Job4 mo9999l0(Job6 child) {
        Job2 job2M10005d = Job3.a.m10005d(this, true, false, new C1772s(child), 2, null);
        Intrinsics3.m34265e(job2M10005d, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (Job4) job2M10005d;
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 minusKey(CoroutineContext4.c<?> cVar) {
        return Job3.a.m10006e(this, cVar);
    }

    @Override // p159P8.Job6
    /* JADX INFO: renamed from: n */
    public final void mo10027n(Job parentJob) throws Throwable {
        m10072x(parentJob);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m10062o0(C1732W state) {
        C1785y0 c1785y0 = new C1785y0();
        Object c1751h0 = c1785y0;
        if (!state.getIsActive()) {
            c1751h0 = new C1751h0(c1785y0);
        }
        C3056a.m14866a(f8530e, this, state, c1751h0);
    }

    @Override // p159P8.Job3
    /* JADX INFO: renamed from: p0 */
    public final Object mo10000p0(Continuation<? super Unit> continuation) {
        if (m10052a0()) {
            Object objM10053b0 = m10053b0(continuation);
            return objM10053b0 == Intrinsics2.m33856d() ? objM10053b0 : Unit.f31232a;
        }
        C1771r0.m10020f(continuation.getContext());
        return Unit.f31232a;
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 plus(CoroutineContext4 coroutineContext4) {
        return Job3.a.m10007f(this, coroutineContext4);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m10063q0(AbstractC1775t0 state) {
        state.m11980e(new C1785y0());
        C3056a.m14866a(f8530e, this, state, state.m11985l());
    }

    /* JADX INFO: renamed from: r0 */
    public final void m10064r0(AbstractC1775t0 node) {
        Object objM10048S;
        do {
            objM10048S = m10048S();
            if (!(objM10048S instanceof AbstractC1775t0)) {
                if (!(objM10048S instanceof InterfaceC1753i0) || ((InterfaceC1753i0) objM10048S).getList() == null) {
                    return;
                }
                node.m11987p();
                return;
            }
            if (objM10048S != node) {
                return;
            }
        } while (!C3056a.m14866a(f8530e, this, objM10048S, C1779v0.f8553g));
    }

    /* JADX INFO: renamed from: s */
    public final boolean m10065s(Object expect, C1785y0 list, AbstractC1775t0 node) {
        int iM11990s;
        c cVar = new c(node, this, expect);
        do {
            iM11990s = list.m11986m().m11990s(node, list, cVar);
            if (iM11990s == 1) {
                return true;
            }
        } while (iM11990s != 2);
        return false;
    }

    @Override // p159P8.Job3
    public final boolean start() {
        int iM10068u0;
        do {
            iM10068u0 = m10068u0(m10048S());
            if (iM10068u0 == 0) {
                return false;
            }
        } while (iM10068u0 != 1);
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final void m10066t(Throwable rootCause, List<? extends Throwable> exceptions) {
        if (exceptions.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(exceptions.size()));
        for (Throwable th : exceptions) {
            if (th != rootCause && th != rootCause && !(th instanceof CancellationException) && setNewSetFromMap.add(th)) {
                C8050b.m27653a(rootCause, th);
            }
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m10067t0(Job4 job4) {
        f8531i.set(this, job4);
    }

    public String toString() {
        return m10075z0() + '@' + DebugStrings.m9853b(this);
    }

    /* JADX INFO: renamed from: u0 */
    public final int m10068u0(Object state) {
        if (state instanceof C1732W) {
            if (((C1732W) state).getIsActive()) {
                return 0;
            }
            if (!C3056a.m14866a(f8530e, this, state, C1779v0.f8553g)) {
                return -1;
            }
            mo10061n0();
            return 1;
        }
        if (!(state instanceof C1751h0)) {
            return 0;
        }
        if (!C3056a.m14866a(f8530e, this, state, ((C1751h0) state).getList())) {
            return -1;
        }
        mo10061n0();
        return 1;
    }

    @Override // p159P8.Job3
    /* JADX INFO: renamed from: v */
    public final Job2 mo10001v(boolean onCancelling, boolean invokeImmediately, Function1<? super Throwable, Unit> handler) {
        AbstractC1775t0 abstractC1775t0M10056e0 = m10056e0(handler, onCancelling);
        while (true) {
            Object objM10048S = m10048S();
            if (objM10048S instanceof C1732W) {
                C1732W c1732w = (C1732W) objM10048S;
                if (!c1732w.getIsActive()) {
                    m10062o0(c1732w);
                } else if (C3056a.m14866a(f8530e, this, objM10048S, abstractC1775t0M10056e0)) {
                    return abstractC1775t0M10056e0;
                }
            } else {
                Throwable thM10079e = null;
                if (!(objM10048S instanceof InterfaceC1753i0)) {
                    if (invokeImmediately) {
                        CompletionState3 completionState3 = objM10048S instanceof CompletionState3 ? (CompletionState3) objM10048S : null;
                        handler.invoke(completionState3 != null ? completionState3.cause : null);
                    }
                    return Job7.f8559e;
                }
                C1785y0 list = ((InterfaceC1753i0) objM10048S).getList();
                if (list == null) {
                    Intrinsics3.m34265e(objM10048S, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    m10063q0((AbstractC1775t0) objM10048S);
                } else {
                    Job2 job2 = Job7.f8559e;
                    if (onCancelling && (objM10048S instanceof b)) {
                        synchronized (objM10048S) {
                            try {
                                thM10079e = ((b) objM10048S).m10079e();
                                if (thM10079e == null || ((handler instanceof C1772s) && !((b) objM10048S).m10081h())) {
                                    if (m10065s(objM10048S, list, abstractC1775t0M10056e0)) {
                                        if (thM10079e == null) {
                                            return abstractC1775t0M10056e0;
                                        }
                                        job2 = abstractC1775t0M10056e0;
                                    }
                                }
                                Unit unit = Unit.f31232a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (thM10079e != null) {
                        if (invokeImmediately) {
                            handler.invoke(thM10079e);
                        }
                        return job2;
                    }
                    if (m10065s(objM10048S, list, abstractC1775t0M10056e0)) {
                        return abstractC1775t0M10056e0;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final String m10069v0(Object state) {
        if (!(state instanceof b)) {
            if (state instanceof InterfaceC1753i0) {
                return ((InterfaceC1753i0) state).getIsActive() ? "Active" : "New";
            }
            return state instanceof CompletionState3 ? "Cancelled" : "Completed";
        }
        b bVar = (b) state;
        if (bVar.m10080g()) {
            return "Cancelling";
        }
        return bVar.m10081h() ? "Completing" : "Active";
    }

    /* JADX INFO: renamed from: w */
    public final boolean m10070w(Throwable cause) {
        return m10072x(cause);
    }

    /* JADX INFO: renamed from: w0 */
    public final CancellationException m10071w0(Throwable th, String str) {
        CancellationException c1765o0 = th instanceof CancellationException ? (CancellationException) th : null;
        if (c1765o0 == null) {
            if (str == null) {
                str = mo9924B();
            }
            c1765o0 = new C1765o0(str, th, this);
        }
        return c1765o0;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m10072x(Object cause) throws Throwable {
        Object objM10054c0 = C1779v0.f8547a;
        if (mo10013O() && (objM10054c0 = m10074z(cause)) == C1779v0.f8548b) {
            return true;
        }
        if (objM10054c0 == C1779v0.f8547a) {
            objM10054c0 = m10054c0(cause);
        }
        if (objM10054c0 == C1779v0.f8547a || objM10054c0 == C1779v0.f8548b) {
            return true;
        }
        if (objM10054c0 == C1779v0.f8550d) {
            return false;
        }
        mo9873u(objM10054c0);
        return true;
    }

    @Override // p159P8.Job
    /* JADX INFO: renamed from: x0 */
    public CancellationException mo9821x0() {
        Throwable thM10079e;
        Object objM10048S = m10048S();
        if (objM10048S instanceof b) {
            thM10079e = ((b) objM10048S).m10079e();
        } else if (objM10048S instanceof CompletionState3) {
            thM10079e = ((CompletionState3) objM10048S).cause;
        } else {
            if (objM10048S instanceof InterfaceC1753i0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objM10048S).toString());
            }
            thM10079e = null;
        }
        CancellationException cancellationException = thM10079e instanceof CancellationException ? (CancellationException) thM10079e : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new C1765o0("Parent job is " + m10069v0(objM10048S), thM10079e, this);
    }

    /* JADX INFO: renamed from: y */
    public void mo10073y(Throwable cause) throws Throwable {
        m10072x(cause);
    }

    /* JADX INFO: renamed from: z */
    public final Object m10074z(Object cause) {
        Object objM10036C0;
        do {
            Object objM10048S = m10048S();
            if (!(objM10048S instanceof InterfaceC1753i0) || ((objM10048S instanceof b) && ((b) objM10048S).m10081h())) {
                return C1779v0.f8547a;
            }
            objM10036C0 = m10036C0(objM10048S, new CompletionState3(m10041G(cause), false, 2, null));
        } while (objM10036C0 == C1779v0.f8549c);
        return objM10036C0;
    }

    /* JADX INFO: renamed from: z0 */
    public final String m10075z0() {
        return mo9930g0() + CoreConstants.CURLY_LEFT + m10069v0(m10048S()) + CoreConstants.CURLY_RIGHT;
    }

    /* JADX INFO: renamed from: n0 */
    public void mo10061n0() {
    }

    /* JADX INFO: renamed from: U */
    public void mo9928U(Throwable exception) throws Throwable {
        throw exception;
    }

    /* JADX INFO: renamed from: k0 */
    public void m10060k0(Throwable cause) {
    }

    /* JADX INFO: renamed from: m0 */
    public void mo9931m0(Object state) {
    }

    /* JADX INFO: renamed from: u */
    public void mo9873u(Object state) {
    }
}
