package p437s7;

import androidx.core.internal.view.SupportMenu;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: s7.g, reason: use source file name */
/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes3.dex */
public class ExtensionRegistryLite2 {

    /* JADX INFO: renamed from: b */
    public static final ExtensionRegistryLite2 f20281b = new ExtensionRegistryLite2(true);

    /* JADX INFO: renamed from: a */
    public final Map<a, GeneratedMessageLite2.f<?, ?>> f20282a;

    /* JADX INFO: renamed from: s7.g$a */
    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Object f20283a;

        /* JADX INFO: renamed from: b */
        public final int f20284b;

        public a(Object obj, int i9) {
            this.f20283a = obj;
            this.f20284b = i9;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f20283a == aVar.f20283a && this.f20284b == aVar.f20284b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f20283a) * SupportMenu.USER_MASK) + this.f20284b;
        }
    }

    public ExtensionRegistryLite2() {
        this.f20282a = new HashMap();
    }

    /* JADX INFO: renamed from: c */
    public static ExtensionRegistryLite2 m24085c() {
        return f20281b;
    }

    /* JADX INFO: renamed from: d */
    public static ExtensionRegistryLite2 m24086d() {
        return new ExtensionRegistryLite2();
    }

    /* JADX INFO: renamed from: a */
    public final void m24087a(GeneratedMessageLite2.f<?, ?> fVar) {
        this.f20282a.put(new a(fVar.m24145b(), fVar.m24147d()), fVar);
    }

    /* JADX INFO: renamed from: b */
    public <ContainingType extends MessageLite2> GeneratedMessageLite2.f<ContainingType, ?> m24088b(ContainingType containingtype, int i9) {
        return (GeneratedMessageLite2.f) this.f20282a.get(new a(containingtype, i9));
    }

    public ExtensionRegistryLite2(boolean z9) {
        this.f20282a = Collections.emptyMap();
    }
}
