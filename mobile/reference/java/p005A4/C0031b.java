package p005A4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p045E4.ActButtons2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A4.b */
/* JADX INFO: compiled from: ViewInfos.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LA4/b;", "LA4/a;", "LE4/g;", "config", "<init>", "(LE4/g;)V", "c", "LE4/g;", DateTokenConverter.CONVERTER_KEY, "()LE4/g;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C0031b extends AbstractC0030a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ActButtons2 config;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0031b(ActButtons2 config) {
        super(AbstractC0029F.a.Button);
        Intrinsics3.m34267g(config, "config");
        this.config = config;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ActButtons2 getConfig() {
        return this.config;
    }
}
