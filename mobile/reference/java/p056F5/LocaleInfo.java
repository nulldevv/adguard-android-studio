package p056F5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: F5.e, reason: use source file name and from toString */
/* JADX INFO: compiled from: LocaleInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\nR\u0011\u0010\u001b\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\n¨\u0006\u001c"}, m34209d2 = {"LF5/e;", "", "", "language", "country", "LF5/c;", "locale", "<init>", "(Ljava/lang/String;Ljava/lang/String;LF5/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "getCountry", "c", "LF5/c;", "()LF5/c;", "localeWithCountry", DateTokenConverter.CONVERTER_KEY, "localeWithCountryUnderscored", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class LocaleInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String language;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String country;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final C0569c locale;

    public LocaleInfo(String language, String str, C0569c locale) {
        Intrinsics3.m34267g(language, "language");
        Intrinsics3.m34267g(locale, "locale");
        this.language = language;
        this.country = str;
        this.locale = locale;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final C0569c getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: c */
    public final String m3185c() {
        String str = this.country;
        if (str != null) {
            String str2 = this.language + "-" + str;
            if (str2 != null) {
                return str2;
            }
        }
        return this.language;
    }

    /* JADX INFO: renamed from: d */
    public final String m3186d() {
        String str = this.country;
        if (str != null) {
            String str2 = this.language + "_" + str;
            if (str2 != null) {
                return str2;
            }
        }
        return this.language;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocaleInfo)) {
            return false;
        }
        LocaleInfo localeInfo = (LocaleInfo) other;
        return Intrinsics3.m34262b(this.language, localeInfo.language) && Intrinsics3.m34262b(this.country, localeInfo.country) && Intrinsics3.m34262b(this.locale, localeInfo.locale);
    }

    public int hashCode() {
        int iHashCode = this.language.hashCode() * 31;
        String str = this.country;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.locale.hashCode();
    }

    public String toString() {
        return "LocaleInfo(language=" + this.language + ", country=" + this.country + ", locale=" + this.locale + ")";
    }
}
