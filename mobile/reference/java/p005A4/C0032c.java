package p005A4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p045E4.ActViewConfiguration;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A4.c */
/* JADX INFO: compiled from: ViewInfos.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LA4/c;", "LA4/i;", "LE4/d;", "viewConfiguration", "<init>", "(LE4/d;)V", "c", "LE4/d;", DateTokenConverter.CONVERTER_KEY, "()LE4/d;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C0032c extends AbstractC0038i {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ActViewConfiguration viewConfiguration;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0032c(ActViewConfiguration viewConfiguration) {
        super(AbstractC0029F.a.CustomView);
        Intrinsics3.m34267g(viewConfiguration, "viewConfiguration");
        this.viewConfiguration = viewConfiguration;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ActViewConfiguration getViewConfiguration() {
        return this.viewConfiguration;
    }
}
