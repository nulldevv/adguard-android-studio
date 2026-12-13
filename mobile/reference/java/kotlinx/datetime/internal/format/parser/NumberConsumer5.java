package kotlinx.datetime.internal.format.parser;

import ch.qos.logback.core.CoreConstants;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.NumberConsumptionError, reason: use source file name */
/* JADX INFO: compiled from: NumberConsumer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bJ\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\t"}, m34209d2 = {"Lkotlinx/datetime/internal/format/parser/NumberConsumptionError;", "", "errorMessage", "", "Conflicting", "ExpectedInt", "TooFewDigits", "TooManyDigits", "WrongConstant", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public interface NumberConsumer5 {

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.NumberConsumptionError$Conflicting */
    /* JADX INFO: compiled from: NumberConsumer.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m34209d2 = {"Lkotlinx/datetime/internal/format/parser/NumberConsumptionError$Conflicting;", "Lkotlinx/datetime/internal/format/parser/NumberConsumptionError;", "conflicting", "", "(Ljava/lang/Object;)V", "getConflicting", "()Ljava/lang/Object;", "errorMessage", "", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class Conflicting implements NumberConsumer5 {
        private final Object conflicting;

        public Conflicting(Object conflicting) {
            Intrinsics3.m34267g(conflicting, "conflicting");
            this.conflicting = conflicting;
        }

        @Override // kotlinx.datetime.internal.format.parser.NumberConsumer5
        public String errorMessage() {
            return "attempted to overwrite the existing value '" + this.conflicting + CoreConstants.SINGLE_QUOTE_CHAR;
        }

        public final Object getConflicting() {
            return this.conflicting;
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.NumberConsumptionError$ExpectedInt */
    /* JADX INFO: compiled from: NumberConsumer.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m34209d2 = {"Lkotlinx/datetime/internal/format/parser/NumberConsumptionError$ExpectedInt;", "Lkotlinx/datetime/internal/format/parser/NumberConsumptionError;", "()V", "errorMessage", "", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class ExpectedInt implements NumberConsumer5 {
        public static final ExpectedInt INSTANCE = new ExpectedInt();

        private ExpectedInt() {
        }

        @Override // kotlinx.datetime.internal.format.parser.NumberConsumer5
        public String errorMessage() {
            return "expected an Int value";
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooFewDigits */
    /* JADX INFO: compiled from: NumberConsumer.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m34209d2 = {"Lkotlinx/datetime/internal/format/parser/NumberConsumptionError$TooFewDigits;", "Lkotlinx/datetime/internal/format/parser/NumberConsumptionError;", "minDigits", "", "(I)V", "getMinDigits", "()I", "errorMessage", "", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class TooFewDigits implements NumberConsumer5 {
        private final int minDigits;

        public TooFewDigits(int i10) {
            this.minDigits = i10;
        }

        @Override // kotlinx.datetime.internal.format.parser.NumberConsumer5
        public String errorMessage() {
            return "expected at least " + this.minDigits + " digits";
        }

        public final int getMinDigits() {
            return this.minDigits;
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.NumberConsumptionError$TooManyDigits */
    /* JADX INFO: compiled from: NumberConsumer.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m34209d2 = {"Lkotlinx/datetime/internal/format/parser/NumberConsumptionError$TooManyDigits;", "Lkotlinx/datetime/internal/format/parser/NumberConsumptionError;", "maxDigits", "", "(I)V", "getMaxDigits", "()I", "errorMessage", "", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class TooManyDigits implements NumberConsumer5 {
        private final int maxDigits;

        public TooManyDigits(int i10) {
            this.maxDigits = i10;
        }

        @Override // kotlinx.datetime.internal.format.parser.NumberConsumer5
        public String errorMessage() {
            return "expected at most " + this.maxDigits + " digits";
        }

        public final int getMaxDigits() {
            return this.maxDigits;
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.NumberConsumptionError$WrongConstant */
    /* JADX INFO: compiled from: NumberConsumer.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m34209d2 = {"Lkotlinx/datetime/internal/format/parser/NumberConsumptionError$WrongConstant;", "Lkotlinx/datetime/internal/format/parser/NumberConsumptionError;", "expected", "", "(Ljava/lang/String;)V", "getExpected", "()Ljava/lang/String;", "errorMessage", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class WrongConstant implements NumberConsumer5 {
        private final String expected;

        public WrongConstant(String expected) {
            Intrinsics3.m34267g(expected, "expected");
            this.expected = expected;
        }

        @Override // kotlinx.datetime.internal.format.parser.NumberConsumer5
        public String errorMessage() {
            return "expected '" + this.expected + CoreConstants.SINGLE_QUOTE_CHAR;
        }

        public final String getExpected() {
            return this.expected;
        }
    }

    String errorMessage();
}
