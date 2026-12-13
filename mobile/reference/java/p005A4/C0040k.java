package p005A4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p035D4.Buttons;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A4.k */
/* JADX INFO: compiled from: ViewInfos.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LA4/k;", "LA4/j;", "LD4/c;", "config", "<init>", "(LD4/c;)V", "c", "LD4/c;", DateTokenConverter.CONVERTER_KEY, "()LD4/c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C0040k extends AbstractC0039j {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Buttons config;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0040k(Buttons config) {
        super(AbstractC0029F.a.Button);
        Intrinsics3.m34267g(config, "config");
        this.config = config;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Buttons getConfig() {
        return this.config;
    }
}
