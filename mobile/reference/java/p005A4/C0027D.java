package p005A4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p365i5.TextLambdaHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A4.D */
/* JADX INFO: compiled from: ViewInfos.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LA4/D;", "LA4/F;", "Li5/d;", "textLambda", "", "styleId", "<init>", "(Li5/d;I)V", "c", "Li5/d;", "e", "()Li5/d;", DateTokenConverter.CONVERTER_KEY, "I", "()I", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C0027D extends AbstractC0029F {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final TextLambdaHolder textLambda;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int styleId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0027D(TextLambdaHolder textLambda, int i10) {
        super(AbstractC0029F.a.Title, 0, 2, null);
        Intrinsics3.m34267g(textLambda, "textLambda");
        this.textLambda = textLambda;
        this.styleId = i10;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getStyleId() {
        return this.styleId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TextLambdaHolder getTextLambda() {
        return this.textLambda;
    }
}
