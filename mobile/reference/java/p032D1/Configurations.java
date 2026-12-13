package p032D1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.UpdateChannel;
import java.util.Map;
import p546z1.FlavorBuildChannel;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: D1.a, reason: use source file name */
/* JADX INFO: compiled from: Configurations.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0004R\u0014\u0010\u001f\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0004R\u0014\u0010#\u001a\u00020 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0004R\u0014\u0010'\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0004R\u0014\u0010)\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0004R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020 0*8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, m34209d2 = {"LD1/a;", "", "", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "vpnSessionName", "s", "httpsCAFileName", "u", "intermediateHttpsCAFileName", "f", "rootCaName", "k", "intermediateRootCaName", "n", "certificateNameInSystem", "j", "intermediateCertificateNameInSystem", "r", "appPackageName", DateTokenConverter.CONVERTER_KEY, "appName", "l", "apkName", "b", "appVersion", "g", "appVersionToUpdate", "c", "versionTitle", "t", "milestone", "", "e", "()I", "versionCode", "a", "developerName", "o", "defaultLanguageCode", "h", "defaultAppLanguage", "", "q", "()Ljava/util/Map;", "supportedLanguages", "Lcom/adguard/android/storage/UpdateChannel;", "p", "()Lcom/adguard/android/storage/UpdateChannel;", "defaultUpdateChannel", "Lz1/i;", "m", "()Lz1/i;", "flavorBuildChannel", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Configurations {
    /* JADX INFO: renamed from: a */
    String mo1590a();

    /* JADX INFO: renamed from: b */
    String mo1591b();

    /* JADX INFO: renamed from: c */
    String mo1592c();

    /* JADX INFO: renamed from: d */
    String mo1593d();

    /* JADX INFO: renamed from: e */
    int mo1594e();

    /* JADX INFO: renamed from: f */
    String mo1595f();

    /* JADX INFO: renamed from: g */
    String mo1596g();

    /* JADX INFO: renamed from: h */
    String mo1597h();

    /* JADX INFO: renamed from: i */
    String mo1598i();

    /* JADX INFO: renamed from: j */
    String mo1599j();

    /* JADX INFO: renamed from: k */
    String mo1600k();

    /* JADX INFO: renamed from: l */
    String mo1601l();

    /* JADX INFO: renamed from: m */
    FlavorBuildChannel mo1602m();

    /* JADX INFO: renamed from: n */
    String mo1603n();

    /* JADX INFO: renamed from: o */
    String mo1604o();

    /* JADX INFO: renamed from: p */
    UpdateChannel mo1605p();

    /* JADX INFO: renamed from: q */
    Map<String, Integer> mo1606q();

    /* JADX INFO: renamed from: r */
    String mo1607r();

    /* JADX INFO: renamed from: s */
    String mo1608s();

    /* JADX INFO: renamed from: t */
    String mo1609t();

    /* JADX INFO: renamed from: u */
    String mo1610u();
}
