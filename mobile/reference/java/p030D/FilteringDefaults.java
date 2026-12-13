package p030D;

import android.content.Context;
import androidx.core.app.LocaleManagerCompat;
import androidx.core.os.LocaleListCompat;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p334f7.CollectionsJVM;
import p334f7.PrimitiveIterators;
import p334f7.SetsJVM;
import p334f7._Collections;
import p552z7.PrimitiveRanges2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D.f, reason: use source file name */
/* JADX INFO: compiled from: FilteringDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"LD/f;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "", "a", "(Landroid/content/Context;)Ljava/util/Set;", "", "", "b", "Ljava/util/List;", "()Ljava/util/List;", "dnsFilterListIds", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilteringDefaults {

    /* JADX INFO: renamed from: a */
    public static final FilteringDefaults f913a = new FilteringDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final List<Integer> dnsFilterListIds = CollectionsJVM.m28616e(1);

    /* JADX INFO: renamed from: a */
    public final Set<String> m1503a(Context context) {
        String language;
        Intrinsics3.m34267g(context, "context");
        LocaleListCompat systemLocales = LocaleManagerCompat.getSystemLocales(context);
        Intrinsics3.m34266f(systemLocales, "getSystemLocales(...)");
        PrimitiveRanges2 primitiveRanges2M40833q = _Ranges.m40833q(0, systemLocales.size());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = primitiveRanges2M40833q.iterator();
        while (it.hasNext()) {
            Locale locale = systemLocales.get(((PrimitiveIterators) it).nextInt());
            String str = null;
            if (locale != null && (language = locale.getLanguage()) != null) {
                Intrinsics3.m34264d(language);
                if (language.length() > 0) {
                    str = language;
                }
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        Set<String> setM28202d1 = _Collections.m28202d1(arrayList);
        return setM28202d1.isEmpty() ? SetsJVM.m28320c(Locale.getDefault().getLanguage()) : setM28202d1;
    }

    /* JADX INFO: renamed from: b */
    public final List<Integer> m1504b() {
        return dnsFilterListIds;
    }
}
