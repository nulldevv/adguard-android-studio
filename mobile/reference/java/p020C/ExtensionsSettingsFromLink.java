package p020C;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: C.i, reason: use source file name */
/* JADX INFO: compiled from: ExtensionsSettingsFromLink.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0005\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"LC/i;", "", "<init>", "()V", "", "a", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Boolean;)V", "extensionsEnabled", "", "LC/a;", "Ljava/util/List;", "()Ljava/util/List;", "c", "(Ljava/util/List;)V", "extensions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExtensionsSettingsFromLink {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Boolean extensionsEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List<Extension> extensions;

    /* JADX INFO: renamed from: a */
    public final List<Extension> m1078a() {
        return this.extensions;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getExtensionsEnabled() {
        return this.extensionsEnabled;
    }

    /* JADX INFO: renamed from: c */
    public final void m1080c(List<Extension> list) {
        this.extensions = list;
    }

    /* JADX INFO: renamed from: d */
    public final void m1081d(Boolean bool) {
        this.extensionsEnabled = bool;
    }
}
