package p060G;

import p334f7.Collections4;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G.j, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogEventDuplicate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LG/h;", "", "a", "(LG/h;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class FilteringLogEventDuplicate {
    /* JADX INFO: renamed from: a */
    public static final String m3529a(FilteringLogEvents filteringLogEvents) {
        Intrinsics3.m34267g(filteringLogEvents, "<this>");
        String simpleName = filteringLogEvents.getClass().getSimpleName();
        FilteringLogEventFilter.Companion companion = FilteringLogEventFilter.INSTANCE;
        String strM3534b = companion.m3534b(filteringLogEvents);
        String strM3535c = companion.m3535c(filteringLogEvents);
        if (strM3535c == null) {
            strM3535c = "";
        }
        return _Collections.m28223u0(Collections4.m28627p(simpleName, strM3534b, strM3535c), " ", null, null, 0, null, null, 62, null);
    }
}
