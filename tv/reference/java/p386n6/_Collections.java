package p386n6;

import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p052F6.Random;
import p070H6.PrimitiveRanges2;
import p070H6._Ranges;
import p188U7.Sequence2;
import p197V7.Appendable;
import p376m6.Tuples;
import p376m6.Tuples3;
import p416q6.Comparisons3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: n6.A, reason: use source file name */
/* JADX INFO: compiled from: _Collections.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000¾\u0001\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a(\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\t\u001a\u001d\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0014\u0010\u0010\u001a\u001f\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0015\u0010\u0013\u001a'\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u0018\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001d\u0010\u001a\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001a\u0010\u0010\u001a\u001d\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u001b\u0010\u0013\u001a\u001f\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001c\u0010\u0010\u001a\u001f\u0010\u001d\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u001d\u0010\u0013\u001a'\u0010!\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001e2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"\u001a\u001d\u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b#\u0010\u0010\u001a\u001d\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b$\u0010\u0013\u001a\u001f\u0010%\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b%\u0010\u0010\u001a\u001f\u0010&\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b&\u0010\u0013\u001a+\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)\u001a+\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+\u001a=\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001a)\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\b\b\u0000\u0010\u0000*\u00020/*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b0\u00101\u001a=\u00105\u001a\u00028\u0000\"\u0010\b\u0000\u00103*\n\u0012\u0006\b\u0000\u0012\u00028\u000102\"\b\b\u0001\u0010\u0000*\u00020/*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00012\u0006\u00104\u001a\u00028\u0000¢\u0006\u0004\b5\u00106\u001a+\u00109\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:\u001a+\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b;\u0010)\u001a+\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b<\u0010+\u001a#\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b=\u00101\u001a-\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000>*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b?\u00101\u001a-\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000>*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b@\u00101\u001a?\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010C\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Aj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`B¢\u0006\u0004\bD\u0010E\u001a\u0017\u0010G\u001a\u00020F*\b\u0012\u0004\u0012\u00020\u00060\u001e¢\u0006\u0004\bG\u0010H\u001a7\u0010I\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u00103*\n\u0012\u0006\b\u0000\u0012\u00028\u000002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u00104\u001a\u00028\u0001¢\u0006\u0004\bI\u00106\u001a-\u0010L\u001a\u0012\u0012\u0004\u0012\u00028\u00000Jj\b\u0012\u0004\u0012\u00028\u0000`K\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bL\u0010M\u001a#\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bN\u00101\u001a#\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000O\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bP\u00101\u001a#\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000O\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001e¢\u0006\u0004\bQ\u0010R\u001a#\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000S\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bT\u0010U\u001aC\u0010X\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010V*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH\u0086\bø\u0001\u0000¢\u0006\u0004\bX\u0010.\u001a)\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000Y0\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bZ\u0010[\u001a#\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\\\u00101\u001a4\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000S\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010]\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0004¢\u0006\u0004\b^\u0010_\u001a#\u0010a\u001a\b\u0012\u0004\u0012\u00028\u00000`\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\ba\u0010U\u001a4\u0010b\u001a\b\u0012\u0004\u0012\u00028\u00000S\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010]\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0004¢\u0006\u0004\bb\u0010_\u001a7\u0010c\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\nH\u0086\bø\u0001\u0000¢\u0006\u0004\bc\u0010d\u001a+\u0010e\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000>*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\be\u0010f\u001a+\u0010g\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000>*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\bg\u0010f\u001a3\u0010i\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010h\u001a\u00020\u0006H\u0007¢\u0006\u0004\bi\u0010)\u001a.\u0010j\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\bj\u0010k\u001a4\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\bm\u0010n\u001a.\u0010o\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\bo\u0010k\u001a.\u0010p\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001e2\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\bp\u0010q\u001a4\u0010r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\br\u0010n\u001a4\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001e2\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\bs\u0010t\u001aG\u0010w\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010h\u001a\u00020\u00062\b\b\u0002\u0010u\u001a\u00020\u00062\b\b\u0002\u0010v\u001a\u00020\u0003H\u0007¢\u0006\u0004\bw\u0010x\u001aF\u0010z\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010y0\u0011\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010V*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010]\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001H\u0086\u0004¢\u0006\u0004\bz\u0010n\u001a\u0085\u0001\u0010\u0085\u0001\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\f\b\u0001\u0010}*\u00060{j\u0002`|*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010~\u001a\u00028\u00012\t\b\u0002\u0010\u0080\u0001\u001a\u00020\u007f2\t\b\u0002\u0010\u0081\u0001\u001a\u00020\u007f2\t\b\u0002\u0010\u0082\u0001\u001a\u00020\u007f2\t\b\u0002\u0010\u0083\u0001\u001a\u00020\u00062\t\b\u0002\u0010\u0084\u0001\u001a\u00020\u007f2\u0016\b\u0002\u0010W\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u007f\u0018\u00010\n¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001\u001ap\u0010\u0088\u0001\u001a\u00030\u0087\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\t\b\u0002\u0010\u0080\u0001\u001a\u00020\u007f2\t\b\u0002\u0010\u0081\u0001\u001a\u00020\u007f2\t\b\u0002\u0010\u0082\u0001\u001a\u00020\u007f2\t\b\u0002\u0010\u0083\u0001\u001a\u00020\u00062\t\b\u0002\u0010\u0084\u0001\u001a\u00020\u007f2\u0016\b\u0002\u0010W\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u007f\u0018\u00010\n¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a'\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u008a\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u001c\u0010\u008d\u0001\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00060\u0001H\u0007¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u008f\u0001"}, m19802d2 = {"T", "", "element", "", "b0", "(Ljava/lang/Iterable;Ljava/lang/Object;)Z", "", "index", "f0", "(Ljava/lang/Iterable;I)Ljava/lang/Object;", "Lkotlin/Function1;", "defaultValue", "g0", "(Ljava/lang/Iterable;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "h0", "l0", "(Ljava/lang/Iterable;)Ljava/lang/Object;", "", "m0", "(Ljava/util/List;)Ljava/lang/Object;", "n0", "o0", "p0", "(Ljava/util/List;I)Ljava/lang/Object;", "q0", "(Ljava/lang/Iterable;Ljava/lang/Object;)I", "w0", "x0", "y0", "z0", "", "LF6/c;", "random", "J0", "(Ljava/util/Collection;LF6/c;)Ljava/lang/Object;", "L0", "M0", "N0", "O0", "n", "d0", "(Ljava/lang/Iterable;I)Ljava/util/List;", "e0", "(Ljava/util/List;I)Ljava/util/List;", "predicate", "i0", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "j0", "(Ljava/lang/Iterable;)Ljava/util/List;", "", "C", "destination", "k0", "(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/Collection;", "LH6/h;", "indices", "P0", "(Ljava/util/List;LH6/h;)Ljava/util/List;", "U0", "V0", "K0", "", "Q0", "R0", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "S0", "(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;", "", "Y0", "(Ljava/util/Collection;)[I", "W0", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "X0", "(Ljava/lang/Iterable;)Ljava/util/HashSet;", "Z0", "", "a1", "b1", "(Ljava/util/Collection;)Ljava/util/List;", "", "d1", "(Ljava/lang/Iterable;)Ljava/util/Set;", "R", "transform", "A0", "Ln6/F;", "g1", "(Ljava/lang/Iterable;)Ljava/lang/Iterable;", "c0", "other", "r0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;", "", "c1", "e1", "Y", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Z", "B0", "(Ljava/lang/Iterable;)Ljava/lang/Comparable;", "C0", "size", "a0", "E0", "(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;", "elements", "D0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;", "G0", "I0", "(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;", "F0", "H0", "(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;", "step", "partialWindows", "f1", "(Ljava/lang/Iterable;IIZ)Ljava/util/List;", "Lm6/n;", "h1", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "A", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "s0", "(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "u0", "(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "LU7/h;", "Z", "(Ljava/lang/Iterable;)LU7/h;", "T0", "(Ljava/lang/Iterable;)I", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/collections/CollectionsKt")
public class _Collections extends _CollectionsJvm {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: n6.A$a */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"n6/A$a", "LU7/h;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a<T> implements Sequence2<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Iterable f18773a;

        public a(Iterable iterable) {
            this.f18773a = iterable;
        }

        @Override // p188U7.Sequence2
        public Iterator<T> iterator() {
            return this.f18773a.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: n6.A$b */
    /* JADX INFO: compiled from: _Collections.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"T", "", "it", "a", "(I)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b<T> extends Lambda implements Function1<Integer, T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f18774e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i9) {
            super(1);
            this.f18774e = i9;
        }

        /* JADX INFO: renamed from: a */
        public final T m21937a(int i9) {
            throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + this.f18774e + CoreConstants.DOT);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return m21937a(num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: n6.A$c */
    /* JADX INFO: compiled from: _Collections.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "", "a", "()Ljava/util/Iterator;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c<T> extends Lambda implements InterfaceC0107a<Iterator<? extends T>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Iterable<T> f18775e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Iterable<? extends T> iterable) {
            super(0);
            this.f18775e = iterable;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator<T> invoke() {
            return this.f18775e.iterator();
        }
    }

    /* JADX INFO: renamed from: A0 */
    public static <T, R> List<R> m21875A0(Iterable<? extends T> iterable, Function1<? super T, ? extends R> transform) {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(transform, "transform");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(iterable, 10));
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: B0 */
    public static <T extends Comparable<? super T>> T m21876B0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    /* JADX INFO: renamed from: C0 */
    public static <T extends Comparable<? super T>> T m21877C0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    /* JADX INFO: renamed from: D0 */
    public static <T> List<T> m21878D0(Iterable<? extends T> iterable, Iterable<? extends T> elements) {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(elements, "elements");
        Collection collectionM22343E = MutableCollections.m22343E(elements);
        if (collectionM22343E.isEmpty()) {
            return m21902Z0(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t9 : iterable) {
            if (!collectionM22343E.contains(t9)) {
                arrayList.add(t9);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: E0 */
    public static <T> List<T> m21879E0(Iterable<? extends T> iterable, T t9) {
        Intrinsics.m19859f(iterable, "<this>");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(iterable, 10));
        boolean z9 = false;
        for (T t10 : iterable) {
            boolean z10 = true;
            if (!z9 && Intrinsics.m19854a(t10, t9)) {
                z9 = true;
                z10 = false;
            }
            if (z10) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: F0 */
    public static <T> List<T> m21880F0(Iterable<? extends T> iterable, Iterable<? extends T> elements) {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(elements, "elements");
        if (iterable instanceof Collection) {
            return m21882H0((Collection) iterable, elements);
        }
        ArrayList arrayList = new ArrayList();
        MutableCollections.m22341C(arrayList, iterable);
        MutableCollections.m22341C(arrayList, elements);
        return arrayList;
    }

    /* JADX INFO: renamed from: G0 */
    public static <T> List<T> m21881G0(Iterable<? extends T> iterable, T t9) {
        Intrinsics.m19859f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return m21883I0((Collection) iterable, t9);
        }
        ArrayList arrayList = new ArrayList();
        MutableCollections.m22341C(arrayList, iterable);
        arrayList.add(t9);
        return arrayList;
    }

    /* JADX INFO: renamed from: H0 */
    public static <T> List<T> m21882H0(Collection<? extends T> collection, Iterable<? extends T> elements) {
        Intrinsics.m19859f(collection, "<this>");
        Intrinsics.m19859f(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            MutableCollections.m22341C(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: I0 */
    public static <T> List<T> m21883I0(Collection<? extends T> collection, T t9) {
        Intrinsics.m19859f(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t9);
        return arrayList;
    }

    /* JADX INFO: renamed from: J0 */
    public static <T> T m21884J0(Collection<? extends T> collection, Random random) {
        Intrinsics.m19859f(collection, "<this>");
        Intrinsics.m19859f(random, "random");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return (T) m21913f0(collection, random.mo1648d(collection.size()));
    }

    /* JADX INFO: renamed from: K0 */
    public static <T> List<T> m21885K0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return m21902Z0(iterable);
        }
        List<T> listM21904a1 = m21904a1(iterable);
        _CollectionsJvm.m22362X(listM21904a1);
        return listM21904a1;
    }

    /* JADX INFO: renamed from: L0 */
    public static <T> T m21886L0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m21887M0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    /* JADX INFO: renamed from: M0 */
    public static <T> T m21887M0(List<? extends T> list) {
        Intrinsics.m19859f(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    /* JADX INFO: renamed from: N0 */
    public static <T> T m21888N0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return (T) list.get(0);
            }
            return null;
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    /* JADX INFO: renamed from: O0 */
    public static <T> T m21889O0(List<? extends T> list) {
        Intrinsics.m19859f(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    public static <T> List<T> m21890P0(List<? extends T> list, PrimitiveRanges2 indices) {
        Intrinsics.m19859f(list, "<this>");
        Intrinsics.m19859f(indices, "indices");
        return indices.isEmpty() ? Collections5.m22325m() : m21902Z0(list.subList(indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1));
    }

    /* JADX INFO: renamed from: Q0 */
    public static <T extends Comparable<? super T>> List<T> m21891Q0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> listM21904a1 = m21904a1(iterable);
            MutableCollectionsJVM.m22339A(listM21904a1);
            return listM21904a1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m21902Z0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        _ArraysJvm.m22152v((Comparable[]) array);
        return _ArraysJvm.m22136f(array);
    }

    /* JADX INFO: renamed from: R0 */
    public static <T extends Comparable<? super T>> List<T> m21892R0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        return m21893S0(iterable, Comparisons3.m23544f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S0 */
    public static <T> List<T> m21893S0(Iterable<? extends T> iterable, Comparator<? super T> comparator) {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List<T> listM21904a1 = m21904a1(iterable);
            MutableCollectionsJVM.m22340B(listM21904a1, comparator);
            return listM21904a1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m21902Z0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        _ArraysJvm.m22153w(array, comparator);
        return _ArraysJvm.m22136f(array);
    }

    /* JADX INFO: renamed from: T0 */
    public static int m21894T0(Iterable<Integer> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        Iterator<Integer> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: U0 */
    public static <T> List<T> m21895U0(Iterable<? extends T> iterable, int i9) {
        Intrinsics.m19859f(iterable, "<this>");
        if (i9 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i9 + " is less than zero.").toString());
        }
        if (i9 == 0) {
            return Collections5.m22325m();
        }
        if (iterable instanceof Collection) {
            if (i9 >= ((Collection) iterable).size()) {
                return m21902Z0(iterable);
            }
            if (i9 == 1) {
                return CollectionsJVM.m22317e(m21922l0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i9);
        Iterator<? extends T> it = iterable.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i10++;
            if (i10 == i9) {
                break;
            }
        }
        return Collections5.m22332t(arrayList);
    }

    /* JADX INFO: renamed from: V0 */
    public static <T> List<T> m21896V0(List<? extends T> list, int i9) {
        Intrinsics.m19859f(list, "<this>");
        if (i9 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i9 + " is less than zero.").toString());
        }
        if (i9 == 0) {
            return Collections5.m22325m();
        }
        int size = list.size();
        if (i9 >= size) {
            return m21902Z0(list);
        }
        if (i9 == 1) {
            return CollectionsJVM.m22317e(m21934x0(list));
        }
        ArrayList arrayList = new ArrayList(i9);
        if (list instanceof RandomAccess) {
            for (int i10 = size - i9; i10 < size; i10++) {
                arrayList.add(list.get(i10));
            }
        } else {
            ListIterator<? extends T> listIterator = list.listIterator(size - i9);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: W0 */
    public static final <T, C extends Collection<? super T>> C m21897W0(Iterable<? extends T> iterable, C destination) {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(destination, "destination");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    /* JADX INFO: renamed from: X0 */
    public static <T> HashSet<T> m21898X0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        return (HashSet) m21897W0(iterable, new HashSet(MapsJVM.m21982d(Iterables2.m22336x(iterable, 12))));
    }

    /* JADX INFO: renamed from: Y */
    public static <T> boolean m21899Y(Iterable<? extends T> iterable, Function1<? super T, Boolean> predicate) {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(predicate, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (!predicate.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Y0 */
    public static int[] m21900Y0(Collection<Integer> collection) {
        Intrinsics.m19859f(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            iArr[i9] = it.next().intValue();
            i9++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: Z */
    public static <T> Sequence2<T> m21901Z(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        return new a(iterable);
    }

    /* JADX INFO: renamed from: Z0 */
    public static <T> List<T> m21902Z0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return Collections5.m22332t(m21904a1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return Collections5.m22325m();
        }
        if (size != 1) {
            return m21906b1(collection);
        }
        return CollectionsJVM.m22317e(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    /* JADX INFO: renamed from: a0 */
    public static <T> List<List<T>> m21903a0(Iterable<? extends T> iterable, int i9) {
        Intrinsics.m19859f(iterable, "<this>");
        return m21914f1(iterable, i9, i9, true);
    }

    /* JADX INFO: renamed from: a1 */
    public static final <T> List<T> m21904a1(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        return iterable instanceof Collection ? m21906b1((Collection) iterable) : (List) m21897W0(iterable, new ArrayList());
    }

    /* JADX INFO: renamed from: b0 */
    public static <T> boolean m21905b0(Iterable<? extends T> iterable, T t9) {
        Intrinsics.m19859f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(t9);
        }
        return m21927q0(iterable, t9) >= 0;
    }

    /* JADX INFO: renamed from: b1 */
    public static <T> List<T> m21906b1(Collection<? extends T> collection) {
        Intrinsics.m19859f(collection, "<this>");
        return new ArrayList(collection);
    }

    /* JADX INFO: renamed from: c0 */
    public static <T> List<T> m21907c0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        return m21902Z0(m21908c1(iterable));
    }

    /* JADX INFO: renamed from: c1 */
    public static <T> Set<T> m21908c1(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) m21897W0(iterable, new LinkedHashSet());
    }

    /* JADX INFO: renamed from: d0 */
    public static <T> List<T> m21909d0(Iterable<? extends T> iterable, int i9) {
        ArrayList arrayList;
        Intrinsics.m19859f(iterable, "<this>");
        if (i9 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i9 + " is less than zero.").toString());
        }
        if (i9 == 0) {
            return m21902Z0(iterable);
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size() - i9;
            if (size <= 0) {
                return Collections5.m22325m();
            }
            if (size == 1) {
                return CollectionsJVM.m22317e(m21933w0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    int size2 = collection.size();
                    while (i9 < size2) {
                        arrayList.add(((List) iterable).get(i9));
                        i9++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i9);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i10 = 0;
        for (T t9 : iterable) {
            if (i10 >= i9) {
                arrayList.add(t9);
            } else {
                i10++;
            }
        }
        return Collections5.m22332t(arrayList);
    }

    /* JADX INFO: renamed from: d1 */
    public static <T> Set<T> m21910d1(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return Sets2.m22033h((Set) m21897W0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return Sets2.m22029d();
        }
        if (size != 1) {
            return (Set) m21897W0(iterable, new LinkedHashSet(MapsJVM.m21982d(collection.size())));
        }
        return SetsJVM.m22028c(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    /* JADX INFO: renamed from: e0 */
    public static <T> List<T> m21911e0(List<? extends T> list, int i9) {
        Intrinsics.m19859f(list, "<this>");
        if (i9 >= 0) {
            return m21895U0(list, _Ranges.m2279c(list.size() - i9, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i9 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: e1 */
    public static <T> Set<T> m21912e1(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(other, "other");
        Set<T> setM21908c1 = m21908c1(iterable);
        MutableCollections.m22341C(setM21908c1, other);
        return setM21908c1;
    }

    /* JADX INFO: renamed from: f0 */
    public static <T> T m21913f0(Iterable<? extends T> iterable, int i9) {
        Intrinsics.m19859f(iterable, "<this>");
        return iterable instanceof List ? (T) ((List) iterable).get(i9) : (T) m21915g0(iterable, i9, new b(i9));
    }

    /* JADX INFO: renamed from: f1 */
    public static final <T> List<List<T>> m21914f1(Iterable<? extends T> iterable, int i9, int i10, boolean z9) {
        Intrinsics.m19859f(iterable, "<this>");
        SlidingWindow2.m22040a(i9, i10);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator itM22041b = SlidingWindow2.m22041b(iterable.iterator(), i9, i10, z9, false);
            while (itM22041b.hasNext()) {
                arrayList.add((List) itM22041b.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i10) + (size % i10 == 0 ? 0 : 1));
        int i11 = 0;
        while (i11 >= 0 && i11 < size) {
            int iM2281e = _Ranges.m2281e(i9, size - i11);
            if (iM2281e < i9 && !z9) {
                break;
            }
            ArrayList arrayList3 = new ArrayList(iM2281e);
            for (int i12 = 0; i12 < iM2281e; i12++) {
                arrayList3.add(list.get(i12 + i11));
            }
            arrayList2.add(arrayList3);
            i11 += i10;
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: g0 */
    public static final <T> T m21915g0(Iterable<? extends T> iterable, int i9, Function1<? super Integer, ? extends T> defaultValue) {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(defaultValue, "defaultValue");
        if (iterable instanceof List) {
            List list = (List) iterable;
            return (i9 < 0 || i9 > Collections5.m22327o(list)) ? defaultValue.invoke(Integer.valueOf(i9)) : (T) list.get(i9);
        }
        if (i9 < 0) {
            return defaultValue.invoke(Integer.valueOf(i9));
        }
        int i10 = 0;
        for (T t9 : iterable) {
            int i11 = i10 + 1;
            if (i9 == i10) {
                return t9;
            }
            i10 = i11;
        }
        return defaultValue.invoke(Integer.valueOf(i9));
    }

    /* JADX INFO: renamed from: g1 */
    public static <T> Iterable<IndexedValue<T>> m21916g1(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        return new Iterables(new c(iterable));
    }

    /* JADX INFO: renamed from: h0 */
    public static <T> T m21917h0(Iterable<? extends T> iterable, int i9) {
        Intrinsics.m19859f(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m21926p0((List) iterable, i9);
        }
        if (i9 < 0) {
            return null;
        }
        int i10 = 0;
        for (T t9 : iterable) {
            int i11 = i10 + 1;
            if (i9 == i10) {
                return t9;
            }
            i10 = i11;
        }
        return null;
    }

    /* JADX INFO: renamed from: h1 */
    public static <T, R> List<Tuples<T, R>> m21918h1(Iterable<? extends T> iterable, Iterable<? extends R> other) {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(other, "other");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(Iterables2.m22336x(iterable, 10), Iterables2.m22336x(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(Tuples3.m21624a(it.next(), it2.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i0 */
    public static <T> List<T> m21919i0(Iterable<? extends T> iterable, Function1<? super T, Boolean> predicate) {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t9 : iterable) {
            if (predicate.invoke(t9).booleanValue()) {
                arrayList.add(t9);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j0 */
    public static <T> List<T> m21920j0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        return (List) m21921k0(iterable, new ArrayList());
    }

    /* JADX INFO: renamed from: k0 */
    public static final <C extends Collection<? super T>, T> C m21921k0(Iterable<? extends T> iterable, C destination) {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(destination, "destination");
        for (T t9 : iterable) {
            if (t9 != null) {
                destination.add(t9);
            }
        }
        return destination;
    }

    /* JADX INFO: renamed from: l0 */
    public static <T> T m21922l0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m21923m0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* JADX INFO: renamed from: m0 */
    public static <T> T m21923m0(List<? extends T> list) {
        Intrinsics.m19859f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: n0 */
    public static <T> T m21924n0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(0);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: o0 */
    public static <T> T m21925o0(List<? extends T> list) {
        Intrinsics.m19859f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: p0 */
    public static <T> T m21926p0(List<? extends T> list, int i9) {
        Intrinsics.m19859f(list, "<this>");
        if (i9 < 0 || i9 > Collections5.m22327o(list)) {
            return null;
        }
        return list.get(i9);
    }

    /* JADX INFO: renamed from: q0 */
    public static <T> int m21927q0(Iterable<? extends T> iterable, T t9) {
        Intrinsics.m19859f(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t9);
        }
        int i9 = 0;
        for (T t10 : iterable) {
            if (i9 < 0) {
                Collections5.m22335w();
            }
            if (Intrinsics.m19854a(t9, t10)) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: r0 */
    public static <T> Set<T> m21928r0(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(other, "other");
        Set<T> setM21908c1 = m21908c1(iterable);
        MutableCollections.m22353O(setM21908c1, other);
        return setM21908c1;
    }

    /* JADX INFO: renamed from: s0 */
    public static final <T, A extends Appendable> A m21929s0(Iterable<? extends T> iterable, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i9, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) throws IOException {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(buffer, "buffer");
        Intrinsics.m19859f(separator, "separator");
        Intrinsics.m19859f(prefix, "prefix");
        Intrinsics.m19859f(postfix, "postfix");
        Intrinsics.m19859f(truncated, "truncated");
        buffer.append(prefix);
        int i10 = 0;
        for (T t9 : iterable) {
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

    /* JADX INFO: renamed from: u0 */
    public static final <T> String m21931u0(Iterable<? extends T> iterable, CharSequence separator, CharSequence prefix, CharSequence postfix, int i9, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) {
        Intrinsics.m19859f(iterable, "<this>");
        Intrinsics.m19859f(separator, "separator");
        Intrinsics.m19859f(prefix, "prefix");
        Intrinsics.m19859f(postfix, "postfix");
        Intrinsics.m19859f(truncated, "truncated");
        String string = ((StringBuilder) m21929s0(iterable, new StringBuilder(), separator, prefix, postfix, i9, truncated, function1)).toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: v0 */
    public static /* synthetic */ String m21932v0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i9, CharSequence charSequence4, Function1 function1, int i10, Object obj) {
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
        return m21931u0(iterable, charSequence, charSequence5, charSequence6, i11, charSequence7, function1);
    }

    /* JADX INFO: renamed from: w0 */
    public static <T> T m21933w0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m21934x0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: x0 */
    public static <T> T m21934x0(List<? extends T> list) {
        Intrinsics.m19859f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(Collections5.m22327o(list));
    }

    /* JADX INFO: renamed from: y0 */
    public static <T> T m21935y0(Iterable<? extends T> iterable) {
        Intrinsics.m19859f(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(list.size() - 1);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: z0 */
    public static <T> T m21936z0(List<? extends T> list) {
        Intrinsics.m19859f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }
}
