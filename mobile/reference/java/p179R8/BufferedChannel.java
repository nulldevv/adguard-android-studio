package p179R8;

import androidx.concurrent.futures.C3056a;
import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p139N8._Strings;
import p159P8.CancellableContinuation2;
import p159P8.CancellableContinuation3;
import p159P8.CancellableContinuationImpl5;
import p159P8.Waiter2;
import p209U8.ConcurrentLinkedList;
import p209U8.ConcurrentLinkedList2;
import p209U8.ConcurrentLinkedList3;
import p209U8.ConcurrentLinkedList4;
import p209U8.InlineList;
import p209U8.OnUndeliveredElement;
import p209U8.OnUndeliveredElement2;
import p209U8.StackTraceRecovery;
import p239X8.Select;
import p239X8.Select2;
import p239X8.Select4;
import p323e7.C8050b;
import p323e7.Result2;
import p323e7.Result3;
import p323e7.Unit;
import p334f7.Collections4;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p389k7.IntrinsicsJvm;
import p400l7.ContinuationImpl3;
import p400l7.DebugMetadata;
import p400l7.DebugProbes2;
import p400l7.boxing;
import p488t7.InterfaceC10191o;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: R8.b, reason: use source file name */
/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\bH\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002j8B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0013\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010 \u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!JG\u0010\"\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0011H\u0003¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010%J\u001b\u0010(\u001a\u00020\u001e*\u00020\u001c2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b(\u0010)J)\u0010*\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b*\u0010\u0017J@\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0011H\u0082@ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\b-\u0010.J&\u0010/\u001a\u00020\u00062\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000,0\u0018H\u0002ø\u0001\u0000¢\u0006\u0004\b/\u00100J9\u00101\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b1\u00102J9\u00103\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b3\u00102J)\u00104\u001a\u00020\u001e*\u00020\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u00107J-\u00109\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0011H\u0002¢\u0006\u0004\b9\u0010:J-\u0010;\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0011H\u0002¢\u0006\u0004\b;\u0010:J\u0019\u0010=\u001a\u00020\u00062\b\b\u0002\u0010<\u001a\u00020\u0011H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0006H\u0002¢\u0006\u0004\b?\u00107J\u000f\u0010@\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u00107J\u000f\u0010A\u001a\u00020\u0006H\u0002¢\u0006\u0004\bA\u00107J\u000f\u0010B\u001a\u00020\u0006H\u0002¢\u0006\u0004\bB\u00107J\u000f\u0010\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0001\u00107J\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010C\u001a\u00020\u0011H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0011H\u0002¢\u0006\u0004\bF\u0010>J\u0015\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bG\u0010HJ\u001d\u0010J\u001a\u00020\u00112\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bJ\u0010KJ\u001d\u0010L\u001a\u00020\u00062\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bL\u0010MJ%\u0010O\u001a\u00020\u00062\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010N\u001a\u00020\u0011H\u0002¢\u0006\u0004\bO\u0010PJ\u0013\u0010Q\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\bQ\u0010RJ\u0013\u0010S\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\bS\u0010RJ\u001b\u0010U\u001a\u00020\u0006*\u00020\u00152\u0006\u0010T\u001a\u00020\u001eH\u0002¢\u0006\u0004\bU\u0010VJ\u001f\u0010Y\u001a\u00020\u001e2\u0006\u0010W\u001a\u00020\u00112\u0006\u0010X\u001a\u00020\u001eH\u0002¢\u0006\u0004\bY\u0010ZJ-\u0010\\\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\\\u0010:J-\u0010_\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b_\u0010`J-\u0010a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\ba\u0010`J5\u0010c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010b\u001a\u00020\u0011H\u0002¢\u0006\u0004\bc\u0010dJ%\u0010e\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020\u00062\u0006\u0010g\u001a\u00020\u0011H\u0002¢\u0006\u0004\bh\u0010>J\u0017\u0010i\u001a\u00020\u00062\u0006\u0010g\u001a\u00020\u0011H\u0002¢\u0006\u0004\bi\u0010>J\u001b\u0010j\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\bj\u0010\rJ&\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00060,2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u0006H\u0014¢\u0006\u0004\bm\u00107J\u000f\u0010n\u001a\u00020\u0006H\u0014¢\u0006\u0004\bn\u00107J\"\u0010o\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0096@ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\bo\u0010pJ\u001e\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b8\u0010qJ\u0017\u0010s\u001a\u00020\u00062\u0006\u0010r\u001a\u00020\u0011H\u0004¢\u0006\u0004\bs\u0010>J\u0017\u0010t\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\u0011H\u0000¢\u0006\u0004\bt\u0010>J\u0016\u0010v\u001a\b\u0012\u0004\u0012\u00028\u00000uH\u0096\u0002¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020\u0006H\u0014¢\u0006\u0004\bx\u00107J\u0019\u0010{\u001a\u00020\u001e2\b\u0010z\u001a\u0004\u0018\u00010yH\u0016¢\u0006\u0004\b{\u0010|J\u001e\u0010\u007f\u001a\u00020\u00062\u000e\u0010z\u001a\n\u0018\u00010}j\u0004\u0018\u0001`~¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001b\u0010\u0081\u0001\u001a\u00020\u001e2\b\u0010z\u001a\u0004\u0018\u00010yH\u0010¢\u0006\u0005\b\u0081\u0001\u0010|J%\u0010\u0083\u0001\u001a\u00020\u001e2\b\u0010z\u001a\u0004\u0018\u00010y2\u0007\u0010\u0082\u0001\u001a\u00020\u001eH\u0014¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J)\u0010\u0086\u0001\u001a\u00020\u00062\u0015\u0010\u0085\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010y\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0012\u0010\u0088\u0001\u001a\u00020\u001eH\u0000¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0013\u0010\u008b\u0001\u001a\u00030\u008a\u0001H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0015\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010aR/\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00078\u0000X\u0081\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u008e\u0001RU\u0010\u0095\u0001\u001a9\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u0090\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u008f\u0001j\u0005\u0018\u0001`\u0091\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u0012\u0005\b\u0094\u0001\u00107R\u0017\u0010\u0098\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0017\u0010\u009a\u0001\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u0089\u0001R\u0017\u0010\u009d\u0001\u001a\u00020y8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001a\u0010\u009f\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010%R\u001a\u0010¡\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b \u0001\u0010%R\u0016\u0010N\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010\u0097\u0001R\u0017\u0010¤\u0001\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010\u0097\u0001R\u0019\u0010¦\u0001\u001a\u0004\u0018\u00010y8DX\u0084\u0004¢\u0006\b\u001a\u0006\b¥\u0001\u0010\u009c\u0001R\u0017\u0010¨\u0001\u001a\u00020y8DX\u0084\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010\u009c\u0001R\u0017\u0010ª\u0001\u001a\u00020\u001e8TX\u0094\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010\u0089\u0001R\u001e\u0010\u00ad\u0001\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\b¬\u0001\u00107\u001a\u0006\b«\u0001\u0010\u0089\u0001R\u001d\u0010X\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\b¯\u0001\u00107\u001a\u0006\b®\u0001\u0010\u0089\u0001R\u0015\u0010±\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0°\u00018\u0002X\u0082\u0004R\r\u0010³\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004R\u0019\u0010´\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0°\u00018\u0002X\u0082\u0004R\u0015\u0010µ\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0°\u00018\u0002X\u0082\u0004R\r\u0010¶\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004R\u0019\u0010·\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0°\u00018\u0002X\u0082\u0004R\r\u0010¸\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004R\u0019\u0010¹\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0°\u00018\u0002X\u0082\u0004R\r\u0010º\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006»\u0001"}, m34209d2 = {"LR8/b;", "E", "LR8/d;", "", "capacity", "Lkotlin/Function1;", "Le7/E;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "element", "j0", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "LR8/j;", "segment", "index", "", "s", "w0", "(LR8/j;ILjava/lang/Object;JLj7/d;)Ljava/lang/Object;", "LP8/M0;", "o0", "(LP8/M0;LR8/j;I)V", "LP8/l;", "cont", "k0", "(Ljava/lang/Object;LP8/l;)V", "", "waiter", "", "closed", "E0", "(LR8/j;ILjava/lang/Object;JLjava/lang/Object;Z)I", "F0", "curSendersAndCloseStatus", "x0", "(J)Z", "curSenders", "x", "y0", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "n0", "r", "LR8/h;", "q0", "(LR8/j;IJLj7/d;)Ljava/lang/Object;", "i0", "(LP8/l;)V", "C0", "(LR8/j;IJLjava/lang/Object;)Ljava/lang/Object;", "D0", "z0", "(Ljava/lang/Object;LR8/j;I)Z", "G", "()V", "b", "A0", "(LR8/j;IJ)Z", "B0", "nAttempts", "S", "(J)V", "U", "f0", "e0", "d0", "sendersCur", "D", "(J)LR8/j;", "C", "A", "()LR8/j;", "lastSegment", "c0", "(LR8/j;)J", "r0", "(LR8/j;)V", "sendersCounter", "z", "(LR8/j;J)V", "s0", "(LP8/M0;)V", "t0", "receiver", "u0", "(LP8/M0;Z)V", "sendersAndCloseStatusCur", "isClosedForReceive", "W", "(JZ)Z", "globalIndex", "V", "id", "startFrom", "J", "(JLR8/j;)LR8/j;", "I", "currentBufferEndCounter", "H", "(JLR8/j;J)LR8/j;", "g0", "(JLR8/j;)V", "value", "H0", "G0", "a", "l", "(Ljava/lang/Object;)Ljava/lang/Object;", "m0", "l0", "c", "(Lj7/d;)Ljava/lang/Object;", "()Ljava/lang/Object;", "globalCellIndex", "F", "I0", "LR8/f;", "iterator", "()LR8/f;", "h0", "", "cause", "g", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/concurrent/CancellationException;)V", "y", "cancel", "B", "(Ljava/lang/Throwable;Z)Z", "handler", "k", "(Lkotlin/jvm/functions/Function1;)V", "R", "()Z", "", "toString", "()Ljava/lang/String;", "e", "Lkotlin/jvm/functions/Function1;", "Lkotlin/Function3;", "LX8/b;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "j", "Lt7/o;", "getOnUndeliveredElementReceiveCancellationConstructor$annotations", "onUndeliveredElementReceiveCancellationConstructor", "K", "()J", "bufferEndCounter", "b0", "isRendezvousOrUnlimited", "M", "()Ljava/lang/Throwable;", "receiveException", "Z", "isClosedForSend0", "Y", "isClosedForReceive0", "Q", "O", "receiversCounter", "L", "closeCause", "P", "sendException", "a0", "isConflatedDropOldest", "m", "isClosedForSend$annotations", "isClosedForSend", "X", "isClosedForReceive$annotations", "Lkotlinx/atomicfu/AtomicRef;", "_closeCause", "Lkotlinx/atomicfu/AtomicLong;", "bufferEnd", "bufferEndSegment", "closeHandler", "completedExpandBuffersAndPauseFlag", "receiveSegment", "receivers", "sendSegment", "sendersAndCloseStatus", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public class BufferedChannel<E> implements Channel<E> {

    /* JADX INFO: renamed from: k */
    public static final AtomicLongFieldUpdater f8893k = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus");

    /* JADX INFO: renamed from: l */
    public static final AtomicLongFieldUpdater f8894l = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers");

    /* JADX INFO: renamed from: m */
    public static final AtomicLongFieldUpdater f8895m = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd");

    /* JADX INFO: renamed from: n */
    public static final AtomicLongFieldUpdater f8896n = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag");

    /* JADX INFO: renamed from: o */
    public static final AtomicReferenceFieldUpdater f8897o = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment");

    /* JADX INFO: renamed from: p */
    public static final AtomicReferenceFieldUpdater f8898p = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment");

    /* JADX INFO: renamed from: q */
    public static final AtomicReferenceFieldUpdater f8899q = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment");

    /* JADX INFO: renamed from: r */
    public static final AtomicReferenceFieldUpdater f8900r = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause");

    /* JADX INFO: renamed from: s */
    public static final AtomicReferenceFieldUpdater f8901s = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler");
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
    public final InterfaceC10191o<Select2<?>, Object, Object, Function1<Throwable, Unit>> onUndeliveredElementReceiveCancellationConstructor;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    /* JADX INFO: renamed from: R8.b$a */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u00020\u0005H\u0096Bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0015R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, m34209d2 = {"LR8/b$a;", "LR8/f;", "LP8/M0;", "<init>", "(LR8/b;)V", "", "a", "(Lj7/d;)Ljava/lang/Object;", "LU8/C;", "segment", "", "index", "Le7/E;", "b", "(LU8/C;I)V", "next", "()Ljava/lang/Object;", "element", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;)Z", "j", "()V", "g", "()Z", "LR8/j;", "", "r", "f", "(LR8/j;IJLj7/d;)Ljava/lang/Object;", "h", "", "e", "Ljava/lang/Object;", "receiveResult", "LP8/m;", "LP8/m;", "continuation", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public final class a implements Channel2<E>, Waiter2 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public Object receiveResult = BufferedChannel2.f8939p;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public CancellableContinuationImpl5<? super Boolean> continuation;

        public a() {
        }

        @Override // p179R8.Channel2
        /* JADX INFO: renamed from: a */
        public Object mo10462a(Continuation<? super Boolean> continuation) {
            BufferedChannel3<E> bufferedChannel3;
            BufferedChannel<E> bufferedChannel = BufferedChannel.this;
            BufferedChannel3<E> bufferedChannel4 = (BufferedChannel3) BufferedChannel.f8898p.get(bufferedChannel);
            while (!bufferedChannel.m10421X()) {
                long andIncrement = BufferedChannel.f8894l.getAndIncrement(bufferedChannel);
                int i10 = BufferedChannel2.f8925b;
                long j10 = andIncrement / ((long) i10);
                int i11 = (int) (andIncrement % ((long) i10));
                if (bufferedChannel4.id != j10) {
                    BufferedChannel3<E> bufferedChannel3M10407I = bufferedChannel.m10407I(j10, bufferedChannel4);
                    if (bufferedChannel3M10407I == null) {
                        continue;
                    } else {
                        bufferedChannel3 = bufferedChannel3M10407I;
                    }
                } else {
                    bufferedChannel3 = bufferedChannel4;
                }
                Object objM10396C0 = bufferedChannel.m10396C0(bufferedChannel3, i11, andIncrement, null);
                if (objM10396C0 == BufferedChannel2.f8936m) {
                    throw new IllegalStateException("unreachable".toString());
                }
                if (objM10396C0 != BufferedChannel2.f8938o) {
                    if (objM10396C0 == BufferedChannel2.f8937n) {
                        return m10463f(bufferedChannel3, i11, andIncrement, continuation);
                    }
                    bufferedChannel3.m11942b();
                    this.receiveResult = objM10396C0;
                    return boxing.m34383a(true);
                }
                if (andIncrement < bufferedChannel.m10415Q()) {
                    bufferedChannel3.m11942b();
                }
                bufferedChannel4 = bufferedChannel3;
            }
            return boxing.m34383a(m10464g());
        }

        @Override // p159P8.Waiter2
        /* JADX INFO: renamed from: b */
        public void mo9869b(ConcurrentLinkedList<?> segment, int index) {
            CancellableContinuationImpl5<? super Boolean> cancellableContinuationImpl5 = this.continuation;
            if (cancellableContinuationImpl5 != null) {
                cancellableContinuationImpl5.mo9869b(segment, index);
            }
        }

        /* JADX INFO: renamed from: f */
        public final Object m10463f(BufferedChannel3<E> bufferedChannel3, int i10, long j10, Continuation<? super Boolean> continuation) {
            Boolean boolM34383a;
            BufferedChannel<E> bufferedChannel = BufferedChannel.this;
            CancellableContinuationImpl5 cancellableContinuationImpl5M10009b = CancellableContinuation3.m10009b(IntrinsicsJvm.m33855c(continuation));
            try {
                this.continuation = cancellableContinuationImpl5M10009b;
                Object objM10396C0 = bufferedChannel.m10396C0(bufferedChannel3, i10, j10, this);
                if (objM10396C0 != BufferedChannel2.f8936m) {
                    Function1<Throwable, Unit> function1M12019a = null;
                    if (objM10396C0 == BufferedChannel2.f8938o) {
                        if (j10 < bufferedChannel.m10415Q()) {
                            bufferedChannel3.m11942b();
                        }
                        BufferedChannel3 bufferedChannel4 = (BufferedChannel3) BufferedChannel.f8898p.get(bufferedChannel);
                        while (true) {
                            if (bufferedChannel.m10421X()) {
                                m10465h();
                                break;
                            }
                            long andIncrement = BufferedChannel.f8894l.getAndIncrement(bufferedChannel);
                            int i11 = BufferedChannel2.f8925b;
                            long j11 = andIncrement / ((long) i11);
                            int i12 = (int) (andIncrement % ((long) i11));
                            if (bufferedChannel4.id != j11) {
                                BufferedChannel3 bufferedChannel3M10407I = bufferedChannel.m10407I(j11, bufferedChannel4);
                                if (bufferedChannel3M10407I != null) {
                                    bufferedChannel4 = bufferedChannel3M10407I;
                                }
                            }
                            Object objM10396C1 = bufferedChannel.m10396C0(bufferedChannel4, i12, andIncrement, this);
                            if (objM10396C1 == BufferedChannel2.f8936m) {
                                bufferedChannel.m10445n0(this, bufferedChannel4, i12);
                                break;
                            }
                            if (objM10396C1 == BufferedChannel2.f8938o) {
                                if (andIncrement < bufferedChannel.m10415Q()) {
                                    bufferedChannel4.m11942b();
                                }
                            } else {
                                if (objM10396C1 == BufferedChannel2.f8937n) {
                                    throw new IllegalStateException("unexpected".toString());
                                }
                                bufferedChannel4.m11942b();
                                this.receiveResult = objM10396C1;
                                this.continuation = null;
                                boolM34383a = boxing.m34383a(true);
                                Function1<E, Unit> function1 = bufferedChannel.onUndeliveredElement;
                                if (function1 != null) {
                                    function1M12019a = OnUndeliveredElement2.m12019a(function1, objM10396C1, cancellableContinuationImpl5M10009b.getContext());
                                }
                            }
                        }
                    } else {
                        bufferedChannel3.m11942b();
                        this.receiveResult = objM10396C0;
                        this.continuation = null;
                        boolM34383a = boxing.m34383a(true);
                        Function1<E, Unit> function2 = bufferedChannel.onUndeliveredElement;
                        if (function2 != null) {
                            function1M12019a = OnUndeliveredElement2.m12019a(function2, objM10396C0, cancellableContinuationImpl5M10009b.getContext());
                        }
                    }
                    cancellableContinuationImpl5M10009b.mo9963h(boolM34383a, function1M12019a);
                    break;
                }
                bufferedChannel.m10445n0(this, bufferedChannel3, i10);
                Object objM9992w = cancellableContinuationImpl5M10009b.m9992w();
                if (objM9992w == Intrinsics2.m33856d()) {
                    DebugProbes2.m34396c(continuation);
                }
                return objM9992w;
            } catch (Throwable th) {
                cancellableContinuationImpl5M10009b.m9975I();
                throw th;
            }
        }

        /* JADX INFO: renamed from: g */
        public final boolean m10464g() throws Throwable {
            this.receiveResult = BufferedChannel2.m10498z();
            Throwable thM10411L = BufferedChannel.this.m10411L();
            if (thM10411L == null) {
                return false;
            }
            throw StackTraceRecovery.m11895a(thM10411L);
        }

        /* JADX INFO: renamed from: h */
        public final void m10465h() {
            CancellableContinuationImpl5<? super Boolean> cancellableContinuationImpl5 = this.continuation;
            Intrinsics3.m34264d(cancellableContinuationImpl5);
            this.continuation = null;
            this.receiveResult = BufferedChannel2.m10498z();
            Throwable thM10411L = BufferedChannel.this.m10411L();
            if (thM10411L == null) {
                Result2.Companion companion = Result2.INSTANCE;
                cancellableContinuationImpl5.resumeWith(Result2.m27668a(Boolean.FALSE));
            } else {
                Result2.Companion companion2 = Result2.INSTANCE;
                cancellableContinuationImpl5.resumeWith(Result2.m27668a(Result3.m27672a(thM10411L)));
            }
        }

        /* JADX INFO: renamed from: i */
        public final boolean m10466i(E element) {
            CancellableContinuationImpl5<? super Boolean> cancellableContinuationImpl5 = this.continuation;
            Intrinsics3.m34264d(cancellableContinuationImpl5);
            this.continuation = null;
            this.receiveResult = element;
            Boolean bool = Boolean.TRUE;
            Function1<E, Unit> function1 = BufferedChannel.this.onUndeliveredElement;
            return BufferedChannel2.m10471B(cancellableContinuationImpl5, bool, function1 != null ? OnUndeliveredElement2.m12019a(function1, element, cancellableContinuationImpl5.getContext()) : null);
        }

        /* JADX INFO: renamed from: j */
        public final void m10467j() {
            CancellableContinuationImpl5<? super Boolean> cancellableContinuationImpl5 = this.continuation;
            Intrinsics3.m34264d(cancellableContinuationImpl5);
            this.continuation = null;
            this.receiveResult = BufferedChannel2.m10498z();
            Throwable thM10411L = BufferedChannel.this.m10411L();
            if (thM10411L == null) {
                Result2.Companion companion = Result2.INSTANCE;
                cancellableContinuationImpl5.resumeWith(Result2.m27668a(Boolean.FALSE));
            } else {
                Result2.Companion companion2 = Result2.INSTANCE;
                cancellableContinuationImpl5.resumeWith(Result2.m27668a(Result3.m27672a(thM10411L)));
            }
        }

        @Override // p179R8.Channel2
        public E next() throws Throwable {
            E e10 = (E) this.receiveResult;
            if (e10 == BufferedChannel2.f8939p) {
                throw new IllegalStateException("`hasNext()` has not been invoked".toString());
            }
            this.receiveResult = BufferedChannel2.f8939p;
            if (e10 != BufferedChannel2.m10498z()) {
                return e10;
            }
            throw StackTraceRecovery.m11895a(BufferedChannel.this.m10412M());
        }
    }

    /* JADX INFO: renamed from: R8.b$b */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001J$\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"LR8/b$b;", "LP8/M0;", "LU8/C;", "segment", "", "index", "Le7/E;", "b", "(LU8/C;I)V", "LP8/l;", "", "e", "LP8/l;", "a", "()LP8/l;", "cont", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class b implements Waiter2 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final CancellableContinuation2<Boolean> cont;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CancellableContinuationImpl5<Boolean> f8909i;

        /* JADX INFO: renamed from: a */
        public final CancellableContinuation2<Boolean> m10468a() {
            return this.cont;
        }

        @Override // p159P8.Waiter2
        /* JADX INFO: renamed from: b */
        public void mo9869b(ConcurrentLinkedList<?> segment, int index) {
            this.f8909i.mo9869b(segment, index);
        }
    }

    /* JADX INFO: renamed from: R8.b$c */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\"\u0004\b\u0000\u0010\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\t\u0010\n"}, m34209d2 = {"E", "LX8/b;", "select", "", "<anonymous parameter 1>", "element", "Lkotlin/Function1;", "", "Le7/E;", "a", "(LX8/b;Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class c extends Lambda implements InterfaceC10191o<Select2<?>, Object, Object, Function1<? super Throwable, ? extends Unit>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ BufferedChannel<E> f8910e;

        /* JADX INFO: renamed from: R8.b$c$a */
        /* JADX INFO: compiled from: BufferedChannel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"E", "", "it", "Le7/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
        public static final class a extends Lambda implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Object f8911e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ BufferedChannel<E> f8912i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Select2<?> f8913j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Object obj, BufferedChannel<E> bufferedChannel, Select2<?> select2) {
                super(1);
                this.f8911e = obj;
                this.f8912i = bufferedChannel;
                this.f8913j = select2;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                if (this.f8911e != BufferedChannel2.m10498z()) {
                    OnUndeliveredElement2.m12020b(this.f8912i.onUndeliveredElement, this.f8911e, this.f8913j.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String());
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(BufferedChannel<E> bufferedChannel) {
            super(3);
            this.f8910e = bufferedChannel;
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Function1<Throwable, Unit> invoke(Select2<?> select2, Object obj, Object obj2) {
            return new a(obj2, this.f8910e, select2);
        }
    }

    /* JADX INFO: renamed from: R8.b$d */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    @DebugMetadata(m34385c = "kotlinx.coroutines.channels.BufferedChannel", m34386f = "BufferedChannel.kt", m34387l = {739}, m34388m = "receiveCatching-JP2dKIU$suspendImpl")
    public static final class d<E> extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f8914e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BufferedChannel<E> f8915i;

        /* JADX INFO: renamed from: j */
        public int f8916j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(BufferedChannel<E> bufferedChannel, Continuation<? super d> continuation) {
            super(continuation);
            this.f8915i = bufferedChannel;
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f8914e = obj;
            this.f8916j |= Integer.MIN_VALUE;
            Object objM10382p0 = BufferedChannel.m10382p0(this.f8915i, this);
            return objM10382p0 == Intrinsics2.m33856d() ? objM10382p0 : Channel4.m10506b(objM10382p0);
        }
    }

    /* JADX INFO: renamed from: R8.b$e */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    @DebugMetadata(m34385c = "kotlinx.coroutines.channels.BufferedChannel", m34386f = "BufferedChannel.kt", m34387l = {3056}, m34388m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk")
    public static final class e extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f8917e;

        /* JADX INFO: renamed from: i */
        public Object f8918i;

        /* JADX INFO: renamed from: j */
        public int f8919j;

        /* JADX INFO: renamed from: k */
        public long f8920k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f8921l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ BufferedChannel<E> f8922m;

        /* JADX INFO: renamed from: n */
        public int f8923n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(BufferedChannel<E> bufferedChannel, Continuation<? super e> continuation) {
            super(continuation);
            this.f8922m = bufferedChannel;
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f8921l = obj;
            this.f8923n |= Integer.MIN_VALUE;
            Object objM10447q0 = this.f8922m.m10447q0(null, 0, 0L, this);
            return objM10447q0 == Intrinsics2.m33856d() ? objM10447q0 : Channel4.m10506b(objM10447q0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BufferedChannel(int i10, Function1<? super E, Unit> function1) {
        this.capacity = i10;
        this.onUndeliveredElement = function1;
        if (i10 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i10 + ", should be >=0").toString());
        }
        this.bufferEnd = BufferedChannel2.m10470A(i10);
        this.completedExpandBuffersAndPauseFlag = m10410K();
        BufferedChannel3 bufferedChannel3 = new BufferedChannel3(0L, null, this, 3);
        this.sendSegment = bufferedChannel3;
        this.receiveSegment = bufferedChannel3;
        if (m10427b0()) {
            bufferedChannel3 = BufferedChannel2.f8924a;
            Intrinsics3.m34265e(bufferedChannel3, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = bufferedChannel3;
        this.onUndeliveredElementReceiveCancellationConstructor = function1 != 0 ? new c(this) : null;
        this._closeCause = BufferedChannel2.f8942s;
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ void m10373T(BufferedChannel bufferedChannel, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i10 & 1) != 0) {
            j10 = 1;
        }
        bufferedChannel.m10417S(j10);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p0 */
    public static /* synthetic */ <E> Object m10382p0(BufferedChannel<E> bufferedChannel, Continuation<? super Channel4<? extends E>> continuation) throws Throwable {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f8916j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f8916j = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(bufferedChannel, continuation);
            }
        } else {
            dVar = new d(bufferedChannel, continuation);
        }
        d dVar2 = dVar;
        Object obj = dVar2.f8914e;
        Object objM33856d = Intrinsics2.m33856d();
        int i11 = dVar2.f8916j;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Result3.m27673b(obj);
            return ((Channel4) obj).getHolder();
        }
        Result3.m27673b(obj);
        BufferedChannel3<E> bufferedChannel3 = (BufferedChannel3) f8898p.get(bufferedChannel);
        while (!bufferedChannel.m10421X()) {
            long andIncrement = f8894l.getAndIncrement(bufferedChannel);
            int i12 = BufferedChannel2.f8925b;
            long j10 = andIncrement / ((long) i12);
            int i13 = (int) (andIncrement % ((long) i12));
            if (bufferedChannel3.id != j10) {
                BufferedChannel3<E> bufferedChannel3M10407I = bufferedChannel.m10407I(j10, bufferedChannel3);
                if (bufferedChannel3M10407I == null) {
                    continue;
                } else {
                    bufferedChannel3 = bufferedChannel3M10407I;
                }
            }
            Object objM10396C0 = bufferedChannel.m10396C0(bufferedChannel3, i13, andIncrement, null);
            if (objM10396C0 == BufferedChannel2.f8936m) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (objM10396C0 != BufferedChannel2.f8938o) {
                if (objM10396C0 != BufferedChannel2.f8937n) {
                    bufferedChannel3.m11942b();
                    return Channel4.INSTANCE.m10518c(objM10396C0);
                }
                dVar2.f8916j = 1;
                Object objM10447q0 = bufferedChannel.m10447q0(bufferedChannel3, i13, andIncrement, dVar2);
                return objM10447q0 == objM33856d ? objM33856d : objM10447q0;
            }
            if (andIncrement < bufferedChannel.m10415Q()) {
                bufferedChannel3.m11942b();
            }
        }
        return Channel4.INSTANCE.m10516a(bufferedChannel.m10411L());
    }

    /* JADX INFO: renamed from: v0 */
    public static /* synthetic */ <E> Object m10389v0(BufferedChannel<E> bufferedChannel, E e10, Continuation<? super Unit> continuation) {
        BufferedChannel3<E> bufferedChannel3 = (BufferedChannel3) f8897o.get(bufferedChannel);
        while (true) {
            long andIncrement = f8893k.getAndIncrement(bufferedChannel);
            long j10 = 1152921504606846975L & andIncrement;
            boolean zM10423Z = bufferedChannel.m10423Z(andIncrement);
            int i10 = BufferedChannel2.f8925b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (bufferedChannel3.id != j11) {
                BufferedChannel3<E> bufferedChannel3M10409J = bufferedChannel.m10409J(j11, bufferedChannel3);
                if (bufferedChannel3M10409J != null) {
                    bufferedChannel3 = bufferedChannel3M10409J;
                } else if (zM10423Z) {
                    Object objM10438j0 = bufferedChannel.m10438j0(e10, continuation);
                    if (objM10438j0 != Intrinsics2.m33856d()) {
                        break;
                    }
                    return objM10438j0;
                }
            }
            int iM10400E0 = bufferedChannel.m10400E0(bufferedChannel3, i11, e10, j10, null, zM10423Z);
            if (iM10400E0 == 0) {
                bufferedChannel3.m11942b();
                break;
            }
            if (iM10400E0 != 1) {
                if (iM10400E0 == 2) {
                    if (!zM10423Z) {
                        break;
                    }
                    bufferedChannel3.m11890p();
                    Object objM10438j1 = bufferedChannel.m10438j0(e10, continuation);
                    if (objM10438j1 != Intrinsics2.m33856d()) {
                        break;
                    }
                    return objM10438j1;
                }
                if (iM10400E0 == 3) {
                    Object objM10452w0 = bufferedChannel.m10452w0(bufferedChannel3, i11, e10, j10, continuation);
                    if (objM10452w0 != Intrinsics2.m33856d()) {
                        break;
                    }
                    return objM10452w0;
                }
                if (iM10400E0 == 4) {
                    if (j10 < bufferedChannel.m10413O()) {
                        bufferedChannel3.m11942b();
                    }
                    Object objM10438j2 = bufferedChannel.m10438j0(e10, continuation);
                    if (objM10438j2 != Intrinsics2.m33856d()) {
                        break;
                    }
                    return objM10438j2;
                }
                if (iM10400E0 == 5) {
                    bufferedChannel3.m11942b();
                }
            } else {
                break;
            }
        }
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: A */
    public final BufferedChannel3<E> m10391A() {
        Object obj = f8899q.get(this);
        BufferedChannel3 bufferedChannel3 = (BufferedChannel3) f8897o.get(this);
        if (bufferedChannel3.id > ((BufferedChannel3) obj).id) {
            obj = bufferedChannel3;
        }
        BufferedChannel3 bufferedChannel4 = (BufferedChannel3) f8898p.get(this);
        if (bufferedChannel4.id > ((BufferedChannel3) obj).id) {
            obj = bufferedChannel4;
        }
        return (BufferedChannel3) ConcurrentLinkedList3.m11939b((ConcurrentLinkedList4) obj);
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m10392A0(BufferedChannel3<E> segment, int index, long b10) {
        Object objM10529w = segment.m10529w(index);
        if (!(objM10529w instanceof Waiter2) || b10 < f8894l.get(this) || !segment.m10524r(index, objM10529w, BufferedChannel2.f8930g)) {
            return m10394B0(segment, index, b10);
        }
        if (m10458z0(objM10529w, segment, index)) {
            segment.m10520A(index, BufferedChannel2.f8927d);
            return true;
        }
        segment.m10520A(index, BufferedChannel2.f8933j);
        segment.m10530x(index, false);
        return false;
    }

    /* JADX INFO: renamed from: B */
    public boolean m10393B(Throwable cause, boolean cancel) {
        if (cancel) {
            m10430d0();
        }
        boolean zM14866a = C3056a.m14866a(f8900r, this, BufferedChannel2.f8942s, cause);
        if (cancel) {
            m10431e0();
        } else {
            m10432f0();
        }
        m10399E();
        m10435h0();
        if (zM14866a) {
            m10418U();
        }
        return zM14866a;
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m10394B0(BufferedChannel3<E> segment, int index, long b10) {
        while (true) {
            Object objM10529w = segment.m10529w(index);
            if (objM10529w instanceof Waiter2) {
                if (b10 < f8894l.get(this)) {
                    if (segment.m10524r(index, objM10529w, new WaiterEB((Waiter2) objM10529w))) {
                        return true;
                    }
                } else if (segment.m10524r(index, objM10529w, BufferedChannel2.f8930g)) {
                    if (m10458z0(objM10529w, segment, index)) {
                        segment.m10520A(index, BufferedChannel2.f8927d);
                        return true;
                    }
                    segment.m10520A(index, BufferedChannel2.f8933j);
                    segment.m10530x(index, false);
                    return false;
                }
            } else {
                if (objM10529w == BufferedChannel2.f8933j) {
                    return false;
                }
                if (objM10529w == null) {
                    if (segment.m10524r(index, objM10529w, BufferedChannel2.f8928e)) {
                        return true;
                    }
                } else {
                    if (objM10529w == BufferedChannel2.f8927d || objM10529w == BufferedChannel2.f8931h || objM10529w == BufferedChannel2.f8932i || objM10529w == BufferedChannel2.f8934k || objM10529w == BufferedChannel2.m10498z()) {
                        return true;
                    }
                    if (objM10529w != BufferedChannel2.f8929f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objM10529w).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m10395C(long sendersCur) {
        m10448r0(m10397D(sendersCur));
    }

    /* JADX INFO: renamed from: C0 */
    public final Object m10396C0(BufferedChannel3<E> segment, int index, long r10, Object waiter) {
        Object objM10529w = segment.m10529w(index);
        if (objM10529w == null) {
            if (r10 >= (f8893k.get(this) & 1152921504606846975L)) {
                if (waiter == null) {
                    return BufferedChannel2.f8937n;
                }
                if (segment.m10524r(index, objM10529w, waiter)) {
                    m10403G();
                    return BufferedChannel2.f8936m;
                }
            }
        } else if (objM10529w == BufferedChannel2.f8927d && segment.m10524r(index, objM10529w, BufferedChannel2.f8932i)) {
            m10403G();
            return segment.m10531y(index);
        }
        return m10398D0(segment, index, r10, waiter);
    }

    /* JADX INFO: renamed from: D */
    public final BufferedChannel3<E> m10397D(long sendersCur) {
        BufferedChannel3<E> bufferedChannel3M10391A = m10391A();
        if (mo10425a0()) {
            long jM10429c0 = m10429c0(bufferedChannel3M10391A);
            if (jM10429c0 != -1) {
                m10401F(jM10429c0);
            }
        }
        m10457z(bufferedChannel3M10391A, sendersCur);
        return bufferedChannel3M10391A;
    }

    /* JADX INFO: renamed from: D0 */
    public final Object m10398D0(BufferedChannel3<E> segment, int index, long r10, Object waiter) {
        while (true) {
            Object objM10529w = segment.m10529w(index);
            if (objM10529w == null || objM10529w == BufferedChannel2.f8928e) {
                if (r10 < (f8893k.get(this) & 1152921504606846975L)) {
                    if (segment.m10524r(index, objM10529w, BufferedChannel2.f8931h)) {
                        m10403G();
                        return BufferedChannel2.f8938o;
                    }
                } else {
                    if (waiter == null) {
                        return BufferedChannel2.f8937n;
                    }
                    if (segment.m10524r(index, objM10529w, waiter)) {
                        m10403G();
                        return BufferedChannel2.f8936m;
                    }
                }
            } else {
                if (objM10529w != BufferedChannel2.f8927d) {
                    if (objM10529w != BufferedChannel2.f8933j && objM10529w != BufferedChannel2.f8931h) {
                        if (objM10529w == BufferedChannel2.m10498z()) {
                            m10403G();
                            return BufferedChannel2.f8938o;
                        }
                        if (objM10529w != BufferedChannel2.f8930g && segment.m10524r(index, objM10529w, BufferedChannel2.f8929f)) {
                            boolean z9 = objM10529w instanceof WaiterEB;
                            if (z9) {
                                objM10529w = ((WaiterEB) objM10529w).waiter;
                            }
                            if (m10458z0(objM10529w, segment, index)) {
                                segment.m10520A(index, BufferedChannel2.f8932i);
                                m10403G();
                                return segment.m10531y(index);
                            }
                            segment.m10520A(index, BufferedChannel2.f8933j);
                            segment.m10530x(index, false);
                            if (z9) {
                                m10403G();
                            }
                            return BufferedChannel2.f8938o;
                        }
                    }
                    return BufferedChannel2.f8938o;
                }
                if (segment.m10524r(index, objM10529w, BufferedChannel2.f8932i)) {
                    m10403G();
                    return segment.m10531y(index);
                }
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m10399E() {
        mo10443m();
    }

    /* JADX INFO: renamed from: E0 */
    public final int m10400E0(BufferedChannel3<E> segment, int index, E element, long s10, Object waiter, boolean closed) {
        segment.m10521B(index, element);
        if (closed) {
            return m10402F0(segment, index, element, s10, waiter, closed);
        }
        Object objM10529w = segment.m10529w(index);
        if (objM10529w == null) {
            if (m10453x(s10)) {
                if (segment.m10524r(index, null, BufferedChannel2.f8927d)) {
                    return 1;
                }
            } else {
                if (waiter == null) {
                    return 3;
                }
                if (segment.m10524r(index, null, waiter)) {
                    return 2;
                }
            }
        } else if (objM10529w instanceof Waiter2) {
            segment.m10525s(index);
            if (m10456y0(objM10529w, element)) {
                segment.m10520A(index, BufferedChannel2.f8932i);
                m10442l0();
                return 0;
            }
            if (segment.m10526t(index, BufferedChannel2.f8934k) != BufferedChannel2.f8934k) {
                segment.m10530x(index, true);
            }
            return 5;
        }
        return m10402F0(segment, index, element, s10, waiter, closed);
    }

    /* JADX INFO: renamed from: F */
    public final void m10401F(long globalCellIndex) {
        OnUndeliveredElement onUndeliveredElementM12022d;
        BufferedChannel3<E> bufferedChannel3 = (BufferedChannel3) f8898p.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f8894l;
            long j10 = atomicLongFieldUpdater.get(this);
            if (globalCellIndex < Math.max(((long) this.capacity) + j10, m10410K())) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j10, j10 + 1)) {
                int i10 = BufferedChannel2.f8925b;
                long j11 = j10 / ((long) i10);
                int i11 = (int) (j10 % ((long) i10));
                if (bufferedChannel3.id != j11) {
                    BufferedChannel3<E> bufferedChannel3M10407I = m10407I(j11, bufferedChannel3);
                    if (bufferedChannel3M10407I == null) {
                        continue;
                    } else {
                        bufferedChannel3 = bufferedChannel3M10407I;
                    }
                }
                Object objM10396C0 = m10396C0(bufferedChannel3, i11, j10, null);
                if (objM10396C0 != BufferedChannel2.f8938o) {
                    bufferedChannel3.m11942b();
                    Function1<E, Unit> function1 = this.onUndeliveredElement;
                    if (function1 != null && (onUndeliveredElementM12022d = OnUndeliveredElement2.m12022d(function1, objM10396C0, null, 2, null)) != null) {
                        throw onUndeliveredElementM12022d;
                    }
                } else if (j10 < m10415Q()) {
                    bufferedChannel3.m11942b();
                }
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final int m10402F0(BufferedChannel3<E> segment, int index, E element, long s10, Object waiter, boolean closed) {
        while (true) {
            Object objM10529w = segment.m10529w(index);
            if (objM10529w == null) {
                if (!m10453x(s10) || closed) {
                    if (closed) {
                        if (segment.m10524r(index, null, BufferedChannel2.f8933j)) {
                            segment.m10530x(index, false);
                            return 4;
                        }
                    } else {
                        if (waiter == null) {
                            return 3;
                        }
                        if (segment.m10524r(index, null, waiter)) {
                            return 2;
                        }
                    }
                } else if (segment.m10524r(index, null, BufferedChannel2.f8927d)) {
                    return 1;
                }
            } else {
                if (objM10529w != BufferedChannel2.f8928e) {
                    if (objM10529w == BufferedChannel2.f8934k) {
                        segment.m10525s(index);
                        return 5;
                    }
                    if (objM10529w == BufferedChannel2.f8931h) {
                        segment.m10525s(index);
                        return 5;
                    }
                    if (objM10529w == BufferedChannel2.m10498z()) {
                        segment.m10525s(index);
                        m10399E();
                        return 4;
                    }
                    segment.m10525s(index);
                    if (objM10529w instanceof WaiterEB) {
                        objM10529w = ((WaiterEB) objM10529w).waiter;
                    }
                    if (m10456y0(objM10529w, element)) {
                        segment.m10520A(index, BufferedChannel2.f8932i);
                        m10442l0();
                        return 0;
                    }
                    if (segment.m10526t(index, BufferedChannel2.f8934k) != BufferedChannel2.f8934k) {
                        segment.m10530x(index, true);
                    }
                    return 5;
                }
                if (segment.m10524r(index, objM10529w, BufferedChannel2.f8927d)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m10403G() {
        if (m10427b0()) {
            return;
        }
        BufferedChannel3<E> bufferedChannel3 = (BufferedChannel3) f8899q.get(this);
        while (true) {
            long andIncrement = f8895m.getAndIncrement(this);
            int i10 = BufferedChannel2.f8925b;
            long j10 = andIncrement / ((long) i10);
            if (m10415Q() <= andIncrement) {
                if (bufferedChannel3.id < j10 && bufferedChannel3.m11945e() != 0) {
                    m10434g0(j10, bufferedChannel3);
                }
                m10373T(this, 0L, 1, null);
                return;
            }
            if (bufferedChannel3.id != j10) {
                BufferedChannel3<E> bufferedChannel3M10405H = m10405H(j10, bufferedChannel3, andIncrement);
                if (bufferedChannel3M10405H == null) {
                    continue;
                } else {
                    bufferedChannel3 = bufferedChannel3M10405H;
                }
            }
            if (m10392A0(bufferedChannel3, (int) (andIncrement % ((long) i10)), andIncrement)) {
                m10373T(this, 0L, 1, null);
                return;
            }
            m10373T(this, 0L, 1, null);
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m10404G0(long value) {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f8894l;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (j10 >= value) {
                return;
            }
        } while (!f8894l.compareAndSet(this, j10, value));
    }

    /* JADX INFO: renamed from: H */
    public final BufferedChannel3<E> m10405H(long id, BufferedChannel3<E> startFrom, long currentBufferEndCounter) {
        Object objM11940c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8899q;
        Function2 function2 = (Function2) BufferedChannel2.m10497y();
        loop0: while (true) {
            objM11940c = ConcurrentLinkedList3.m11940c(startFrom, id, function2);
            if (!ConcurrentLinkedList2.m11894c(objM11940c)) {
                ConcurrentLinkedList concurrentLinkedListM11893b = ConcurrentLinkedList2.m11893b(objM11940c);
                while (true) {
                    ConcurrentLinkedList concurrentLinkedList = (ConcurrentLinkedList) atomicReferenceFieldUpdater.get(this);
                    if (concurrentLinkedList.id >= concurrentLinkedListM11893b.id) {
                        break loop0;
                    }
                    if (!concurrentLinkedListM11893b.m11891q()) {
                        break;
                    }
                    if (C3056a.m14866a(atomicReferenceFieldUpdater, this, concurrentLinkedList, concurrentLinkedListM11893b)) {
                        if (!concurrentLinkedList.m11889m()) {
                            break loop0;
                        }
                        concurrentLinkedList.m11950k();
                        break loop0;
                    }
                    if (concurrentLinkedListM11893b.m11889m()) {
                        concurrentLinkedListM11893b.m11950k();
                    }
                }
            } else {
                break;
            }
        }
        if (ConcurrentLinkedList2.m11894c(objM11940c)) {
            m10399E();
            m10434g0(id, startFrom);
            m10373T(this, 0L, 1, null);
            return null;
        }
        BufferedChannel3<E> bufferedChannel3 = (BufferedChannel3) ConcurrentLinkedList2.m11893b(objM11940c);
        long j10 = bufferedChannel3.id;
        if (j10 <= id) {
            return bufferedChannel3;
        }
        int i10 = BufferedChannel2.f8925b;
        if (f8895m.compareAndSet(this, currentBufferEndCounter + 1, ((long) i10) * j10)) {
            m10417S((bufferedChannel3.id * ((long) i10)) - currentBufferEndCounter);
            return null;
        }
        m10373T(this, 0L, 1, null);
        return null;
    }

    /* JADX INFO: renamed from: H0 */
    public final void m10406H0(long value) {
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f8893k;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            j11 = 1152921504606846975L & j10;
            if (j11 >= value) {
                return;
            }
        } while (!f8893k.compareAndSet(this, j10, BufferedChannel2.m10495w(j11, (int) (j10 >> 60))));
    }

    /* JADX INFO: renamed from: I */
    public final BufferedChannel3<E> m10407I(long id, BufferedChannel3<E> startFrom) {
        Object objM11940c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8898p;
        Function2 function2 = (Function2) BufferedChannel2.m10497y();
        loop0: while (true) {
            objM11940c = ConcurrentLinkedList3.m11940c(startFrom, id, function2);
            if (!ConcurrentLinkedList2.m11894c(objM11940c)) {
                ConcurrentLinkedList concurrentLinkedListM11893b = ConcurrentLinkedList2.m11893b(objM11940c);
                while (true) {
                    ConcurrentLinkedList concurrentLinkedList = (ConcurrentLinkedList) atomicReferenceFieldUpdater.get(this);
                    if (concurrentLinkedList.id >= concurrentLinkedListM11893b.id) {
                        break loop0;
                    }
                    if (!concurrentLinkedListM11893b.m11891q()) {
                        break;
                    }
                    if (C3056a.m14866a(atomicReferenceFieldUpdater, this, concurrentLinkedList, concurrentLinkedListM11893b)) {
                        if (!concurrentLinkedList.m11889m()) {
                            break loop0;
                        }
                        concurrentLinkedList.m11950k();
                        break loop0;
                    }
                    if (concurrentLinkedListM11893b.m11889m()) {
                        concurrentLinkedListM11893b.m11950k();
                    }
                }
            } else {
                break;
            }
        }
        if (ConcurrentLinkedList2.m11894c(objM11940c)) {
            m10399E();
            if (startFrom.id * ((long) BufferedChannel2.f8925b) >= m10415Q()) {
                return null;
            }
            startFrom.m11942b();
            return null;
        }
        BufferedChannel3<E> bufferedChannel3 = (BufferedChannel3) ConcurrentLinkedList2.m11893b(objM11940c);
        if (!m10427b0() && id <= m10410K() / ((long) BufferedChannel2.f8925b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f8899q;
            while (true) {
                ConcurrentLinkedList concurrentLinkedList2 = (ConcurrentLinkedList) atomicReferenceFieldUpdater2.get(this);
                if (concurrentLinkedList2.id >= bufferedChannel3.id || !bufferedChannel3.m11891q()) {
                    break;
                }
                if (C3056a.m14866a(atomicReferenceFieldUpdater2, this, concurrentLinkedList2, bufferedChannel3)) {
                    if (!concurrentLinkedList2.m11889m()) {
                        break;
                    }
                    concurrentLinkedList2.m11950k();
                    break;
                }
                if (bufferedChannel3.m11889m()) {
                    bufferedChannel3.m11950k();
                }
            }
        }
        long j10 = bufferedChannel3.id;
        if (j10 <= id) {
            return bufferedChannel3;
        }
        int i10 = BufferedChannel2.f8925b;
        m10404G0(j10 * ((long) i10));
        if (bufferedChannel3.id * ((long) i10) >= m10415Q()) {
            return null;
        }
        bufferedChannel3.m11942b();
        return null;
    }

    /* JADX INFO: renamed from: I0 */
    public final void m10408I0(long globalIndex) {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j11;
        if (m10427b0()) {
            return;
        }
        while (m10410K() <= globalIndex) {
        }
        int i10 = BufferedChannel2.f8926c;
        for (int i11 = 0; i11 < i10; i11++) {
            long jM10410K = m10410K();
            if (jM10410K == (4611686018427387903L & f8896n.get(this)) && jM10410K == m10410K()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f8896n;
        do {
            j10 = atomicLongFieldUpdater2.get(this);
        } while (!atomicLongFieldUpdater2.compareAndSet(this, j10, BufferedChannel2.m10494v(j10 & 4611686018427387903L, true)));
        while (true) {
            long jM10410K2 = m10410K();
            atomicLongFieldUpdater = f8896n;
            long j12 = atomicLongFieldUpdater.get(this);
            long j13 = j12 & 4611686018427387903L;
            boolean z9 = (4611686018427387904L & j12) != 0;
            if (jM10410K2 == j13 && jM10410K2 == m10410K()) {
                break;
            } else if (!z9) {
                atomicLongFieldUpdater.compareAndSet(this, j12, BufferedChannel2.m10494v(j13, true));
            }
        }
        do {
            j11 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, BufferedChannel2.m10494v(j11 & 4611686018427387903L, false)));
    }

    /* JADX INFO: renamed from: J */
    public final BufferedChannel3<E> m10409J(long id, BufferedChannel3<E> startFrom) {
        Object objM11940c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8897o;
        Function2 function2 = (Function2) BufferedChannel2.m10497y();
        loop0: while (true) {
            objM11940c = ConcurrentLinkedList3.m11940c(startFrom, id, function2);
            if (!ConcurrentLinkedList2.m11894c(objM11940c)) {
                ConcurrentLinkedList concurrentLinkedListM11893b = ConcurrentLinkedList2.m11893b(objM11940c);
                while (true) {
                    ConcurrentLinkedList concurrentLinkedList = (ConcurrentLinkedList) atomicReferenceFieldUpdater.get(this);
                    if (concurrentLinkedList.id >= concurrentLinkedListM11893b.id) {
                        break loop0;
                    }
                    if (!concurrentLinkedListM11893b.m11891q()) {
                        break;
                    }
                    if (C3056a.m14866a(atomicReferenceFieldUpdater, this, concurrentLinkedList, concurrentLinkedListM11893b)) {
                        if (!concurrentLinkedList.m11889m()) {
                            break loop0;
                        }
                        concurrentLinkedList.m11950k();
                        break loop0;
                    }
                    if (concurrentLinkedListM11893b.m11889m()) {
                        concurrentLinkedListM11893b.m11950k();
                    }
                }
            } else {
                break;
            }
        }
        if (ConcurrentLinkedList2.m11894c(objM11940c)) {
            m10399E();
            if (startFrom.id * ((long) BufferedChannel2.f8925b) >= m10413O()) {
                return null;
            }
            startFrom.m11942b();
            return null;
        }
        BufferedChannel3<E> bufferedChannel3 = (BufferedChannel3) ConcurrentLinkedList2.m11893b(objM11940c);
        long j10 = bufferedChannel3.id;
        if (j10 <= id) {
            return bufferedChannel3;
        }
        int i10 = BufferedChannel2.f8925b;
        m10406H0(j10 * ((long) i10));
        if (bufferedChannel3.id * ((long) i10) >= m10413O()) {
            return null;
        }
        bufferedChannel3.m11942b();
        return null;
    }

    /* JADX INFO: renamed from: K */
    public final long m10410K() {
        return f8895m.get(this);
    }

    /* JADX INFO: renamed from: L */
    public final Throwable m10411L() {
        return (Throwable) f8900r.get(this);
    }

    /* JADX INFO: renamed from: M */
    public final Throwable m10412M() {
        Throwable thM10411L = m10411L();
        return thM10411L == null ? new Channel5("Channel was closed") : thM10411L;
    }

    /* JADX INFO: renamed from: O */
    public final long m10413O() {
        return f8894l.get(this);
    }

    /* JADX INFO: renamed from: P */
    public final Throwable m10414P() {
        Throwable thM10411L = m10411L();
        return thM10411L == null ? new Channel6("Channel was closed") : thM10411L;
    }

    /* JADX INFO: renamed from: Q */
    public final long m10415Q() {
        return f8893k.get(this) & 1152921504606846975L;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m10416R() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8898p;
            BufferedChannel3<E> bufferedChannel3M10407I = (BufferedChannel3) atomicReferenceFieldUpdater.get(this);
            long jM10413O = m10413O();
            if (m10415Q() <= jM10413O) {
                return false;
            }
            int i10 = BufferedChannel2.f8925b;
            long j10 = jM10413O / ((long) i10);
            if (bufferedChannel3M10407I.id == j10 || (bufferedChannel3M10407I = m10407I(j10, bufferedChannel3M10407I)) != null) {
                bufferedChannel3M10407I.m11942b();
                if (m10419V(bufferedChannel3M10407I, (int) (jM10413O % ((long) i10)), jM10413O)) {
                    return true;
                }
                f8894l.compareAndSet(this, jM10413O, jM10413O + 1);
            } else if (((BufferedChannel3) atomicReferenceFieldUpdater.get(this)).id < j10) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m10417S(long nAttempts) {
        if ((f8896n.addAndGet(this, nAttempts) & 4611686018427387904L) != 0) {
            while ((f8896n.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m10418U() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8901s;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!C3056a.m14866a(atomicReferenceFieldUpdater, this, obj, obj == null ? BufferedChannel2.f8940q : BufferedChannel2.f8941r));
        if (obj == null) {
            return;
        }
        ((Function1) obj).invoke(m10411L());
    }

    /* JADX INFO: renamed from: V */
    public final boolean m10419V(BufferedChannel3<E> segment, int index, long globalIndex) {
        Object objM10529w;
        do {
            objM10529w = segment.m10529w(index);
            if (objM10529w != null && objM10529w != BufferedChannel2.f8928e) {
                if (objM10529w == BufferedChannel2.f8927d) {
                    return true;
                }
                if (objM10529w == BufferedChannel2.f8933j || objM10529w == BufferedChannel2.m10498z() || objM10529w == BufferedChannel2.f8932i || objM10529w == BufferedChannel2.f8931h) {
                    return false;
                }
                if (objM10529w == BufferedChannel2.f8930g) {
                    return true;
                }
                return objM10529w != BufferedChannel2.f8929f && globalIndex == m10413O();
            }
        } while (!segment.m10524r(index, objM10529w, BufferedChannel2.f8931h));
        m10403G();
        return false;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m10420W(long sendersAndCloseStatusCur, boolean isClosedForReceive) {
        int i10 = (int) (sendersAndCloseStatusCur >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            m10397D(sendersAndCloseStatusCur & 1152921504606846975L);
            if (isClosedForReceive && m10416R()) {
                return false;
            }
        } else {
            if (i10 != 3) {
                throw new IllegalStateException(("unexpected close status: " + i10).toString());
            }
            m10395C(sendersAndCloseStatusCur & 1152921504606846975L);
        }
        return true;
    }

    /* JADX INFO: renamed from: X */
    public boolean m10421X() {
        return m10422Y(f8893k.get(this));
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m10422Y(long j10) {
        return m10420W(j10, true);
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m10423Z(long j10) {
        return m10420W(j10, false);
    }

    @Override // p179R8.Channel8
    /* JADX INFO: renamed from: a */
    public Object mo10424a(E e10, Continuation<? super Unit> continuation) {
        return m10389v0(this, e10, continuation);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean mo10425a0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p179R8.Channel7
    /* JADX INFO: renamed from: b */
    public Object mo10426b() {
        BufferedChannel3 bufferedChannel3;
        long j10 = f8894l.get(this);
        long j11 = f8893k.get(this);
        if (m10422Y(j11)) {
            return Channel4.INSTANCE.m10516a(m10411L());
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            return Channel4.INSTANCE.m10517b();
        }
        Object obj = BufferedChannel2.f8934k;
        BufferedChannel3 bufferedChannel4 = (BufferedChannel3) f8898p.get(this);
        while (!m10421X()) {
            long andIncrement = f8894l.getAndIncrement(this);
            int i10 = BufferedChannel2.f8925b;
            long j12 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (bufferedChannel4.id != j12) {
                BufferedChannel3 bufferedChannel3M10407I = m10407I(j12, bufferedChannel4);
                if (bufferedChannel3M10407I == null) {
                    continue;
                } else {
                    bufferedChannel3 = bufferedChannel3M10407I;
                }
            } else {
                bufferedChannel3 = bufferedChannel4;
            }
            Object objM10396C0 = m10396C0(bufferedChannel3, i11, andIncrement, obj);
            if (objM10396C0 == BufferedChannel2.f8936m) {
                Waiter2 waiter2 = obj instanceof Waiter2 ? (Waiter2) obj : null;
                if (waiter2 != null) {
                    m10445n0(waiter2, bufferedChannel3, i11);
                }
                m10408I0(andIncrement);
                bufferedChannel3.m11890p();
                return Channel4.INSTANCE.m10517b();
            }
            if (objM10396C0 != BufferedChannel2.f8938o) {
                if (objM10396C0 == BufferedChannel2.f8937n) {
                    throw new IllegalStateException("unexpected".toString());
                }
                bufferedChannel3.m11942b();
                return Channel4.INSTANCE.m10518c(objM10396C0);
            }
            if (andIncrement < m10415Q()) {
                bufferedChannel3.m11942b();
            }
            bufferedChannel4 = bufferedChannel3;
        }
        return Channel4.INSTANCE.m10516a(m10411L());
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m10427b0() {
        long jM10410K = m10410K();
        return jM10410K == 0 || jM10410K == LocationRequestCompat.PASSIVE_INTERVAL;
    }

    @Override // p179R8.Channel7
    /* JADX INFO: renamed from: c */
    public Object mo10428c(Continuation<? super Channel4<? extends E>> continuation) {
        return m10382p0(this, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c0 */
    public final long m10429c0(BufferedChannel3<E> lastSegment) {
        do {
            int i10 = BufferedChannel2.f8925b;
            while (true) {
                i10--;
                if (-1 < i10) {
                    long j10 = (lastSegment.id * ((long) BufferedChannel2.f8925b)) + ((long) i10);
                    if (j10 >= m10413O()) {
                        while (true) {
                            Object objM10529w = lastSegment.m10529w(i10);
                            if (objM10529w != null && objM10529w != BufferedChannel2.f8928e) {
                                if (objM10529w != BufferedChannel2.f8927d) {
                                    break;
                                }
                                return j10;
                            }
                            if (lastSegment.m10524r(i10, objM10529w, BufferedChannel2.m10498z())) {
                                lastSegment.m11890p();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            lastSegment = (BufferedChannel3) lastSegment.m11947g();
        } while (lastSegment != null);
        return -1L;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m10430d0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f8893k;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, BufferedChannel2.m10495w(1152921504606846975L & j10, 1)));
    }

    /* JADX INFO: renamed from: e0 */
    public final void m10431e0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f8893k;
        do {
            j10 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, BufferedChannel2.m10495w(1152921504606846975L & j10, 3)));
    }

    /* JADX INFO: renamed from: f0 */
    public final void m10432f0() {
        long j10;
        long jM10495w;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f8893k;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 >> 60);
            if (i10 == 0) {
                jM10495w = BufferedChannel2.m10495w(j10 & 1152921504606846975L, 2);
            } else if (i10 != 1) {
                return;
            } else {
                jM10495w = BufferedChannel2.m10495w(j10 & 1152921504606846975L, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, jM10495w));
    }

    @Override // p179R8.Channel8
    /* JADX INFO: renamed from: g */
    public boolean mo10433g(Throwable cause) {
        return m10393B(cause, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g0 */
    public final void m10434g0(long id, BufferedChannel3<E> startFrom) {
        BufferedChannel3<E> bufferedChannel3;
        BufferedChannel3<E> bufferedChannel4;
        while (startFrom.id < id && (bufferedChannel4 = (BufferedChannel3) startFrom.m11945e()) != null) {
            startFrom = bufferedChannel4;
        }
        while (true) {
            if (!startFrom.mo11888h() || (bufferedChannel3 = (BufferedChannel3) startFrom.m11945e()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8899q;
                while (true) {
                    ConcurrentLinkedList concurrentLinkedList = (ConcurrentLinkedList) atomicReferenceFieldUpdater.get(this);
                    if (concurrentLinkedList.id >= startFrom.id) {
                        return;
                    }
                    if (!startFrom.m11891q()) {
                        break;
                    }
                    if (C3056a.m14866a(atomicReferenceFieldUpdater, this, concurrentLinkedList, startFrom)) {
                        if (concurrentLinkedList.m11889m()) {
                            concurrentLinkedList.m11950k();
                            return;
                        }
                        return;
                    } else if (startFrom.m11889m()) {
                        startFrom.m11950k();
                    }
                }
            } else {
                startFrom = bufferedChannel3;
            }
        }
    }

    @Override // p179R8.Channel7
    /* JADX INFO: renamed from: i */
    public final void mo10436i(CancellationException cause) {
        m10455y(cause);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m10437i0(CancellableContinuation2<? super Channel4<? extends E>> cont) {
        Result2.Companion companion = Result2.INSTANCE;
        cont.resumeWith(Result2.m27668a(Channel4.m10506b(Channel4.INSTANCE.m10516a(m10411L()))));
    }

    @Override // p179R8.Channel7
    public Channel2<E> iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: j0 */
    public final Object m10438j0(E e10, Continuation<? super Unit> continuation) {
        OnUndeliveredElement onUndeliveredElementM12022d;
        CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m33855c(continuation), 1);
        cancellableContinuationImpl5.m9995z();
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 == null || (onUndeliveredElementM12022d = OnUndeliveredElement2.m12022d(function1, e10, null, 2, null)) == null) {
            Throwable thM10414P = m10414P();
            Result2.Companion companion = Result2.INSTANCE;
            cancellableContinuationImpl5.resumeWith(Result2.m27668a(Result3.m27672a(thM10414P)));
        } else {
            C8050b.m27653a(onUndeliveredElementM12022d, m10414P());
            Result2.Companion companion2 = Result2.INSTANCE;
            cancellableContinuationImpl5.resumeWith(Result2.m27668a(Result3.m27672a(onUndeliveredElementM12022d)));
        }
        Object objM9992w = cancellableContinuationImpl5.m9992w();
        if (objM9992w == Intrinsics2.m33856d()) {
            DebugProbes2.m34396c(continuation);
        }
        return objM9992w == Intrinsics2.m33856d() ? objM9992w : Unit.f31232a;
    }

    @Override // p179R8.Channel8
    /* JADX INFO: renamed from: k */
    public void mo10439k(Function1<? super Throwable, Unit> handler) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8901s;
        if (C3056a.m14866a(atomicReferenceFieldUpdater, this, null, handler)) {
            return;
        }
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != BufferedChannel2.f8940q) {
                if (obj == BufferedChannel2.f8941r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!C3056a.m14866a(f8901s, this, BufferedChannel2.f8940q, BufferedChannel2.f8941r));
        handler.invoke(m10411L());
    }

    /* JADX INFO: renamed from: k0 */
    public final void m10440k0(E element, CancellableContinuation2<? super Unit> cont) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 != null) {
            OnUndeliveredElement2.m12020b(function1, element, cont.getContext());
        }
        Throwable thM10414P = m10414P();
        Result2.Companion companion = Result2.INSTANCE;
        cont.resumeWith(Result2.m27668a(Result3.m27672a(thM10414P)));
    }

    @Override // p179R8.Channel8
    /* JADX INFO: renamed from: l */
    public Object mo10441l(E element) {
        BufferedChannel3 bufferedChannel3;
        if (m10454x0(f8893k.get(this))) {
            return Channel4.INSTANCE.m10517b();
        }
        Object obj = BufferedChannel2.f8933j;
        BufferedChannel3 bufferedChannel4 = (BufferedChannel3) f8897o.get(this);
        while (true) {
            long andIncrement = f8893k.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zM10423Z = m10423Z(andIncrement);
            int i10 = BufferedChannel2.f8925b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (bufferedChannel4.id != j11) {
                BufferedChannel3 bufferedChannel3M10409J = m10409J(j11, bufferedChannel4);
                if (bufferedChannel3M10409J != null) {
                    bufferedChannel3 = bufferedChannel3M10409J;
                } else if (zM10423Z) {
                    break;
                }
            } else {
                bufferedChannel3 = bufferedChannel4;
            }
            int iM10400E0 = m10400E0(bufferedChannel3, i11, element, j10, obj, zM10423Z);
            if (iM10400E0 == 0) {
                bufferedChannel3.m11942b();
            } else if (iM10400E0 != 1) {
                if (iM10400E0 == 2) {
                    if (zM10423Z) {
                        bufferedChannel3.m11890p();
                        break;
                    }
                    Waiter2 waiter2 = obj instanceof Waiter2 ? (Waiter2) obj : null;
                    if (waiter2 != null) {
                        m10446o0(waiter2, bufferedChannel3, i11);
                    }
                    bufferedChannel3.m11890p();
                    return Channel4.INSTANCE.m10517b();
                }
                if (iM10400E0 == 3) {
                    throw new IllegalStateException("unexpected".toString());
                }
                if (iM10400E0 == 4) {
                    if (j10 >= m10413O()) {
                        break;
                    }
                    bufferedChannel3.m11942b();
                    break;
                }
                if (iM10400E0 == 5) {
                    bufferedChannel3.m11942b();
                }
                bufferedChannel4 = bufferedChannel3;
            }
            return Channel4.INSTANCE.m10518c(Unit.f31232a);
        }
        return Channel4.INSTANCE.m10516a(m10414P());
    }

    @Override // p179R8.Channel8
    /* JADX INFO: renamed from: m */
    public boolean mo10443m() {
        return m10423Z(f8893k.get(this));
    }

    /* JADX INFO: renamed from: n0 */
    public final void m10445n0(Waiter2 waiter2, BufferedChannel3<E> bufferedChannel3, int i10) {
        m10444m0();
        waiter2.mo9869b(bufferedChannel3, i10);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m10446o0(Waiter2 waiter2, BufferedChannel3<E> bufferedChannel3, int i10) {
        waiter2.mo9869b(bufferedChannel3, i10 + BufferedChannel2.f8925b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q0 */
    public final Object m10447q0(BufferedChannel3<E> bufferedChannel3, int i10, long j10, Continuation<? super Channel4<? extends E>> continuation) throws Throwable {
        e eVar;
        Channel4 channel4M10506b;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i11 = eVar.f8923n;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                eVar.f8923n = i11 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, continuation);
            }
        } else {
            eVar = new e(this, continuation);
        }
        Object objM9992w = eVar.f8921l;
        Object objM33856d = Intrinsics2.m33856d();
        int i12 = eVar.f8923n;
        if (i12 == 0) {
            Result3.m27673b(objM9992w);
            eVar.f8917e = this;
            eVar.f8918i = bufferedChannel3;
            eVar.f8919j = i10;
            eVar.f8920k = j10;
            eVar.f8923n = 1;
            CancellableContinuationImpl5 cancellableContinuationImpl5M10009b = CancellableContinuation3.m10009b(IntrinsicsJvm.m33855c(eVar));
            try {
                Intrinsics3.m34265e(cancellableContinuationImpl5M10009b, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel.receiveCatchingOnNoWaiterSuspend_GKJJFZk$lambda$35>>");
                BufferedChannel4 bufferedChannel4 = new BufferedChannel4(cancellableContinuationImpl5M10009b);
                Object objM10396C0 = m10396C0(bufferedChannel3, i10, j10, bufferedChannel4);
                if (objM10396C0 != BufferedChannel2.f8936m) {
                    Function1<Throwable, Unit> function1M12019a = null;
                    if (objM10396C0 == BufferedChannel2.f8938o) {
                        if (j10 < m10415Q()) {
                            bufferedChannel3.m11942b();
                        }
                        BufferedChannel3 bufferedChannel5 = (BufferedChannel3) f8898p.get(this);
                        while (true) {
                            if (m10421X()) {
                                m10437i0(cancellableContinuationImpl5M10009b);
                                break;
                            }
                            long andIncrement = f8894l.getAndIncrement(this);
                            int i13 = BufferedChannel2.f8925b;
                            long j11 = andIncrement / ((long) i13);
                            int i14 = (int) (andIncrement % ((long) i13));
                            if (bufferedChannel5.id != j11) {
                                BufferedChannel3 bufferedChannel3M10407I = m10407I(j11, bufferedChannel5);
                                if (bufferedChannel3M10407I != null) {
                                    bufferedChannel5 = bufferedChannel3M10407I;
                                }
                            }
                            Object objM10396C1 = m10396C0(bufferedChannel5, i14, andIncrement, bufferedChannel4);
                            if (objM10396C1 == BufferedChannel2.f8936m) {
                                m10445n0(bufferedChannel4, bufferedChannel5, i14);
                                break;
                            }
                            if (objM10396C1 == BufferedChannel2.f8938o) {
                                if (andIncrement < m10415Q()) {
                                    bufferedChannel5.m11942b();
                                }
                            } else {
                                if (objM10396C1 == BufferedChannel2.f8937n) {
                                    throw new IllegalStateException("unexpected".toString());
                                }
                                bufferedChannel5.m11942b();
                                channel4M10506b = Channel4.m10506b(Channel4.INSTANCE.m10518c(objM10396C1));
                                Function1<E, Unit> function1 = this.onUndeliveredElement;
                                if (function1 != null) {
                                    function1M12019a = OnUndeliveredElement2.m12019a(function1, objM10396C1, cancellableContinuationImpl5M10009b.getContext());
                                }
                            }
                        }
                    } else {
                        bufferedChannel3.m11942b();
                        channel4M10506b = Channel4.m10506b(Channel4.INSTANCE.m10518c(objM10396C0));
                        Function1<E, Unit> function2 = this.onUndeliveredElement;
                        if (function2 != null) {
                            function1M12019a = OnUndeliveredElement2.m12019a(function2, objM10396C0, cancellableContinuationImpl5M10009b.getContext());
                        }
                    }
                    cancellableContinuationImpl5M10009b.mo9963h(channel4M10506b, function1M12019a);
                    break;
                }
                m10445n0(bufferedChannel4, bufferedChannel3, i10);
                objM9992w = cancellableContinuationImpl5M10009b.m9992w();
                if (objM9992w == Intrinsics2.m33856d()) {
                    DebugProbes2.m34396c(eVar);
                }
                if (objM9992w == objM33856d) {
                    return objM33856d;
                }
            } catch (Throwable th) {
                cancellableContinuationImpl5M10009b.m9975I();
                throw th;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Result3.m27673b(objM9992w);
        }
        return ((Channel4) objM9992w).getHolder();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r0 */
    public final void m10448r0(BufferedChannel3<E> lastSegment) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        OnUndeliveredElement onUndeliveredElementM12021c = null;
        Object objM11968b = InlineList.m11968b(null, 1, null);
        loop0: do {
            for (int i10 = BufferedChannel2.f8925b - 1; -1 < i10; i10--) {
                long j10 = (lastSegment.id * ((long) BufferedChannel2.f8925b)) + ((long) i10);
                while (true) {
                    Object objM10529w = lastSegment.m10529w(i10);
                    if (objM10529w == BufferedChannel2.f8932i) {
                        break loop0;
                    }
                    if (objM10529w != BufferedChannel2.f8927d) {
                        if (objM10529w != BufferedChannel2.f8928e && objM10529w != null) {
                            if (!(objM10529w instanceof Waiter2) && !(objM10529w instanceof WaiterEB)) {
                                if (objM10529w != BufferedChannel2.f8930g && objM10529w != BufferedChannel2.f8929f) {
                                    if (objM10529w != BufferedChannel2.f8930g) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j10 < m10413O()) {
                                    break loop0;
                                }
                                Waiter2 waiter2 = objM10529w instanceof WaiterEB ? ((WaiterEB) objM10529w).waiter : (Waiter2) objM10529w;
                                if (lastSegment.m10524r(i10, objM10529w, BufferedChannel2.m10498z())) {
                                    if (function1 != null) {
                                        onUndeliveredElementM12021c = OnUndeliveredElement2.m12021c(function1, lastSegment.m10528v(i10), onUndeliveredElementM12021c);
                                    }
                                    objM11968b = InlineList.m11969c(objM11968b, waiter2);
                                    lastSegment.m10525s(i10);
                                    lastSegment.m11890p();
                                    break;
                                }
                            }
                        } else {
                            if (lastSegment.m10524r(i10, objM10529w, BufferedChannel2.m10498z())) {
                                lastSegment.m11890p();
                                break;
                            }
                        }
                    } else {
                        if (j10 < m10413O()) {
                            break loop0;
                        }
                        if (lastSegment.m10524r(i10, objM10529w, BufferedChannel2.m10498z())) {
                            if (function1 != null) {
                                onUndeliveredElementM12021c = OnUndeliveredElement2.m12021c(function1, lastSegment.m10528v(i10), onUndeliveredElementM12021c);
                            }
                            lastSegment.m10525s(i10);
                            lastSegment.m11890p();
                            break;
                        }
                    }
                }
            }
            lastSegment = (BufferedChannel3) lastSegment.m11947g();
        } while (lastSegment != null);
        if (objM11968b != null) {
            if (objM11968b instanceof ArrayList) {
                Intrinsics3.m34265e(objM11968b, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
                ArrayList arrayList = (ArrayList) objM11968b;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    m10450t0((Waiter2) arrayList.get(size));
                }
            } else {
                m10450t0((Waiter2) objM11968b);
            }
        }
        if (onUndeliveredElementM12021c != null) {
            throw onUndeliveredElementM12021c;
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m10449s0(Waiter2 waiter2) {
        m10451u0(waiter2, true);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m10450t0(Waiter2 waiter2) {
        m10451u0(waiter2, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i10 = (int) (f8893k.get(this) >> 60);
        if (i10 == 2) {
            sb.append("closed,");
        } else if (i10 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.capacity + CoreConstants.COMMA_CHAR);
        sb.append("data=[");
        int i11 = 0;
        List listM28627p = Collections4.m28627p(f8898p.get(this), f8897o.get(this), f8899q.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM28627p) {
            if (((BufferedChannel3) obj) != BufferedChannel2.f8924a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((BufferedChannel3) next).id;
            do {
                Object next2 = it.next();
                long j11 = ((BufferedChannel3) next2).id;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        BufferedChannel3 bufferedChannel3 = (BufferedChannel3) next;
        long jM10413O = m10413O();
        long jM10415Q = m10415Q();
        loop2: while (true) {
            int i12 = BufferedChannel2.f8925b;
            for (int i13 = i11; i13 < i12; i13++) {
                long j12 = (bufferedChannel3.id * ((long) BufferedChannel2.f8925b)) + ((long) i13);
                if (j12 >= jM10415Q && j12 >= jM10413O) {
                    break loop2;
                }
                Object objM10529w = bufferedChannel3.m10529w(i13);
                Object objM10528v = bufferedChannel3.m10528v(i13);
                if (objM10529w instanceof CancellableContinuation2) {
                    string = (j12 >= jM10413O || j12 < jM10415Q) ? (j12 >= jM10415Q || j12 < jM10413O) ? "cont" : "send" : "receive";
                } else if (objM10529w instanceof Select2) {
                    string = (j12 >= jM10413O || j12 < jM10415Q) ? (j12 >= jM10415Q || j12 < jM10413O) ? "select" : "onSend" : "onReceive";
                } else if (objM10529w instanceof BufferedChannel4) {
                    string = "receiveCatching";
                } else if (objM10529w instanceof b) {
                    string = "sendBroadcast";
                } else if (objM10529w instanceof WaiterEB) {
                    string = "EB(" + objM10529w + CoreConstants.RIGHT_PARENTHESIS_CHAR;
                } else if (Intrinsics3.m34262b(objM10529w, BufferedChannel2.f8929f) || Intrinsics3.m34262b(objM10529w, BufferedChannel2.f8930g)) {
                    string = "resuming_sender";
                } else {
                    if (objM10529w != null && !Intrinsics3.m34262b(objM10529w, BufferedChannel2.f8928e) && !Intrinsics3.m34262b(objM10529w, BufferedChannel2.f8932i) && !Intrinsics3.m34262b(objM10529w, BufferedChannel2.f8931h) && !Intrinsics3.m34262b(objM10529w, BufferedChannel2.f8934k) && !Intrinsics3.m34262b(objM10529w, BufferedChannel2.f8933j) && !Intrinsics3.m34262b(objM10529w, BufferedChannel2.m10498z())) {
                        string = objM10529w.toString();
                    }
                }
                if (objM10528v != null) {
                    sb.append(CoreConstants.LEFT_PARENTHESIS_CHAR + string + CoreConstants.COMMA_CHAR + objM10528v + "),");
                } else {
                    sb.append(string + CoreConstants.COMMA_CHAR);
                }
            }
            bufferedChannel3 = (BufferedChannel3) bufferedChannel3.m11945e();
            if (bufferedChannel3 == null) {
                break;
            }
            i11 = 0;
        }
        if (_Strings.m8828k1(sb) == ',') {
            Intrinsics3.m34266f(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u0 */
    public final void m10451u0(Waiter2 waiter2, boolean z9) {
        if (waiter2 instanceof b) {
            CancellableContinuation2<Boolean> cancellableContinuation2M10468a = ((b) waiter2).m10468a();
            Result2.Companion companion = Result2.INSTANCE;
            cancellableContinuation2M10468a.resumeWith(Result2.m27668a(Boolean.FALSE));
            return;
        }
        if (waiter2 instanceof CancellableContinuation2) {
            Continuation continuation = (Continuation) waiter2;
            Result2.Companion companion2 = Result2.INSTANCE;
            continuation.resumeWith(Result2.m27668a(Result3.m27672a(z9 ? m10412M() : m10414P())));
        } else if (waiter2 instanceof BufferedChannel4) {
            CancellableContinuationImpl5<Channel4<? extends E>> cancellableContinuationImpl5 = ((BufferedChannel4) waiter2).cont;
            Result2.Companion companion3 = Result2.INSTANCE;
            cancellableContinuationImpl5.resumeWith(Result2.m27668a(Channel4.m10506b(Channel4.INSTANCE.m10516a(m10411L()))));
        } else if (waiter2 instanceof a) {
            ((a) waiter2).m10467j();
        } else {
            if (waiter2 instanceof Select2) {
                ((Select2) waiter2).mo13617a(this, BufferedChannel2.m10498z());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + waiter2).toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x011c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0126  */
    /* JADX INFO: renamed from: w0 */
    public final Object m10452w0(BufferedChannel3<E> bufferedChannel3, int i10, E e10, long j10, Continuation<? super Unit> continuation) {
        Object objM27668a;
        Object objM9992w;
        BufferedChannel3 bufferedChannel4;
        CancellableContinuationImpl5 cancellableContinuationImpl5M10009b = CancellableContinuation3.m10009b(IntrinsicsJvm.m33855c(continuation));
        try {
            int iM10400E0 = m10400E0(bufferedChannel3, i10, e10, j10, cancellableContinuationImpl5M10009b, false);
            if (iM10400E0 == 0) {
                bufferedChannel3.m11942b();
                Result2.Companion companion = Result2.INSTANCE;
                objM27668a = Result2.m27668a(Unit.f31232a);
            } else {
                if (iM10400E0 != 1) {
                    if (iM10400E0 != 2) {
                        if (iM10400E0 != 4) {
                            if (iM10400E0 != 5) {
                                throw new IllegalStateException("unexpected".toString());
                            }
                            bufferedChannel3.m11942b();
                            BufferedChannel3 bufferedChannel5 = (BufferedChannel3) f8897o.get(this);
                            while (true) {
                                long andIncrement = f8893k.getAndIncrement(this);
                                long j11 = andIncrement & 1152921504606846975L;
                                boolean zM10423Z = m10423Z(andIncrement);
                                int i11 = BufferedChannel2.f8925b;
                                long j12 = j11 / ((long) i11);
                                int i12 = (int) (j11 % ((long) i11));
                                if (bufferedChannel5.id != j12) {
                                    BufferedChannel3 bufferedChannel3M10409J = m10409J(j12, bufferedChannel5);
                                    if (bufferedChannel3M10409J != null) {
                                        bufferedChannel4 = bufferedChannel3M10409J;
                                    } else if (zM10423Z) {
                                    }
                                } else {
                                    bufferedChannel4 = bufferedChannel5;
                                }
                                BufferedChannel3 bufferedChannel6 = bufferedChannel4;
                                int iM10400E1 = m10400E0(bufferedChannel4, i12, e10, j11, cancellableContinuationImpl5M10009b, zM10423Z);
                                if (iM10400E1 == 0) {
                                    bufferedChannel6.m11942b();
                                    Result2.Companion companion2 = Result2.INSTANCE;
                                    objM27668a = Result2.m27668a(Unit.f31232a);
                                } else if (iM10400E1 == 1) {
                                    Result2.Companion companion3 = Result2.INSTANCE;
                                    objM27668a = Result2.m27668a(Unit.f31232a);
                                } else if (iM10400E1 == 2) {
                                    if (!zM10423Z) {
                                        CancellableContinuationImpl5 cancellableContinuationImpl5 = cancellableContinuationImpl5M10009b instanceof Waiter2 ? cancellableContinuationImpl5M10009b : null;
                                        if (cancellableContinuationImpl5 == null) {
                                            break;
                                        }
                                        m10446o0(cancellableContinuationImpl5, bufferedChannel6, i12);
                                        break;
                                    }
                                    bufferedChannel6.m11890p();
                                } else {
                                    if (iM10400E1 == 3) {
                                        throw new IllegalStateException("unexpected".toString());
                                    }
                                    if (iM10400E1 != 4) {
                                        if (iM10400E1 == 5) {
                                            bufferedChannel6.m11942b();
                                        }
                                        bufferedChannel5 = bufferedChannel6;
                                    } else if (j11 < m10413O()) {
                                        bufferedChannel6.m11942b();
                                    }
                                }
                            }
                        } else if (j10 < m10413O()) {
                            bufferedChannel3.m11942b();
                        }
                        m10440k0(e10, cancellableContinuationImpl5M10009b);
                        break;
                    } else {
                        m10446o0(cancellableContinuationImpl5M10009b, bufferedChannel3, i10);
                    }
                    objM9992w = cancellableContinuationImpl5M10009b.m9992w();
                    if (objM9992w == Intrinsics2.m33856d()) {
                        DebugProbes2.m34396c(continuation);
                    }
                    if (objM9992w == Intrinsics2.m33856d()) {
                        return objM9992w;
                    }
                    return Unit.f31232a;
                }
                Result2.Companion companion4 = Result2.INSTANCE;
                objM27668a = Result2.m27668a(Unit.f31232a);
            }
            cancellableContinuationImpl5M10009b.resumeWith(objM27668a);
            objM9992w = cancellableContinuationImpl5M10009b.m9992w();
            if (objM9992w == Intrinsics2.m33856d()) {
                DebugProbes2.m34396c(continuation);
            }
            if (objM9992w == Intrinsics2.m33856d()) {
                return objM9992w;
            }
            return Unit.f31232a;
        } catch (Throwable th) {
            cancellableContinuationImpl5M10009b.m9975I();
            throw th;
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m10453x(long curSenders) {
        return curSenders < m10410K() || curSenders < m10413O() + ((long) this.capacity);
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m10454x0(long curSendersAndCloseStatus) {
        if (m10423Z(curSendersAndCloseStatus)) {
            return false;
        }
        return !m10453x(curSendersAndCloseStatus & 1152921504606846975L);
    }

    /* JADX INFO: renamed from: y */
    public boolean m10455y(Throwable cause) {
        if (cause == null) {
            cause = new CancellationException("Channel was cancelled");
        }
        return m10393B(cause, true);
    }

    /* JADX INFO: renamed from: y0 */
    public final boolean m10456y0(Object obj, E e10) {
        if (obj instanceof Select2) {
            return ((Select2) obj).mo13617a(this, e10);
        }
        if (obj instanceof BufferedChannel4) {
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            BufferedChannel4 bufferedChannel4 = (BufferedChannel4) obj;
            CancellableContinuationImpl5<Channel4<? extends E>> cancellableContinuationImpl5 = bufferedChannel4.cont;
            Channel4 channel4M10506b = Channel4.m10506b(Channel4.INSTANCE.m10518c(e10));
            Function1<E, Unit> function1 = this.onUndeliveredElement;
            return BufferedChannel2.m10471B(cancellableContinuationImpl5, channel4M10506b, function1 != null ? OnUndeliveredElement2.m12019a(function1, e10, bufferedChannel4.cont.getContext()) : null);
        }
        if (obj instanceof a) {
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).m10466i(e10);
        }
        if (obj instanceof CancellableContinuation2) {
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            CancellableContinuation2 cancellableContinuation2 = (CancellableContinuation2) obj;
            Function1<E, Unit> function2 = this.onUndeliveredElement;
            return BufferedChannel2.m10471B(cancellableContinuation2, e10, function2 != null ? OnUndeliveredElement2.m12019a(function2, e10, cancellableContinuation2.getContext()) : null);
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public final void m10457z(BufferedChannel3<E> lastSegment, long sendersCounter) {
        Object objM11968b = InlineList.m11968b(null, 1, null);
        loop0: while (lastSegment != null) {
            for (int i10 = BufferedChannel2.f8925b - 1; -1 < i10; i10--) {
                if ((lastSegment.id * ((long) BufferedChannel2.f8925b)) + ((long) i10) < sendersCounter) {
                    break loop0;
                }
                while (true) {
                    Object objM10529w = lastSegment.m10529w(i10);
                    if (objM10529w != null && objM10529w != BufferedChannel2.f8928e) {
                        if (!(objM10529w instanceof WaiterEB)) {
                            if (!(objM10529w instanceof Waiter2)) {
                                break;
                            }
                            if (lastSegment.m10524r(i10, objM10529w, BufferedChannel2.m10498z())) {
                                objM11968b = InlineList.m11969c(objM11968b, objM10529w);
                                lastSegment.m10530x(i10, true);
                                break;
                            }
                        } else {
                            if (lastSegment.m10524r(i10, objM10529w, BufferedChannel2.m10498z())) {
                                objM11968b = InlineList.m11969c(objM11968b, ((WaiterEB) objM10529w).waiter);
                                lastSegment.m10530x(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (lastSegment.m10524r(i10, objM10529w, BufferedChannel2.m10498z())) {
                            lastSegment.m11890p();
                            break;
                        }
                    }
                }
            }
            lastSegment = (BufferedChannel3) lastSegment.m11947g();
        }
        if (objM11968b != null) {
            if (!(objM11968b instanceof ArrayList)) {
                m10449s0((Waiter2) objM11968b);
                return;
            }
            Intrinsics3.m34265e(objM11968b, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ArrayList arrayList = (ArrayList) objM11968b;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m10449s0((Waiter2) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m10458z0(Object obj, BufferedChannel3<E> bufferedChannel3, int i10) {
        if (obj instanceof CancellableContinuation2) {
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return BufferedChannel2.m10472C((CancellableContinuation2) obj, Unit.f31232a, null, 2, null);
        }
        if (obj instanceof Select2) {
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            Select4 select4M13620f = ((Select) obj).m13620f(this, Unit.f31232a);
            if (select4M13620f == Select4.REREGISTER) {
                bufferedChannel3.m10525s(i10);
            }
            return select4M13620f == Select4.SUCCESSFUL;
        }
        if (obj instanceof b) {
            return BufferedChannel2.m10472C(((b) obj).m10468a(), Boolean.TRUE, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX INFO: renamed from: h0 */
    public void m10435h0() {
    }

    /* JADX INFO: renamed from: l0 */
    public void m10442l0() {
    }

    /* JADX INFO: renamed from: m0 */
    public void m10444m0() {
    }
}
