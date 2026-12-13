package p406m2;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import p056F5.Localization;
import p253Z2.DataConverters;
import p315e.C7986b;
import p337g.StringExtenstions;
import p337g.TupleDoubleDataUnitExtensions;
import p540y5.DataConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m2.c, reason: use source file name */
/* JADX INFO: compiled from: RequestsStatsSummaryExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\u001a1\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Landroid/content/Context;", "LF5/f;", "localization", "", "blockedAds", "blockedTrackers", "totalRequests", "", "a", "(Landroid/content/Context;LF5/f;JJJ)Ljava/lang/CharSequence;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class RequestsStatsSummaryExtensions {
    /* JADX INFO: renamed from: a */
    public static final CharSequence m34925a(Context context, Localization localization, long j10, long j11, long j12) {
        Intrinsics3.m34267g(context, "<this>");
        Intrinsics3.m34267g(localization, "localization");
        DataConverter dataConverterM13956b = DataConverters.m13956b(DataConverters.f12628a, localization, null, 2, null);
        String strM28758b = TupleDoubleDataUnitExtensions.m28758b(DataConverter.m40422b(dataConverterM13956b, j10, 0, 2, null), context);
        String strM28758b2 = TupleDoubleDataUnitExtensions.m28758b(DataConverter.m40422b(dataConverterM13956b, j11, 0, 2, null), context);
        String strM28758b3 = TupleDoubleDataUnitExtensions.m28758b(DataConverter.m40422b(dataConverterM13956b, j12, 0, 2, null), context);
        SpannableString spannableStringM28754c = StringExtenstions.m28754c(" / ", context, C7986b.f27269C);
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) StringExtenstions.m28754c(strM28758b, context, C7986b.f27274H)).append((CharSequence) spannableStringM28754c).append((CharSequence) StringExtenstions.m28754c(strM28758b2, context, C7986b.f27272F)).append((CharSequence) spannableStringM28754c).append((CharSequence) StringExtenstions.m28754c(strM28758b3, context, C7986b.f27276J));
        Intrinsics3.m34266f(spannableStringBuilderAppend, "append(...)");
        return spannableStringBuilderAppend;
    }
}
