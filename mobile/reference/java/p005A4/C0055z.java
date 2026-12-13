package p005A4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p035D4.Recycler2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A4.z */
/* JADX INFO: compiled from: ViewInfos.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LA4/z;", "T", "LA4/F;", "LD4/p;", "recyclerConfig", "<init>", "(LD4/p;)V", "c", "LD4/p;", DateTokenConverter.CONVERTER_KEY, "()LD4/p;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C0055z<T> extends AbstractC0029F {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Recycler2<T> recyclerConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0055z(Recycler2<T> recyclerConfig) {
        super(AbstractC0029F.a.Recycler, 0, 2, null);
        Intrinsics3.m34267g(recyclerConfig, "recyclerConfig");
        this.recyclerConfig = recyclerConfig;
    }

    /* JADX INFO: renamed from: d */
    public final Recycler2<T> m211d() {
        return this.recyclerConfig;
    }
}
