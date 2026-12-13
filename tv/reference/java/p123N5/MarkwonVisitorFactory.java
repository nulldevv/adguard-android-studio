package p123N5;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: N5.m, reason: use source file name */
/* JADX INFO: compiled from: MarkwonVisitorFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MarkwonVisitorFactory {

    /* JADX INFO: renamed from: N5.m$a */
    /* JADX INFO: compiled from: MarkwonVisitorFactory.java */
    public class a extends MarkwonVisitorFactory {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MarkwonVisitor.b f3862a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MarkwonConfiguration f3863b;

        public a(MarkwonVisitor.b bVar, MarkwonConfiguration markwonConfiguration) {
            this.f3862a = bVar;
            this.f3863b = markwonConfiguration;
        }

        @Override // p123N5.MarkwonVisitorFactory
        @NonNull
        /* JADX INFO: renamed from: a */
        public MarkwonVisitor mo4615a() {
            return this.f3862a.mo4612b(this.f3863b, new RenderPropsImpl());
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static MarkwonVisitorFactory m4614b(@NonNull MarkwonVisitor.b bVar, @NonNull MarkwonConfiguration markwonConfiguration) {
        return new a(bVar, markwonConfiguration);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public abstract MarkwonVisitor mo4615a();
}
