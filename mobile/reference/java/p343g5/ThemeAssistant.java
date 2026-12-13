package p343g5;

import android.content.res.Resources;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: g5.t, reason: use source file name */
/* JADX INFO: compiled from: ThemeAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lg5/t;", "", "<init>", "()V", "", "a", "()Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ThemeAssistant {

    /* JADX INFO: renamed from: a */
    public static final ThemeAssistant f32390a = new ThemeAssistant();

    /* JADX INFO: renamed from: a */
    public final boolean m29094a() {
        return (Resources.getSystem().getConfiguration().uiMode & 48) == 32;
    }
}
