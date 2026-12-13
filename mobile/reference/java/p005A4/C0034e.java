package p005A4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p025C4.MessageViewPackager;
import p539y4.SceneDialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A4.e */
/* JADX INFO: compiled from: ViewInfos.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"LA4/e;", "LA4/i;", "LC4/e;", "Ly4/p;", "viewPackager", "", "styleId", "<init>", "(LC4/e;I)V", "c", "LC4/e;", "e", "()LC4/e;", DateTokenConverter.CONVERTER_KEY, "I", "()I", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C0034e extends AbstractC0038i {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MessageViewPackager<SceneDialog> viewPackager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int styleId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0034e(MessageViewPackager<SceneDialog> viewPackager, int i10) {
        super(AbstractC0029F.a.Message);
        Intrinsics3.m34267g(viewPackager, "viewPackager");
        this.viewPackager = viewPackager;
        this.styleId = i10;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getStyleId() {
        return this.styleId;
    }

    /* JADX INFO: renamed from: e */
    public final MessageViewPackager<SceneDialog> m156e() {
        return this.viewPackager;
    }
}
