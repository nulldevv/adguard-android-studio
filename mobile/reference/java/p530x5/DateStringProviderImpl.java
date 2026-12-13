package p530x5;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x5.h, reason: use source file name */
/* JADX INFO: compiled from: DateStringProviderImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lx5/h;", "Lx5/g;", "Ljava/util/Locale;", "locale", "<init>", "(Ljava/util/Locale;)V", "", "pattern", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/Locale;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DateStringProviderImpl implements DateStringProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Locale locale;

    public DateStringProviderImpl(Locale locale) {
        Intrinsics3.m34267g(locale, "locale");
        this.locale = locale;
    }

    @Override // p530x5.DateStringProvider
    /* JADX INFO: renamed from: a */
    public String mo39888a(String pattern) {
        Intrinsics3.m34267g(pattern, "pattern");
        String str = new SimpleDateFormat(pattern, this.locale).format(new Date());
        Intrinsics3.m34266f(str, "format(...)");
        return str;
    }
}
