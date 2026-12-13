package p143O2;

import com.adguard.android.storage.Theme;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O2.o, reason: use source file name and from toString */
/* JADX INFO: compiled from: ThemeSnapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m34209d2 = {"LO2/o;", "", "Lcom/adguard/android/storage/Theme;", "theme", "", "highContrast", "", "languageCode", "<init>", "(Lcom/adguard/android/storage/Theme;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/storage/Theme;", "getTheme", "()Lcom/adguard/android/storage/Theme;", "b", "Z", "getHighContrast", "()Z", "c", "Ljava/lang/String;", "getLanguageCode", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ThemeSnapshot {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Theme theme;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean highContrast;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String languageCode;

    public ThemeSnapshot(Theme theme, boolean z9, String languageCode) {
        Intrinsics3.m34267g(theme, "theme");
        Intrinsics3.m34267g(languageCode, "languageCode");
        this.theme = theme;
        this.highContrast = z9;
        this.languageCode = languageCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThemeSnapshot)) {
            return false;
        }
        ThemeSnapshot themeSnapshot = (ThemeSnapshot) other;
        return this.theme == themeSnapshot.theme && this.highContrast == themeSnapshot.highContrast && Intrinsics3.m34262b(this.languageCode, themeSnapshot.languageCode);
    }

    public int hashCode() {
        return (((this.theme.hashCode() * 31) + Boolean.hashCode(this.highContrast)) * 31) + this.languageCode.hashCode();
    }

    public String toString() {
        return "ThemeSnapshot(theme=" + this.theme + ", highContrast=" + this.highContrast + ", languageCode=" + this.languageCode + ")";
    }
}
