package p057F6;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p067G6.CorePlugin;

/* JADX INFO: renamed from: F6.p, reason: use source file name */
/* JADX INFO: compiled from: RegistryImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class RegistryImpl implements MarkwonPlugin.a {

    /* JADX INFO: renamed from: a */
    public final List<MarkwonPlugin> f2132a;

    /* JADX INFO: renamed from: b */
    public final List<MarkwonPlugin> f2133b;

    /* JADX INFO: renamed from: c */
    public final Set<MarkwonPlugin> f2134c = new HashSet(3);

    public RegistryImpl(@NonNull List<MarkwonPlugin> list) {
        this.f2132a = list;
        this.f2133b = new ArrayList(list.size());
    }

    /* JADX INFO: renamed from: a */
    public final void m3272a(@NonNull MarkwonPlugin markwonPlugin) {
        if (this.f2133b.contains(markwonPlugin)) {
            return;
        }
        if (this.f2134c.contains(markwonPlugin)) {
            throw new IllegalStateException("Cyclic dependency chain found: " + this.f2134c);
        }
        this.f2134c.add(markwonPlugin);
        markwonPlugin.mo3201d(this);
        this.f2134c.remove(markwonPlugin);
        if (this.f2133b.contains(markwonPlugin)) {
            return;
        }
        if (CorePlugin.class.isAssignableFrom(markwonPlugin.getClass())) {
            this.f2133b.add(0, markwonPlugin);
        } else {
            this.f2133b.add(markwonPlugin);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public List<MarkwonPlugin> m3273b() {
        Iterator<MarkwonPlugin> it = this.f2132a.iterator();
        while (it.hasNext()) {
            m3272a(it.next());
        }
        return this.f2133b;
    }
}
