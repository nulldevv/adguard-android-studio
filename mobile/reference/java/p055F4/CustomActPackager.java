package p055F4;

import android.view.View;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.Unit;
import p539y4.ActType;
import p539y4.SceneDialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: F4.b, reason: use source file name */
/* JADX INFO: compiled from: CustomActPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R,\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0003\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"LF4/b;", "LF4/a;", "", "c", "I", "e", "()I", "layoutId", "Lkotlin/Function2;", "Landroid/view/View;", "Ly4/p;", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "inflaterPayload", "Ly4/a;", "Ly4/a;", "()Ly4/a;", "type", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CustomActPackager extends ActPackager {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int layoutId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function2<View, SceneDialog, Unit> inflaterPayload;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ActType type;

    @Override // p055F4.ActPackager
    /* JADX INFO: renamed from: c, reason: from getter */
    public ActType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: d */
    public final Function2<View, SceneDialog, Unit> m3163d() {
        return this.inflaterPayload;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getLayoutId() {
        return this.layoutId;
    }
}
