package kotlinx.datetime.internal;

import ch.qos.logback.core.CoreConstants;
import p139N8.Strings2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.internal.DecimalFraction, reason: use source file name */
/* JADX INFO: compiled from: math.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0000H\u0096\u0002J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\rH\u0096\u0002J\u000e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/internal/DecimalFraction;", "", "fractionalPart", "", "digits", "(II)V", "getDigits", "()I", "getFractionalPart", "compareTo", "other", "equals", "", "", "fractionalPartWithNDigits", "newDigits", "hashCode", "toString", "", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class math implements Comparable<math> {
    private final int digits;
    private final int fractionalPart;

    public math(int i10, int i11) {
        this.fractionalPart = i10;
        this.digits = i11;
        if (i11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Digits must be non-negative, but was " + i11).toString());
    }

    public boolean equals(Object other) {
        return (other instanceof math) && compareTo((math) other) == 0;
    }

    public final int fractionalPartWithNDigits(int newDigits) {
        int i10 = this.digits;
        if (newDigits == i10) {
            return this.fractionalPart;
        }
        if (newDigits <= i10) {
            return this.fractionalPart / math3.getPOWERS_OF_TEN()[this.digits - newDigits];
        }
        return math3.getPOWERS_OF_TEN()[newDigits - this.digits] * this.fractionalPart;
    }

    public final int getDigits() {
        return this.digits;
    }

    public final int getFractionalPart() {
        return this.fractionalPart;
    }

    public int hashCode() {
        throw new UnsupportedOperationException("DecimalFraction is not supposed to be used as a hash key");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i10 = math3.getPOWERS_OF_TEN()[this.digits];
        sb.append(this.fractionalPart / i10);
        sb.append(CoreConstants.DOT);
        sb.append(Strings2.m9065s0(String.valueOf(i10 + (this.fractionalPart % i10)), "1"));
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    @Override // java.lang.Comparable
    public int compareTo(math other) {
        Intrinsics3.m34267g(other, "other");
        int iMax = Math.max(this.digits, other.digits);
        return Intrinsics3.m34269i(fractionalPartWithNDigits(iMax), other.fractionalPartWithNDigits(iMax));
    }
}
