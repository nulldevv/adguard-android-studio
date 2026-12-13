package p441t1;

import java.util.List;
import p000A.Extension;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t1.n, reason: use source file name */
/* JADX INFO: compiled from: ExtensionsSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"Lt1/n;", "", "LA/a;", "extension", "", "idx", "Lm6/E;", "a", "(LA/a;I)V", "c", "(LA/a;)V", "", "A", "()Ljava/lang/Boolean;", "setExtensionsEnabled", "(Ljava/lang/Boolean;)V", "extensionsEnabled", "", "b", "()Ljava/util/List;", "list", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface ExtensionsSettingsStorage {

    /* JADX INFO: renamed from: t1.n$a */
    /* JADX INFO: compiled from: ExtensionsSettingsStorage.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m24547a(ExtensionsSettingsStorage extensionsSettingsStorage, Extension extension, int i9, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addExtension");
            }
            if ((i10 & 2) != 0) {
                i9 = -1;
            }
            extensionsSettingsStorage.mo24544a(extension, i9);
        }
    }

    /* JADX INFO: renamed from: A */
    Boolean mo24543A();

    /* JADX INFO: renamed from: a */
    void mo24544a(Extension extension, int idx);

    /* JADX INFO: renamed from: b */
    List<Extension> mo24545b();

    /* JADX INFO: renamed from: c */
    void mo24546c(Extension extension);
}
