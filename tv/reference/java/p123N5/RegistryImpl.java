package p123N5;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p132O5.CorePlugin;

/* JADX INFO: renamed from: N5.p, reason: use source file name */
/* JADX INFO: compiled from: RegistryImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class RegistryImpl implements MarkwonPlugin.a {

    /* JADX INFO: renamed from: a */
    public final List<MarkwonPlugin> f3872a;

    /* JADX INFO: renamed from: b */
    public final List<MarkwonPlugin> f3873b;

    /* JADX INFO: renamed from: c */
    public final Set<MarkwonPlugin> f3874c = new HashSet(3);

    public RegistryImpl(@NonNull List<MarkwonPlugin> list) {
        this.f3872a = list;
        this.f3873b = new ArrayList(list.size());
    }

    /* JADX INFO: renamed from: a */
    public final void m4643a(@NonNull MarkwonPlugin markwonPlugin) {
        if (this.f3873b.contains(markwonPlugin)) {
            return;
        }
        if (this.f3874c.contains(markwonPlugin)) {
            throw new IllegalStateException("Cyclic dependency chain found: " + this.f3874c);
        }
        this.f3874c.add(markwonPlugin);
        markwonPlugin.mo4573e(this);
        this.f3874c.remove(markwonPlugin);
        if (this.f3873b.contains(markwonPlugin)) {
            return;
        }
        if (CorePlugin.class.isAssignableFrom(markwonPlugin.getClass())) {
            this.f3873b.add(0, markwonPlugin);
        } else {
            this.f3873b.add(markwonPlugin);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public List<MarkwonPlugin> m4644b() {
        Iterator<MarkwonPlugin> it = this.f3872a.iterator();
        while (it.hasNext()) {
            m4643a(it.next());
        }
        return this.f3873b;
    }
}
