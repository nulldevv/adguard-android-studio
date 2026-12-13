package p057F6;

import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import p325e9.Node2;
import p336f9.C8248d;

/* JADX INFO: renamed from: F6.h, reason: use source file name */
/* JADX INFO: compiled from: MarkwonImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class MarkwonImpl extends Markwon {

    /* JADX INFO: renamed from: a */
    public final TextView.BufferType f2114a;

    /* JADX INFO: renamed from: b */
    public final C8248d f2115b;

    /* JADX INFO: renamed from: c */
    public final MarkwonVisitorFactory f2116c;

    /* JADX INFO: renamed from: d */
    public final MarkwonConfiguration f2117d;

    /* JADX INFO: renamed from: e */
    public final List<MarkwonPlugin> f2118e;

    /* JADX INFO: renamed from: f */
    public final boolean f2119f;

    public MarkwonImpl(@NonNull TextView.BufferType bufferType, @Nullable Markwon.b bVar, @NonNull C8248d c8248d, @NonNull MarkwonVisitorFactory markwonVisitorFactory, @NonNull MarkwonConfiguration markwonConfiguration, @NonNull List<MarkwonPlugin> list, boolean z9) {
        this.f2114a = bufferType;
        this.f2115b = c8248d;
        this.f2116c = markwonVisitorFactory;
        this.f2117d = markwonConfiguration;
        this.f2118e = list;
        this.f2119f = z9;
    }

    @Override // p057F6.Markwon
    @NonNull
    /* JADX INFO: renamed from: b */
    public Node2 mo3212b(@NonNull String str) {
        Iterator<MarkwonPlugin> it = this.f2118e.iterator();
        while (it.hasNext()) {
            str = it.next().mo3202e(str);
        }
        return this.f2115b.m28715b(str);
    }

    @Override // p057F6.Markwon
    @NonNull
    /* JADX INFO: renamed from: c */
    public Spanned mo3213c(@NonNull Node2 node2) {
        Iterator<MarkwonPlugin> it = this.f2118e.iterator();
        while (it.hasNext()) {
            it.next().mo3205h(node2);
        }
        MarkwonVisitor markwonVisitorMo3244a = this.f2116c.mo3244a();
        node2.mo27742a(markwonVisitorMo3244a);
        Iterator<MarkwonPlugin> it2 = this.f2118e.iterator();
        while (it2.hasNext()) {
            it2.next().mo3206i(node2, markwonVisitorMo3244a);
        }
        return markwonVisitorMo3244a.builder().m3288l();
    }
}
