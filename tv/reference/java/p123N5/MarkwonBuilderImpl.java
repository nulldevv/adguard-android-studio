package p123N5;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p132O5.MarkwonTheme;
import p388n8.Parser8;

/* JADX INFO: renamed from: N5.f, reason: use source file name */
/* JADX INFO: compiled from: MarkwonBuilderImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class MarkwonBuilderImpl implements Markwon.a {

    /* JADX INFO: renamed from: a */
    public final Context f3836a;

    /* JADX INFO: renamed from: b */
    public final List<MarkwonPlugin> f3837b = new ArrayList(3);

    /* JADX INFO: renamed from: c */
    public TextView.BufferType f3838c = TextView.BufferType.SPANNABLE;

    /* JADX INFO: renamed from: d */
    public boolean f3839d = true;

    public MarkwonBuilderImpl(@NonNull Context context) {
        this.f3836a = context;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static List<MarkwonPlugin> m4586b(@NonNull List<MarkwonPlugin> list) {
        return new RegistryImpl(list).m4644b();
    }

    @Override // p123N5.Markwon.a
    @NonNull
    /* JADX INFO: renamed from: a */
    public Markwon.a mo4585a(@NonNull MarkwonPlugin markwonPlugin) {
        this.f3837b.add(markwonPlugin);
        return this;
    }

    @Override // p123N5.Markwon.a
    @NonNull
    public Markwon build() {
        if (this.f3837b.isEmpty()) {
            throw new IllegalStateException("No plugins were added to this builder. Use #usePlugin method to add them");
        }
        List<MarkwonPlugin> listM4586b = m4586b(this.f3837b);
        Parser8.b bVar = new Parser8.b();
        MarkwonTheme.a aVarM4786i = MarkwonTheme.m4786i(this.f3836a);
        MarkwonConfiguration.b bVar2 = new MarkwonConfiguration.b();
        MarkwonVisitorImpl.a aVar = new MarkwonVisitorImpl.a();
        MarkwonSpansFactoryImpl.a aVar2 = new MarkwonSpansFactoryImpl.a();
        for (MarkwonPlugin markwonPlugin : listM4586b) {
            markwonPlugin.mo4577i(bVar);
            markwonPlugin.mo4575g(aVarM4786i);
            markwonPlugin.mo4571c(bVar2);
            markwonPlugin.mo4574f(aVar);
            markwonPlugin.mo4569a(aVar2);
        }
        MarkwonConfiguration markwonConfigurationM4599h = bVar2.m4599h(aVarM4786i.m4831z(), aVar2.build());
        return new MarkwonImpl(this.f3838c, null, bVar.m22423f(), MarkwonVisitorFactory.m4614b(aVar, markwonConfigurationM4599h), markwonConfigurationM4599h, Collections.unmodifiableList(listM4586b), this.f3839d);
    }
}
