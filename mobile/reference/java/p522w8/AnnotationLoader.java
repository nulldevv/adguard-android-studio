package p522w8;

import java.util.List;
import p313d8.C7963g;
import p313d8.C7970n;
import p313d8.C7973q;
import p313d8.C7975s;
import p313d8.C7977u;
import p335f8.NameResolver;
import p390k8.MessageLite2;

/* JADX INFO: renamed from: w8.f, reason: use source file name */
/* JADX INFO: compiled from: AnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface AnnotationLoader<A> {
    /* JADX INFO: renamed from: b */
    List<A> mo15739b(ProtoContainer protoContainer, C7963g c7963g);

    /* JADX INFO: renamed from: d */
    List<A> mo15740d(ProtoContainer.a aVar);

    /* JADX INFO: renamed from: e */
    List<A> mo15741e(ProtoContainer protoContainer, MessageLite2 messageLite2, AnnotatedCallableKind annotatedCallableKind, int i10, C7977u c7977u);

    /* JADX INFO: renamed from: f */
    List<A> mo15742f(ProtoContainer protoContainer, MessageLite2 messageLite2, AnnotatedCallableKind annotatedCallableKind);

    /* JADX INFO: renamed from: g */
    List<A> mo15743g(C7973q c7973q, NameResolver nameResolver);

    /* JADX INFO: renamed from: h */
    List<A> mo15744h(ProtoContainer protoContainer, C7970n c7970n);

    /* JADX INFO: renamed from: i */
    List<A> mo15745i(ProtoContainer protoContainer, C7970n c7970n);

    /* JADX INFO: renamed from: j */
    List<A> mo15746j(C7975s c7975s, NameResolver nameResolver);

    /* JADX INFO: renamed from: k */
    List<A> mo15747k(ProtoContainer protoContainer, MessageLite2 messageLite2, AnnotatedCallableKind annotatedCallableKind);
}
