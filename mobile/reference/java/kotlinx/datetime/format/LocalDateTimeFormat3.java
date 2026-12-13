package kotlinx.datetime.format;

import kotlinx.datetime.internal.math;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeFieldContainer, reason: use source file name */
/* JADX INFO: compiled from: LocalDateTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFieldContainer;", "Lkotlinx/datetime/format/DateFieldContainer;", "Lkotlinx/datetime/format/TimeFieldContainer;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public interface LocalDateTimeFormat3 extends DateFieldContainer, TimeFieldContainer {

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeFieldContainer$DefaultImpls */
    /* JADX INFO: compiled from: LocalDateTimeFormat.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class DefaultImpls {
        public static math getFractionOfSecond(LocalDateTimeFormat3 localDateTimeFormat3) {
            return TimeFieldContainer.DefaultImpls.getFractionOfSecond(localDateTimeFormat3);
        }

        public static void setFractionOfSecond(LocalDateTimeFormat3 localDateTimeFormat3, math mathVar) {
            TimeFieldContainer.DefaultImpls.setFractionOfSecond(localDateTimeFormat3, mathVar);
        }
    }
}
