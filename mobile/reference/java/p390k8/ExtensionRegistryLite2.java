package p390k8;

import androidx.core.internal.view.SupportMenu;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: k8.g, reason: use source file name */
/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes3.dex */
public class ExtensionRegistryLite2 {

    /* JADX INFO: renamed from: b */
    public static final ExtensionRegistryLite2 f36602b = new ExtensionRegistryLite2(true);

    /* JADX INFO: renamed from: a */
    public final Map<a, GeneratedMessageLite2.f<?, ?>> f36603a;

    /* JADX INFO: renamed from: k8.g$a */
    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Object f36604a;

        /* JADX INFO: renamed from: b */
        public final int f36605b;

        public a(Object obj, int i10) {
            this.f36604a = obj;
            this.f36605b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f36604a == aVar.f36604a && this.f36605b == aVar.f36605b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f36604a) * SupportMenu.USER_MASK) + this.f36605b;
        }
    }

    public ExtensionRegistryLite2() {
        this.f36603a = new HashMap();
    }

    /* JADX INFO: renamed from: c */
    public static ExtensionRegistryLite2 m34025c() {
        return f36602b;
    }

    /* JADX INFO: renamed from: d */
    public static ExtensionRegistryLite2 m34026d() {
        return new ExtensionRegistryLite2();
    }

    /* JADX INFO: renamed from: a */
    public final void m34027a(GeneratedMessageLite2.f<?, ?> fVar) {
        this.f36603a.put(new a(fVar.m34085b(), fVar.m34087d()), fVar);
    }

    /* JADX INFO: renamed from: b */
    public <ContainingType extends MessageLite2> GeneratedMessageLite2.f<ContainingType, ?> m34028b(ContainingType containingtype, int i10) {
        return (GeneratedMessageLite2.f) this.f36603a.get(new a(containingtype, i10));
    }

    public ExtensionRegistryLite2(boolean z9) {
        this.f36603a = Collections.emptyMap();
    }
}
