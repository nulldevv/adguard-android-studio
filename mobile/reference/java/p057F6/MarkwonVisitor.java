package p057F6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p325e9.Node2;
import p325e9.Visitor;

/* JADX INFO: renamed from: F6.l, reason: use source file name */
/* JADX INFO: compiled from: MarkwonVisitor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface MarkwonVisitor extends Visitor {

    /* JADX INFO: renamed from: F6.l$a */
    /* JADX INFO: compiled from: MarkwonVisitor.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo3207a(@NonNull MarkwonVisitor markwonVisitor, @NonNull Node2 node2);

        /* JADX INFO: renamed from: b */
        void mo3208b(@NonNull MarkwonVisitor markwonVisitor, @NonNull Node2 node2);
    }

    /* JADX INFO: renamed from: F6.l$b */
    /* JADX INFO: compiled from: MarkwonVisitor.java */
    public interface b {
        @NonNull
        /* JADX INFO: renamed from: a */
        <N extends Node2> b mo3240a(@NonNull Class<N> cls, @Nullable c<? super N> cVar);

        @NonNull
        /* JADX INFO: renamed from: b */
        MarkwonVisitor mo3241b(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps);
    }

    /* JADX INFO: renamed from: F6.l$c */
    /* JADX INFO: compiled from: MarkwonVisitor.java */
    public interface c<N extends Node2> {
        /* JADX INFO: renamed from: a */
        void mo3242a(@NonNull MarkwonVisitor markwonVisitor, @NonNull N n10);
    }

    @NonNull
    /* JADX INFO: renamed from: A */
    RenderProps mo3230A();

    /* JADX INFO: renamed from: E */
    void mo3231E(@NonNull Node2 node2);

    @NonNull
    SpannableBuilder2 builder();

    /* JADX INFO: renamed from: d */
    void mo3232d(int i10, @Nullable Object obj);

    /* JADX INFO: renamed from: g */
    void mo3233g(@NonNull Node2 node2);

    @NonNull
    /* JADX INFO: renamed from: l */
    MarkwonConfiguration mo3234l();

    int length();

    /* JADX INFO: renamed from: m */
    void mo3235m();

    /* JADX INFO: renamed from: s */
    void mo3236s(@NonNull Node2 node2);

    /* JADX INFO: renamed from: t */
    void mo3237t();

    /* JADX INFO: renamed from: x */
    boolean mo3238x(@NonNull Node2 node2);

    /* JADX INFO: renamed from: z */
    <N extends Node2> void mo3239z(@NonNull N n10, int i10);
}
