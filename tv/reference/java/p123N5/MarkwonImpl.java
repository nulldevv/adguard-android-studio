package p123N5;

import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import p378m8.Node2;
import p388n8.Parser8;

/* JADX INFO: renamed from: N5.h, reason: use source file name */
/* JADX INFO: compiled from: MarkwonImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class MarkwonImpl extends Markwon {

    /* JADX INFO: renamed from: a */
    public final TextView.BufferType f3854a;

    /* JADX INFO: renamed from: b */
    public final Parser8 f3855b;

    /* JADX INFO: renamed from: c */
    public final MarkwonVisitorFactory f3856c;

    /* JADX INFO: renamed from: d */
    public final MarkwonConfiguration f3857d;

    /* JADX INFO: renamed from: e */
    public final List<MarkwonPlugin> f3858e;

    /* JADX INFO: renamed from: f */
    public final boolean f3859f;

    public MarkwonImpl(@NonNull TextView.BufferType bufferType, @Nullable Markwon.b bVar, @NonNull Parser8 parser8, @NonNull MarkwonVisitorFactory markwonVisitorFactory, @NonNull MarkwonConfiguration markwonConfiguration, @NonNull List<MarkwonPlugin> list, boolean z9) {
        this.f3854a = bufferType;
        this.f3855b = parser8;
        this.f3856c = markwonVisitorFactory;
        this.f3857d = markwonConfiguration;
        this.f3858e = list;
        this.f3859f = z9;
    }

    @Override // p123N5.Markwon
    @NonNull
    /* JADX INFO: renamed from: b */
    public Node2 mo4583b(@NonNull String str) {
        Iterator<MarkwonPlugin> it = this.f3858e.iterator();
        while (it.hasNext()) {
            str = it.next().mo4570b(str);
        }
        return this.f3855b.m22416b(str);
    }

    @Override // p123N5.Markwon
    @NonNull
    /* JADX INFO: renamed from: c */
    public Spanned mo4584c(@NonNull Node2 node2) {
        Iterator<MarkwonPlugin> it = this.f3858e.iterator();
        while (it.hasNext()) {
            it.next().mo4572d(node2);
        }
        MarkwonVisitor markwonVisitorMo4615a = this.f3856c.mo4615a();
        node2.mo21686a(markwonVisitorMo4615a);
        Iterator<MarkwonPlugin> it2 = this.f3858e.iterator();
        while (it2.hasNext()) {
            it2.next().mo4576h(node2, markwonVisitorMo4615a);
        }
        return markwonVisitorMo4615a.builder().m4659l();
    }
}
