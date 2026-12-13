package p552z7;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.NoSuchElementException;
import p334f7.PrimitiveIterators4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z7.b, reason: use source file name */
/* JADX INFO: compiled from: ProgressionIterators.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u000f¨\u0006\u0018"}, m34209d2 = {"Lz7/b;", "Lf7/p;", "", "first", "last", "", "step", "<init>", "(CCI)V", "", "hasNext", "()Z", "a", "()C", "e", "I", "getStep", "()I", IntegerTokenConverter.CONVERTER_KEY, "finalElement", "j", "Z", "k", "next", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProgressionIterators extends PrimitiveIterators4 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int step;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int finalElement;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean hasNext;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int next;

    public ProgressionIterators(char c10, char c11, int i10) {
        this.step = i10;
        this.finalElement = c11;
        boolean z9 = false;
        if (i10 <= 0 ? Intrinsics3.m34269i(c10, c11) >= 0 : Intrinsics3.m34269i(c10, c11) <= 0) {
            z9 = true;
        }
        this.hasNext = z9;
        this.next = z9 ? c10 : c11;
    }

    @Override // p334f7.PrimitiveIterators4
    /* JADX INFO: renamed from: a */
    public char mo28524a() {
        int i10 = this.next;
        if (i10 != this.finalElement) {
            this.next = this.step + i10;
        } else {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            this.hasNext = false;
        }
        return (char) i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.hasNext;
    }
}
