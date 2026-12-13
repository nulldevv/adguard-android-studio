package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p020C.Extension;
import p546z1.ExtensionInfo;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E1.n, reason: use source file name */
/* JADX INFO: compiled from: ExtensionsSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, m34209d2 = {"LE1/n;", "", "LC/a;", "extension", "", "idx", "Le7/E;", "c", "(LC/a;I)V", "g0", "(LC/a;)V", "o1", "", "enabled", "M0", "(LC/a;Z)V", "a", "()V", "V0", "()Ljava/lang/Boolean;", "e", "(Ljava/lang/Boolean;)V", "extensionsEnabled", "", "Lz1/g;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "extensionInfos", "b", "list", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ExtensionsSettingsStorage {

    /* JADX INFO: renamed from: E1.n$a */
    /* JADX INFO: compiled from: ExtensionsSettingsStorage.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m2665a(ExtensionsSettingsStorage extensionsSettingsStorage, Extension extension, int i10, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addExtension");
            }
            if ((i11 & 2) != 0) {
                i10 = -1;
            }
            extensionsSettingsStorage.mo2660c(extension, i10);
        }
    }

    /* JADX INFO: renamed from: M0 */
    void mo2656M0(Extension extension, boolean enabled);

    /* JADX INFO: renamed from: V0 */
    Boolean mo2657V0();

    /* JADX INFO: renamed from: a */
    void mo2658a();

    /* JADX INFO: renamed from: b */
    List<Extension> mo2659b();

    /* JADX INFO: renamed from: c */
    void mo2660c(Extension extension, int idx);

    /* JADX INFO: renamed from: d */
    List<ExtensionInfo> mo2661d();

    /* JADX INFO: renamed from: e */
    void mo2662e(Boolean bool);

    /* JADX INFO: renamed from: g0 */
    void mo2663g0(Extension extension);

    /* JADX INFO: renamed from: o1 */
    void mo2664o1(Extension extension);
}
