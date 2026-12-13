package p057F6;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: F6.m, reason: use source file name */
/* JADX INFO: compiled from: MarkwonVisitorFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MarkwonVisitorFactory {

    /* JADX INFO: renamed from: F6.m$a */
    /* JADX INFO: compiled from: MarkwonVisitorFactory.java */
    public class a extends MarkwonVisitorFactory {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MarkwonVisitor.b f2122a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MarkwonConfiguration f2123b;

        public a(MarkwonVisitor.b bVar, MarkwonConfiguration markwonConfiguration) {
            this.f2122a = bVar;
            this.f2123b = markwonConfiguration;
        }

        @Override // p057F6.MarkwonVisitorFactory
        @NonNull
        /* JADX INFO: renamed from: a */
        public MarkwonVisitor mo3244a() {
            return this.f2122a.mo3241b(this.f2123b, new RenderPropsImpl());
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static MarkwonVisitorFactory m3243b(@NonNull MarkwonVisitor.b bVar, @NonNull MarkwonConfiguration markwonConfiguration) {
        return new a(bVar, markwonConfiguration);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public abstract MarkwonVisitor mo3244a();
}
