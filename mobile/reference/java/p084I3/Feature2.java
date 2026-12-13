package p084I3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p056F5.LocaleInfo;
import p056F5.Localization;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I3.d, reason: use source file name */
/* JADX INFO: compiled from: Feature.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001BK\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rR&\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR&\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, m34209d2 = {"LI3/d;", "", "Lkotlin/Function2;", "", "nameLocalizer", "descriptionLocalizer", "logo", "type", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;)V", "LF5/f;", "localization", "b", "(LF5/f;)Ljava/lang/String;", "a", "Lkotlin/jvm/functions/Function2;", "c", "Ljava/lang/String;", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "getType", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Feature2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function2<String, String, String> nameLocalizer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function2<String, String, String> descriptionLocalizer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String logo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String type;

    /* JADX WARN: Multi-variable type inference failed */
    public Feature2(Function2<? super String, ? super String, String> nameLocalizer, Function2<? super String, ? super String, String> descriptionLocalizer, String logo, String type) {
        Intrinsics3.m34267g(nameLocalizer, "nameLocalizer");
        Intrinsics3.m34267g(descriptionLocalizer, "descriptionLocalizer");
        Intrinsics3.m34267g(logo, "logo");
        Intrinsics3.m34267g(type, "type");
        this.nameLocalizer = nameLocalizer;
        this.descriptionLocalizer = descriptionLocalizer;
        this.logo = logo;
        this.type = type;
    }

    /* JADX INFO: renamed from: a */
    public final String m6270a(Localization localization) {
        Intrinsics3.m34267g(localization, "localization");
        LocaleInfo localeInfoM3187a = localization.m3187a();
        return this.descriptionLocalizer.mo40893invoke(localeInfoM3187a.getLanguage(), localeInfoM3187a.m3185c());
    }

    /* JADX INFO: renamed from: b */
    public final String m6271b(Localization localization) {
        Intrinsics3.m34267g(localization, "localization");
        LocaleInfo localeInfoM3187a = localization.m3187a();
        return this.nameLocalizer.mo40893invoke(localeInfoM3187a.getLanguage(), localeInfoM3187a.m3185c());
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }
}
