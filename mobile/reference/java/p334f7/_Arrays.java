package p334f7;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p129M8.C1287n;
import p129M8.Sequence2;
import p139N8.Appendable;
import p323e7.Tuples;
import p323e7.Tuples3;
import p488t7.InterfaceC10177a;
import p499u7.KMarkers;
import p552z7.PrimitiveRanges2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.ArrayIterator3;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: f7.m, reason: use source file name */
/* JADX INFO: compiled from: _Arrays.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000æ\u0001\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u001c\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u001a*\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\f\u001a\u00020\u0003*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001c\u0010\u0010\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u0014\u001a\u00020\u0003*\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001c\u0010\u0018\u001a\u00020\u0003*\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001a\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a!\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001c\u0010\u001b\u001a)\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001b\u0010 \u001a\u0004\u0018\u00010\u000f*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b \u0010!\u001a'\u0010\u0000\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0000\u0010\"\u001a\u0019\u0010#\u001a\u00020\u000f*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$\u001a\u0019\u0010%\u001a\u00020\u000f*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000b¢\u0006\u0004\b%\u0010&\u001a\u0019\u0010'\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000f¢\u0006\u0004\b'\u0010(\u001a\u0019\u0010)\u001a\u00020\u000f*\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0013¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010+\u001a\u00020\u000f*\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u0017¢\u0006\u0004\b+\u0010,\u001a\u001f\u0010-\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b-\u0010\u001b\u001a\u0019\u0010.\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000f¢\u0006\u0004\b.\u0010(\u001a\u001f\u0010/\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b/\u0010\u001b\u001a\u0011\u00100\u001a\u00020\u0017*\u00020\u0016¢\u0006\u0004\b0\u00101\u001a!\u00102\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b2\u0010\u001b\u001a-\u00105\u001a\b\u0012\u0004\u0012\u00028\u000004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u00103\u001a\u00020\u000f¢\u0006\u0004\b5\u00106\u001a+\u00108\u001a\b\u0012\u0004\u0012\u00028\u000004\"\b\b\u0000\u0010\u0000*\u000207*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b8\u00109\u001a?\u0010<\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0014*\n\u0012\u0006\b\u0000\u0012\u00028\u00010:\"\b\b\u0001\u0010\u0000*\u000207*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00010\u00012\u0006\u0010;\u001a\u00028\u0000¢\u0006\u0004\b<\u0010=\u001a\u001f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000704*\u00020\u00062\u0006\u00103\u001a\u00020\u000f¢\u0006\u0004\b>\u0010?\u001a-\u0010@\u001a\b\u0012\u0004\u0012\u00028\u000004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u00103\u001a\u00020\u000f¢\u0006\u0004\b@\u00106\u001a\u001d\u0010B\u001a\u00020A\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bB\u0010C\u001aC\u0010G\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010F\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Dj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`E¢\u0006\u0004\bG\u0010H\u001aA\u0010I\u001a\b\u0012\u0004\u0012\u00028\u000004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010F\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Dj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`E¢\u0006\u0004\bI\u0010J\u001a9\u0010K\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010\u0014*\n\u0012\u0006\b\u0000\u0012\u00028\u00000:*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010;\u001a\u00028\u0001¢\u0006\u0004\bK\u0010=\u001a+\u0010L\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0014*\n\u0012\u0006\b\u0000\u0012\u00020\u000f0:*\u00020\u000e2\u0006\u0010;\u001a\u00028\u0000¢\u0006\u0004\bL\u0010M\u001a%\u0010N\u001a\b\u0012\u0004\u0012\u00028\u000004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bN\u00109\u001a\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000704*\u00020\u0006¢\u0006\u0004\bO\u0010P\u001a\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u000b04*\u00020\n¢\u0006\u0004\bQ\u0010R\u001a\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000f04*\u00020\u000e¢\u0006\u0004\bS\u0010T\u001a\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020\u001304*\u00020\u0012¢\u0006\u0004\bU\u0010V\u001a\u0017\u0010Y\u001a\b\u0012\u0004\u0012\u00020X04*\u00020W¢\u0006\u0004\bY\u0010Z\u001a\u0017\u0010]\u001a\b\u0012\u0004\u0012\u00020\\04*\u00020[¢\u0006\u0004\b]\u0010^\u001a\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020\u000304*\u00020_¢\u0006\u0004\b`\u0010a\u001a\u0017\u0010b\u001a\b\u0012\u0004\u0012\u00020\u001704*\u00020\u0016¢\u0006\u0004\bb\u0010c\u001a%\u0010e\u001a\b\u0012\u0004\u0012\u00028\u00000d\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\be\u00109\u001a\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00070d*\u00020\u0006¢\u0006\u0004\bf\u0010P\u001a\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020\u000b0d*\u00020\n¢\u0006\u0004\bg\u0010R\u001a\u0017\u0010h\u001a\b\u0012\u0004\u0012\u00020\u000f0d*\u00020\u000e¢\u0006\u0004\bh\u0010T\u001a\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00130d*\u00020\u0012¢\u0006\u0004\bi\u0010V\u001a\u0017\u0010j\u001a\b\u0012\u0004\u0012\u00020X0d*\u00020W¢\u0006\u0004\bj\u0010Z\u001a\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020\\0d*\u00020[¢\u0006\u0004\bk\u0010^\u001a\u0017\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00030d*\u00020_¢\u0006\u0004\bl\u0010a\u001a\u0017\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00170d*\u00020\u0016¢\u0006\u0004\bm\u0010c\u001a%\u0010o\u001a\b\u0012\u0004\u0012\u00028\u00000n\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bo\u0010p\u001a\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020\u000f0n*\u00020\u000e¢\u0006\u0004\bq\u0010r\u001aE\u0010u\u001a\b\u0012\u0004\u0012\u00028\u000104\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010'*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0012\u0010t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010sH\u0086\bø\u0001\u0000¢\u0006\u0004\bu\u0010v\u001a+\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000x0w\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\by\u0010z\u001aJ\u0010}\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010|04\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010'*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u000e\u0010{\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0001H\u0086\u0004¢\u0006\u0004\b}\u0010~\u001aI\u0010\u007f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010|04\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010'*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\f\u0010{\u001a\b\u0012\u0004\u0012\u00028\u00010wH\u0086\u0004¢\u0006\u0005\b\u007f\u0010\u0080\u0001\u001a\u008f\u0001\u0010\u008a\u0001\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0018*\b0\u0081\u0001j\u0003`\u0082\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0007\u0010\u0083\u0001\u001a\u00028\u00012\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0084\u00012\n\b\u0002\u0010\u0086\u0001\u001a\u00030\u0084\u00012\n\b\u0002\u0010\u0087\u0001\u001a\u00030\u0084\u00012\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0089\u0001\u001a\u00030\u0084\u00012\u0017\b\u0002\u0010t\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0084\u0001\u0018\u00010s¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0081\u0001\u0010\u008c\u0001\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0018*\b0\u0081\u0001j\u0003`\u0082\u0001*\u00020\u00062\u0007\u0010\u0083\u0001\u001a\u00028\u00002\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0084\u00012\n\b\u0002\u0010\u0086\u0001\u001a\u00030\u0084\u00012\n\b\u0002\u0010\u0087\u0001\u001a\u00030\u0084\u00012\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0089\u0001\u001a\u00030\u0084\u00012\u0017\b\u0002\u0010t\u001a\u0011\u0012\u0004\u0012\u00020\u0007\u0012\u0005\u0012\u00030\u0084\u0001\u0018\u00010s¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0081\u0001\u0010\u008e\u0001\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0018*\b0\u0081\u0001j\u0003`\u0082\u0001*\u00020\u000e2\u0007\u0010\u0083\u0001\u001a\u00028\u00002\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0084\u00012\n\b\u0002\u0010\u0086\u0001\u001a\u00030\u0084\u00012\n\b\u0002\u0010\u0087\u0001\u001a\u00030\u0084\u00012\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0089\u0001\u001a\u00030\u0084\u00012\u0017\b\u0002\u0010t\u001a\u0011\u0012\u0004\u0012\u00020\u000f\u0012\u0005\u0012\u00030\u0084\u0001\u0018\u00010s¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001\u001aw\u0010\u0091\u0001\u001a\u00030\u0090\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0084\u00012\n\b\u0002\u0010\u0086\u0001\u001a\u00030\u0084\u00012\n\b\u0002\u0010\u0087\u0001\u001a\u00030\u0084\u00012\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0089\u0001\u001a\u00030\u0084\u00012\u0017\b\u0002\u0010t\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0084\u0001\u0018\u00010s¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001\u001ai\u0010\u0093\u0001\u001a\u00030\u0090\u0001*\u00020\u00062\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0084\u00012\n\b\u0002\u0010\u0086\u0001\u001a\u00030\u0084\u00012\n\b\u0002\u0010\u0087\u0001\u001a\u00030\u0084\u00012\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0089\u0001\u001a\u00030\u0084\u00012\u0017\b\u0002\u0010t\u001a\u0011\u0012\u0004\u0012\u00020\u0007\u0012\u0005\u0012\u00030\u0084\u0001\u0018\u00010s¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001\u001ai\u0010\u0095\u0001\u001a\u00030\u0090\u0001*\u00020\u000e2\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0084\u00012\n\b\u0002\u0010\u0086\u0001\u001a\u00030\u0084\u00012\n\b\u0002\u0010\u0087\u0001\u001a\u00030\u0084\u00012\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0089\u0001\u001a\u00030\u0084\u00012\u0017\b\u0002\u0010t\u001a\u0011\u0012\u0004\u0012\u00020\u000f\u0012\u0005\u0012\u00030\u0084\u0001\u0018\u00010s¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a'\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000w\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0005\b\u0097\u0001\u0010z\u001a)\u0010\u0099\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0098\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001\"&\u0010\u009d\u0001\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00018F¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0018\u0010\u009d\u0001\u001a\u00020\u000f*\u00020\u000e8F¢\u0006\b\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0018\u0010\u009d\u0001\u001a\u00020\u000f*\u00020W8F¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006¢\u0001"}, m34209d2 = {"T", "", "element", "", "D", "([Ljava/lang/Object;Ljava/lang/Object;)Z", "", "", "z", "([BB)Z", "", "", "E", "([SS)Z", "", "", "B", "([II)Z", "", "", "C", "([JJ)Z", "", "", "A", "([CC)Z", "I", "([Ljava/lang/Object;)Ljava/lang/Object;", "J", "index", "O", "([Ljava/lang/Object;I)Ljava/lang/Object;", "N", "([II)Ljava/lang/Integer;", "([Ljava/lang/Object;Ljava/lang/Object;)I", "P", "([BB)I", "U", "([SS)I", "R", "([II)I", "S", "([JJ)I", "Q", "([CC)I", "f0", "g0", "k0", "j0", "([C)C", "l0", "n", "", "F", "([Ljava/lang/Object;I)Ljava/util/List;", "", "G", "([Ljava/lang/Object;)Ljava/util/List;", "", "destination", "H", "([Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection;", "o0", "([BI)Ljava/util/List;", "p0", "Le7/E;", "i0", "([Ljava/lang/Object;)V", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "m0", "([Ljava/lang/Object;Ljava/util/Comparator;)[Ljava/lang/Object;", "n0", "([Ljava/lang/Object;Ljava/util/Comparator;)Ljava/util/List;", "r0", "q0", "([ILjava/util/Collection;)Ljava/util/Collection;", "y0", "s0", "([B)Ljava/util/List;", "z0", "([S)Ljava/util/List;", "w0", "([I)Ljava/util/List;", "x0", "([J)Ljava/util/List;", "", "", "v0", "([F)Ljava/util/List;", "", "", "u0", "([D)Ljava/util/List;", "", "A0", "([Z)Ljava/util/List;", "t0", "([C)Ljava/util/List;", "", "H0", "B0", "I0", "F0", "G0", "E0", "D0", "J0", "C0", "", "L0", "([Ljava/lang/Object;)Ljava/util/Set;", "K0", "([I)Ljava/util/Set;", "Lkotlin/Function1;", "transform", "h0", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "Lf7/F;", "M0", "([Ljava/lang/Object;)Ljava/lang/Iterable;", "other", "Le7/n;", "O0", "([Ljava/lang/Object;[Ljava/lang/Object;)Ljava/util/List;", "N0", "([Ljava/lang/Object;Ljava/lang/Iterable;)Ljava/util/List;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "X", "([Ljava/lang/Object;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "V", "([BLjava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "W", "([ILjava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "b0", "([Ljava/lang/Object;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "Z", "([BLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "a0", "([ILjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "x", "LM8/h;", "y", "([Ljava/lang/Object;)LM8/h;", "M", "([Ljava/lang/Object;)I", "lastIndex", "L", "([I)I", "K", "([F)I", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/collections/ArraysKt")
public class _Arrays extends _ArraysJvm {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: f7.m$a */
    /* JADX INFO: compiled from: Iterables.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"f7/m$a", "", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a<T> implements Iterable<T>, KMarkers {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Object[] f31937e;

        public a(Object[] objArr) {
            this.f31937e = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return ArrayIterator3.m34249a(this.f31937e);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: f7.m$b */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"f7/m$b", "LM8/h;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b<T> implements Sequence2<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object[] f31938a;

        public b(Object[] objArr) {
            this.f31938a = objArr;
        }

        @Override // p129M8.Sequence2
        public Iterator<T> iterator() {
            return ArrayIterator3.m34249a(this.f31938a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: f7.m$c */
    /* JADX INFO: compiled from: _Arrays.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "", "a", "()Ljava/util/Iterator;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c<T> extends Lambda implements InterfaceC10177a<Iterator<? extends T>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ T[] f31939e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(T[] tArr) {
            super(0);
            this.f31939e = tArr;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator<T> invoke() {
            return ArrayIterator3.m34249a(this.f31939e);
        }
    }

    /* JADX INFO: renamed from: A */
    public static boolean m28452A(char[] cArr, char c10) {
        Intrinsics3.m34267g(cArr, "<this>");
        return m28483Q(cArr, c10) >= 0;
    }

    /* JADX INFO: renamed from: A0 */
    public static List<Boolean> m28453A0(boolean[] zArr) {
        Intrinsics3.m34267g(zArr, "<this>");
        int length = zArr.length;
        if (length != 0) {
            return length != 1 ? m28471J0(zArr) : CollectionsJVM.m28616e(Boolean.valueOf(zArr[0]));
        }
        return Collections4.m28624m();
    }

    /* JADX INFO: renamed from: B */
    public static boolean m28454B(int[] iArr, int i10) {
        Intrinsics3.m34267g(iArr, "<this>");
        return m28484R(iArr, i10) >= 0;
    }

    /* JADX INFO: renamed from: B0 */
    public static final List<Byte> m28455B0(byte[] bArr) {
        Intrinsics3.m34267g(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b10 : bArr) {
            arrayList.add(Byte.valueOf(b10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m28456C(long[] jArr, long j10) {
        Intrinsics3.m34267g(jArr, "<this>");
        return m28485S(jArr, j10) >= 0;
    }

    /* JADX INFO: renamed from: C0 */
    public static final List<Character> m28457C0(char[] cArr) {
        Intrinsics3.m34267g(cArr, "<this>");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c10 : cArr) {
            arrayList.add(Character.valueOf(c10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: D */
    public static <T> boolean m28458D(T[] tArr, T t10) {
        Intrinsics3.m34267g(tArr, "<this>");
        return m28486T(tArr, t10) >= 0;
    }

    /* JADX INFO: renamed from: D0 */
    public static final List<Double> m28459D0(double[] dArr) {
        Intrinsics3.m34267g(dArr, "<this>");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d10 : dArr) {
            arrayList.add(Double.valueOf(d10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m28460E(short[] sArr, short s10) {
        Intrinsics3.m34267g(sArr, "<this>");
        return m28487U(sArr, s10) >= 0;
    }

    /* JADX INFO: renamed from: E0 */
    public static final List<Float> m28461E0(float[] fArr) {
        Intrinsics3.m34267g(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f10 : fArr) {
            arrayList.add(Float.valueOf(f10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: F */
    public static <T> List<T> m28462F(T[] tArr, int i10) {
        Intrinsics3.m34267g(tArr, "<this>");
        if (i10 >= 0) {
            return m28508p0(tArr, _Ranges.m40819c(tArr.length - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: F0 */
    public static List<Integer> m28463F0(int[] iArr) {
        Intrinsics3.m34267g(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: G */
    public static <T> List<T> m28464G(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        return (List) m28466H(tArr, new ArrayList());
    }

    /* JADX INFO: renamed from: G0 */
    public static final List<Long> m28465G0(long[] jArr) {
        Intrinsics3.m34267g(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j10 : jArr) {
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: H */
    public static final <C extends Collection<? super T>, T> C m28466H(T[] tArr, C destination) {
        Intrinsics3.m34267g(tArr, "<this>");
        Intrinsics3.m34267g(destination, "destination");
        for (T t10 : tArr) {
            if (t10 != null) {
                destination.add(t10);
            }
        }
        return destination;
    }

    /* JADX INFO: renamed from: H0 */
    public static <T> List<T> m28467H0(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        return new ArrayList(Collections4.m28620i(tArr));
    }

    /* JADX INFO: renamed from: I */
    public static <T> T m28468I(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: I0 */
    public static final List<Short> m28469I0(short[] sArr) {
        Intrinsics3.m34267g(sArr, "<this>");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s10 : sArr) {
            arrayList.add(Short.valueOf(s10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: J */
    public static <T> T m28470J(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    /* JADX INFO: renamed from: J0 */
    public static final List<Boolean> m28471J0(boolean[] zArr) {
        Intrinsics3.m34267g(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z9 : zArr) {
            arrayList.add(Boolean.valueOf(z9));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K */
    public static int m28472K(float[] fArr) {
        Intrinsics3.m34267g(fArr, "<this>");
        return fArr.length - 1;
    }

    /* JADX INFO: renamed from: K0 */
    public static Set<Integer> m28473K0(int[] iArr) {
        Intrinsics3.m34267g(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? (Set) m28509q0(iArr, new LinkedHashSet(MapsJVM.m28274d(iArr.length))) : SetsJVM.m28320c(Integer.valueOf(iArr[0]));
        }
        return Sets2.m28321d();
    }

    /* JADX INFO: renamed from: L */
    public static final int m28474L(int[] iArr) {
        Intrinsics3.m34267g(iArr, "<this>");
        return iArr.length - 1;
    }

    /* JADX INFO: renamed from: L0 */
    public static <T> Set<T> m28475L0(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? (Set) m28510r0(tArr, new LinkedHashSet(MapsJVM.m28274d(tArr.length))) : SetsJVM.m28320c(tArr[0]);
        }
        return Sets2.m28321d();
    }

    /* JADX INFO: renamed from: M */
    public static <T> int m28476M(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        return tArr.length - 1;
    }

    /* JADX INFO: renamed from: M0 */
    public static <T> Iterable<IndexedValue<T>> m28477M0(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        return new Iterables(new c(tArr));
    }

    /* JADX INFO: renamed from: N */
    public static Integer m28478N(int[] iArr, int i10) {
        Intrinsics3.m34267g(iArr, "<this>");
        if (i10 < 0 || i10 > m28474L(iArr)) {
            return null;
        }
        return Integer.valueOf(iArr[i10]);
    }

    /* JADX INFO: renamed from: N0 */
    public static <T, R> List<Tuples<T, R>> m28479N0(T[] tArr, Iterable<? extends R> other) {
        Intrinsics3.m34267g(tArr, "<this>");
        Intrinsics3.m34267g(other, "other");
        int length = tArr.length;
        ArrayList arrayList = new ArrayList(Math.min(Iterables2.m28635x(other, 10), length));
        int i10 = 0;
        for (R r10 : other) {
            if (i10 >= length) {
                break;
            }
            arrayList.add(Tuples3.m27680a(tArr[i10], r10));
            i10++;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: O */
    public static <T> T m28480O(T[] tArr, int i10) {
        Intrinsics3.m34267g(tArr, "<this>");
        if (i10 < 0 || i10 > m28476M(tArr)) {
            return null;
        }
        return tArr[i10];
    }

    /* JADX INFO: renamed from: O0 */
    public static <T, R> List<Tuples<T, R>> m28481O0(T[] tArr, R[] other) {
        Intrinsics3.m34267g(tArr, "<this>");
        Intrinsics3.m34267g(other, "other");
        int iMin = Math.min(tArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(Tuples3.m27680a(tArr[i10], other[i10]));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: P */
    public static final int m28482P(byte[] bArr, byte b10) {
        Intrinsics3.m34267g(bArr, "<this>");
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (b10 == bArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: Q */
    public static final int m28483Q(char[] cArr, char c10) {
        Intrinsics3.m34267g(cArr, "<this>");
        int length = cArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (c10 == cArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: R */
    public static final int m28484R(int[] iArr, int i10) {
        Intrinsics3.m34267g(iArr, "<this>");
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i10 == iArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: S */
    public static final int m28485S(long[] jArr, long j10) {
        Intrinsics3.m34267g(jArr, "<this>");
        int length = jArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (j10 == jArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: T */
    public static <T> int m28486T(T[] tArr, T t10) {
        Intrinsics3.m34267g(tArr, "<this>");
        int i10 = 0;
        if (t10 == null) {
            int length = tArr.length;
            while (i10 < length) {
                if (tArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i10 < length2) {
            if (Intrinsics3.m34262b(t10, tArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: U */
    public static final int m28487U(short[] sArr, short s10) {
        Intrinsics3.m34267g(sArr, "<this>");
        int length = sArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (s10 == sArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: V */
    public static final <A extends Appendable> A m28488V(byte[] bArr, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super Byte, ? extends CharSequence> function1) throws IOException {
        Intrinsics3.m34267g(bArr, "<this>");
        Intrinsics3.m34267g(buffer, "buffer");
        Intrinsics3.m34267g(separator, "separator");
        Intrinsics3.m34267g(prefix, "prefix");
        Intrinsics3.m34267g(postfix, "postfix");
        Intrinsics3.m34267g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (byte b10 : bArr) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            if (function1 != null) {
                buffer.append(function1.invoke(Byte.valueOf(b10)));
            } else {
                buffer.append(String.valueOf((int) b10));
            }
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* JADX INFO: renamed from: W */
    public static final <A extends Appendable> A m28489W(int[] iArr, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super Integer, ? extends CharSequence> function1) throws IOException {
        Intrinsics3.m34267g(iArr, "<this>");
        Intrinsics3.m34267g(buffer, "buffer");
        Intrinsics3.m34267g(separator, "separator");
        Intrinsics3.m34267g(prefix, "prefix");
        Intrinsics3.m34267g(postfix, "postfix");
        Intrinsics3.m34267g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (int i12 : iArr) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            if (function1 != null) {
                buffer.append(function1.invoke(Integer.valueOf(i12)));
            } else {
                buffer.append(String.valueOf(i12));
            }
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* JADX INFO: renamed from: X */
    public static final <T, A extends Appendable> A m28490X(T[] tArr, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) throws IOException {
        Intrinsics3.m34267g(tArr, "<this>");
        Intrinsics3.m34267g(buffer, "buffer");
        Intrinsics3.m34267g(separator, "separator");
        Intrinsics3.m34267g(prefix, "prefix");
        Intrinsics3.m34267g(postfix, "postfix");
        Intrinsics3.m34267g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (T t10 : tArr) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            Appendable.m8960b(buffer, t10, function1);
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* JADX INFO: renamed from: Z */
    public static final String m28492Z(byte[] bArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super Byte, ? extends CharSequence> function1) {
        Intrinsics3.m34267g(bArr, "<this>");
        Intrinsics3.m34267g(separator, "separator");
        Intrinsics3.m34267g(prefix, "prefix");
        Intrinsics3.m34267g(postfix, "postfix");
        Intrinsics3.m34267g(truncated, "truncated");
        String string = ((StringBuilder) m28488V(bArr, new StringBuilder(), separator, prefix, postfix, i10, truncated, function1)).toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: a0 */
    public static final String m28493a0(int[] iArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super Integer, ? extends CharSequence> function1) {
        Intrinsics3.m34267g(iArr, "<this>");
        Intrinsics3.m34267g(separator, "separator");
        Intrinsics3.m34267g(prefix, "prefix");
        Intrinsics3.m34267g(postfix, "postfix");
        Intrinsics3.m34267g(truncated, "truncated");
        String string = ((StringBuilder) m28489W(iArr, new StringBuilder(), separator, prefix, postfix, i10, truncated, function1)).toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b0 */
    public static final <T> String m28494b0(T[] tArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) {
        Intrinsics3.m34267g(tArr, "<this>");
        Intrinsics3.m34267g(separator, "separator");
        Intrinsics3.m34267g(prefix, "prefix");
        Intrinsics3.m34267g(postfix, "postfix");
        Intrinsics3.m34267g(truncated, "truncated");
        String string = ((StringBuilder) m28490X(tArr, new StringBuilder(), separator, prefix, postfix, i10, truncated, function1)).toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: c0 */
    public static /* synthetic */ String m28495c0(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i11 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i11 & 4) == 0 ? charSequence3 : "";
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        return m28492Z(bArr, charSequence, charSequence5, charSequence6, i12, charSequence7, function1);
    }

    /* JADX INFO: renamed from: d0 */
    public static /* synthetic */ String m28496d0(int[] iArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i11 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i11 & 4) == 0 ? charSequence3 : "";
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        return m28493a0(iArr, charSequence, charSequence5, charSequence6, i12, charSequence7, function1);
    }

    /* JADX INFO: renamed from: e0 */
    public static /* synthetic */ String m28497e0(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i11 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i11 & 4) == 0 ? charSequence3 : "";
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        return m28494b0(objArr, charSequence, charSequence5, charSequence6, i12, charSequence7, function1);
    }

    /* JADX INFO: renamed from: f0 */
    public static <T> T m28498f0(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[m28476M(tArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: g0 */
    public static final int m28499g0(int[] iArr, int i10) {
        Intrinsics3.m34267g(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (i10 == iArr[length]) {
                    return length;
                }
                if (i11 >= 0) {
                    length = i11;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h0 */
    public static <T, R> List<R> m28500h0(T[] tArr, Function1<? super T, ? extends R> transform) {
        Intrinsics3.m34267g(tArr, "<this>");
        Intrinsics3.m34267g(transform, "transform");
        ArrayList arrayList = new ArrayList(tArr.length);
        for (T t10 : tArr) {
            arrayList.add(transform.invoke(t10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i0 */
    public static <T> void m28501i0(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        int length = (tArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iM28476M = m28476M(tArr);
        PrimitiveIterators primitiveIteratorsM40784e = new PrimitiveRanges2(0, length).iterator();
        while (primitiveIteratorsM40784e.hasNext()) {
            int iNextInt = primitiveIteratorsM40784e.nextInt();
            T t10 = tArr[iNextInt];
            tArr[iNextInt] = tArr[iM28476M];
            tArr[iM28476M] = t10;
            iM28476M--;
        }
    }

    /* JADX INFO: renamed from: j0 */
    public static char m28502j0(char[] cArr) {
        Intrinsics3.m34267g(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* JADX INFO: renamed from: k0 */
    public static <T> T m28503k0(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return tArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* JADX INFO: renamed from: l0 */
    public static <T> T m28504l0(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    public static final <T> T[] m28505m0(T[] tArr, Comparator<? super T> comparator) {
        Intrinsics3.m34267g(tArr, "<this>");
        Intrinsics3.m34267g(comparator, "comparator");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        Intrinsics3.m34266f(tArr2, "copyOf(...)");
        _ArraysJvm.m28447w(tArr2, comparator);
        return tArr2;
    }

    /* JADX INFO: renamed from: n0 */
    public static <T> List<T> m28506n0(T[] tArr, Comparator<? super T> comparator) {
        Intrinsics3.m34267g(tArr, "<this>");
        Intrinsics3.m34267g(comparator, "comparator");
        return _ArraysJvm.m28430f(m28505m0(tArr, comparator));
    }

    /* JADX INFO: renamed from: o0 */
    public static List<Byte> m28507o0(byte[] bArr, int i10) {
        Intrinsics3.m34267g(bArr, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return Collections4.m28624m();
        }
        if (i10 >= bArr.length) {
            return m28511s0(bArr);
        }
        if (i10 == 1) {
            return CollectionsJVM.m28616e(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(i10);
        int i11 = 0;
        for (byte b10 : bArr) {
            arrayList.add(Byte.valueOf(b10));
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: p0 */
    public static final <T> List<T> m28508p0(T[] tArr, int i10) {
        Intrinsics3.m34267g(tArr, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return Collections4.m28624m();
        }
        int length = tArr.length;
        if (i10 >= length) {
            return m28519y0(tArr);
        }
        if (i10 == 1) {
            return CollectionsJVM.m28616e(tArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = length - i10; i11 < length; i11++) {
            arrayList.add(tArr[i11]);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q0 */
    public static final <C extends Collection<? super Integer>> C m28509q0(int[] iArr, C destination) {
        Intrinsics3.m34267g(iArr, "<this>");
        Intrinsics3.m34267g(destination, "destination");
        for (int i10 : iArr) {
            destination.add(Integer.valueOf(i10));
        }
        return destination;
    }

    /* JADX INFO: renamed from: r0 */
    public static final <T, C extends Collection<? super T>> C m28510r0(T[] tArr, C destination) {
        Intrinsics3.m34267g(tArr, "<this>");
        Intrinsics3.m34267g(destination, "destination");
        for (T t10 : tArr) {
            destination.add(t10);
        }
        return destination;
    }

    /* JADX INFO: renamed from: s0 */
    public static List<Byte> m28511s0(byte[] bArr) {
        Intrinsics3.m34267g(bArr, "<this>");
        int length = bArr.length;
        if (length != 0) {
            return length != 1 ? m28455B0(bArr) : CollectionsJVM.m28616e(Byte.valueOf(bArr[0]));
        }
        return Collections4.m28624m();
    }

    /* JADX INFO: renamed from: t0 */
    public static List<Character> m28512t0(char[] cArr) {
        Intrinsics3.m34267g(cArr, "<this>");
        int length = cArr.length;
        if (length != 0) {
            return length != 1 ? m28457C0(cArr) : CollectionsJVM.m28616e(Character.valueOf(cArr[0]));
        }
        return Collections4.m28624m();
    }

    /* JADX INFO: renamed from: u0 */
    public static List<Double> m28513u0(double[] dArr) {
        Intrinsics3.m34267g(dArr, "<this>");
        int length = dArr.length;
        if (length != 0) {
            return length != 1 ? m28459D0(dArr) : CollectionsJVM.m28616e(Double.valueOf(dArr[0]));
        }
        return Collections4.m28624m();
    }

    /* JADX INFO: renamed from: v0 */
    public static List<Float> m28514v0(float[] fArr) {
        Intrinsics3.m34267g(fArr, "<this>");
        int length = fArr.length;
        if (length != 0) {
            return length != 1 ? m28461E0(fArr) : CollectionsJVM.m28616e(Float.valueOf(fArr[0]));
        }
        return Collections4.m28624m();
    }

    /* JADX INFO: renamed from: w0 */
    public static List<Integer> m28515w0(int[] iArr) {
        Intrinsics3.m34267g(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? m28463F0(iArr) : CollectionsJVM.m28616e(Integer.valueOf(iArr[0]));
        }
        return Collections4.m28624m();
    }

    /* JADX INFO: renamed from: x */
    public static <T> Iterable<T> m28516x(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        return tArr.length == 0 ? Collections4.m28624m() : new a(tArr);
    }

    /* JADX INFO: renamed from: x0 */
    public static List<Long> m28517x0(long[] jArr) {
        Intrinsics3.m34267g(jArr, "<this>");
        int length = jArr.length;
        if (length != 0) {
            return length != 1 ? m28465G0(jArr) : CollectionsJVM.m28616e(Long.valueOf(jArr[0]));
        }
        return Collections4.m28624m();
    }

    /* JADX INFO: renamed from: y */
    public static <T> Sequence2<T> m28518y(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        return tArr.length == 0 ? C1287n.m8210e() : new b(tArr);
    }

    /* JADX INFO: renamed from: y0 */
    public static <T> List<T> m28519y0(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? m28467H0(tArr) : CollectionsJVM.m28616e(tArr[0]);
        }
        return Collections4.m28624m();
    }

    /* JADX INFO: renamed from: z */
    public static boolean m28520z(byte[] bArr, byte b10) {
        Intrinsics3.m34267g(bArr, "<this>");
        return m28482P(bArr, b10) >= 0;
    }

    /* JADX INFO: renamed from: z0 */
    public static List<Short> m28521z0(short[] sArr) {
        Intrinsics3.m34267g(sArr, "<this>");
        int length = sArr.length;
        if (length != 0) {
            return length != 1 ? m28469I0(sArr) : CollectionsJVM.m28616e(Short.valueOf(sArr[0]));
        }
        return Collections4.m28624m();
    }
}
