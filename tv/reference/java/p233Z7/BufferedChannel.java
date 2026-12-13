package p233Z7;

import androidx.concurrent.futures.C2335a;
import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p016B6.InterfaceC0121o;
import p197V7._Strings;
import p215X7.CancellableContinuation2;
import p215X7.CancellableContinuation3;
import p215X7.CancellableContinuationImpl5;
import p215X7.Waiter2;
import p267c8.ConcurrentLinkedList;
import p267c8.ConcurrentLinkedList2;
import p267c8.ConcurrentLinkedList3;
import p267c8.ConcurrentLinkedList4;
import p267c8.InlineList;
import p267c8.OnUndeliveredElement;
import p267c8.OnUndeliveredElement2;
import p267c8.StackTraceRecovery;
import p308f8.Select;
import p308f8.Select2;
import p308f8.Select4;
import p376m6.C6618b;
import p376m6.Result2;
import p376m6.Result3;
import p376m6.Unit;
import p386n6.Collections5;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p436s6.IntrinsicsJvm;
import p446t6.ContinuationImpl3;
import p446t6.DebugMetadata;
import p446t6.DebugProbes2;
import p446t6.boxing;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Z7.b, reason: use source file name */
/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\bI\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002q8B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0013\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010 \u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!JG\u0010\"\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0011H\u0003¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010%J\u001b\u0010(\u001a\u00020\u001e*\u00020\u001c2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b(\u0010)J)\u0010*\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b*\u0010\u0017J@\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0011H\u0082@ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\b-\u0010.J&\u0010/\u001a\u00020\u00062\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000,0\u0018H\u0002ø\u0001\u0000¢\u0006\u0004\b/\u00100J9\u00101\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b1\u00102J9\u00103\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b3\u00102J)\u00104\u001a\u00020\u001e*\u00020\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u00107J-\u00109\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0011H\u0002¢\u0006\u0004\b9\u0010:J-\u0010;\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0011H\u0002¢\u0006\u0004\b;\u0010:J\u0019\u0010=\u001a\u00020\u00062\b\b\u0002\u0010<\u001a\u00020\u0011H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0006H\u0002¢\u0006\u0004\b?\u00107J\u000f\u0010@\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u00107J\u000f\u0010A\u001a\u00020\u0006H\u0002¢\u0006\u0004\bA\u00107J\u000f\u0010B\u001a\u00020\u0006H\u0002¢\u0006\u0004\bB\u00107J\u000f\u0010\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0001\u00107J\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010C\u001a\u00020\u0011H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0011H\u0002¢\u0006\u0004\bF\u0010>J\u0015\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bG\u0010HJ\u001d\u0010J\u001a\u00020\u00112\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bJ\u0010KJ\u001d\u0010L\u001a\u00020\u00062\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bL\u0010MJ%\u0010O\u001a\u00020\u00062\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010N\u001a\u00020\u0011H\u0002¢\u0006\u0004\bO\u0010PJ\u0013\u0010Q\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\bQ\u0010RJ\u0013\u0010S\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\bS\u0010RJ\u001b\u0010U\u001a\u00020\u0006*\u00020\u00152\u0006\u0010T\u001a\u00020\u001eH\u0002¢\u0006\u0004\bU\u0010VJ\u001f\u0010Y\u001a\u00020\u001e2\u0006\u0010W\u001a\u00020\u00112\u0006\u0010X\u001a\u00020\u001eH\u0002¢\u0006\u0004\bY\u0010ZJ-\u0010\\\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\\\u0010:J-\u0010_\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b_\u0010`J-\u0010a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\ba\u0010`J5\u0010c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010b\u001a\u00020\u0011H\u0002¢\u0006\u0004\bc\u0010dJ%\u0010e\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020\u00062\u0006\u0010g\u001a\u00020\u0011H\u0002¢\u0006\u0004\bh\u0010>J\u0017\u0010i\u001a\u00020\u00062\u0006\u0010g\u001a\u00020\u0011H\u0002¢\u0006\u0004\bi\u0010>J\u001b\u0010j\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\bj\u0010\rJ&\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00060,2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u0006H\u0014¢\u0006\u0004\bm\u00107J\u000f\u0010n\u001a\u00020\u0006H\u0014¢\u0006\u0004\bn\u00107J\"\u0010o\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0096@ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\bo\u0010pJ\u001e\u0010q\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\bq\u0010rJ\u0017\u0010t\u001a\u00020\u00062\u0006\u0010s\u001a\u00020\u0011H\u0004¢\u0006\u0004\bt\u0010>J\u0017\u0010u\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\u0011H\u0000¢\u0006\u0004\bu\u0010>J\u0016\u0010w\u001a\b\u0012\u0004\u0012\u00028\u00000vH\u0096\u0002¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020\u0006H\u0014¢\u0006\u0004\by\u00107J\u0019\u0010|\u001a\u00020\u001e2\b\u0010{\u001a\u0004\u0018\u00010zH\u0016¢\u0006\u0004\b|\u0010}J \u0010\u0080\u0001\u001a\u00020\u00062\u000e\u0010{\u001a\n\u0018\u00010~j\u0004\u0018\u0001`\u007f¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001b\u0010\u0082\u0001\u001a\u00020\u001e2\b\u0010{\u001a\u0004\u0018\u00010zH\u0010¢\u0006\u0005\b\u0082\u0001\u0010}J%\u0010\u0084\u0001\u001a\u00020\u001e2\b\u0010{\u001a\u0004\u0018\u00010z2\u0007\u0010\u0083\u0001\u001a\u00020\u001eH\u0014¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J)\u0010\u0087\u0001\u001a\u00020\u00062\u0015\u0010\u0086\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010z\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0012\u0010\u0089\u0001\u001a\u00020\u001eH\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0013\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010aR0\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00078\u0000X\u0081\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u008e\u0001RU\u0010\u0095\u0001\u001a9\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u0090\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u008f\u0001j\u0005\u0018\u0001`\u0091\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u0012\u0005\b\u0094\u0001\u00107R\u0017\u0010\u0098\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0017\u0010\u009a\u0001\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u008a\u0001R\u0017\u0010\u009d\u0001\u001a\u00020z8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001a\u0010\u009f\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010%R\u001a\u0010¡\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b \u0001\u0010%R\u0016\u0010N\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010\u0097\u0001R\u0017\u0010¤\u0001\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010\u0097\u0001R\u0019\u0010¦\u0001\u001a\u0004\u0018\u00010z8DX\u0084\u0004¢\u0006\b\u001a\u0006\b¥\u0001\u0010\u009c\u0001R\u0017\u0010¨\u0001\u001a\u00020z8DX\u0084\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010\u009c\u0001R\u0017\u0010ª\u0001\u001a\u00020\u001e8TX\u0094\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010\u008a\u0001R\u001e\u0010\u00ad\u0001\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\b¬\u0001\u00107\u001a\u0006\b«\u0001\u0010\u008a\u0001R\u001d\u0010X\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\b¯\u0001\u00107\u001a\u0006\b®\u0001\u0010\u008a\u0001R\u0015\u0010±\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0°\u00018\u0002X\u0082\u0004R\r\u0010³\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004R\u0019\u0010´\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0°\u00018\u0002X\u0082\u0004R\u0015\u0010µ\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0°\u00018\u0002X\u0082\u0004R\r\u0010¶\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004R\u0019\u0010·\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0°\u00018\u0002X\u0082\u0004R\r\u0010¸\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004R\u0019\u0010¹\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0°\u00018\u0002X\u0082\u0004R\r\u0010º\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006»\u0001"}, m19802d2 = {"LZ7/b;", "E", "LZ7/d;", "", "capacity", "Lkotlin/Function1;", "Lm6/E;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "element", "j0", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "LZ7/j;", "segment", "index", "", "s", "w0", "(LZ7/j;ILjava/lang/Object;JLr6/d;)Ljava/lang/Object;", "LX7/M0;", "o0", "(LX7/M0;LZ7/j;I)V", "LX7/l;", "cont", "k0", "(Ljava/lang/Object;LX7/l;)V", "", "waiter", "", "closed", "E0", "(LZ7/j;ILjava/lang/Object;JLjava/lang/Object;Z)I", "F0", "curSendersAndCloseStatus", "x0", "(J)Z", "curSenders", "x", "y0", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "n0", "r", "LZ7/h;", "q0", "(LZ7/j;IJLr6/d;)Ljava/lang/Object;", "i0", "(LX7/l;)V", "C0", "(LZ7/j;IJLjava/lang/Object;)Ljava/lang/Object;", "D0", "z0", "(Ljava/lang/Object;LZ7/j;I)Z", "G", "()V", "b", "A0", "(LZ7/j;IJ)Z", "B0", "nAttempts", "S", "(J)V", "U", "f0", "e0", "d0", "sendersCur", "D", "(J)LZ7/j;", "C", "A", "()LZ7/j;", "lastSegment", "c0", "(LZ7/j;)J", "r0", "(LZ7/j;)V", "sendersCounter", "z", "(LZ7/j;J)V", "s0", "(LX7/M0;)V", "t0", "receiver", "u0", "(LX7/M0;Z)V", "sendersAndCloseStatusCur", "isClosedForReceive", "W", "(JZ)Z", "globalIndex", "V", "id", "startFrom", "J", "(JLZ7/j;)LZ7/j;", "I", "currentBufferEndCounter", "H", "(JLZ7/j;J)LZ7/j;", "g0", "(JLZ7/j;)V", "value", "H0", "G0", DateTokenConverter.CONVERTER_KEY, "l", "(Ljava/lang/Object;)Ljava/lang/Object;", "m0", "l0", "g", "(Lr6/d;)Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "globalCellIndex", "F", "I0", "LZ7/f;", "iterator", "()LZ7/f;", "h0", "", "cause", "e", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/concurrent/CancellationException;)V", "y", "cancel", "B", "(Ljava/lang/Throwable;Z)Z", "handler", "k", "(Lkotlin/jvm/functions/Function1;)V", "R", "()Z", "", "toString", "()Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/Function3;", "Lf8/b;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "j", "LB6/o;", "getOnUndeliveredElementReceiveCancellationConstructor$annotations", "onUndeliveredElementReceiveCancellationConstructor", "K", "()J", "bufferEndCounter", "b0", "isRendezvousOrUnlimited", "M", "()Ljava/lang/Throwable;", "receiveException", "Z", "isClosedForSend0", "Y", "isClosedForReceive0", "Q", "O", "receiversCounter", "L", "closeCause", "P", "sendException", "a0", "isConflatedDropOldest", "n", "isClosedForSend$annotations", "isClosedForSend", "X", "isClosedForReceive$annotations", "Lkotlinx/atomicfu/AtomicRef;", "_closeCause", "Lkotlinx/atomicfu/AtomicLong;", "bufferEnd", "bufferEndSegment", "closeHandler", "completedExpandBuffersAndPauseFlag", "receiveSegment", "receivers", "sendSegment", "sendersAndCloseStatus", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public class BufferedChannel<E> implements Channel<E> {

    /* JADX INFO: renamed from: k */
    public static final AtomicLongFieldUpdater f6860k = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus");

    /* JADX INFO: renamed from: l */
    public static final AtomicLongFieldUpdater f6861l = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers");

    /* JADX INFO: renamed from: m */
    public static final AtomicLongFieldUpdater f6862m = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd");

    /* JADX INFO: renamed from: n */
    public static final AtomicLongFieldUpdater f6863n = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag");

    /* JADX INFO: renamed from: o */
    public static final AtomicReferenceFieldUpdater f6864o = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment");

    /* JADX INFO: renamed from: p */
    public static final AtomicReferenceFieldUpdater f6865p = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment");

    /* JADX INFO: renamed from: q */
    public static final AtomicReferenceFieldUpdater f6866q = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment");

    /* JADX INFO: renamed from: r */
    public static final AtomicReferenceFieldUpdater f6867r = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause");

    /* JADX INFO: renamed from: s */
    public static final AtomicReferenceFieldUpdater f6868s = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler");
    private volatile Object _closeCause;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Function1<E, Unit> onUndeliveredElement;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final InterfaceC0121o<Select2<?>, Object, Object, Function1<Throwable, Unit>> onUndeliveredElementReceiveCancellationConstructor;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    /* JADX INFO: renamed from: Z7.b$a */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u00020\u0005H\u0096Bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0015R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, m19802d2 = {"LZ7/b$a;", "LZ7/f;", "LX7/M0;", "<init>", "(LZ7/b;)V", "", "a", "(Lr6/d;)Ljava/lang/Object;", "Lc8/C;", "segment", "", "index", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Lc8/C;I)V", "next", "()Ljava/lang/Object;", "element", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;)Z", "j", "()V", "g", "()Z", "LZ7/j;", "", "r", "f", "(LZ7/j;IJLr6/d;)Ljava/lang/Object;", "h", "", "e", "Ljava/lang/Object;", "receiveResult", "LX7/m;", "LX7/m;", "continuation", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public final class a implements Channel2<E>, Waiter2 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public Object receiveResult = BufferedChannel2.f6906p;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public CancellableContinuationImpl5<? super Boolean> continuation;

        public a() {
        }

        @Override // p233Z7.Channel2
        /* JADX INFO: renamed from: a */
        public Object mo8575a(Continuation<? super Boolean> continuation) {
            BufferedChannel3<E> bufferedChannel3;
            BufferedChannel<E> bufferedChannel = BufferedChannel.this;
            BufferedChannel3<E> bufferedChannel4 = (BufferedChannel3) BufferedChannel.f6865p.get(bufferedChannel);
            while (!bufferedChannel.m8534X()) {
                long andIncrement = BufferedChannel.f6861l.getAndIncrement(bufferedChannel);
                int i9 = BufferedChannel2.f6892b;
                long j9 = andIncrement / ((long) i9);
                int i10 = (int) (andIncrement % ((long) i9));
                if (bufferedChannel4.id != j9) {
                    BufferedChannel3<E> bufferedChannel3M8520I = bufferedChannel.m8520I(j9, bufferedChannel4);
                    if (bufferedChannel3M8520I == null) {
                        continue;
                    } else {
                        bufferedChannel3 = bufferedChannel3M8520I;
                    }
                } else {
                    bufferedChannel3 = bufferedChannel4;
                }
                Object objM8509C0 = bufferedChannel.m8509C0(bufferedChannel3, i10, andIncrement, null);
                if (objM8509C0 == BufferedChannel2.f6903m) {
                    throw new IllegalStateException("unreachable".toString());
                }
                if (objM8509C0 != BufferedChannel2.f6905o) {
                    if (objM8509C0 == BufferedChannel2.f6904n) {
                        return m8576f(bufferedChannel3, i10, andIncrement, continuation);
                    }
                    bufferedChannel3.m10364b();
                    this.receiveResult = objM8509C0;
                    return boxing.m24782a(true);
                }
                if (andIncrement < bufferedChannel.m8528Q()) {
                    bufferedChannel3.m10364b();
                }
                bufferedChannel4 = bufferedChannel3;
            }
            return boxing.m24782a(m8577g());
        }

        @Override // p215X7.Waiter2
        /* JADX INFO: renamed from: d */
        public void mo7858d(ConcurrentLinkedList<?> segment, int index) {
            CancellableContinuationImpl5<? super Boolean> cancellableContinuationImpl5 = this.continuation;
            if (cancellableContinuationImpl5 != null) {
                cancellableContinuationImpl5.mo7858d(segment, index);
            }
        }

        /* JADX INFO: renamed from: f */
        public final Object m8576f(BufferedChannel3<E> bufferedChannel3, int i9, long j9, Continuation<? super Boolean> continuation) {
            Boolean boolM24782a;
            BufferedChannel<E> bufferedChannel = BufferedChannel.this;
            CancellableContinuationImpl5 cancellableContinuationImpl5M7998b = CancellableContinuation3.m7998b(IntrinsicsJvm.m23915c(continuation));
            try {
                this.continuation = cancellableContinuationImpl5M7998b;
                Object objM8509C0 = bufferedChannel.m8509C0(bufferedChannel3, i9, j9, this);
                if (objM8509C0 != BufferedChannel2.f6903m) {
                    Function1<Throwable, Unit> function1M10441a = null;
                    if (objM8509C0 == BufferedChannel2.f6905o) {
                        if (j9 < bufferedChannel.m8528Q()) {
                            bufferedChannel3.m10364b();
                        }
                        BufferedChannel3 bufferedChannel4 = (BufferedChannel3) BufferedChannel.f6865p.get(bufferedChannel);
                        while (true) {
                            if (bufferedChannel.m8534X()) {
                                m8578h();
                                break;
                            }
                            long andIncrement = BufferedChannel.f6861l.getAndIncrement(bufferedChannel);
                            int i10 = BufferedChannel2.f6892b;
                            long j10 = andIncrement / ((long) i10);
                            int i11 = (int) (andIncrement % ((long) i10));
                            if (bufferedChannel4.id != j10) {
                                BufferedChannel3 bufferedChannel3M8520I = bufferedChannel.m8520I(j10, bufferedChannel4);
                                if (bufferedChannel3M8520I != null) {
                                    bufferedChannel4 = bufferedChannel3M8520I;
                                }
                            }
                            Object objM8509C1 = bufferedChannel.m8509C0(bufferedChannel4, i11, andIncrement, this);
                            if (objM8509C1 == BufferedChannel2.f6903m) {
                                bufferedChannel.m8558n0(this, bufferedChannel4, i11);
                                break;
                            }
                            if (objM8509C1 == BufferedChannel2.f6905o) {
                                if (andIncrement < bufferedChannel.m8528Q()) {
                                    bufferedChannel4.m10364b();
                                }
                            } else {
                                if (objM8509C1 == BufferedChannel2.f6904n) {
                                    throw new IllegalStateException("unexpected".toString());
                                }
                                bufferedChannel4.m10364b();
                                this.receiveResult = objM8509C1;
                                this.continuation = null;
                                boolM24782a = boxing.m24782a(true);
                                Function1<E, Unit> function1 = bufferedChannel.onUndeliveredElement;
                                if (function1 != null) {
                                    function1M10441a = OnUndeliveredElement2.m10441a(function1, objM8509C1, cancellableContinuationImpl5M7998b.getContext());
                                }
                            }
                        }
                    } else {
                        bufferedChannel3.m10364b();
                        this.receiveResult = objM8509C0;
                        this.continuation = null;
                        boolM24782a = boxing.m24782a(true);
                        Function1<E, Unit> function2 = bufferedChannel.onUndeliveredElement;
                        if (function2 != null) {
                            function1M10441a = OnUndeliveredElement2.m10441a(function2, objM8509C0, cancellableContinuationImpl5M7998b.getContext());
                        }
                    }
                    cancellableContinuationImpl5M7998b.mo7952h(boolM24782a, function1M10441a);
                    break;
                }
                bufferedChannel.m8558n0(this, bufferedChannel3, i9);
                Object objM7981w = cancellableContinuationImpl5M7998b.m7981w();
                if (objM7981w == Intrinsics3.m23916d()) {
                    DebugProbes2.m24795c(continuation);
                }
                return objM7981w;
            } catch (Throwable th) {
                cancellableContinuationImpl5M7998b.m7964I();
                throw th;
            }
        }

        /* JADX INFO: renamed from: g */
        public final boolean m8577g() throws Throwable {
            this.receiveResult = BufferedChannel2.m8611z();
            Throwable thM8524L = BufferedChannel.this.m8524L();
            if (thM8524L == null) {
                return false;
            }
            throw StackTraceRecovery.m10317a(thM8524L);
        }

        /* JADX INFO: renamed from: h */
        public final void m8578h() {
            CancellableContinuationImpl5<? super Boolean> cancellableContinuationImpl5 = this.continuation;
            Intrinsics.m19856c(cancellableContinuationImpl5);
            this.continuation = null;
            this.receiveResult = BufferedChannel2.m8611z();
            Throwable thM8524L = BufferedChannel.this.m8524L();
            if (thM8524L == null) {
                Result2.Companion companion = Result2.INSTANCE;
                cancellableContinuationImpl5.resumeWith(Result2.m21612a(Boolean.FALSE));
            } else {
                Result2.Companion companion2 = Result2.INSTANCE;
                cancellableContinuationImpl5.resumeWith(Result2.m21612a(Result3.m21616a(thM8524L)));
            }
        }

        /* JADX INFO: renamed from: i */
        public final boolean m8579i(E element) {
            CancellableContinuationImpl5<? super Boolean> cancellableContinuationImpl5 = this.continuation;
            Intrinsics.m19856c(cancellableContinuationImpl5);
            this.continuation = null;
            this.receiveResult = element;
            Boolean bool = Boolean.TRUE;
            Function1<E, Unit> function1 = BufferedChannel.this.onUndeliveredElement;
            return BufferedChannel2.m8584B(cancellableContinuationImpl5, bool, function1 != null ? OnUndeliveredElement2.m10441a(function1, element, cancellableContinuationImpl5.getContext()) : null);
        }

        /* JADX INFO: renamed from: j */
        public final void m8580j() {
            CancellableContinuationImpl5<? super Boolean> cancellableContinuationImpl5 = this.continuation;
            Intrinsics.m19856c(cancellableContinuationImpl5);
            this.continuation = null;
            this.receiveResult = BufferedChannel2.m8611z();
            Throwable thM8524L = BufferedChannel.this.m8524L();
            if (thM8524L == null) {
                Result2.Companion companion = Result2.INSTANCE;
                cancellableContinuationImpl5.resumeWith(Result2.m21612a(Boolean.FALSE));
            } else {
                Result2.Companion companion2 = Result2.INSTANCE;
                cancellableContinuationImpl5.resumeWith(Result2.m21612a(Result3.m21616a(thM8524L)));
            }
        }

        @Override // p233Z7.Channel2
        public E next() throws Throwable {
            E e9 = (E) this.receiveResult;
            if (e9 == BufferedChannel2.f6906p) {
                throw new IllegalStateException("`hasNext()` has not been invoked".toString());
            }
            this.receiveResult = BufferedChannel2.f6906p;
            if (e9 != BufferedChannel2.m8611z()) {
                return e9;
            }
            throw StackTraceRecovery.m10317a(BufferedChannel.this.m8525M());
        }
    }

    /* JADX INFO: renamed from: Z7.b$b */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001J$\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m19802d2 = {"LZ7/b$b;", "LX7/M0;", "Lc8/C;", "segment", "", "index", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Lc8/C;I)V", "LX7/l;", "", "e", "LX7/l;", "a", "()LX7/l;", "cont", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class b implements Waiter2 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final CancellableContinuation2<Boolean> cont;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CancellableContinuationImpl5<Boolean> f6876i;

        /* JADX INFO: renamed from: a */
        public final CancellableContinuation2<Boolean> m8581a() {
            return this.cont;
        }

        @Override // p215X7.Waiter2
        /* JADX INFO: renamed from: d */
        public void mo7858d(ConcurrentLinkedList<?> segment, int index) {
            this.f6876i.mo7858d(segment, index);
        }
    }

    /* JADX INFO: renamed from: Z7.b$c */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\"\u0004\b\u0000\u0010\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\t\u0010\n"}, m19802d2 = {"E", "Lf8/b;", "select", "", "<anonymous parameter 1>", "element", "Lkotlin/Function1;", "", "Lm6/E;", "a", "(Lf8/b;Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class c extends Lambda implements InterfaceC0121o<Select2<?>, Object, Object, Function1<? super Throwable, ? extends Unit>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ BufferedChannel<E> f6877e;

        /* JADX INFO: renamed from: Z7.b$c$a */
        /* JADX INFO: compiled from: BufferedChannel.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"E", "", "it", "Lm6/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class a extends Lambda implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Object f6878e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ BufferedChannel<E> f6879i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Select2<?> f6880j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Object obj, BufferedChannel<E> bufferedChannel, Select2<?> select2) {
                super(1);
                this.f6878e = obj;
                this.f6879i = bufferedChannel;
                this.f6880j = select2;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                if (this.f6878e != BufferedChannel2.m8611z()) {
                    OnUndeliveredElement2.m10442b(this.f6879i.onUndeliveredElement, this.f6878e, this.f6880j.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(BufferedChannel<E> bufferedChannel) {
            super(3);
            this.f6877e = bufferedChannel;
        }

        @Override // p016B6.InterfaceC0121o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Function1<Throwable, Unit> invoke(Select2<?> select2, Object obj, Object obj2) {
            return new a(obj2, this.f6877e, select2);
        }
    }

    /* JADX INFO: renamed from: Z7.b$d */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    @DebugMetadata(m24784c = "kotlinx.coroutines.channels.BufferedChannel", m24785f = "BufferedChannel.kt", m24786l = {739}, m24787m = "receiveCatching-JP2dKIU$suspendImpl")
    public static final class d<E> extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f6881e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BufferedChannel<E> f6882i;

        /* JADX INFO: renamed from: j */
        public int f6883j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(BufferedChannel<E> bufferedChannel, Continuation<? super d> continuation) {
            super(continuation);
            this.f6882i = bufferedChannel;
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f6881e = obj;
            this.f6883j |= Integer.MIN_VALUE;
            Object objM8495p0 = BufferedChannel.m8495p0(this.f6882i, this);
            return objM8495p0 == Intrinsics3.m23916d() ? objM8495p0 : Channel4.m8619b(objM8495p0);
        }
    }

    /* JADX INFO: renamed from: Z7.b$e */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    @DebugMetadata(m24784c = "kotlinx.coroutines.channels.BufferedChannel", m24785f = "BufferedChannel.kt", m24786l = {3056}, m24787m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk")
    public static final class e extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f6884e;

        /* JADX INFO: renamed from: i */
        public Object f6885i;

        /* JADX INFO: renamed from: j */
        public int f6886j;

        /* JADX INFO: renamed from: k */
        public long f6887k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f6888l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BufferedChannel<E> f6889m;

        /* JADX INFO: renamed from: n */
        public int f6890n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(BufferedChannel<E> bufferedChannel, Continuation<? super e> continuation) {
            super(continuation);
            this.f6889m = bufferedChannel;
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f6888l = obj;
            this.f6890n |= Integer.MIN_VALUE;
            Object objM8560q0 = this.f6889m.m8560q0(null, 0, 0L, this);
            return objM8560q0 == Intrinsics3.m23916d() ? objM8560q0 : Channel4.m8619b(objM8560q0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BufferedChannel(int i9, Function1<? super E, Unit> function1) {
        this.capacity = i9;
        this.onUndeliveredElement = function1;
        if (i9 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i9 + ", should be >=0").toString());
        }
        this.bufferEnd = BufferedChannel2.m8583A(i9);
        this.completedExpandBuffersAndPauseFlag = m8523K();
        BufferedChannel3 bufferedChannel3 = new BufferedChannel3(0L, null, this, 3);
        this.sendSegment = bufferedChannel3;
        this.receiveSegment = bufferedChannel3;
        if (m8539b0()) {
            bufferedChannel3 = BufferedChannel2.f6891a;
            Intrinsics.m19857d(bufferedChannel3, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = bufferedChannel3;
        this.onUndeliveredElementReceiveCancellationConstructor = function1 != 0 ? new c(this) : null;
        this._closeCause = BufferedChannel2.f6909s;
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ void m8486T(BufferedChannel bufferedChannel, long j9, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i9 & 1) != 0) {
            j9 = 1;
        }
        bufferedChannel.m8530S(j9);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p0 */
    public static /* synthetic */ <E> Object m8495p0(BufferedChannel<E> bufferedChannel, Continuation<? super Channel4<? extends E>> continuation) throws Throwable {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i9 = dVar.f6883j;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                dVar.f6883j = i9 - Integer.MIN_VALUE;
            } else {
                dVar = new d(bufferedChannel, continuation);
            }
        } else {
            dVar = new d(bufferedChannel, continuation);
        }
        d dVar2 = dVar;
        Object obj = dVar2.f6881e;
        Object objM23916d = Intrinsics3.m23916d();
        int i10 = dVar2.f6883j;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Result3.m21617b(obj);
            return ((Channel4) obj).getHolder();
        }
        Result3.m21617b(obj);
        BufferedChannel3<E> bufferedChannel3 = (BufferedChannel3) f6865p.get(bufferedChannel);
        while (!bufferedChannel.m8534X()) {
            long andIncrement = f6861l.getAndIncrement(bufferedChannel);
            int i11 = BufferedChannel2.f6892b;
            long j9 = andIncrement / ((long) i11);
            int i12 = (int) (andIncrement % ((long) i11));
            if (bufferedChannel3.id != j9) {
                BufferedChannel3<E> bufferedChannel3M8520I = bufferedChannel.m8520I(j9, bufferedChannel3);
                if (bufferedChannel3M8520I == null) {
                    continue;
                } else {
                    bufferedChannel3 = bufferedChannel3M8520I;
                }
            }
            Object objM8509C0 = bufferedChannel.m8509C0(bufferedChannel3, i12, andIncrement, null);
            if (objM8509C0 == BufferedChannel2.f6903m) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (objM8509C0 != BufferedChannel2.f6905o) {
                if (objM8509C0 != BufferedChannel2.f6904n) {
                    bufferedChannel3.m10364b();
                    return Channel4.INSTANCE.m8631c(objM8509C0);
                }
                dVar2.f6883j = 1;
                Object objM8560q0 = bufferedChannel.m8560q0(bufferedChannel3, i12, andIncrement, dVar2);
                return objM8560q0 == objM23916d ? objM23916d : objM8560q0;
            }
            if (andIncrement < bufferedChannel.m8528Q()) {
                bufferedChannel3.m10364b();
            }
        }
        return Channel4.INSTANCE.m8629a(bufferedChannel.m8524L());
    }

    /* JADX INFO: renamed from: v0 */
    public static /* synthetic */ <E> Object m8502v0(BufferedChannel<E> bufferedChannel, E e9, Continuation<? super Unit> continuation) {
        BufferedChannel3<E> bufferedChannel3 = (BufferedChannel3) f6864o.get(bufferedChannel);
        while (true) {
            long andIncrement = f6860k.getAndIncrement(bufferedChannel);
            long j9 = 1152921504606846975L & andIncrement;
            boolean zM8536Z = bufferedChannel.m8536Z(andIncrement);
            int i9 = BufferedChannel2.f6892b;
            long j10 = j9 / ((long) i9);
            int i10 = (int) (j9 % ((long) i9));
            if (bufferedChannel3.id != j10) {
                BufferedChannel3<E> bufferedChannel3M8522J = bufferedChannel.m8522J(j10, bufferedChannel3);
                if (bufferedChannel3M8522J != null) {
                    bufferedChannel3 = bufferedChannel3M8522J;
                } else if (zM8536Z) {
                    Object objM8551j0 = bufferedChannel.m8551j0(e9, continuation);
                    if (objM8551j0 != Intrinsics3.m23916d()) {
                        break;
                    }
                    return objM8551j0;
                }
            }
            int iM8513E0 = bufferedChannel.m8513E0(bufferedChannel3, i10, e9, j9, null, zM8536Z);
            if (iM8513E0 == 0) {
                bufferedChannel3.m10364b();
                break;
            }
            if (iM8513E0 != 1) {
                if (iM8513E0 == 2) {
                    if (!zM8536Z) {
                        break;
                    }
                    bufferedChannel3.m10312p();
                    Object objM8551j1 = bufferedChannel.m8551j0(e9, continuation);
                    if (objM8551j1 != Intrinsics3.m23916d()) {
                        break;
                    }
                    return objM8551j1;
                }
                if (iM8513E0 == 3) {
                    Object objM8565w0 = bufferedChannel.m8565w0(bufferedChannel3, i10, e9, j9, continuation);
                    if (objM8565w0 != Intrinsics3.m23916d()) {
                        break;
                    }
                    return objM8565w0;
                }
                if (iM8513E0 == 4) {
                    if (j9 < bufferedChannel.m8526O()) {
                        bufferedChannel3.m10364b();
                    }
                    Object objM8551j2 = bufferedChannel.m8551j0(e9, continuation);
                    if (objM8551j2 != Intrinsics3.m23916d()) {
                        break;
                    }
                    return objM8551j2;
                }
                if (iM8513E0 == 5) {
                    bufferedChannel3.m10364b();
                }
            } else {
                break;
            }
        }
        return Unit.f18551a;
    }

    /* JADX INFO: renamed from: A */
    public final BufferedChannel3<E> m8504A() {
        Object obj = f6866q.get(this);
        BufferedChannel3 bufferedChannel3 = (BufferedChannel3) f6864o.get(this);
        if (bufferedChannel3.id > ((BufferedChannel3) obj).id) {
            obj = bufferedChannel3;
        }
        BufferedChannel3 bufferedChannel4 = (BufferedChannel3) f6865p.get(this);
        if (bufferedChannel4.id > ((BufferedChannel3) obj).id) {
            obj = bufferedChannel4;
        }
        return (BufferedChannel3) ConcurrentLinkedList3.m10361b((ConcurrentLinkedList4) obj);
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m8505A0(BufferedChannel3<E> segment, int index, long b9) {
        Object objM8642w = segment.m8642w(index);
        if (!(objM8642w instanceof Waiter2) || b9 < f6861l.get(this) || !segment.m8637r(index, objM8642w, BufferedChannel2.f6897g)) {
            return m8507B0(segment, index, b9);
        }
        if (m8571z0(objM8642w, segment, index)) {
            segment.m8633A(index, BufferedChannel2.f6894d);
            return true;
        }
        segment.m8633A(index, BufferedChannel2.f6900j);
        segment.m8643x(index, false);
        return false;
    }

    /* JADX INFO: renamed from: B */
    public boolean m8506B(Throwable cause, boolean cancel) {
        if (cancel) {
            m8542d0();
        }
        boolean zM9216a = C2335a.m9216a(f6867r, this, BufferedChannel2.f6909s, cause);
        if (cancel) {
            m8544e0();
        } else {
            m8545f0();
        }
        m8512E();
        m8548h0();
        if (zM9216a) {
            m8531U();
        }
        return zM9216a;
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m8507B0(BufferedChannel3<E> segment, int index, long b9) {
        while (true) {
            Object objM8642w = segment.m8642w(index);
            if (objM8642w instanceof Waiter2) {
                if (b9 < f6861l.get(this)) {
                    if (segment.m8637r(index, objM8642w, new WaiterEB((Waiter2) objM8642w))) {
                        return true;
                    }
                } else if (segment.m8637r(index, objM8642w, BufferedChannel2.f6897g)) {
                    if (m8571z0(objM8642w, segment, index)) {
                        segment.m8633A(index, BufferedChannel2.f6894d);
                        return true;
                    }
                    segment.m8633A(index, BufferedChannel2.f6900j);
                    segment.m8643x(index, false);
                    return false;
                }
            } else {
                if (objM8642w == BufferedChannel2.f6900j) {
                    return false;
                }
                if (objM8642w == null) {
                    if (segment.m8637r(index, objM8642w, BufferedChannel2.f6895e)) {
                        return true;
                    }
                } else {
                    if (objM8642w == BufferedChannel2.f6894d || objM8642w == BufferedChannel2.f6898h || objM8642w == BufferedChannel2.f6899i || objM8642w == BufferedChannel2.f6901k || objM8642w == BufferedChannel2.m8611z()) {
                        return true;
                    }
                    if (objM8642w != BufferedChannel2.f6896f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objM8642w).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m8508C(long sendersCur) {
        m8561r0(m8510D(sendersCur));
    }

    /* JADX INFO: renamed from: C0 */
    public final Object m8509C0(BufferedChannel3<E> segment, int index, long r9, Object waiter) {
        Object objM8642w = segment.m8642w(index);
        if (objM8642w == null) {
            if (r9 >= (f6860k.get(this) & 1152921504606846975L)) {
                if (waiter == null) {
                    return BufferedChannel2.f6904n;
                }
                if (segment.m8637r(index, objM8642w, waiter)) {
                    m8516G();
                    return BufferedChannel2.f6903m;
                }
            }
        } else if (objM8642w == BufferedChannel2.f6894d && segment.m8637r(index, objM8642w, BufferedChannel2.f6899i)) {
            m8516G();
            return segment.m8644y(index);
        }
        return m8511D0(segment, index, r9, waiter);
    }

    /* JADX INFO: renamed from: D */
    public final BufferedChannel3<E> m8510D(long sendersCur) {
        BufferedChannel3<E> bufferedChannel3M8504A = m8504A();
        if (mo8538a0()) {
            long jM8540c0 = m8540c0(bufferedChannel3M8504A);
            if (jM8540c0 != -1) {
                m8514F(jM8540c0);
            }
        }
        m8570z(bufferedChannel3M8504A, sendersCur);
        return bufferedChannel3M8504A;
    }

    /* JADX INFO: renamed from: D0 */
    public final Object m8511D0(BufferedChannel3<E> segment, int index, long r9, Object waiter) {
        while (true) {
            Object objM8642w = segment.m8642w(index);
            if (objM8642w == null || objM8642w == BufferedChannel2.f6895e) {
                if (r9 < (f6860k.get(this) & 1152921504606846975L)) {
                    if (segment.m8637r(index, objM8642w, BufferedChannel2.f6898h)) {
                        m8516G();
                        return BufferedChannel2.f6905o;
                    }
                } else {
                    if (waiter == null) {
                        return BufferedChannel2.f6904n;
                    }
                    if (segment.m8637r(index, objM8642w, waiter)) {
                        m8516G();
                        return BufferedChannel2.f6903m;
                    }
                }
            } else {
                if (objM8642w != BufferedChannel2.f6894d) {
                    if (objM8642w != BufferedChannel2.f6900j && objM8642w != BufferedChannel2.f6898h) {
                        if (objM8642w == BufferedChannel2.m8611z()) {
                            m8516G();
                            return BufferedChannel2.f6905o;
                        }
                        if (objM8642w != BufferedChannel2.f6897g && segment.m8637r(index, objM8642w, BufferedChannel2.f6896f)) {
                            boolean z9 = objM8642w instanceof WaiterEB;
                            if (z9) {
                                objM8642w = ((WaiterEB) objM8642w).waiter;
                            }
                            if (m8571z0(objM8642w, segment, index)) {
                                segment.m8633A(index, BufferedChannel2.f6899i);
                                m8516G();
                                return segment.m8644y(index);
                            }
                            segment.m8633A(index, BufferedChannel2.f6900j);
                            segment.m8643x(index, false);
                            if (z9) {
                                m8516G();
                            }
                            return BufferedChannel2.f6905o;
                        }
                    }
                    return BufferedChannel2.f6905o;
                }
                if (segment.m8637r(index, objM8642w, BufferedChannel2.f6899i)) {
                    m8516G();
                    return segment.m8644y(index);
                }
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m8512E() {
        mo8557n();
    }

    /* JADX INFO: renamed from: E0 */
    public final int m8513E0(BufferedChannel3<E> segment, int index, E element, long s9, Object waiter, boolean closed) {
        segment.m8634B(index, element);
        if (closed) {
            return m8515F0(segment, index, element, s9, waiter, closed);
        }
        Object objM8642w = segment.m8642w(index);
        if (objM8642w == null) {
            if (m8566x(s9)) {
                if (segment.m8637r(index, null, BufferedChannel2.f6894d)) {
                    return 1;
                }
            } else {
                if (waiter == null) {
                    return 3;
                }
                if (segment.m8637r(index, null, waiter)) {
                    return 2;
                }
            }
        } else if (objM8642w instanceof Waiter2) {
            segment.m8638s(index);
            if (m8569y0(objM8642w, element)) {
                segment.m8633A(index, BufferedChannel2.f6899i);
                m8555l0();
                return 0;
            }
            if (segment.m8639t(index, BufferedChannel2.f6901k) != BufferedChannel2.f6901k) {
                segment.m8643x(index, true);
            }
            return 5;
        }
        return m8515F0(segment, index, element, s9, waiter, closed);
    }

    /* JADX INFO: renamed from: F */
    public final void m8514F(long globalCellIndex) {
        OnUndeliveredElement onUndeliveredElementM10444d;
        BufferedChannel3<E> bufferedChannel3 = (BufferedChannel3) f6865p.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6861l;
            long j9 = atomicLongFieldUpdater.get(this);
            if (globalCellIndex < Math.max(((long) this.capacity) + j9, m8523K())) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j9, j9 + 1)) {
                int i9 = BufferedChannel2.f6892b;
                long j10 = j9 / ((long) i9);
                int i10 = (int) (j9 % ((long) i9));
                if (bufferedChannel3.id != j10) {
                    BufferedChannel3<E> bufferedChannel3M8520I = m8520I(j10, bufferedChannel3);
                    if (bufferedChannel3M8520I == null) {
                        continue;
                    } else {
                        bufferedChannel3 = bufferedChannel3M8520I;
                    }
                }
                Object objM8509C0 = m8509C0(bufferedChannel3, i10, j9, null);
                if (objM8509C0 != BufferedChannel2.f6905o) {
                    bufferedChannel3.m10364b();
                    Function1<E, Unit> function1 = this.onUndeliveredElement;
                    if (function1 != null && (onUndeliveredElementM10444d = OnUndeliveredElement2.m10444d(function1, objM8509C0, null, 2, null)) != null) {
                        throw onUndeliveredElementM10444d;
                    }
                } else if (j9 < m8528Q()) {
                    bufferedChannel3.m10364b();
                }
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final int m8515F0(BufferedChannel3<E> segment, int index, E element, long s9, Object waiter, boolean closed) {
        while (true) {
            Object objM8642w = segment.m8642w(index);
            if (objM8642w == null) {
                if (!m8566x(s9) || closed) {
                    if (closed) {
                        if (segment.m8637r(index, null, BufferedChannel2.f6900j)) {
                            segment.m8643x(index, false);
                            return 4;
                        }
                    } else {
                        if (waiter == null) {
                            return 3;
                        }
                        if (segment.m8637r(index, null, waiter)) {
                            return 2;
                        }
                    }
                } else if (segment.m8637r(index, null, BufferedChannel2.f6894d)) {
                    return 1;
                }
            } else {
                if (objM8642w != BufferedChannel2.f6895e) {
                    if (objM8642w == BufferedChannel2.f6901k) {
                        segment.m8638s(index);
                        return 5;
                    }
                    if (objM8642w == BufferedChannel2.f6898h) {
                        segment.m8638s(index);
                        return 5;
                    }
                    if (objM8642w == BufferedChannel2.m8611z()) {
                        segment.m8638s(index);
                        m8512E();
                        return 4;
                    }
                    segment.m8638s(index);
                    if (objM8642w instanceof WaiterEB) {
                        objM8642w = ((WaiterEB) objM8642w).waiter;
                    }
                    if (m8569y0(objM8642w, element)) {
                        segment.m8633A(index, BufferedChannel2.f6899i);
                        m8555l0();
                        return 0;
                    }
                    if (segment.m8639t(index, BufferedChannel2.f6901k) != BufferedChannel2.f6901k) {
                        segment.m8643x(index, true);
                    }
                    return 5;
                }
                if (segment.m8637r(index, objM8642w, BufferedChannel2.f6894d)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m8516G() {
        if (m8539b0()) {
            return;
        }
        BufferedChannel3<E> bufferedChannel3 = (BufferedChannel3) f6866q.get(this);
        while (true) {
            long andIncrement = f6862m.getAndIncrement(this);
            int i9 = BufferedChannel2.f6892b;
            long j9 = andIncrement / ((long) i9);
            if (m8528Q() <= andIncrement) {
                if (bufferedChannel3.id < j9 && bufferedChannel3.m10367e() != 0) {
                    m8547g0(j9, bufferedChannel3);
                }
                m8486T(this, 0L, 1, null);
                return;
            }
            if (bufferedChannel3.id != j9) {
                BufferedChannel3<E> bufferedChannel3M8518H = m8518H(j9, bufferedChannel3, andIncrement);
                if (bufferedChannel3M8518H == null) {
                    continue;
                } else {
                    bufferedChannel3 = bufferedChannel3M8518H;
                }
            }
            if (m8505A0(bufferedChannel3, (int) (andIncrement % ((long) i9)), andIncrement)) {
                m8486T(this, 0L, 1, null);
                return;
            }
            m8486T(this, 0L, 1, null);
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m8517G0(long value) {
        long j9;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6861l;
        do {
            j9 = atomicLongFieldUpdater.get(this);
            if (j9 >= value) {
                return;
            }
        } while (!f6861l.compareAndSet(this, j9, value));
    }

    /* JADX INFO: renamed from: H */
    public final BufferedChannel3<E> m8518H(long id, BufferedChannel3<E> startFrom, long currentBufferEndCounter) {
        Object objM10362c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6866q;
        Function2 function2 = (Function2) BufferedChannel2.m8610y();
        loop0: while (true) {
            objM10362c = ConcurrentLinkedList3.m10362c(startFrom, id, function2);
            if (!ConcurrentLinkedList2.m10316c(objM10362c)) {
                ConcurrentLinkedList concurrentLinkedListM10315b = ConcurrentLinkedList2.m10315b(objM10362c);
                while (true) {
                    ConcurrentLinkedList concurrentLinkedList = (ConcurrentLinkedList) atomicReferenceFieldUpdater.get(this);
                    if (concurrentLinkedList.id >= concurrentLinkedListM10315b.id) {
                        break loop0;
                    }
                    if (!concurrentLinkedListM10315b.m10313q()) {
                        break;
                    }
                    if (C2335a.m9216a(atomicReferenceFieldUpdater, this, concurrentLinkedList, concurrentLinkedListM10315b)) {
                        if (!concurrentLinkedList.m10311m()) {
                            break loop0;
                        }
                        concurrentLinkedList.m10372k();
                        break loop0;
                    }
                    if (concurrentLinkedListM10315b.m10311m()) {
                        concurrentLinkedListM10315b.m10372k();
                    }
                }
            } else {
                break;
            }
        }
        if (ConcurrentLinkedList2.m10316c(objM10362c)) {
            m8512E();
            m8547g0(id, startFrom);
            m8486T(this, 0L, 1, null);
            return null;
        }
        BufferedChannel3<E> bufferedChannel3 = (BufferedChannel3) ConcurrentLinkedList2.m10315b(objM10362c);
        long j9 = bufferedChannel3.id;
        if (j9 <= id) {
            return bufferedChannel3;
        }
        int i9 = BufferedChannel2.f6892b;
        if (f6862m.compareAndSet(this, currentBufferEndCounter + 1, ((long) i9) * j9)) {
            m8530S((bufferedChannel3.id * ((long) i9)) - currentBufferEndCounter);
            return null;
        }
        m8486T(this, 0L, 1, null);
        return null;
    }

    /* JADX INFO: renamed from: H0 */
    public final void m8519H0(long value) {
        long j9;
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6860k;
        do {
            j9 = atomicLongFieldUpdater.get(this);
            j10 = 1152921504606846975L & j9;
            if (j10 >= value) {
                return;
            }
        } while (!f6860k.compareAndSet(this, j9, BufferedChannel2.m8608w(j10, (int) (j9 >> 60))));
    }

    /* JADX INFO: renamed from: I */
    public final BufferedChannel3<E> m8520I(long id, BufferedChannel3<E> startFrom) {
        Object objM10362c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6865p;
        Function2 function2 = (Function2) BufferedChannel2.m8610y();
        loop0: while (true) {
            objM10362c = ConcurrentLinkedList3.m10362c(startFrom, id, function2);
            if (!ConcurrentLinkedList2.m10316c(objM10362c)) {
                ConcurrentLinkedList concurrentLinkedListM10315b = ConcurrentLinkedList2.m10315b(objM10362c);
                while (true) {
                    ConcurrentLinkedList concurrentLinkedList = (ConcurrentLinkedList) atomicReferenceFieldUpdater.get(this);
                    if (concurrentLinkedList.id >= concurrentLinkedListM10315b.id) {
                        break loop0;
                    }
                    if (!concurrentLinkedListM10315b.m10313q()) {
                        break;
                    }
                    if (C2335a.m9216a(atomicReferenceFieldUpdater, this, concurrentLinkedList, concurrentLinkedListM10315b)) {
                        if (!concurrentLinkedList.m10311m()) {
                            break loop0;
                        }
                        concurrentLinkedList.m10372k();
                        break loop0;
                    }
                    if (concurrentLinkedListM10315b.m10311m()) {
                        concurrentLinkedListM10315b.m10372k();
                    }
                }
            } else {
                break;
            }
        }
        if (ConcurrentLinkedList2.m10316c(objM10362c)) {
            m8512E();
            if (startFrom.id * ((long) BufferedChannel2.f6892b) >= m8528Q()) {
                return null;
            }
            startFrom.m10364b();
            return null;
        }
        BufferedChannel3<E> bufferedChannel3 = (BufferedChannel3) ConcurrentLinkedList2.m10315b(objM10362c);
        if (!m8539b0() && id <= m8523K() / ((long) BufferedChannel2.f6892b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f6866q;
            while (true) {
                ConcurrentLinkedList concurrentLinkedList2 = (ConcurrentLinkedList) atomicReferenceFieldUpdater2.get(this);
                if (concurrentLinkedList2.id >= bufferedChannel3.id || !bufferedChannel3.m10313q()) {
                    break;
                }
                if (C2335a.m9216a(atomicReferenceFieldUpdater2, this, concurrentLinkedList2, bufferedChannel3)) {
                    if (!concurrentLinkedList2.m10311m()) {
                        break;
                    }
                    concurrentLinkedList2.m10372k();
                    break;
                }
                if (bufferedChannel3.m10311m()) {
                    bufferedChannel3.m10372k();
                }
            }
        }
        long j9 = bufferedChannel3.id;
        if (j9 <= id) {
            return bufferedChannel3;
        }
        int i9 = BufferedChannel2.f6892b;
        m8517G0(j9 * ((long) i9));
        if (bufferedChannel3.id * ((long) i9) >= m8528Q()) {
            return null;
        }
        bufferedChannel3.m10364b();
        return null;
    }

    /* JADX INFO: renamed from: I0 */
    public final void m8521I0(long globalIndex) {
        long j9;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j10;
        if (m8539b0()) {
            return;
        }
        while (m8523K() <= globalIndex) {
        }
        int i9 = BufferedChannel2.f6893c;
        for (int i10 = 0; i10 < i9; i10++) {
            long jM8523K = m8523K();
            if (jM8523K == (4611686018427387903L & f6863n.get(this)) && jM8523K == m8523K()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6863n;
        do {
            j9 = atomicLongFieldUpdater2.get(this);
        } while (!atomicLongFieldUpdater2.compareAndSet(this, j9, BufferedChannel2.m8607v(j9 & 4611686018427387903L, true)));
        while (true) {
            long jM8523K2 = m8523K();
            atomicLongFieldUpdater = f6863n;
            long j11 = atomicLongFieldUpdater.get(this);
            long j12 = j11 & 4611686018427387903L;
            boolean z9 = (4611686018427387904L & j11) != 0;
            if (jM8523K2 == j12 && jM8523K2 == m8523K()) {
                break;
            } else if (!z9) {
                atomicLongFieldUpdater.compareAndSet(this, j11, BufferedChannel2.m8607v(j12, true));
            }
        }
        do {
            j10 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, BufferedChannel2.m8607v(j10 & 4611686018427387903L, false)));
    }

    /* JADX INFO: renamed from: J */
    public final BufferedChannel3<E> m8522J(long id, BufferedChannel3<E> startFrom) {
        Object objM10362c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6864o;
        Function2 function2 = (Function2) BufferedChannel2.m8610y();
        loop0: while (true) {
            objM10362c = ConcurrentLinkedList3.m10362c(startFrom, id, function2);
            if (!ConcurrentLinkedList2.m10316c(objM10362c)) {
                ConcurrentLinkedList concurrentLinkedListM10315b = ConcurrentLinkedList2.m10315b(objM10362c);
                while (true) {
                    ConcurrentLinkedList concurrentLinkedList = (ConcurrentLinkedList) atomicReferenceFieldUpdater.get(this);
                    if (concurrentLinkedList.id >= concurrentLinkedListM10315b.id) {
                        break loop0;
                    }
                    if (!concurrentLinkedListM10315b.m10313q()) {
                        break;
                    }
                    if (C2335a.m9216a(atomicReferenceFieldUpdater, this, concurrentLinkedList, concurrentLinkedListM10315b)) {
                        if (!concurrentLinkedList.m10311m()) {
                            break loop0;
                        }
                        concurrentLinkedList.m10372k();
                        break loop0;
                    }
                    if (concurrentLinkedListM10315b.m10311m()) {
                        concurrentLinkedListM10315b.m10372k();
                    }
                }
            } else {
                break;
            }
        }
        if (ConcurrentLinkedList2.m10316c(objM10362c)) {
            m8512E();
            if (startFrom.id * ((long) BufferedChannel2.f6892b) >= m8526O()) {
                return null;
            }
            startFrom.m10364b();
            return null;
        }
        BufferedChannel3<E> bufferedChannel3 = (BufferedChannel3) ConcurrentLinkedList2.m10315b(objM10362c);
        long j9 = bufferedChannel3.id;
        if (j9 <= id) {
            return bufferedChannel3;
        }
        int i9 = BufferedChannel2.f6892b;
        m8519H0(j9 * ((long) i9));
        if (bufferedChannel3.id * ((long) i9) >= m8526O()) {
            return null;
        }
        bufferedChannel3.m10364b();
        return null;
    }

    /* JADX INFO: renamed from: K */
    public final long m8523K() {
        return f6862m.get(this);
    }

    /* JADX INFO: renamed from: L */
    public final Throwable m8524L() {
        return (Throwable) f6867r.get(this);
    }

    /* JADX INFO: renamed from: M */
    public final Throwable m8525M() {
        Throwable thM8524L = m8524L();
        return thM8524L == null ? new Channel5("Channel was closed") : thM8524L;
    }

    /* JADX INFO: renamed from: O */
    public final long m8526O() {
        return f6861l.get(this);
    }

    /* JADX INFO: renamed from: P */
    public final Throwable m8527P() {
        Throwable thM8524L = m8524L();
        return thM8524L == null ? new Channel6("Channel was closed") : thM8524L;
    }

    /* JADX INFO: renamed from: Q */
    public final long m8528Q() {
        return f6860k.get(this) & 1152921504606846975L;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m8529R() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6865p;
            BufferedChannel3<E> bufferedChannel3M8520I = (BufferedChannel3) atomicReferenceFieldUpdater.get(this);
            long jM8526O = m8526O();
            if (m8528Q() <= jM8526O) {
                return false;
            }
            int i9 = BufferedChannel2.f6892b;
            long j9 = jM8526O / ((long) i9);
            if (bufferedChannel3M8520I.id == j9 || (bufferedChannel3M8520I = m8520I(j9, bufferedChannel3M8520I)) != null) {
                bufferedChannel3M8520I.m10364b();
                if (m8532V(bufferedChannel3M8520I, (int) (jM8526O % ((long) i9)), jM8526O)) {
                    return true;
                }
                f6861l.compareAndSet(this, jM8526O, jM8526O + 1);
            } else if (((BufferedChannel3) atomicReferenceFieldUpdater.get(this)).id < j9) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m8530S(long nAttempts) {
        if ((f6863n.addAndGet(this, nAttempts) & 4611686018427387904L) != 0) {
            while ((f6863n.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m8531U() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6868s;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!C2335a.m9216a(atomicReferenceFieldUpdater, this, obj, obj == null ? BufferedChannel2.f6907q : BufferedChannel2.f6908r));
        if (obj == null) {
            return;
        }
        ((Function1) obj).invoke(m8524L());
    }

    /* JADX INFO: renamed from: V */
    public final boolean m8532V(BufferedChannel3<E> segment, int index, long globalIndex) {
        Object objM8642w;
        do {
            objM8642w = segment.m8642w(index);
            if (objM8642w != null && objM8642w != BufferedChannel2.f6895e) {
                if (objM8642w == BufferedChannel2.f6894d) {
                    return true;
                }
                if (objM8642w == BufferedChannel2.f6900j || objM8642w == BufferedChannel2.m8611z() || objM8642w == BufferedChannel2.f6899i || objM8642w == BufferedChannel2.f6898h) {
                    return false;
                }
                if (objM8642w == BufferedChannel2.f6897g) {
                    return true;
                }
                return objM8642w != BufferedChannel2.f6896f && globalIndex == m8526O();
            }
        } while (!segment.m8637r(index, objM8642w, BufferedChannel2.f6898h));
        m8516G();
        return false;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m8533W(long sendersAndCloseStatusCur, boolean isClosedForReceive) {
        int i9 = (int) (sendersAndCloseStatusCur >> 60);
        if (i9 == 0 || i9 == 1) {
            return false;
        }
        if (i9 == 2) {
            m8510D(sendersAndCloseStatusCur & 1152921504606846975L);
            if (isClosedForReceive && m8529R()) {
                return false;
            }
        } else {
            if (i9 != 3) {
                throw new IllegalStateException(("unexpected close status: " + i9).toString());
            }
            m8508C(sendersAndCloseStatusCur & 1152921504606846975L);
        }
        return true;
    }

    /* JADX INFO: renamed from: X */
    public boolean m8534X() {
        return m8535Y(f6860k.get(this));
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m8535Y(long j9) {
        return m8533W(j9, true);
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m8536Z(long j9) {
        return m8533W(j9, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p233Z7.Channel7
    /* JADX INFO: renamed from: a */
    public Object mo8537a() {
        BufferedChannel3 bufferedChannel3;
        long j9 = f6861l.get(this);
        long j10 = f6860k.get(this);
        if (m8535Y(j10)) {
            return Channel4.INSTANCE.m8629a(m8524L());
        }
        if (j9 >= (j10 & 1152921504606846975L)) {
            return Channel4.INSTANCE.m8630b();
        }
        Object obj = BufferedChannel2.f6901k;
        BufferedChannel3 bufferedChannel4 = (BufferedChannel3) f6865p.get(this);
        while (!m8534X()) {
            long andIncrement = f6861l.getAndIncrement(this);
            int i9 = BufferedChannel2.f6892b;
            long j11 = andIncrement / ((long) i9);
            int i10 = (int) (andIncrement % ((long) i9));
            if (bufferedChannel4.id != j11) {
                BufferedChannel3 bufferedChannel3M8520I = m8520I(j11, bufferedChannel4);
                if (bufferedChannel3M8520I == null) {
                    continue;
                } else {
                    bufferedChannel3 = bufferedChannel3M8520I;
                }
            } else {
                bufferedChannel3 = bufferedChannel4;
            }
            Object objM8509C0 = m8509C0(bufferedChannel3, i10, andIncrement, obj);
            if (objM8509C0 == BufferedChannel2.f6903m) {
                Waiter2 waiter2 = obj instanceof Waiter2 ? (Waiter2) obj : null;
                if (waiter2 != null) {
                    m8558n0(waiter2, bufferedChannel3, i10);
                }
                m8521I0(andIncrement);
                bufferedChannel3.m10312p();
                return Channel4.INSTANCE.m8630b();
            }
            if (objM8509C0 != BufferedChannel2.f6905o) {
                if (objM8509C0 == BufferedChannel2.f6904n) {
                    throw new IllegalStateException("unexpected".toString());
                }
                bufferedChannel3.m10364b();
                return Channel4.INSTANCE.m8631c(objM8509C0);
            }
            if (andIncrement < m8528Q()) {
                bufferedChannel3.m10364b();
            }
            bufferedChannel4 = bufferedChannel3;
        }
        return Channel4.INSTANCE.m8629a(m8524L());
    }

    /* JADX INFO: renamed from: a0 */
    public boolean mo8538a0() {
        return false;
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m8539b0() {
        long jM8523K = m8523K();
        return jM8523K == 0 || jM8523K == LocationRequestCompat.PASSIVE_INTERVAL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c0 */
    public final long m8540c0(BufferedChannel3<E> lastSegment) {
        do {
            int i9 = BufferedChannel2.f6892b;
            while (true) {
                i9--;
                if (-1 < i9) {
                    long j9 = (lastSegment.id * ((long) BufferedChannel2.f6892b)) + ((long) i9);
                    if (j9 >= m8526O()) {
                        while (true) {
                            Object objM8642w = lastSegment.m8642w(i9);
                            if (objM8642w != null && objM8642w != BufferedChannel2.f6895e) {
                                if (objM8642w != BufferedChannel2.f6894d) {
                                    break;
                                }
                                return j9;
                            }
                            if (lastSegment.m8637r(i9, objM8642w, BufferedChannel2.m8611z())) {
                                lastSegment.m10312p();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            lastSegment = (BufferedChannel3) lastSegment.m10369g();
        } while (lastSegment != null);
        return -1L;
    }

    @Override // p233Z7.Channel8
    /* JADX INFO: renamed from: d */
    public Object mo8541d(E e9, Continuation<? super Unit> continuation) {
        return m8502v0(this, e9, continuation);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m8542d0() {
        long j9;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6860k;
        do {
            j9 = atomicLongFieldUpdater.get(this);
            if (((int) (j9 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j9, BufferedChannel2.m8608w(1152921504606846975L & j9, 1)));
    }

    @Override // p233Z7.Channel8
    /* JADX INFO: renamed from: e */
    public boolean mo8543e(Throwable cause) {
        return m8506B(cause, false);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m8544e0() {
        long j9;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6860k;
        do {
            j9 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j9, BufferedChannel2.m8608w(1152921504606846975L & j9, 3)));
    }

    /* JADX INFO: renamed from: f0 */
    public final void m8545f0() {
        long j9;
        long jM8608w;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6860k;
        do {
            j9 = atomicLongFieldUpdater.get(this);
            int i9 = (int) (j9 >> 60);
            if (i9 == 0) {
                jM8608w = BufferedChannel2.m8608w(j9 & 1152921504606846975L, 2);
            } else if (i9 != 1) {
                return;
            } else {
                jM8608w = BufferedChannel2.m8608w(j9 & 1152921504606846975L, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j9, jM8608w));
    }

    @Override // p233Z7.Channel7
    /* JADX INFO: renamed from: g */
    public Object mo8546g(Continuation<? super Channel4<? extends E>> continuation) {
        return m8495p0(this, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g0 */
    public final void m8547g0(long id, BufferedChannel3<E> startFrom) {
        BufferedChannel3<E> bufferedChannel3;
        BufferedChannel3<E> bufferedChannel4;
        while (startFrom.id < id && (bufferedChannel4 = (BufferedChannel3) startFrom.m10367e()) != null) {
            startFrom = bufferedChannel4;
        }
        while (true) {
            if (!startFrom.mo10310h() || (bufferedChannel3 = (BufferedChannel3) startFrom.m10367e()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6866q;
                while (true) {
                    ConcurrentLinkedList concurrentLinkedList = (ConcurrentLinkedList) atomicReferenceFieldUpdater.get(this);
                    if (concurrentLinkedList.id >= startFrom.id) {
                        return;
                    }
                    if (!startFrom.m10313q()) {
                        break;
                    }
                    if (C2335a.m9216a(atomicReferenceFieldUpdater, this, concurrentLinkedList, startFrom)) {
                        if (concurrentLinkedList.m10311m()) {
                            concurrentLinkedList.m10372k();
                            return;
                        }
                        return;
                    } else if (startFrom.m10311m()) {
                        startFrom.m10372k();
                    }
                }
            } else {
                startFrom = bufferedChannel3;
            }
        }
    }

    @Override // p233Z7.Channel7
    /* JADX INFO: renamed from: i */
    public final void mo8549i(CancellationException cause) {
        m8568y(cause);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m8550i0(CancellableContinuation2<? super Channel4<? extends E>> cont) {
        Result2.Companion companion = Result2.INSTANCE;
        cont.resumeWith(Result2.m21612a(Channel4.m8619b(Channel4.INSTANCE.m8629a(m8524L()))));
    }

    @Override // p233Z7.Channel7
    public Channel2<E> iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: j0 */
    public final Object m8551j0(E e9, Continuation<? super Unit> continuation) {
        OnUndeliveredElement onUndeliveredElementM10444d;
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(continuation), 1);
        cancellableContinuationImpl5.m7984z();
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 == null || (onUndeliveredElementM10444d = OnUndeliveredElement2.m10444d(function1, e9, null, 2, null)) == null) {
            Throwable thM8527P = m8527P();
            Result2.Companion companion = Result2.INSTANCE;
            cancellableContinuationImpl5.resumeWith(Result2.m21612a(Result3.m21616a(thM8527P)));
        } else {
            C6618b.m21597a(onUndeliveredElementM10444d, m8527P());
            Result2.Companion companion2 = Result2.INSTANCE;
            cancellableContinuationImpl5.resumeWith(Result2.m21612a(Result3.m21616a(onUndeliveredElementM10444d)));
        }
        Object objM7981w = cancellableContinuationImpl5.m7981w();
        if (objM7981w == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        return objM7981w == Intrinsics3.m23916d() ? objM7981w : Unit.f18551a;
    }

    @Override // p233Z7.Channel8
    /* JADX INFO: renamed from: k */
    public void mo8552k(Function1<? super Throwable, Unit> handler) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6868s;
        if (C2335a.m9216a(atomicReferenceFieldUpdater, this, null, handler)) {
            return;
        }
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != BufferedChannel2.f6907q) {
                if (obj == BufferedChannel2.f6908r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!C2335a.m9216a(f6868s, this, BufferedChannel2.f6907q, BufferedChannel2.f6908r));
        handler.invoke(m8524L());
    }

    /* JADX INFO: renamed from: k0 */
    public final void m8553k0(E element, CancellableContinuation2<? super Unit> cont) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 != null) {
            OnUndeliveredElement2.m10442b(function1, element, cont.getContext());
        }
        Throwable thM8527P = m8527P();
        Result2.Companion companion = Result2.INSTANCE;
        cont.resumeWith(Result2.m21612a(Result3.m21616a(thM8527P)));
    }

    @Override // p233Z7.Channel8
    /* JADX INFO: renamed from: l */
    public Object mo8554l(E element) {
        BufferedChannel3 bufferedChannel3;
        if (m8567x0(f6860k.get(this))) {
            return Channel4.INSTANCE.m8630b();
        }
        Object obj = BufferedChannel2.f6900j;
        BufferedChannel3 bufferedChannel4 = (BufferedChannel3) f6864o.get(this);
        while (true) {
            long andIncrement = f6860k.getAndIncrement(this);
            long j9 = andIncrement & 1152921504606846975L;
            boolean zM8536Z = m8536Z(andIncrement);
            int i9 = BufferedChannel2.f6892b;
            long j10 = j9 / ((long) i9);
            int i10 = (int) (j9 % ((long) i9));
            if (bufferedChannel4.id != j10) {
                BufferedChannel3 bufferedChannel3M8522J = m8522J(j10, bufferedChannel4);
                if (bufferedChannel3M8522J != null) {
                    bufferedChannel3 = bufferedChannel3M8522J;
                } else if (zM8536Z) {
                    break;
                }
            } else {
                bufferedChannel3 = bufferedChannel4;
            }
            int iM8513E0 = m8513E0(bufferedChannel3, i10, element, j9, obj, zM8536Z);
            if (iM8513E0 == 0) {
                bufferedChannel3.m10364b();
            } else if (iM8513E0 != 1) {
                if (iM8513E0 == 2) {
                    if (zM8536Z) {
                        bufferedChannel3.m10312p();
                        break;
                    }
                    Waiter2 waiter2 = obj instanceof Waiter2 ? (Waiter2) obj : null;
                    if (waiter2 != null) {
                        m8559o0(waiter2, bufferedChannel3, i10);
                    }
                    bufferedChannel3.m10312p();
                    return Channel4.INSTANCE.m8630b();
                }
                if (iM8513E0 == 3) {
                    throw new IllegalStateException("unexpected".toString());
                }
                if (iM8513E0 == 4) {
                    if (j9 >= m8526O()) {
                        break;
                    }
                    bufferedChannel3.m10364b();
                    break;
                }
                if (iM8513E0 == 5) {
                    bufferedChannel3.m10364b();
                }
                bufferedChannel4 = bufferedChannel3;
            }
            return Channel4.INSTANCE.m8631c(Unit.f18551a);
        }
        return Channel4.INSTANCE.m8629a(m8527P());
    }

    @Override // p233Z7.Channel8
    /* JADX INFO: renamed from: n */
    public boolean mo8557n() {
        return m8536Z(f6860k.get(this));
    }

    /* JADX INFO: renamed from: n0 */
    public final void m8558n0(Waiter2 waiter2, BufferedChannel3<E> bufferedChannel3, int i9) {
        m8556m0();
        waiter2.mo7858d(bufferedChannel3, i9);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m8559o0(Waiter2 waiter2, BufferedChannel3<E> bufferedChannel3, int i9) {
        waiter2.mo7858d(bufferedChannel3, i9 + BufferedChannel2.f6892b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q0 */
    public final Object m8560q0(BufferedChannel3<E> bufferedChannel3, int i9, long j9, Continuation<? super Channel4<? extends E>> continuation) throws Throwable {
        e eVar;
        Channel4 channel4M8619b;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f6890n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f6890n = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, continuation);
            }
        } else {
            eVar = new e(this, continuation);
        }
        Object objM7981w = eVar.f6888l;
        Object objM23916d = Intrinsics3.m23916d();
        int i11 = eVar.f6890n;
        if (i11 == 0) {
            Result3.m21617b(objM7981w);
            eVar.f6884e = this;
            eVar.f6885i = bufferedChannel3;
            eVar.f6886j = i9;
            eVar.f6887k = j9;
            eVar.f6890n = 1;
            CancellableContinuationImpl5 cancellableContinuationImpl5M7998b = CancellableContinuation3.m7998b(IntrinsicsJvm.m23915c(eVar));
            try {
                Intrinsics.m19857d(cancellableContinuationImpl5M7998b, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel.receiveCatchingOnNoWaiterSuspend_GKJJFZk$lambda$35>>");
                BufferedChannel4 bufferedChannel4 = new BufferedChannel4(cancellableContinuationImpl5M7998b);
                Object objM8509C0 = m8509C0(bufferedChannel3, i9, j9, bufferedChannel4);
                if (objM8509C0 != BufferedChannel2.f6903m) {
                    Function1<Throwable, Unit> function1M10441a = null;
                    if (objM8509C0 == BufferedChannel2.f6905o) {
                        if (j9 < m8528Q()) {
                            bufferedChannel3.m10364b();
                        }
                        BufferedChannel3 bufferedChannel5 = (BufferedChannel3) f6865p.get(this);
                        while (true) {
                            if (m8534X()) {
                                m8550i0(cancellableContinuationImpl5M7998b);
                                break;
                            }
                            long andIncrement = f6861l.getAndIncrement(this);
                            int i12 = BufferedChannel2.f6892b;
                            long j10 = andIncrement / ((long) i12);
                            int i13 = (int) (andIncrement % ((long) i12));
                            if (bufferedChannel5.id != j10) {
                                BufferedChannel3 bufferedChannel3M8520I = m8520I(j10, bufferedChannel5);
                                if (bufferedChannel3M8520I != null) {
                                    bufferedChannel5 = bufferedChannel3M8520I;
                                }
                            }
                            Object objM8509C1 = m8509C0(bufferedChannel5, i13, andIncrement, bufferedChannel4);
                            if (objM8509C1 == BufferedChannel2.f6903m) {
                                m8558n0(bufferedChannel4, bufferedChannel5, i13);
                                break;
                            }
                            if (objM8509C1 == BufferedChannel2.f6905o) {
                                if (andIncrement < m8528Q()) {
                                    bufferedChannel5.m10364b();
                                }
                            } else {
                                if (objM8509C1 == BufferedChannel2.f6904n) {
                                    throw new IllegalStateException("unexpected".toString());
                                }
                                bufferedChannel5.m10364b();
                                channel4M8619b = Channel4.m8619b(Channel4.INSTANCE.m8631c(objM8509C1));
                                Function1<E, Unit> function1 = this.onUndeliveredElement;
                                if (function1 != null) {
                                    function1M10441a = OnUndeliveredElement2.m10441a(function1, objM8509C1, cancellableContinuationImpl5M7998b.getContext());
                                }
                            }
                        }
                    } else {
                        bufferedChannel3.m10364b();
                        channel4M8619b = Channel4.m8619b(Channel4.INSTANCE.m8631c(objM8509C0));
                        Function1<E, Unit> function2 = this.onUndeliveredElement;
                        if (function2 != null) {
                            function1M10441a = OnUndeliveredElement2.m10441a(function2, objM8509C0, cancellableContinuationImpl5M7998b.getContext());
                        }
                    }
                    cancellableContinuationImpl5M7998b.mo7952h(channel4M8619b, function1M10441a);
                    break;
                }
                m8558n0(bufferedChannel4, bufferedChannel3, i9);
                objM7981w = cancellableContinuationImpl5M7998b.m7981w();
                if (objM7981w == Intrinsics3.m23916d()) {
                    DebugProbes2.m24795c(eVar);
                }
                if (objM7981w == objM23916d) {
                    return objM23916d;
                }
            } catch (Throwable th) {
                cancellableContinuationImpl5M7998b.m7964I();
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Result3.m21617b(objM7981w);
        }
        return ((Channel4) objM7981w).getHolder();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r0 */
    public final void m8561r0(BufferedChannel3<E> lastSegment) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        OnUndeliveredElement onUndeliveredElementM10443c = null;
        Object objM10390b = InlineList.m10390b(null, 1, null);
        loop0: do {
            for (int i9 = BufferedChannel2.f6892b - 1; -1 < i9; i9--) {
                long j9 = (lastSegment.id * ((long) BufferedChannel2.f6892b)) + ((long) i9);
                while (true) {
                    Object objM8642w = lastSegment.m8642w(i9);
                    if (objM8642w == BufferedChannel2.f6899i) {
                        break loop0;
                    }
                    if (objM8642w != BufferedChannel2.f6894d) {
                        if (objM8642w != BufferedChannel2.f6895e && objM8642w != null) {
                            if (!(objM8642w instanceof Waiter2) && !(objM8642w instanceof WaiterEB)) {
                                if (objM8642w != BufferedChannel2.f6897g && objM8642w != BufferedChannel2.f6896f) {
                                    if (objM8642w != BufferedChannel2.f6897g) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j9 < m8526O()) {
                                    break loop0;
                                }
                                Waiter2 waiter2 = objM8642w instanceof WaiterEB ? ((WaiterEB) objM8642w).waiter : (Waiter2) objM8642w;
                                if (lastSegment.m8637r(i9, objM8642w, BufferedChannel2.m8611z())) {
                                    if (function1 != null) {
                                        onUndeliveredElementM10443c = OnUndeliveredElement2.m10443c(function1, lastSegment.m8641v(i9), onUndeliveredElementM10443c);
                                    }
                                    objM10390b = InlineList.m10391c(objM10390b, waiter2);
                                    lastSegment.m8638s(i9);
                                    lastSegment.m10312p();
                                    break;
                                }
                            }
                        } else {
                            if (lastSegment.m8637r(i9, objM8642w, BufferedChannel2.m8611z())) {
                                lastSegment.m10312p();
                                break;
                            }
                        }
                    } else {
                        if (j9 < m8526O()) {
                            break loop0;
                        }
                        if (lastSegment.m8637r(i9, objM8642w, BufferedChannel2.m8611z())) {
                            if (function1 != null) {
                                onUndeliveredElementM10443c = OnUndeliveredElement2.m10443c(function1, lastSegment.m8641v(i9), onUndeliveredElementM10443c);
                            }
                            lastSegment.m8638s(i9);
                            lastSegment.m10312p();
                            break;
                        }
                    }
                }
            }
            lastSegment = (BufferedChannel3) lastSegment.m10369g();
        } while (lastSegment != null);
        if (objM10390b != null) {
            if (objM10390b instanceof ArrayList) {
                Intrinsics.m19857d(objM10390b, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
                ArrayList arrayList = (ArrayList) objM10390b;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    m8563t0((Waiter2) arrayList.get(size));
                }
            } else {
                m8563t0((Waiter2) objM10390b);
            }
        }
        if (onUndeliveredElementM10443c != null) {
            throw onUndeliveredElementM10443c;
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m8562s0(Waiter2 waiter2) {
        m8564u0(waiter2, true);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m8563t0(Waiter2 waiter2) {
        m8564u0(waiter2, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i9 = (int) (f6860k.get(this) >> 60);
        if (i9 == 2) {
            sb.append("closed,");
        } else if (i9 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.capacity + CoreConstants.COMMA_CHAR);
        sb.append("data=[");
        int i10 = 0;
        List listM22328p = Collections5.m22328p(f6865p.get(this), f6864o.get(this), f6866q.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM22328p) {
            if (((BufferedChannel3) obj) != BufferedChannel2.f6891a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j9 = ((BufferedChannel3) next).id;
            do {
                Object next2 = it.next();
                long j10 = ((BufferedChannel3) next2).id;
                if (j9 > j10) {
                    next = next2;
                    j9 = j10;
                }
            } while (it.hasNext());
        }
        BufferedChannel3 bufferedChannel3 = (BufferedChannel3) next;
        long jM8526O = m8526O();
        long jM8528Q = m8528Q();
        loop2: while (true) {
            int i11 = BufferedChannel2.f6892b;
            for (int i12 = i10; i12 < i11; i12++) {
                long j11 = (bufferedChannel3.id * ((long) BufferedChannel2.f6892b)) + ((long) i12);
                if (j11 >= jM8528Q && j11 >= jM8526O) {
                    break loop2;
                }
                Object objM8642w = bufferedChannel3.m8642w(i12);
                Object objM8641v = bufferedChannel3.m8641v(i12);
                if (objM8642w instanceof CancellableContinuation2) {
                    string = (j11 >= jM8526O || j11 < jM8528Q) ? (j11 >= jM8528Q || j11 < jM8526O) ? "cont" : "send" : "receive";
                } else if (objM8642w instanceof Select2) {
                    string = (j11 >= jM8526O || j11 < jM8528Q) ? (j11 >= jM8528Q || j11 < jM8526O) ? "select" : "onSend" : "onReceive";
                } else if (objM8642w instanceof BufferedChannel4) {
                    string = "receiveCatching";
                } else if (objM8642w instanceof b) {
                    string = "sendBroadcast";
                } else if (objM8642w instanceof WaiterEB) {
                    string = "EB(" + objM8642w + CoreConstants.RIGHT_PARENTHESIS_CHAR;
                } else if (Intrinsics.m19854a(objM8642w, BufferedChannel2.f6896f) || Intrinsics.m19854a(objM8642w, BufferedChannel2.f6897g)) {
                    string = "resuming_sender";
                } else {
                    if (objM8642w != null && !Intrinsics.m19854a(objM8642w, BufferedChannel2.f6895e) && !Intrinsics.m19854a(objM8642w, BufferedChannel2.f6899i) && !Intrinsics.m19854a(objM8642w, BufferedChannel2.f6898h) && !Intrinsics.m19854a(objM8642w, BufferedChannel2.f6901k) && !Intrinsics.m19854a(objM8642w, BufferedChannel2.f6900j) && !Intrinsics.m19854a(objM8642w, BufferedChannel2.m8611z())) {
                        string = objM8642w.toString();
                    }
                }
                if (objM8641v != null) {
                    sb.append(CoreConstants.LEFT_PARENTHESIS_CHAR + string + CoreConstants.COMMA_CHAR + objM8641v + "),");
                } else {
                    sb.append(string + CoreConstants.COMMA_CHAR);
                }
            }
            bufferedChannel3 = (BufferedChannel3) bufferedChannel3.m10367e();
            if (bufferedChannel3 == null) {
                break;
            }
            i10 = 0;
        }
        if (_Strings.m6980j1(sb) == ',') {
            Intrinsics.m19858e(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u0 */
    public final void m8564u0(Waiter2 waiter2, boolean z9) {
        if (waiter2 instanceof b) {
            CancellableContinuation2<Boolean> cancellableContinuation2M8581a = ((b) waiter2).m8581a();
            Result2.Companion companion = Result2.INSTANCE;
            cancellableContinuation2M8581a.resumeWith(Result2.m21612a(Boolean.FALSE));
            return;
        }
        if (waiter2 instanceof CancellableContinuation2) {
            Continuation continuation = (Continuation) waiter2;
            Result2.Companion companion2 = Result2.INSTANCE;
            continuation.resumeWith(Result2.m21612a(Result3.m21616a(z9 ? m8525M() : m8527P())));
        } else if (waiter2 instanceof BufferedChannel4) {
            CancellableContinuationImpl5<Channel4<? extends E>> cancellableContinuationImpl5 = ((BufferedChannel4) waiter2).cont;
            Result2.Companion companion3 = Result2.INSTANCE;
            cancellableContinuationImpl5.resumeWith(Result2.m21612a(Channel4.m8619b(Channel4.INSTANCE.m8629a(m8524L()))));
        } else if (waiter2 instanceof a) {
            ((a) waiter2).m8580j();
        } else {
            if (waiter2 instanceof Select2) {
                ((Select2) waiter2).mo14976a(this, BufferedChannel2.m8611z());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + waiter2).toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x011c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0126  */
    /* JADX INFO: renamed from: w0 */
    public final Object m8565w0(BufferedChannel3<E> bufferedChannel3, int i9, E e9, long j9, Continuation<? super Unit> continuation) {
        Object objM21612a;
        Object objM7981w;
        BufferedChannel3 bufferedChannel4;
        CancellableContinuationImpl5 cancellableContinuationImpl5M7998b = CancellableContinuation3.m7998b(IntrinsicsJvm.m23915c(continuation));
        try {
            int iM8513E0 = m8513E0(bufferedChannel3, i9, e9, j9, cancellableContinuationImpl5M7998b, false);
            if (iM8513E0 == 0) {
                bufferedChannel3.m10364b();
                Result2.Companion companion = Result2.INSTANCE;
                objM21612a = Result2.m21612a(Unit.f18551a);
            } else {
                if (iM8513E0 != 1) {
                    if (iM8513E0 != 2) {
                        if (iM8513E0 != 4) {
                            if (iM8513E0 != 5) {
                                throw new IllegalStateException("unexpected".toString());
                            }
                            bufferedChannel3.m10364b();
                            BufferedChannel3 bufferedChannel5 = (BufferedChannel3) f6864o.get(this);
                            while (true) {
                                long andIncrement = f6860k.getAndIncrement(this);
                                long j10 = andIncrement & 1152921504606846975L;
                                boolean zM8536Z = m8536Z(andIncrement);
                                int i10 = BufferedChannel2.f6892b;
                                long j11 = j10 / ((long) i10);
                                int i11 = (int) (j10 % ((long) i10));
                                if (bufferedChannel5.id != j11) {
                                    BufferedChannel3 bufferedChannel3M8522J = m8522J(j11, bufferedChannel5);
                                    if (bufferedChannel3M8522J != null) {
                                        bufferedChannel4 = bufferedChannel3M8522J;
                                    } else if (zM8536Z) {
                                    }
                                } else {
                                    bufferedChannel4 = bufferedChannel5;
                                }
                                BufferedChannel3 bufferedChannel6 = bufferedChannel4;
                                int iM8513E1 = m8513E0(bufferedChannel4, i11, e9, j10, cancellableContinuationImpl5M7998b, zM8536Z);
                                if (iM8513E1 == 0) {
                                    bufferedChannel6.m10364b();
                                    Result2.Companion companion2 = Result2.INSTANCE;
                                    objM21612a = Result2.m21612a(Unit.f18551a);
                                } else if (iM8513E1 == 1) {
                                    Result2.Companion companion3 = Result2.INSTANCE;
                                    objM21612a = Result2.m21612a(Unit.f18551a);
                                } else if (iM8513E1 == 2) {
                                    if (!zM8536Z) {
                                        CancellableContinuationImpl5 cancellableContinuationImpl5 = cancellableContinuationImpl5M7998b instanceof Waiter2 ? cancellableContinuationImpl5M7998b : null;
                                        if (cancellableContinuationImpl5 == null) {
                                            break;
                                        }
                                        m8559o0(cancellableContinuationImpl5, bufferedChannel6, i11);
                                        break;
                                    }
                                    bufferedChannel6.m10312p();
                                } else {
                                    if (iM8513E1 == 3) {
                                        throw new IllegalStateException("unexpected".toString());
                                    }
                                    if (iM8513E1 != 4) {
                                        if (iM8513E1 == 5) {
                                            bufferedChannel6.m10364b();
                                        }
                                        bufferedChannel5 = bufferedChannel6;
                                    } else if (j10 < m8526O()) {
                                        bufferedChannel6.m10364b();
                                    }
                                }
                            }
                        } else if (j9 < m8526O()) {
                            bufferedChannel3.m10364b();
                        }
                        m8553k0(e9, cancellableContinuationImpl5M7998b);
                        break;
                    } else {
                        m8559o0(cancellableContinuationImpl5M7998b, bufferedChannel3, i9);
                    }
                    objM7981w = cancellableContinuationImpl5M7998b.m7981w();
                    if (objM7981w == Intrinsics3.m23916d()) {
                        DebugProbes2.m24795c(continuation);
                    }
                    if (objM7981w == Intrinsics3.m23916d()) {
                        return objM7981w;
                    }
                    return Unit.f18551a;
                }
                Result2.Companion companion4 = Result2.INSTANCE;
                objM21612a = Result2.m21612a(Unit.f18551a);
            }
            cancellableContinuationImpl5M7998b.resumeWith(objM21612a);
            objM7981w = cancellableContinuationImpl5M7998b.m7981w();
            if (objM7981w == Intrinsics3.m23916d()) {
                DebugProbes2.m24795c(continuation);
            }
            if (objM7981w == Intrinsics3.m23916d()) {
                return objM7981w;
            }
            return Unit.f18551a;
        } catch (Throwable th) {
            cancellableContinuationImpl5M7998b.m7964I();
            throw th;
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m8566x(long curSenders) {
        return curSenders < m8523K() || curSenders < m8526O() + ((long) this.capacity);
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m8567x0(long curSendersAndCloseStatus) {
        if (m8536Z(curSendersAndCloseStatus)) {
            return false;
        }
        return !m8566x(curSendersAndCloseStatus & 1152921504606846975L);
    }

    /* JADX INFO: renamed from: y */
    public boolean m8568y(Throwable cause) {
        if (cause == null) {
            cause = new CancellationException("Channel was cancelled");
        }
        return m8506B(cause, true);
    }

    /* JADX INFO: renamed from: y0 */
    public final boolean m8569y0(Object obj, E e9) {
        if (obj instanceof Select2) {
            return ((Select2) obj).mo14976a(this, e9);
        }
        if (obj instanceof BufferedChannel4) {
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            BufferedChannel4 bufferedChannel4 = (BufferedChannel4) obj;
            CancellableContinuationImpl5<Channel4<? extends E>> cancellableContinuationImpl5 = bufferedChannel4.cont;
            Channel4 channel4M8619b = Channel4.m8619b(Channel4.INSTANCE.m8631c(e9));
            Function1<E, Unit> function1 = this.onUndeliveredElement;
            return BufferedChannel2.m8584B(cancellableContinuationImpl5, channel4M8619b, function1 != null ? OnUndeliveredElement2.m10441a(function1, e9, bufferedChannel4.cont.getContext()) : null);
        }
        if (obj instanceof a) {
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).m8579i(e9);
        }
        if (obj instanceof CancellableContinuation2) {
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            CancellableContinuation2 cancellableContinuation2 = (CancellableContinuation2) obj;
            Function1<E, Unit> function2 = this.onUndeliveredElement;
            return BufferedChannel2.m8584B(cancellableContinuation2, e9, function2 != null ? OnUndeliveredElement2.m10441a(function2, e9, cancellableContinuation2.getContext()) : null);
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public final void m8570z(BufferedChannel3<E> lastSegment, long sendersCounter) {
        Object objM10390b = InlineList.m10390b(null, 1, null);
        loop0: while (lastSegment != null) {
            for (int i9 = BufferedChannel2.f6892b - 1; -1 < i9; i9--) {
                if ((lastSegment.id * ((long) BufferedChannel2.f6892b)) + ((long) i9) < sendersCounter) {
                    break loop0;
                }
                while (true) {
                    Object objM8642w = lastSegment.m8642w(i9);
                    if (objM8642w != null && objM8642w != BufferedChannel2.f6895e) {
                        if (!(objM8642w instanceof WaiterEB)) {
                            if (!(objM8642w instanceof Waiter2)) {
                                break;
                            }
                            if (lastSegment.m8637r(i9, objM8642w, BufferedChannel2.m8611z())) {
                                objM10390b = InlineList.m10391c(objM10390b, objM8642w);
                                lastSegment.m8643x(i9, true);
                                break;
                            }
                        } else {
                            if (lastSegment.m8637r(i9, objM8642w, BufferedChannel2.m8611z())) {
                                objM10390b = InlineList.m10391c(objM10390b, ((WaiterEB) objM8642w).waiter);
                                lastSegment.m8643x(i9, true);
                                break;
                            }
                        }
                    } else {
                        if (lastSegment.m8637r(i9, objM8642w, BufferedChannel2.m8611z())) {
                            lastSegment.m10312p();
                            break;
                        }
                    }
                }
            }
            lastSegment = (BufferedChannel3) lastSegment.m10369g();
        }
        if (objM10390b != null) {
            if (!(objM10390b instanceof ArrayList)) {
                m8562s0((Waiter2) objM10390b);
                return;
            }
            Intrinsics.m19857d(objM10390b, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ArrayList arrayList = (ArrayList) objM10390b;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m8562s0((Waiter2) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m8571z0(Object obj, BufferedChannel3<E> bufferedChannel3, int i9) {
        if (obj instanceof CancellableContinuation2) {
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return BufferedChannel2.m8585C((CancellableContinuation2) obj, Unit.f18551a, null, 2, null);
        }
        if (obj instanceof Select2) {
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            Select4 select4M14979f = ((Select) obj).m14979f(this, Unit.f18551a);
            if (select4M14979f == Select4.REREGISTER) {
                bufferedChannel3.m8638s(i9);
            }
            return select4M14979f == Select4.SUCCESSFUL;
        }
        if (obj instanceof b) {
            return BufferedChannel2.m8585C(((b) obj).m8581a(), Boolean.TRUE, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX INFO: renamed from: h0 */
    public void m8548h0() {
    }

    /* JADX INFO: renamed from: l0 */
    public void m8555l0() {
    }

    /* JADX INFO: renamed from: m0 */
    public void m8556m0() {
    }
}
