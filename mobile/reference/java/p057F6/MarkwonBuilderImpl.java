package p057F6;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p067G6.MarkwonTheme;
import p336f9.C8248d;

/* JADX INFO: renamed from: F6.f, reason: use source file name */
/* JADX INFO: compiled from: MarkwonBuilderImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class MarkwonBuilderImpl implements Markwon.a {

    /* JADX INFO: renamed from: a */
    public final Context f2096a;

    /* JADX INFO: renamed from: b */
    public final List<MarkwonPlugin> f2097b = new ArrayList(3);

    /* JADX INFO: renamed from: c */
    public TextView.BufferType f2098c = TextView.BufferType.SPANNABLE;

    /* JADX INFO: renamed from: d */
    public boolean f2099d = true;

    public MarkwonBuilderImpl(@NonNull Context context) {
        this.f2096a = context;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static List<MarkwonPlugin> m3215b(@NonNull List<MarkwonPlugin> list) {
        return new RegistryImpl(list).m3273b();
    }

    @Override // p057F6.Markwon.a
    @NonNull
    /* JADX INFO: renamed from: a */
    public Markwon.a mo3214a(@NonNull MarkwonPlugin markwonPlugin) {
        this.f2097b.add(markwonPlugin);
        return this;
    }

    @Override // p057F6.Markwon.a
    @NonNull
    public Markwon build() {
        if (this.f2097b.isEmpty()) {
            throw new IllegalStateException("No plugins were added to this builder. Use #usePlugin method to add them");
        }
        List<MarkwonPlugin> listM3215b = m3215b(this.f2097b);
        C8248d.b bVar = new C8248d.b();
        MarkwonTheme.a aVarM3844i = MarkwonTheme.m3844i(this.f2096a);
        MarkwonConfiguration.b bVar2 = new MarkwonConfiguration.b();
        MarkwonVisitorImpl.a aVar = new MarkwonVisitorImpl.a();
        MarkwonSpansFactoryImpl.a aVar2 = new MarkwonSpansFactoryImpl.a();
        for (MarkwonPlugin markwonPlugin : listM3215b) {
            markwonPlugin.mo3204g(bVar);
            markwonPlugin.mo3200c(aVarM3844i);
            markwonPlugin.mo3199b(bVar2);
            markwonPlugin.mo3198a(aVar);
            markwonPlugin.mo3203f(aVar2);
        }
        MarkwonConfiguration markwonConfigurationM3228h = bVar2.m3228h(aVarM3844i.m3889z(), aVar2.build());
        return new MarkwonImpl(this.f2098c, null, bVar.m28722f(), MarkwonVisitorFactory.m3243b(aVar, markwonConfigurationM3228h), markwonConfigurationM3228h, Collections.unmodifiableList(listM3215b), this.f2099d);
    }
}
