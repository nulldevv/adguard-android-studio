package p123N5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p378m8.Node2;
import p378m8.Visitor;

/* JADX INFO: renamed from: N5.l, reason: use source file name */
/* JADX INFO: compiled from: MarkwonVisitor.java */
/* JADX INFO: loaded from: classes2.dex */
public interface MarkwonVisitor extends Visitor {

    /* JADX INFO: renamed from: N5.l$a */
    /* JADX INFO: compiled from: MarkwonVisitor.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo4578a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Node2 node2);

        /* JADX INFO: renamed from: b */
        void mo4579b(@NonNull MarkwonVisitor markwonVisitor, @NonNull Node2 node2);
    }

    /* JADX INFO: renamed from: N5.l$b */
    /* JADX INFO: compiled from: MarkwonVisitor.java */
    public interface b {
        @NonNull
        /* JADX INFO: renamed from: a */
        <N extends Node2> b mo4611a(@NonNull Class<N> cls, @Nullable c<? super N> cVar);

        @NonNull
        /* JADX INFO: renamed from: b */
        MarkwonVisitor mo4612b(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps);
    }

    /* JADX INFO: renamed from: N5.l$c */
    /* JADX INFO: compiled from: MarkwonVisitor.java */
    public interface c<N extends Node2> {
        /* JADX INFO: renamed from: a */
        void mo4613a(@NonNull MarkwonVisitor markwonVisitor, @NonNull N n9);
    }

    /* JADX INFO: renamed from: C */
    <N extends Node2> void mo4601C(@NonNull N n9, int i9);

    @NonNull
    /* JADX INFO: renamed from: D */
    RenderProps mo4602D();

    @NonNull
    SpannableBuilder2 builder();

    /* JADX INFO: renamed from: e */
    void mo4603e(int i9, @Nullable Object obj);

    /* JADX INFO: renamed from: g */
    void mo4604g(@NonNull Node2 node2);

    int length();

    /* JADX INFO: renamed from: m */
    boolean mo4605m(@NonNull Node2 node2);

    @NonNull
    /* JADX INFO: renamed from: p */
    MarkwonConfiguration mo4606p();

    /* JADX INFO: renamed from: q */
    void mo4607q();

    /* JADX INFO: renamed from: s */
    void mo4608s(@NonNull Node2 node2);

    /* JADX INFO: renamed from: v */
    void mo4609v();

    /* JADX INFO: renamed from: w */
    void mo4610w(@NonNull Node2 node2);
}
