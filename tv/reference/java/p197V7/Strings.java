package p197V7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p025C6.KMarkers;
import p070H6.PrimitiveRanges2;
import p070H6._Ranges;
import p188U7.Sequence2;
import p376m6.Tuples;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V7.e, reason: use source file name */
/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R4\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"LV7/e;", "LU7/h;", "LH6/h;", "", "input", "", "startIndex", "limit", "Lkotlin/Function2;", "Lm6/n;", "getNextMatch", "<init>", "(Ljava/lang/CharSequence;IILkotlin/jvm/functions/Function2;)V", "", "iterator", "()Ljava/util/Iterator;", "a", "Ljava/lang/CharSequence;", "b", "I", "c", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function2;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Strings implements Sequence2<PrimitiveRanges2> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CharSequence input;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int startIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int limit;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function2<CharSequence, Integer, Tuples<Integer, Integer>> getNextMatch;

    /* JADX INFO: renamed from: V7.e$a */
    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(m19801d1 = {"\u0000%\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u001a\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R$\u0010 \u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\u001fR\"\u0010$\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\r\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011¨\u0006%"}, m19802d2 = {"V7/e$a", "", "LH6/h;", "Lm6/E;", "a", "()V", "b", "()LH6/h;", "", "hasNext", "()Z", "", "e", "I", "getNextState", "()I", "setNextState", "(I)V", "nextState", IntegerTokenConverter.CONVERTER_KEY, "getCurrentStartIndex", "setCurrentStartIndex", "currentStartIndex", "j", "getNextSearchIndex", "setNextSearchIndex", "nextSearchIndex", "k", "LH6/h;", "getNextItem", "setNextItem", "(LH6/h;)V", "nextItem", "l", "getCounter", "setCounter", "counter", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a implements Iterator<PrimitiveRanges2>, KMarkers {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int nextState = -1;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public int currentStartIndex;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public int nextSearchIndex;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public PrimitiveRanges2 nextItem;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public int counter;

        public a() {
            int iM2285i = _Ranges.m2285i(Strings.this.startIndex, 0, Strings.this.input.length());
            this.currentStartIndex = iM2285i;
            this.nextSearchIndex = iM2285i;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0031 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:17:0x0098  */
        /* JADX WARN: Code duplicated, block: B:9:0x0023  */
        /* JADX INFO: renamed from: a */
        private final void m7002a() {
            Tuples tuples;
            if (this.nextSearchIndex < 0) {
                this.nextState = 0;
                this.nextItem = null;
                return;
            }
            if (Strings.this.limit > 0) {
                int i9 = this.counter + 1;
                this.counter = i9;
                if (i9 >= Strings.this.limit) {
                    this.nextItem = new PrimitiveRanges2(this.currentStartIndex, Strings2.m7178W(Strings.this.input));
                    this.nextSearchIndex = -1;
                } else if (this.nextSearchIndex > Strings.this.input.length() && (tuples = (Tuples) Strings.this.getNextMatch.mo26418invoke(Strings.this.input, Integer.valueOf(this.nextSearchIndex))) != null) {
                    int iIntValue = ((Number) tuples.m21608a()).intValue();
                    int iIntValue2 = ((Number) tuples.m21609b()).intValue();
                    this.nextItem = _Ranges.m2291o(this.currentStartIndex, iIntValue);
                    int i10 = iIntValue + iIntValue2;
                    this.currentStartIndex = i10;
                    this.nextSearchIndex = i10 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.nextItem = new PrimitiveRanges2(this.currentStartIndex, Strings2.m7178W(Strings.this.input));
                    this.nextSearchIndex = -1;
                }
            } else if (this.nextSearchIndex > Strings.this.input.length()) {
                this.nextItem = new PrimitiveRanges2(this.currentStartIndex, Strings2.m7178W(Strings.this.input));
                this.nextSearchIndex = -1;
            } else {
                int iIntValue3 = ((Number) tuples.m21608a()).intValue();
                int iIntValue4 = ((Number) tuples.m21609b()).intValue();
                this.nextItem = _Ranges.m2291o(this.currentStartIndex, iIntValue3);
                int i11 = iIntValue3 + iIntValue4;
                this.currentStartIndex = i11;
                this.nextSearchIndex = i11 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.nextState = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PrimitiveRanges2 next() {
            if (this.nextState == -1) {
                m7002a();
            }
            if (this.nextState == 0) {
                throw new NoSuchElementException();
            }
            PrimitiveRanges2 primitiveRanges2 = this.nextItem;
            Intrinsics.m19857d(primitiveRanges2, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.nextItem = null;
            this.nextState = -1;
            return primitiveRanges2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextState == -1) {
                m7002a();
            }
            return this.nextState == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Strings(CharSequence input, int i9, int i10, Function2<? super CharSequence, ? super Integer, Tuples<Integer, Integer>> getNextMatch) {
        Intrinsics.m19859f(input, "input");
        Intrinsics.m19859f(getNextMatch, "getNextMatch");
        this.input = input;
        this.startIndex = i9;
        this.limit = i10;
        this.getNextMatch = getNextMatch;
    }

    @Override // p188U7.Sequence2
    public Iterator<PrimitiveRanges2> iterator() {
        return new a();
    }
}
