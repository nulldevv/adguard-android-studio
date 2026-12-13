package p005A4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p035D4.ViewConfiguration2;
import p539y4.Dialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A4.l */
/* JADX INFO: compiled from: ViewInfos.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LA4/l;", "LA4/F;", "LD4/r;", "Ly4/b;", "viewConfiguration", "<init>", "(LD4/r;)V", "c", "LD4/r;", DateTokenConverter.CONVERTER_KEY, "()LD4/r;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C0041l extends AbstractC0029F {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ViewConfiguration2<Dialog> viewConfiguration;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0041l(ViewConfiguration2<Dialog> viewConfiguration) {
        super(AbstractC0029F.a.CustomView, 0, 2, null);
        Intrinsics3.m34267g(viewConfiguration, "viewConfiguration");
        this.viewConfiguration = viewConfiguration;
    }

    /* JADX INFO: renamed from: d */
    public final ViewConfiguration2<Dialog> m161d() {
        return this.viewConfiguration;
    }
}
