package p000A;

import java.util.List;
import p138P2.UpdatableModule;
import p144Q.ExtensionsSettingsImpexParamsProvider;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A.f, reason: use source file name */
/* JADX INFO: compiled from: ExtensionsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0012J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0011\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m19802d2 = {"LA/f;", "LP2/b;", "LQ/d;", "", "", "fullFunctionalityAvailable", "LA/f$a;", "b", "(Z)LA/f$a;", "", "LA/a;", "I0", "()Ljava/util/List;", "A", "()Z", "setExtensionsEnabled", "(Z)V", "extensionsEnabled", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface ExtensionsManager3 extends UpdatableModule, ExtensionsSettingsImpexParamsProvider {

    /* JADX INFO: renamed from: A.f$a, reason: from toString */
    /* JADX INFO: compiled from: ExtensionsManager.kt */
    @Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"LA/f$a;", "", "", "LA/a;", "enabledExtensions", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ParamsForProtection {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Extension> enabledExtensions;

        public ParamsForProtection(List<Extension> enabledExtensions) {
            Intrinsics.m19859f(enabledExtensions, "enabledExtensions");
            this.enabledExtensions = enabledExtensions;
        }

        /* JADX INFO: renamed from: a */
        public final List<Extension> m37a() {
            return this.enabledExtensions;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ParamsForProtection) && Intrinsics.m19854a(this.enabledExtensions, ((ParamsForProtection) other).enabledExtensions);
        }

        public int hashCode() {
            return this.enabledExtensions.hashCode();
        }

        public String toString() {
            return "ParamsForProtection(enabledExtensions=" + this.enabledExtensions + ")";
        }
    }

    /* JADX INFO: renamed from: A */
    boolean mo34A();

    /* JADX INFO: renamed from: I0 */
    List<Extension> mo35I0();

    /* JADX INFO: renamed from: b */
    ParamsForProtection mo36b(boolean fullFunctionalityAvailable);
}
