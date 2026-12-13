package p070H6;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.NoSuchElementException;
import p386n6.PrimitiveIterators;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: H6.g, reason: use source file name */
/* JADX INFO: compiled from: ProgressionIterators.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u000e¨\u0006\u0016"}, m19802d2 = {"LH6/g;", "Ln6/I;", "", "first", "last", "step", "<init>", "(III)V", "", "hasNext", "()Z", "nextInt", "()I", "e", "I", "getStep", IntegerTokenConverter.CONVERTER_KEY, "finalElement", "j", "Z", "k", "next", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ProgressionIterators2 extends PrimitiveIterators {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int step;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int finalElement;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean hasNext;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int next;

    public ProgressionIterators2(int i9, int i10, int i11) {
        this.step = i11;
        this.finalElement = i10;
        boolean z9 = false;
        if (i11 <= 0 ? i9 >= i10 : i9 <= i10) {
            z9 = true;
        }
        this.hasNext = z9;
        this.next = z9 ? i9 : i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.hasNext;
    }

    @Override // p386n6.PrimitiveIterators
    public int nextInt() {
        int i9 = this.next;
        if (i9 != this.finalElement) {
            this.next = this.step + i9;
        } else {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            this.hasNext = false;
        }
        return i9;
    }
}
