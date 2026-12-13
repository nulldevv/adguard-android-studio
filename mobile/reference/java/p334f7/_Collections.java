package p334f7;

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
import p129M8.Sequence2;
import p139N8.Appendable;
import p323e7.Tuples;
import p323e7.Tuples3;
import p367i7.Comparisons;
import p488t7.InterfaceC10177a;
import p532x7.Random3;
import p552z7.PrimitiveRanges2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: f7.A, reason: use source file name */
/* JADX INFO: compiled from: _Collections.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000¾\u0001\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a(\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0013\u0010\u000f\u001a\u001f\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0014\u0010\u0012\u001a'\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016\u001a%\u0010\u0017\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0019\u0010\u000f\u001a\u001d\u0010\u001a\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u001a\u0010\u0012\u001a\u001f\u0010\u001b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001b\u0010\u000f\u001a\u001f\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u001c\u0010\u0012\u001a'\u0010 \u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!\u001a\u001d\u0010\"\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\"\u0010\u000f\u001a\u001d\u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b#\u0010\u0012\u001a\u001f\u0010$\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b$\u0010\u000f\u001a\u001f\u0010%\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b%\u0010\u0012\u001a+\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010&\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(\u001a+\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010&\u001a\u00020\u0006¢\u0006\u0004\b)\u0010*\u001a=\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001a)\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\b\b\u0000\u0010\u0000*\u00020.*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b/\u00100\u001a=\u00104\u001a\u00028\u0000\"\u0010\b\u0000\u00102*\n\u0012\u0006\b\u0000\u0012\u00028\u000101\"\b\b\u0001\u0010\u0000*\u00020.*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00012\u0006\u00103\u001a\u00028\u0000¢\u0006\u0004\b4\u00105\u001a+\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109\u001a+\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010&\u001a\u00020\u0006¢\u0006\u0004\b:\u0010(\u001a+\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010&\u001a\u00020\u0006¢\u0006\u0004\b;\u0010*\u001a#\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b<\u00100\u001a-\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000=*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b>\u00100\u001a-\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000=*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b?\u00100\u001a?\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010B\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000@j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`A¢\u0006\u0004\bC\u0010D\u001a\u0017\u0010F\u001a\u00020E*\b\u0012\u0004\u0012\u00020\u00060\u001d¢\u0006\u0004\bF\u0010G\u001a7\u0010H\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u00102*\n\u0012\u0006\b\u0000\u0012\u00028\u000001*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u00103\u001a\u00028\u0001¢\u0006\u0004\bH\u00105\u001a-\u0010K\u001a\u0012\u0012\u0004\u0012\u00028\u00000Ij\b\u0012\u0004\u0012\u00028\u0000`J\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bK\u0010L\u001a#\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bM\u00100\u001a#\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bO\u00100\u001a#\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000N\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001d¢\u0006\u0004\bP\u0010Q\u001a#\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000R\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bS\u0010T\u001aC\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010U*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH\u0086\bø\u0001\u0000¢\u0006\u0004\bW\u0010-\u001a)\u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000X0\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bY\u0010Z\u001a#\u0010[\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b[\u00100\u001a4\u0010]\u001a\b\u0012\u0004\u0012\u00028\u00000R\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0004¢\u0006\u0004\b]\u0010^\u001a#\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000_\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b`\u0010T\u001a4\u0010a\u001a\b\u0012\u0004\u0012\u00028\u00000R\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0004¢\u0006\u0004\ba\u0010^\u001a7\u0010b\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\nH\u0086\bø\u0001\u0000¢\u0006\u0004\bb\u0010c\u001a+\u0010d\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000=*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\bd\u0010e\u001a+\u0010f\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000=*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\bf\u0010e\u001a=\u0010g\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010B\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000@j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`AH\u0007¢\u0006\u0004\bg\u0010h\u001a3\u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010i\u001a\u00020\u0006H\u0007¢\u0006\u0004\bj\u0010(\u001a.\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\bk\u0010l\u001a4\u0010n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\bn\u0010o\u001a.\u0010p\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\bp\u0010l\u001a.\u0010q\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\bq\u0010r\u001a4\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\bs\u0010o\u001a4\u0010t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001d2\f\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\bt\u0010u\u001aG\u0010x\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010i\u001a\u00020\u00062\b\b\u0002\u0010v\u001a\u00020\u00062\b\b\u0002\u0010w\u001a\u00020\u0003H\u0007¢\u0006\u0004\bx\u0010y\u001aF\u0010{\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010z0\u0010\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010U*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001H\u0086\u0004¢\u0006\u0004\b{\u0010o\u001a\u008a\u0001\u0010\u0086\u0001\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\f\b\u0001\u0010~*\u00060|j\u0002`}*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u007f\u001a\u00028\u00012\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0082\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0083\u0001\u001a\u00030\u0080\u00012\t\b\u0002\u0010\u0084\u0001\u001a\u00020\u00062\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0080\u00012\u0017\b\u0002\u0010V\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010\n¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001\u001au\u0010\u0089\u0001\u001a\u00030\u0088\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0082\u0001\u001a\u00030\u0080\u00012\n\b\u0002\u0010\u0083\u0001\u001a\u00030\u0080\u00012\t\b\u0002\u0010\u0084\u0001\u001a\u00020\u00062\n\b\u0002\u0010\u0085\u0001\u001a\u00030\u0080\u00012\u0017\b\u0002\u0010V\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010\n¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a'\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u008b\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u001c\u0010\u008e\u0001\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00060\u0001H\u0007¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0090\u0001"}, m34209d2 = {"T", "", "element", "", "b0", "(Ljava/lang/Iterable;Ljava/lang/Object;)Z", "", "index", "f0", "(Ljava/lang/Iterable;I)Ljava/lang/Object;", "Lkotlin/Function1;", "defaultValue", "g0", "(Ljava/lang/Iterable;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "k0", "(Ljava/lang/Iterable;)Ljava/lang/Object;", "", "l0", "(Ljava/util/List;)Ljava/lang/Object;", "m0", "n0", "o0", "(Ljava/util/List;I)Ljava/lang/Object;", "p0", "(Ljava/lang/Iterable;Ljava/lang/Object;)I", "v0", "w0", "x0", "y0", "", "Lx7/c;", "random", "J0", "(Ljava/util/Collection;Lx7/c;)Ljava/lang/Object;", "L0", "M0", "N0", "O0", "n", "d0", "(Ljava/lang/Iterable;I)Ljava/util/List;", "e0", "(Ljava/util/List;I)Ljava/util/List;", "predicate", "h0", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "i0", "(Ljava/lang/Iterable;)Ljava/util/List;", "", "C", "destination", "j0", "(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/Collection;", "Lz7/h;", "indices", "P0", "(Ljava/util/List;Lz7/h;)Ljava/util/List;", "U0", "V0", "K0", "", "Q0", "R0", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "S0", "(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;", "", "Y0", "(Ljava/util/Collection;)[I", "W0", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "X0", "(Ljava/lang/Iterable;)Ljava/util/HashSet;", "Z0", "", "a1", "b1", "(Ljava/util/Collection;)Ljava/util/List;", "", "d1", "(Ljava/lang/Iterable;)Ljava/util/Set;", "R", "transform", "z0", "Lf7/F;", "g1", "(Ljava/lang/Iterable;)Ljava/lang/Iterable;", "c0", "other", "q0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;", "", "c1", "e1", "Y", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Z", "A0", "(Ljava/lang/Iterable;)Ljava/lang/Comparable;", "B0", "C0", "(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/lang/Object;", "size", "a0", "E0", "(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;", "elements", "D0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;", "G0", "I0", "(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;", "F0", "H0", "(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;", "step", "partialWindows", "f1", "(Ljava/lang/Iterable;IIZ)Ljava/util/List;", "Le7/n;", "h1", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "A", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "r0", "(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "t0", "(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "LM8/h;", "Z", "(Ljava/lang/Iterable;)LM8/h;", "T0", "(Ljava/lang/Iterable;)I", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/collections/CollectionsKt")
public class _Collections extends _CollectionsJvm {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: f7.A$a */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"f7/A$a", "LM8/h;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a<T> implements Sequence2<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Iterable f31883a;

        public a(Iterable iterable) {
            this.f31883a = iterable;
        }

        @Override // p129M8.Sequence2
        public Iterator<T> iterator() {
            return this.f31883a.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: f7.A$b */
    /* JADX INFO: compiled from: _Collections.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "", "it", "a", "(I)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b<T> extends Lambda implements Function1<Integer, T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f31884e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10) {
            super(1);
            this.f31884e = i10;
        }

        /* JADX INFO: renamed from: a */
        public final T m28229a(int i10) {
            throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + this.f31884e + CoreConstants.DOT);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return m28229a(num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: f7.A$c */
    /* JADX INFO: compiled from: _Collections.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "", "a", "()Ljava/util/Iterator;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c<T> extends Lambda implements InterfaceC10177a<Iterator<? extends T>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Iterable<T> f31885e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Iterable<? extends T> iterable) {
            super(0);
            this.f31885e = iterable;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator<T> invoke() {
            return this.f31885e.iterator();
        }
    }

    /* JADX INFO: renamed from: A0 */
    public static <T extends Comparable<? super T>> T m28167A0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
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

    /* JADX INFO: renamed from: B0 */
    public static <T extends Comparable<? super T>> T m28168B0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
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

    /* JADX INFO: renamed from: C0 */
    public static <T> T m28169C0(Iterable<? extends T> iterable, Comparator<? super T> comparator) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    /* JADX INFO: renamed from: D0 */
    public static <T> List<T> m28170D0(Iterable<? extends T> iterable, Iterable<? extends T> elements) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        Collection collectionM28642E = MutableCollections.m28642E(elements);
        if (collectionM28642E.isEmpty()) {
            return m28194Z0(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t10 : iterable) {
            if (!collectionM28642E.contains(t10)) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: E0 */
    public static <T> List<T> m28171E0(Iterable<? extends T> iterable, T t10) {
        Intrinsics3.m34267g(iterable, "<this>");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(iterable, 10));
        boolean z9 = false;
        for (T t11 : iterable) {
            boolean z10 = true;
            if (!z9 && Intrinsics3.m34262b(t11, t10)) {
                z9 = true;
                z10 = false;
            }
            if (z10) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: F0 */
    public static <T> List<T> m28172F0(Iterable<? extends T> iterable, Iterable<? extends T> elements) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        if (iterable instanceof Collection) {
            return m28174H0((Collection) iterable, elements);
        }
        ArrayList arrayList = new ArrayList();
        MutableCollections.m28640C(arrayList, iterable);
        MutableCollections.m28640C(arrayList, elements);
        return arrayList;
    }

    /* JADX INFO: renamed from: G0 */
    public static <T> List<T> m28173G0(Iterable<? extends T> iterable, T t10) {
        Intrinsics3.m34267g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return m28175I0((Collection) iterable, t10);
        }
        ArrayList arrayList = new ArrayList();
        MutableCollections.m28640C(arrayList, iterable);
        arrayList.add(t10);
        return arrayList;
    }

    /* JADX INFO: renamed from: H0 */
    public static <T> List<T> m28174H0(Collection<? extends T> collection, Iterable<? extends T> elements) {
        Intrinsics3.m34267g(collection, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            MutableCollections.m28640C(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: I0 */
    public static <T> List<T> m28175I0(Collection<? extends T> collection, T t10) {
        Intrinsics3.m34267g(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t10);
        return arrayList;
    }

    /* JADX INFO: renamed from: J0 */
    public static <T> T m28176J0(Collection<? extends T> collection, Random3 random) {
        Intrinsics3.m34267g(collection, "<this>");
        Intrinsics3.m34267g(random, "random");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return (T) m28205f0(collection, random.mo39998d(collection.size()));
    }

    /* JADX INFO: renamed from: K0 */
    public static <T> List<T> m28177K0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return m28194Z0(iterable);
        }
        List<T> listM28196a1 = m28196a1(iterable);
        _CollectionsJvm.m28661X(listM28196a1);
        return listM28196a1;
    }

    /* JADX INFO: renamed from: L0 */
    public static <T> T m28178L0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m28179M0((List) iterable);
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
    public static <T> T m28179M0(List<? extends T> list) {
        Intrinsics3.m34267g(list, "<this>");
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
    public static <T> T m28180N0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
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
    public static <T> T m28181O0(List<? extends T> list) {
        Intrinsics3.m34267g(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    public static <T> List<T> m28182P0(List<? extends T> list, PrimitiveRanges2 indices) {
        Intrinsics3.m34267g(list, "<this>");
        Intrinsics3.m34267g(indices, "indices");
        return indices.isEmpty() ? Collections4.m28624m() : m28194Z0(list.subList(indices.getStart().intValue(), indices.getEndInclusive().intValue() + 1));
    }

    /* JADX INFO: renamed from: Q0 */
    public static <T extends Comparable<? super T>> List<T> m28183Q0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> listM28196a1 = m28196a1(iterable);
            MutableCollectionsJVM.m28638A(listM28196a1);
            return listM28196a1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m28194Z0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        _ArraysJvm.m28446v((Comparable[]) array);
        return _ArraysJvm.m28430f(array);
    }

    /* JADX INFO: renamed from: R0 */
    public static <T extends Comparable<? super T>> List<T> m28184R0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        return m28185S0(iterable, Comparisons.m29847f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S0 */
    public static <T> List<T> m28185S0(Iterable<? extends T> iterable, Comparator<? super T> comparator) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List<T> listM28196a1 = m28196a1(iterable);
            MutableCollectionsJVM.m28639B(listM28196a1, comparator);
            return listM28196a1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m28194Z0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        _ArraysJvm.m28447w(array, comparator);
        return _ArraysJvm.m28430f(array);
    }

    /* JADX INFO: renamed from: T0 */
    public static int m28186T0(Iterable<Integer> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        Iterator<Integer> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: U0 */
    public static <T> List<T> m28187U0(Iterable<? extends T> iterable, int i10) {
        Intrinsics3.m34267g(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return Collections4.m28624m();
        }
        if (iterable instanceof Collection) {
            if (i10 >= ((Collection) iterable).size()) {
                return m28194Z0(iterable);
            }
            if (i10 == 1) {
                return CollectionsJVM.m28616e(m28213k0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i10);
        Iterator<? extends T> it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return Collections4.m28631t(arrayList);
    }

    /* JADX INFO: renamed from: V0 */
    public static <T> List<T> m28188V0(List<? extends T> list, int i10) {
        Intrinsics3.m34267g(list, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return Collections4.m28624m();
        }
        int size = list.size();
        if (i10 >= size) {
            return m28194Z0(list);
        }
        if (i10 == 1) {
            return CollectionsJVM.m28616e(m28225w0(list));
        }
        ArrayList arrayList = new ArrayList(i10);
        if (list instanceof RandomAccess) {
            for (int i11 = size - i10; i11 < size; i11++) {
                arrayList.add(list.get(i11));
            }
        } else {
            ListIterator<? extends T> listIterator = list.listIterator(size - i10);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: W0 */
    public static final <T, C extends Collection<? super T>> C m28189W0(Iterable<? extends T> iterable, C destination) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(destination, "destination");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    /* JADX INFO: renamed from: X0 */
    public static <T> HashSet<T> m28190X0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        return (HashSet) m28189W0(iterable, new HashSet(MapsJVM.m28274d(Iterables2.m28635x(iterable, 12))));
    }

    /* JADX INFO: renamed from: Y */
    public static <T> boolean m28191Y(Iterable<? extends T> iterable, Function1<? super T, Boolean> predicate) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(predicate, "predicate");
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
    public static int[] m28192Y0(Collection<Integer> collection) {
        Intrinsics3.m34267g(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = it.next().intValue();
            i10++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: Z */
    public static <T> Sequence2<T> m28193Z(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        return new a(iterable);
    }

    /* JADX INFO: renamed from: Z0 */
    public static <T> List<T> m28194Z0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return Collections4.m28631t(m28196a1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return Collections4.m28624m();
        }
        if (size != 1) {
            return m28198b1(collection);
        }
        return CollectionsJVM.m28616e(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    /* JADX INFO: renamed from: a0 */
    public static <T> List<List<T>> m28195a0(Iterable<? extends T> iterable, int i10) {
        Intrinsics3.m34267g(iterable, "<this>");
        return m28206f1(iterable, i10, i10, true);
    }

    /* JADX INFO: renamed from: a1 */
    public static final <T> List<T> m28196a1(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        return iterable instanceof Collection ? m28198b1((Collection) iterable) : (List) m28189W0(iterable, new ArrayList());
    }

    /* JADX INFO: renamed from: b0 */
    public static <T> boolean m28197b0(Iterable<? extends T> iterable, T t10) {
        Intrinsics3.m34267g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(t10);
        }
        return m28218p0(iterable, t10) >= 0;
    }

    /* JADX INFO: renamed from: b1 */
    public static <T> List<T> m28198b1(Collection<? extends T> collection) {
        Intrinsics3.m34267g(collection, "<this>");
        return new ArrayList(collection);
    }

    /* JADX INFO: renamed from: c0 */
    public static <T> List<T> m28199c0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        return m28194Z0(m28200c1(iterable));
    }

    /* JADX INFO: renamed from: c1 */
    public static <T> Set<T> m28200c1(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) m28189W0(iterable, new LinkedHashSet());
    }

    /* JADX INFO: renamed from: d0 */
    public static <T> List<T> m28201d0(Iterable<? extends T> iterable, int i10) {
        ArrayList arrayList;
        Intrinsics3.m34267g(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return m28194Z0(iterable);
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size() - i10;
            if (size <= 0) {
                return Collections4.m28624m();
            }
            if (size == 1) {
                return CollectionsJVM.m28616e(m28224v0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    int size2 = collection.size();
                    while (i10 < size2) {
                        arrayList.add(((List) iterable).get(i10));
                        i10++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i10);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i11 = 0;
        for (T t10 : iterable) {
            if (i11 >= i10) {
                arrayList.add(t10);
            } else {
                i11++;
            }
        }
        return Collections4.m28631t(arrayList);
    }

    /* JADX INFO: renamed from: d1 */
    public static <T> Set<T> m28202d1(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return Sets2.m28325h((Set) m28189W0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return Sets2.m28321d();
        }
        if (size != 1) {
            return (Set) m28189W0(iterable, new LinkedHashSet(MapsJVM.m28274d(collection.size())));
        }
        return SetsJVM.m28320c(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    /* JADX INFO: renamed from: e0 */
    public static <T> List<T> m28203e0(List<? extends T> list, int i10) {
        Intrinsics3.m34267g(list, "<this>");
        if (i10 >= 0) {
            return m28187U0(list, _Ranges.m40819c(list.size() - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: e1 */
    public static <T> Set<T> m28204e1(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(other, "other");
        Set<T> setM28200c1 = m28200c1(iterable);
        MutableCollections.m28640C(setM28200c1, other);
        return setM28200c1;
    }

    /* JADX INFO: renamed from: f0 */
    public static <T> T m28205f0(Iterable<? extends T> iterable, int i10) {
        Intrinsics3.m34267g(iterable, "<this>");
        return iterable instanceof List ? (T) ((List) iterable).get(i10) : (T) m28207g0(iterable, i10, new b(i10));
    }

    /* JADX INFO: renamed from: f1 */
    public static final <T> List<List<T>> m28206f1(Iterable<? extends T> iterable, int i10, int i11, boolean z9) {
        Intrinsics3.m34267g(iterable, "<this>");
        SlidingWindow2.m28332a(i10, i11);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator itM28333b = SlidingWindow2.m28333b(iterable.iterator(), i10, i11, z9, false);
            while (itM28333b.hasNext()) {
                arrayList.add((List) itM28333b.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i11) + (size % i11 == 0 ? 0 : 1));
        int i12 = 0;
        while (i12 >= 0 && i12 < size) {
            int iM40822f = _Ranges.m40822f(i10, size - i12);
            if (iM40822f < i10 && !z9) {
                break;
            }
            ArrayList arrayList3 = new ArrayList(iM40822f);
            for (int i13 = 0; i13 < iM40822f; i13++) {
                arrayList3.add(list.get(i13 + i12));
            }
            arrayList2.add(arrayList3);
            i12 += i11;
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: g0 */
    public static final <T> T m28207g0(Iterable<? extends T> iterable, int i10, Function1<? super Integer, ? extends T> defaultValue) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(defaultValue, "defaultValue");
        if (iterable instanceof List) {
            List list = (List) iterable;
            return (i10 < 0 || i10 > Collections4.m28626o(list)) ? defaultValue.invoke(Integer.valueOf(i10)) : (T) list.get(i10);
        }
        if (i10 < 0) {
            return defaultValue.invoke(Integer.valueOf(i10));
        }
        int i11 = 0;
        for (T t10 : iterable) {
            int i12 = i11 + 1;
            if (i10 == i11) {
                return t10;
            }
            i11 = i12;
        }
        return defaultValue.invoke(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: g1 */
    public static <T> Iterable<IndexedValue<T>> m28208g1(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        return new Iterables(new c(iterable));
    }

    /* JADX INFO: renamed from: h0 */
    public static <T> List<T> m28209h0(Iterable<? extends T> iterable, Function1<? super T, Boolean> predicate) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t10 : iterable) {
            if (predicate.invoke(t10).booleanValue()) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h1 */
    public static <T, R> List<Tuples<T, R>> m28210h1(Iterable<? extends T> iterable, Iterable<? extends R> other) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(other, "other");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(Iterables2.m28635x(iterable, 10), Iterables2.m28635x(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(Tuples3.m27680a(it.next(), it2.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i0 */
    public static <T> List<T> m28211i0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        return (List) m28212j0(iterable, new ArrayList());
    }

    /* JADX INFO: renamed from: j0 */
    public static final <C extends Collection<? super T>, T> C m28212j0(Iterable<? extends T> iterable, C destination) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(destination, "destination");
        for (T t10 : iterable) {
            if (t10 != null) {
                destination.add(t10);
            }
        }
        return destination;
    }

    /* JADX INFO: renamed from: k0 */
    public static <T> T m28213k0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m28214l0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* JADX INFO: renamed from: l0 */
    public static <T> T m28214l0(List<? extends T> list) {
        Intrinsics3.m34267g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: m0 */
    public static <T> T m28215m0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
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

    /* JADX INFO: renamed from: n0 */
    public static <T> T m28216n0(List<? extends T> list) {
        Intrinsics3.m34267g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: o0 */
    public static <T> T m28217o0(List<? extends T> list, int i10) {
        Intrinsics3.m34267g(list, "<this>");
        if (i10 < 0 || i10 > Collections4.m28626o(list)) {
            return null;
        }
        return list.get(i10);
    }

    /* JADX INFO: renamed from: p0 */
    public static final <T> int m28218p0(Iterable<? extends T> iterable, T t10) {
        Intrinsics3.m34267g(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t10);
        }
        int i10 = 0;
        for (T t11 : iterable) {
            if (i10 < 0) {
                Collections4.m28634w();
            }
            if (Intrinsics3.m34262b(t10, t11)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: q0 */
    public static <T> Set<T> m28219q0(Iterable<? extends T> iterable, Iterable<? extends T> other) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(other, "other");
        Set<T> setM28200c1 = m28200c1(iterable);
        MutableCollections.m28652O(setM28200c1, other);
        return setM28200c1;
    }

    /* JADX INFO: renamed from: r0 */
    public static final <T, A extends Appendable> A m28220r0(Iterable<? extends T> iterable, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) throws IOException {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(buffer, "buffer");
        Intrinsics3.m34267g(separator, "separator");
        Intrinsics3.m34267g(prefix, "prefix");
        Intrinsics3.m34267g(postfix, "postfix");
        Intrinsics3.m34267g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (T t10 : iterable) {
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

    /* JADX INFO: renamed from: t0 */
    public static final <T> String m28222t0(Iterable<? extends T> iterable, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(separator, "separator");
        Intrinsics3.m34267g(prefix, "prefix");
        Intrinsics3.m34267g(postfix, "postfix");
        Intrinsics3.m34267g(truncated, "truncated");
        String string = ((StringBuilder) m28220r0(iterable, new StringBuilder(), separator, prefix, postfix, i10, truncated, function1)).toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: u0 */
    public static /* synthetic */ String m28223u0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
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
        return m28222t0(iterable, charSequence, charSequence5, charSequence6, i12, charSequence7, function1);
    }

    /* JADX INFO: renamed from: v0 */
    public static <T> T m28224v0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m28225w0((List) iterable);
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

    /* JADX INFO: renamed from: w0 */
    public static <T> T m28225w0(List<? extends T> list) {
        Intrinsics3.m34267g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(Collections4.m28626o(list));
    }

    /* JADX INFO: renamed from: x0 */
    public static <T> T m28226x0(Iterable<? extends T> iterable) {
        Intrinsics3.m34267g(iterable, "<this>");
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

    /* JADX INFO: renamed from: y0 */
    public static <T> T m28227y0(List<? extends T> list) {
        Intrinsics3.m34267g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: z0 */
    public static <T, R> List<R> m28228z0(Iterable<? extends T> iterable, Function1<? super T, ? extends R> transform) {
        Intrinsics3.m34267g(iterable, "<this>");
        Intrinsics3.m34267g(transform, "transform");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(iterable, 10));
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return arrayList;
    }
}
