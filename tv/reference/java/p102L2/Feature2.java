package p102L2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L2.d, reason: use source file name */
/* JADX INFO: compiled from: Feature.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001BK\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR&\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR&\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, m19802d2 = {"LL2/d;", "", "Lkotlin/Function2;", "", "nameLocalizer", "descriptionLocalizer", "logo", "type", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;)V", "a", "Lkotlin/jvm/functions/Function2;", "b", "c", "Ljava/lang/String;", "getLogo", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "getType", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Feature2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function2<String, String, String> nameLocalizer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function2<String, String, String> descriptionLocalizer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String logo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String type;

    /* JADX WARN: Multi-variable type inference failed */
    public Feature2(Function2<? super String, ? super String, String> nameLocalizer, Function2<? super String, ? super String, String> descriptionLocalizer, String logo, String type) {
        Intrinsics.m19859f(nameLocalizer, "nameLocalizer");
        Intrinsics.m19859f(descriptionLocalizer, "descriptionLocalizer");
        Intrinsics.m19859f(logo, "logo");
        Intrinsics.m19859f(type, "type");
        this.nameLocalizer = nameLocalizer;
        this.descriptionLocalizer = descriptionLocalizer;
        this.logo = logo;
        this.type = type;
    }
}
