package p334f7;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Iterator;
import java.util.List;
import p129M8.SequenceBuilder2;
import p129M8.SequenceBuilder3;
import p323e7.Unit;
import p378j7.Continuation;
import p400l7.ContinuationImpl5;
import p400l7.DebugMetadata;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f7.Z, reason: use source file name */
/* JADX INFO: compiled from: SlidingWindow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001aO\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u0007\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"", "size", "step", "Le7/E;", "a", "(II)V", "T", "", "iterator", "", "partialWindows", "reuseBuffer", "", "b", "(Ljava/util/Iterator;IIZZ)Ljava/util/Iterator;", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class SlidingWindow2 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: f7.Z$a */
    /* JADX INFO: compiled from: SlidingWindow.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"T", "LM8/j;", "", "Le7/E;", "<anonymous>", "(LM8/j;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    @DebugMetadata(m34385c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", m34386f = "SlidingWindow.kt", m34387l = {34, 40, ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX, ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE, 58}, m34388m = "invokeSuspend")
    public static final class a<T> extends ContinuationImpl5 implements Function2<SequenceBuilder2<? super List<? extends T>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: e */
        public Object f31908e;

        /* JADX INFO: renamed from: i */
        public Object f31909i;

        /* JADX INFO: renamed from: j */
        public int f31910j;

        /* JADX INFO: renamed from: k */
        public int f31911k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f31912l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ int f31913m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ int f31914n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Iterator<T> f31915o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ boolean f31916p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ boolean f31917q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(int i10, int i11, Iterator<? extends T> it, boolean z9, boolean z10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f31913m = i10;
            this.f31914n = i11;
            this.f31915o = it;
            this.f31916p = z9;
            this.f31917q = z10;
        }

        @Override // p400l7.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f31913m, this.f31914n, this.f31915o, this.f31916p, this.f31917q, continuation);
            aVar.f31912l = obj;
            return aVar;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo40893invoke(SequenceBuilder2<? super List<? extends T>> sequenceBuilder2, Continuation<? super Unit> continuation) {
            return ((a) create(sequenceBuilder2, continuation)).invokeSuspend(Unit.f31232a);
        }

        /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:54:0x0105  */
        /* JADX WARN: Code duplicated, block: B:55:0x0107  */
        /* JADX WARN: Code duplicated, block: B:58:0x011a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:80:0x00f4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x0101 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a2 -> B:16:0x0055). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0118 -> B:59:0x011b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0146 -> B:72:0x0149). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p400l7.ContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 360
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p334f7.SlidingWindow2.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m28332a(int i10, int i11) {
        String str;
        if (i10 <= 0 || i11 <= 0) {
            if (i10 != i11) {
                str = "Both size " + i10 + " and step " + i11 + " must be greater than zero.";
            } else {
                str = "size " + i10 + " must be greater than zero.";
            }
            throw new IllegalArgumentException(str.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Iterator<List<T>> m28333b(Iterator<? extends T> iterator, int i10, int i11, boolean z9, boolean z10) {
        Intrinsics3.m34267g(iterator, "iterator");
        return !iterator.hasNext() ? Collections.f31886e : SequenceBuilder3.m8206a(new a(i10, i11, iterator, z10, z9, null));
    }
}
