package p337g;

import android.content.Context;
import android.text.SpannableStringBuilder;
import androidx.annotation.StringRes;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import p071H0.OriginalCertificateInfo;
import p278b2.DateUtils;
import p315e.C7996l;
import p528x3.SpannableStringBuilderExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g.j, reason: use source file name */
/* JADX INFO: compiled from: OriginalCertificateInfoExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\u000b\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u000f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0013\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u00072\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LH0/a;", "originalCertificateInfo", "Landroid/text/SpannableStringBuilder;", DateTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;LH0/a;)Landroid/text/SpannableStringBuilder;", "", "title", "", "text", "c", "(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/lang/String;)Landroid/text/SpannableStringBuilder;", "Ljava/util/Date;", "date", "a", "(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/util/Date;)Landroid/text/SpannableStringBuilder;", "", "list", "b", "(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/util/List;)Landroid/text/SpannableStringBuilder;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class OriginalCertificateInfoExtensions {
    /* JADX INFO: renamed from: a */
    public static final SpannableStringBuilder m28744a(SpannableStringBuilder spannableStringBuilder, Context context, @StringRes int i10, Date date) {
        if (date == null) {
            return spannableStringBuilder;
        }
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)));
        Intrinsics3.m34266f(spannableStringBuilderAppend, "append(...)");
        SpannableStringBuilder spannableStringBuilderAppend2 = SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend).append((CharSequence) DateUtils.f13839a.m15311a(context, date));
        Intrinsics3.m34266f(spannableStringBuilderAppend2, "append(...)");
        SpannableStringBuilderExtensions.m39836a(SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend2));
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: b */
    public static final SpannableStringBuilder m28745b(SpannableStringBuilder spannableStringBuilder, Context context, @StringRes int i10, List<String> list) {
        if (list != null && !list.isEmpty()) {
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)));
            Intrinsics3.m34266f(spannableStringBuilderAppend, "append(...)");
            SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                SpannableStringBuilder spannableStringBuilderAppend2 = spannableStringBuilder.append((CharSequence) it.next());
                Intrinsics3.m34266f(spannableStringBuilderAppend2, "append(...)");
                SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend2);
            }
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: c */
    public static final SpannableStringBuilder m28746c(SpannableStringBuilder spannableStringBuilder, Context context, @StringRes int i10, String str) {
        if (str != null && str.length() != 0) {
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)));
            Intrinsics3.m34266f(spannableStringBuilderAppend, "append(...)");
            SpannableStringBuilder spannableStringBuilderAppend2 = SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend).append((CharSequence) str);
            Intrinsics3.m34266f(spannableStringBuilderAppend2, "append(...)");
            SpannableStringBuilderExtensions.m39836a(SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend2));
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: d */
    public static final SpannableStringBuilder m28747d(Context context, OriginalCertificateInfo originalCertificateInfo) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(originalCertificateInfo, "originalCertificateInfo");
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) context.getString(C7996l.f29043Lx));
        Intrinsics3.m34266f(spannableStringBuilderAppend, "append(...)");
        SpannableStringBuilder spannableStringBuilderAppend2 = m28746c(m28746c(m28746c(SpannableStringBuilderExtensions.m39836a(SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend)), context, C7996l.f28747Ex, originalCertificateInfo.getIssuedToCommonName()), context, C7996l.f29085Mx, originalCertificateInfo.getIssuedToOrganization()), context, C7996l.f29001Kx, originalCertificateInfo.getSerialNumber()).append((CharSequence) context.getString(C7996l.f28917Ix));
        Intrinsics3.m34266f(spannableStringBuilderAppend2, "append(...)");
        SpannableStringBuilder spannableStringBuilderAppend3 = m28746c(m28746c(SpannableStringBuilderExtensions.m39836a(SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend2)), context, C7996l.f28747Ex, originalCertificateInfo.getIssuedByCommonName()), context, C7996l.f29085Mx, originalCertificateInfo.getIssuedByOrganization()).append((CharSequence) context.getString(C7996l.f29253Qx));
        Intrinsics3.m34266f(spannableStringBuilderAppend3, "append(...)");
        SpannableStringBuilder spannableStringBuilderAppend4 = m28744a(m28744a(SpannableStringBuilderExtensions.m39836a(SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend3)), context, C7996l.f28959Jx, originalCertificateInfo.getIssuedOnDate()), context, C7996l.f28790Fx, originalCertificateInfo.getExpiresOnDate()).append((CharSequence) context.getString(C7996l.f28875Hx));
        Intrinsics3.m34266f(spannableStringBuilderAppend4, "append(...)");
        SpannableStringBuilder spannableStringBuilderAppend5 = m28746c(m28746c(SpannableStringBuilderExtensions.m39836a(SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend4)), context, C7996l.f29169Ox, originalCertificateInfo.getSha256fingerprint()), context, C7996l.f29127Nx, originalCertificateInfo.getSha1fingerprint()).append((CharSequence) context.getString(C7996l.f28833Gx));
        Intrinsics3.m34266f(spannableStringBuilderAppend5, "append(...)");
        return m28745b(SpannableStringBuilderExtensions.m39836a(SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend5)), context, C7996l.f29211Px, originalCertificateInfo.m4217j());
    }
}
