package p386n6;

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
import p016B6.InterfaceC0107a;
import p025C6.KMarkers;
import p070H6.PrimitiveRanges2;
import p070H6._Ranges;
import p188U7.C1583n;
import p188U7.Sequence2;
import p197V7.Appendable;
import p376m6.Tuples;
import p376m6.Tuples3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.ArrayIterator3;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: n6.m, reason: use source file name */
/* JADX INFO: compiled from: _Arrays.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000æ\u0001\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u001c\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u001a*\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\f\u001a\u00020\u0003*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001c\u0010\u0010\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u0014\u001a\u00020\u0003*\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001c\u0010\u0018\u001a\u00020\u0003*\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001a\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a!\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001c\u0010\u001b\u001a)\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001b\u0010 \u001a\u0004\u0018\u00010\u000f*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b \u0010!\u001a'\u0010\u0000\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0000\u0010\"\u001a\u0019\u0010#\u001a\u00020\u000f*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$\u001a\u0019\u0010%\u001a\u00020\u000f*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000b¢\u0006\u0004\b%\u0010&\u001a\u0019\u0010'\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000f¢\u0006\u0004\b'\u0010(\u001a\u0019\u0010)\u001a\u00020\u000f*\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0013¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010+\u001a\u00020\u000f*\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u0017¢\u0006\u0004\b+\u0010,\u001a\u001f\u0010-\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b-\u0010\u001b\u001a\u0019\u0010.\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000f¢\u0006\u0004\b.\u0010(\u001a\u001f\u0010/\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b/\u0010\u001b\u001a\u0011\u00100\u001a\u00020\u0017*\u00020\u0016¢\u0006\u0004\b0\u00101\u001a!\u00102\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b2\u0010\u001b\u001a-\u00105\u001a\b\u0012\u0004\u0012\u00028\u000004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u00103\u001a\u00020\u000f¢\u0006\u0004\b5\u00106\u001a+\u00108\u001a\b\u0012\u0004\u0012\u00028\u000004\"\b\b\u0000\u0010\u0000*\u000207*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b8\u00109\u001a?\u0010<\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0014*\n\u0012\u0006\b\u0000\u0012\u00028\u00010:\"\b\b\u0001\u0010\u0000*\u000207*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00010\u00012\u0006\u0010;\u001a\u00028\u0000¢\u0006\u0004\b<\u0010=\u001a\u001f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000704*\u00020\u00062\u0006\u00103\u001a\u00020\u000f¢\u0006\u0004\b>\u0010?\u001a-\u0010@\u001a\b\u0012\u0004\u0012\u00028\u000004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u00103\u001a\u00020\u000f¢\u0006\u0004\b@\u00106\u001a\u001d\u0010B\u001a\u00020A\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bB\u0010C\u001aC\u0010G\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010F\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Dj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`E¢\u0006\u0004\bG\u0010H\u001aA\u0010I\u001a\b\u0012\u0004\u0012\u00028\u000004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010F\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Dj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`E¢\u0006\u0004\bI\u0010J\u001a9\u0010K\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010\u0014*\n\u0012\u0006\b\u0000\u0012\u00028\u00000:*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010;\u001a\u00028\u0001¢\u0006\u0004\bK\u0010=\u001a%\u0010L\u001a\b\u0012\u0004\u0012\u00028\u000004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bL\u00109\u001a\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020\u000704*\u00020\u0006¢\u0006\u0004\bM\u0010N\u001a\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000b04*\u00020\n¢\u0006\u0004\bO\u0010P\u001a\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u000f04*\u00020\u000e¢\u0006\u0004\bQ\u0010R\u001a\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020\u001304*\u00020\u0012¢\u0006\u0004\bS\u0010T\u001a\u0017\u0010W\u001a\b\u0012\u0004\u0012\u00020V04*\u00020U¢\u0006\u0004\bW\u0010X\u001a\u0017\u0010[\u001a\b\u0012\u0004\u0012\u00020Z04*\u00020Y¢\u0006\u0004\b[\u0010\\\u001a\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\u000304*\u00020]¢\u0006\u0004\b^\u0010_\u001a\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020\u001704*\u00020\u0016¢\u0006\u0004\b`\u0010a\u001a%\u0010c\u001a\b\u0012\u0004\u0012\u00028\u00000b\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bc\u00109\u001a\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00070b*\u00020\u0006¢\u0006\u0004\bd\u0010N\u001a\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020\u000b0b*\u00020\n¢\u0006\u0004\be\u0010P\u001a\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020\u000f0b*\u00020\u000e¢\u0006\u0004\bf\u0010R\u001a\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00130b*\u00020\u0012¢\u0006\u0004\bg\u0010T\u001a\u0017\u0010h\u001a\b\u0012\u0004\u0012\u00020V0b*\u00020U¢\u0006\u0004\bh\u0010X\u001a\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020Z0b*\u00020Y¢\u0006\u0004\bi\u0010\\\u001a\u0017\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00030b*\u00020]¢\u0006\u0004\bj\u0010_\u001a\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00170b*\u00020\u0016¢\u0006\u0004\bk\u0010a\u001a%\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000l\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bm\u0010n\u001aE\u0010q\u001a\b\u0012\u0004\u0012\u00028\u000104\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010'*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0012\u0010p\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010oH\u0086\bø\u0001\u0000¢\u0006\u0004\bq\u0010r\u001a+\u0010u\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000t0s\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bu\u0010v\u001aJ\u0010y\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010x04\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010'*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u000e\u0010w\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0001H\u0086\u0004¢\u0006\u0004\by\u0010z\u001aH\u0010{\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010x04\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010'*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\f\u0010w\u001a\b\u0012\u0004\u0012\u00028\u00010sH\u0086\u0004¢\u0006\u0004\b{\u0010|\u001a\u008c\u0001\u0010\u0086\u0001\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\f\b\u0001\u0010\u0018*\u00060}j\u0002`~*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u007f\u001a\u00028\u00012\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0082\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0083\u0001\u001a\u00030\u0080\u00012\t\b\u0002\u0010\u0084\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0080\u00012\u0017\b\u0002\u0010p\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010o¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a~\u0010\u0088\u0001\u001a\u00028\u0000\"\f\b\u0000\u0010\u0018*\u00060}j\u0002`~*\u00020\u00062\u0006\u0010\u007f\u001a\u00028\u00002\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0082\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0083\u0001\u001a\u00030\u0080\u00012\t\b\u0002\u0010\u0084\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0080\u00012\u0017\b\u0002\u0010p\u001a\u0011\u0012\u0004\u0012\u00020\u0007\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010o¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001\u001aw\u0010\u008b\u0001\u001a\u00030\u008a\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0082\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0083\u0001\u001a\u00030\u0080\u00012\t\b\u0002\u0010\u0084\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0080\u00012\u0017\b\u0002\u0010p\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010o¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001\u001ai\u0010\u008d\u0001\u001a\u00030\u008a\u0001*\u00020\u00062\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0082\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0083\u0001\u001a\u00030\u0080\u00012\t\b\u0002\u0010\u0084\u0001\u001a\u00020\u000f2\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0080\u00012\u0017\b\u0002\u0010p\u001a\u0011\u0012\u0004\u0012\u00020\u0007\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010o¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a'\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000s\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0005\b\u008f\u0001\u0010v\u001a)\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0090\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001\"&\u0010\u0095\u0001\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00018F¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0018\u0010\u0095\u0001\u001a\u00020\u000f*\u00020\u000e8F¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0018\u0010\u0095\u0001\u001a\u00020\u000f*\u00020U8F¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u009a\u0001"}, m19802d2 = {"T", "", "element", "", "D", "([Ljava/lang/Object;Ljava/lang/Object;)Z", "", "", "z", "([BB)Z", "", "", "E", "([SS)Z", "", "", "B", "([II)Z", "", "", "C", "([JJ)Z", "", "", "A", "([CC)Z", "I", "([Ljava/lang/Object;)Ljava/lang/Object;", "J", "index", "O", "([Ljava/lang/Object;I)Ljava/lang/Object;", "N", "([II)Ljava/lang/Integer;", "([Ljava/lang/Object;Ljava/lang/Object;)I", "P", "([BB)I", "U", "([SS)I", "R", "([II)I", "S", "([JJ)I", "Q", "([CC)I", "c0", "d0", "h0", "g0", "([C)C", "i0", "n", "", "F", "([Ljava/lang/Object;I)Ljava/util/List;", "", "G", "([Ljava/lang/Object;)Ljava/util/List;", "", "destination", "H", "([Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection;", "l0", "([BI)Ljava/util/List;", "m0", "Lm6/E;", "f0", "([Ljava/lang/Object;)V", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "j0", "([Ljava/lang/Object;Ljava/util/Comparator;)[Ljava/lang/Object;", "k0", "([Ljava/lang/Object;Ljava/util/Comparator;)Ljava/util/List;", "n0", "u0", "o0", "([B)Ljava/util/List;", "v0", "([S)Ljava/util/List;", "s0", "([I)Ljava/util/List;", "t0", "([J)Ljava/util/List;", "", "", "r0", "([F)Ljava/util/List;", "", "", "q0", "([D)Ljava/util/List;", "", "w0", "([Z)Ljava/util/List;", "p0", "([C)Ljava/util/List;", "", "D0", "x0", "E0", "B0", "C0", "A0", "z0", "F0", "y0", "", "G0", "([Ljava/lang/Object;)Ljava/util/Set;", "Lkotlin/Function1;", "transform", "e0", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "Ln6/F;", "H0", "([Ljava/lang/Object;)Ljava/lang/Iterable;", "other", "Lm6/n;", "J0", "([Ljava/lang/Object;[Ljava/lang/Object;)Ljava/util/List;", "I0", "([Ljava/lang/Object;Ljava/lang/Iterable;)Ljava/util/List;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "W", "([Ljava/lang/Object;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "V", "([BLjava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "Z", "([Ljava/lang/Object;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "Y", "([BLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "x", "LU7/h;", "y", "([Ljava/lang/Object;)LU7/h;", "M", "([Ljava/lang/Object;)I", "lastIndex", "L", "([I)I", "K", "([F)I", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/collections/ArraysKt")
public class _Arrays extends _ArraysJvm {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: n6.m$a */
    /* JADX INFO: compiled from: Iterables.kt */
    @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"n6/m$a", "", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a<T> implements Iterable<T>, KMarkers {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Object[] f18827e;

        public a(Object[] objArr) {
            this.f18827e = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return ArrayIterator3.m19842a(this.f18827e);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: n6.m$b */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"n6/m$b", "LU7/h;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b<T> implements Sequence2<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object[] f18828a;

        public b(Object[] objArr) {
            this.f18828a = objArr;
        }

        @Override // p188U7.Sequence2
        public Iterator<T> iterator() {
            return ArrayIterator3.m19842a(this.f18828a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: n6.m$c */
    /* JADX INFO: compiled from: _Arrays.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "", "a", "()Ljava/util/Iterator;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c<T> extends Lambda implements InterfaceC0107a<Iterator<? extends T>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ T[] f18829e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(T[] tArr) {
            super(0);
            this.f18829e = tArr;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator<T> invoke() {
            return ArrayIterator3.m19842a(this.f18829e);
        }
    }

    /* JADX INFO: renamed from: A */
    public static boolean m22158A(char[] cArr, char c9) {
        Intrinsics.m19859f(cArr, "<this>");
        return m22184Q(cArr, c9) >= 0;
    }

    /* JADX INFO: renamed from: A0 */
    public static final List<Float> m22159A0(float[] fArr) {
        Intrinsics.m19859f(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f9 : fArr) {
            arrayList.add(Float.valueOf(f9));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m22160B(int[] iArr, int i9) {
        Intrinsics.m19859f(iArr, "<this>");
        return m22185R(iArr, i9) >= 0;
    }

    /* JADX INFO: renamed from: B0 */
    public static List<Integer> m22161B0(int[] iArr) {
        Intrinsics.m19859f(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i9 : iArr) {
            arrayList.add(Integer.valueOf(i9));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m22162C(long[] jArr, long j9) {
        Intrinsics.m19859f(jArr, "<this>");
        return m22186S(jArr, j9) >= 0;
    }

    /* JADX INFO: renamed from: C0 */
    public static final List<Long> m22163C0(long[] jArr) {
        Intrinsics.m19859f(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j9 : jArr) {
            arrayList.add(Long.valueOf(j9));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: D */
    public static <T> boolean m22164D(T[] tArr, T t9) {
        Intrinsics.m19859f(tArr, "<this>");
        return m22187T(tArr, t9) >= 0;
    }

    /* JADX INFO: renamed from: D0 */
    public static <T> List<T> m22165D0(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        return new ArrayList(Collections5.m22321i(tArr));
    }

    /* JADX INFO: renamed from: E */
    public static boolean m22166E(short[] sArr, short s9) {
        Intrinsics.m19859f(sArr, "<this>");
        return m22188U(sArr, s9) >= 0;
    }

    /* JADX INFO: renamed from: E0 */
    public static final List<Short> m22167E0(short[] sArr) {
        Intrinsics.m19859f(sArr, "<this>");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s9 : sArr) {
            arrayList.add(Short.valueOf(s9));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: F */
    public static <T> List<T> m22168F(T[] tArr, int i9) {
        Intrinsics.m19859f(tArr, "<this>");
        if (i9 >= 0) {
            return m22206m0(tArr, _Ranges.m2279c(tArr.length - i9, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i9 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: F0 */
    public static final List<Boolean> m22169F0(boolean[] zArr) {
        Intrinsics.m19859f(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z9 : zArr) {
            arrayList.add(Boolean.valueOf(z9));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: G */
    public static <T> List<T> m22170G(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        return (List) m22172H(tArr, new ArrayList());
    }

    /* JADX INFO: renamed from: G0 */
    public static <T> Set<T> m22171G0(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? (Set) m22207n0(tArr, new LinkedHashSet(MapsJVM.m21982d(tArr.length))) : SetsJVM.m22028c(tArr[0]);
        }
        return Sets2.m22029d();
    }

    /* JADX INFO: renamed from: H */
    public static final <C extends Collection<? super T>, T> C m22172H(T[] tArr, C destination) {
        Intrinsics.m19859f(tArr, "<this>");
        Intrinsics.m19859f(destination, "destination");
        for (T t9 : tArr) {
            if (t9 != null) {
                destination.add(t9);
            }
        }
        return destination;
    }

    /* JADX INFO: renamed from: H0 */
    public static <T> Iterable<IndexedValue<T>> m22173H0(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        return new Iterables(new c(tArr));
    }

    /* JADX INFO: renamed from: I */
    public static <T> T m22174I(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: I0 */
    public static <T, R> List<Tuples<T, R>> m22175I0(T[] tArr, Iterable<? extends R> other) {
        Intrinsics.m19859f(tArr, "<this>");
        Intrinsics.m19859f(other, "other");
        int length = tArr.length;
        ArrayList arrayList = new ArrayList(Math.min(Iterables2.m22336x(other, 10), length));
        int i9 = 0;
        for (R r9 : other) {
            if (i9 >= length) {
                break;
            }
            arrayList.add(Tuples3.m21624a(tArr[i9], r9));
            i9++;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: J */
    public static <T> T m22176J(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    /* JADX INFO: renamed from: J0 */
    public static <T, R> List<Tuples<T, R>> m22177J0(T[] tArr, R[] other) {
        Intrinsics.m19859f(tArr, "<this>");
        Intrinsics.m19859f(other, "other");
        int iMin = Math.min(tArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i9 = 0; i9 < iMin; i9++) {
            arrayList.add(Tuples3.m21624a(tArr[i9], other[i9]));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K */
    public static int m22178K(float[] fArr) {
        Intrinsics.m19859f(fArr, "<this>");
        return fArr.length - 1;
    }

    /* JADX INFO: renamed from: L */
    public static final int m22179L(int[] iArr) {
        Intrinsics.m19859f(iArr, "<this>");
        return iArr.length - 1;
    }

    /* JADX INFO: renamed from: M */
    public static <T> int m22180M(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        return tArr.length - 1;
    }

    /* JADX INFO: renamed from: N */
    public static Integer m22181N(int[] iArr, int i9) {
        Intrinsics.m19859f(iArr, "<this>");
        if (i9 < 0 || i9 > m22179L(iArr)) {
            return null;
        }
        return Integer.valueOf(iArr[i9]);
    }

    /* JADX INFO: renamed from: O */
    public static <T> T m22182O(T[] tArr, int i9) {
        Intrinsics.m19859f(tArr, "<this>");
        if (i9 < 0 || i9 > m22180M(tArr)) {
            return null;
        }
        return tArr[i9];
    }

    /* JADX INFO: renamed from: P */
    public static final int m22183P(byte[] bArr, byte b9) {
        Intrinsics.m19859f(bArr, "<this>");
        int length = bArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (b9 == bArr[i9]) {
                return i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: Q */
    public static final int m22184Q(char[] cArr, char c9) {
        Intrinsics.m19859f(cArr, "<this>");
        int length = cArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (c9 == cArr[i9]) {
                return i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: R */
    public static final int m22185R(int[] iArr, int i9) {
        Intrinsics.m19859f(iArr, "<this>");
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (i9 == iArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: S */
    public static final int m22186S(long[] jArr, long j9) {
        Intrinsics.m19859f(jArr, "<this>");
        int length = jArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (j9 == jArr[i9]) {
                return i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: T */
    public static <T> int m22187T(T[] tArr, T t9) {
        Intrinsics.m19859f(tArr, "<this>");
        int i9 = 0;
        if (t9 == null) {
            int length = tArr.length;
            while (i9 < length) {
                if (tArr[i9] == null) {
                    return i9;
                }
                i9++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i9 < length2) {
            if (Intrinsics.m19854a(t9, tArr[i9])) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: U */
    public static final int m22188U(short[] sArr, short s9) {
        Intrinsics.m19859f(sArr, "<this>");
        int length = sArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (s9 == sArr[i9]) {
                return i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: V */
    public static final <A extends Appendable> A m22189V(byte[] bArr, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i9, CharSequence truncated, Function1<? super Byte, ? extends CharSequence> function1) throws IOException {
        Intrinsics.m19859f(bArr, "<this>");
        Intrinsics.m19859f(buffer, "buffer");
        Intrinsics.m19859f(separator, "separator");
        Intrinsics.m19859f(prefix, "prefix");
        Intrinsics.m19859f(postfix, "postfix");
        Intrinsics.m19859f(truncated, "truncated");
        buffer.append(prefix);
        int i10 = 0;
        for (byte b9 : bArr) {
            i10++;
            if (i10 > 1) {
                buffer.append(separator);
            }
            if (i9 >= 0 && i10 > i9) {
                break;
            }
            if (function1 != null) {
                buffer.append(function1.invoke(Byte.valueOf(b9)));
            } else {
                buffer.append(String.valueOf((int) b9));
            }
        }
        if (i9 >= 0 && i10 > i9) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* JADX INFO: renamed from: W */
    public static final <T, A extends Appendable> A m22190W(T[] tArr, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i9, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) throws IOException {
        Intrinsics.m19859f(tArr, "<this>");
        Intrinsics.m19859f(buffer, "buffer");
        Intrinsics.m19859f(separator, "separator");
        Intrinsics.m19859f(prefix, "prefix");
        Intrinsics.m19859f(postfix, "postfix");
        Intrinsics.m19859f(truncated, "truncated");
        buffer.append(prefix);
        int i10 = 0;
        for (T t9 : tArr) {
            i10++;
            if (i10 > 1) {
                buffer.append(separator);
            }
            if (i9 >= 0 && i10 > i9) {
                break;
            }
            Appendable.m7106b(buffer, t9, function1);
        }
        if (i9 >= 0 && i10 > i9) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* JADX INFO: renamed from: Y */
    public static final String m22192Y(byte[] bArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i9, CharSequence truncated, Function1<? super Byte, ? extends CharSequence> function1) {
        Intrinsics.m19859f(bArr, "<this>");
        Intrinsics.m19859f(separator, "separator");
        Intrinsics.m19859f(prefix, "prefix");
        Intrinsics.m19859f(postfix, "postfix");
        Intrinsics.m19859f(truncated, "truncated");
        String string = ((StringBuilder) m22189V(bArr, new StringBuilder(), separator, prefix, postfix, i9, truncated, function1)).toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: Z */
    public static final <T> String m22193Z(T[] tArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i9, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) {
        Intrinsics.m19859f(tArr, "<this>");
        Intrinsics.m19859f(separator, "separator");
        Intrinsics.m19859f(prefix, "prefix");
        Intrinsics.m19859f(postfix, "postfix");
        Intrinsics.m19859f(truncated, "truncated");
        String string = ((StringBuilder) m22190W(tArr, new StringBuilder(), separator, prefix, postfix, i9, truncated, function1)).toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: a0 */
    public static /* synthetic */ String m22194a0(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i9, CharSequence charSequence4, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i10 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i10 & 4) == 0 ? charSequence3 : "";
        if ((i10 & 8) != 0) {
            i9 = -1;
        }
        int i11 = i9;
        if ((i10 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i10 & 32) != 0) {
            function1 = null;
        }
        return m22192Y(bArr, charSequence, charSequence5, charSequence6, i11, charSequence7, function1);
    }

    /* JADX INFO: renamed from: b0 */
    public static /* synthetic */ String m22195b0(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i9, CharSequence charSequence4, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i10 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i10 & 4) == 0 ? charSequence3 : "";
        if ((i10 & 8) != 0) {
            i9 = -1;
        }
        int i11 = i9;
        if ((i10 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i10 & 32) != 0) {
            function1 = null;
        }
        return m22193Z(objArr, charSequence, charSequence5, charSequence6, i11, charSequence7, function1);
    }

    /* JADX INFO: renamed from: c0 */
    public static <T> T m22196c0(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[m22180M(tArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: d0 */
    public static final int m22197d0(int[] iArr, int i9) {
        Intrinsics.m19859f(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (i9 == iArr[length]) {
                    return length;
                }
                if (i10 >= 0) {
                    length = i10;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: e0 */
    public static <T, R> List<R> m22198e0(T[] tArr, Function1<? super T, ? extends R> transform) {
        Intrinsics.m19859f(tArr, "<this>");
        Intrinsics.m19859f(transform, "transform");
        ArrayList arrayList = new ArrayList(tArr.length);
        for (T t9 : tArr) {
            arrayList.add(transform.invoke(t9));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f0 */
    public static <T> void m22199f0(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        int length = (tArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iM22180M = m22180M(tArr);
        PrimitiveIterators primitiveIteratorsM2246e = new PrimitiveRanges2(0, length).iterator();
        while (primitiveIteratorsM2246e.hasNext()) {
            int iNextInt = primitiveIteratorsM2246e.nextInt();
            T t9 = tArr[iNextInt];
            tArr[iNextInt] = tArr[iM22180M];
            tArr[iM22180M] = t9;
            iM22180M--;
        }
    }

    /* JADX INFO: renamed from: g0 */
    public static char m22200g0(char[] cArr) {
        Intrinsics.m19859f(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* JADX INFO: renamed from: h0 */
    public static <T> T m22201h0(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return tArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* JADX INFO: renamed from: i0 */
    public static <T> T m22202i0(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public static final <T> T[] m22203j0(T[] tArr, Comparator<? super T> comparator) {
        Intrinsics.m19859f(tArr, "<this>");
        Intrinsics.m19859f(comparator, "comparator");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        Intrinsics.m19858e(tArr2, "copyOf(...)");
        _ArraysJvm.m22153w(tArr2, comparator);
        return tArr2;
    }

    /* JADX INFO: renamed from: k0 */
    public static <T> List<T> m22204k0(T[] tArr, Comparator<? super T> comparator) {
        Intrinsics.m19859f(tArr, "<this>");
        Intrinsics.m19859f(comparator, "comparator");
        return _ArraysJvm.m22136f(m22203j0(tArr, comparator));
    }

    /* JADX INFO: renamed from: l0 */
    public static List<Byte> m22205l0(byte[] bArr, int i9) {
        Intrinsics.m19859f(bArr, "<this>");
        if (i9 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i9 + " is less than zero.").toString());
        }
        if (i9 == 0) {
            return Collections5.m22325m();
        }
        if (i9 >= bArr.length) {
            return m22208o0(bArr);
        }
        if (i9 == 1) {
            return CollectionsJVM.m22317e(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(i9);
        int i10 = 0;
        for (byte b9 : bArr) {
            arrayList.add(Byte.valueOf(b9));
            i10++;
            if (i10 == i9) {
                break;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m0 */
    public static final <T> List<T> m22206m0(T[] tArr, int i9) {
        Intrinsics.m19859f(tArr, "<this>");
        if (i9 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i9 + " is less than zero.").toString());
        }
        if (i9 == 0) {
            return Collections5.m22325m();
        }
        int length = tArr.length;
        if (i9 >= length) {
            return m22214u0(tArr);
        }
        if (i9 == 1) {
            return CollectionsJVM.m22317e(tArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i9);
        for (int i10 = length - i9; i10 < length; i10++) {
            arrayList.add(tArr[i10]);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n0 */
    public static final <T, C extends Collection<? super T>> C m22207n0(T[] tArr, C destination) {
        Intrinsics.m19859f(tArr, "<this>");
        Intrinsics.m19859f(destination, "destination");
        for (T t9 : tArr) {
            destination.add(t9);
        }
        return destination;
    }

    /* JADX INFO: renamed from: o0 */
    public static List<Byte> m22208o0(byte[] bArr) {
        Intrinsics.m19859f(bArr, "<this>");
        int length = bArr.length;
        if (length != 0) {
            return length != 1 ? m22218x0(bArr) : CollectionsJVM.m22317e(Byte.valueOf(bArr[0]));
        }
        return Collections5.m22325m();
    }

    /* JADX INFO: renamed from: p0 */
    public static List<Character> m22209p0(char[] cArr) {
        Intrinsics.m19859f(cArr, "<this>");
        int length = cArr.length;
        if (length != 0) {
            return length != 1 ? m22220y0(cArr) : CollectionsJVM.m22317e(Character.valueOf(cArr[0]));
        }
        return Collections5.m22325m();
    }

    /* JADX INFO: renamed from: q0 */
    public static List<Double> m22210q0(double[] dArr) {
        Intrinsics.m19859f(dArr, "<this>");
        int length = dArr.length;
        if (length != 0) {
            return length != 1 ? m22222z0(dArr) : CollectionsJVM.m22317e(Double.valueOf(dArr[0]));
        }
        return Collections5.m22325m();
    }

    /* JADX INFO: renamed from: r0 */
    public static List<Float> m22211r0(float[] fArr) {
        Intrinsics.m19859f(fArr, "<this>");
        int length = fArr.length;
        if (length != 0) {
            return length != 1 ? m22159A0(fArr) : CollectionsJVM.m22317e(Float.valueOf(fArr[0]));
        }
        return Collections5.m22325m();
    }

    /* JADX INFO: renamed from: s0 */
    public static List<Integer> m22212s0(int[] iArr) {
        Intrinsics.m19859f(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? m22161B0(iArr) : CollectionsJVM.m22317e(Integer.valueOf(iArr[0]));
        }
        return Collections5.m22325m();
    }

    /* JADX INFO: renamed from: t0 */
    public static List<Long> m22213t0(long[] jArr) {
        Intrinsics.m19859f(jArr, "<this>");
        int length = jArr.length;
        if (length != 0) {
            return length != 1 ? m22163C0(jArr) : CollectionsJVM.m22317e(Long.valueOf(jArr[0]));
        }
        return Collections5.m22325m();
    }

    /* JADX INFO: renamed from: u0 */
    public static <T> List<T> m22214u0(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? m22165D0(tArr) : CollectionsJVM.m22317e(tArr[0]);
        }
        return Collections5.m22325m();
    }

    /* JADX INFO: renamed from: v0 */
    public static List<Short> m22215v0(short[] sArr) {
        Intrinsics.m19859f(sArr, "<this>");
        int length = sArr.length;
        if (length != 0) {
            return length != 1 ? m22167E0(sArr) : CollectionsJVM.m22317e(Short.valueOf(sArr[0]));
        }
        return Collections5.m22325m();
    }

    /* JADX INFO: renamed from: w0 */
    public static List<Boolean> m22216w0(boolean[] zArr) {
        Intrinsics.m19859f(zArr, "<this>");
        int length = zArr.length;
        if (length != 0) {
            return length != 1 ? m22169F0(zArr) : CollectionsJVM.m22317e(Boolean.valueOf(zArr[0]));
        }
        return Collections5.m22325m();
    }

    /* JADX INFO: renamed from: x */
    public static <T> Iterable<T> m22217x(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        return tArr.length == 0 ? Collections5.m22325m() : new a(tArr);
    }

    /* JADX INFO: renamed from: x0 */
    public static final List<Byte> m22218x0(byte[] bArr) {
        Intrinsics.m19859f(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b9 : bArr) {
            arrayList.add(Byte.valueOf(b9));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: y */
    public static <T> Sequence2<T> m22219y(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        return tArr.length == 0 ? C1583n.m6899e() : new b(tArr);
    }

    /* JADX INFO: renamed from: y0 */
    public static final List<Character> m22220y0(char[] cArr) {
        Intrinsics.m19859f(cArr, "<this>");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c9 : cArr) {
            arrayList.add(Character.valueOf(c9));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m22221z(byte[] bArr, byte b9) {
        Intrinsics.m19859f(bArr, "<this>");
        return m22183P(bArr, b9) >= 0;
    }

    /* JADX INFO: renamed from: z0 */
    public static final List<Double> m22222z0(double[] dArr) {
        Intrinsics.m19859f(dArr, "<this>");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d9 : dArr) {
            arrayList.add(Double.valueOf(d9));
        }
        return arrayList;
    }
}
