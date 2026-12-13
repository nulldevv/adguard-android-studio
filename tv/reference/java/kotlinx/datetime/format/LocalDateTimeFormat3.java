package kotlinx.datetime.format;

import kotlinx.datetime.internal.math;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeFieldContainer, reason: use source file name */
/* JADX INFO: compiled from: LocalDateTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFieldContainer;", "Lkotlinx/datetime/format/DateFieldContainer;", "Lkotlinx/datetime/format/TimeFieldContainer;", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
public interface LocalDateTimeFormat3 extends DateFieldContainer, TimeFieldContainer {

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeFieldContainer$DefaultImpls */
    /* JADX INFO: compiled from: LocalDateTimeFormat.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class DefaultImpls {
        public static math getFractionOfSecond(LocalDateTimeFormat3 localDateTimeFormat3) {
            return TimeFieldContainer.DefaultImpls.getFractionOfSecond(localDateTimeFormat3);
        }

        public static void setFractionOfSecond(LocalDateTimeFormat3 localDateTimeFormat3, math mathVar) {
            TimeFieldContainer.DefaultImpls.setFractionOfSecond(localDateTimeFormat3, mathVar);
        }
    }
}
