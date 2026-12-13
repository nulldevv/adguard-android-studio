package p570o2;

import androidx.annotation.StringRes;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: o2.Z, reason: use source file name */
/* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\u0007\u0010\f¨\u0006\r"}, m34209d2 = {"Lo2/Z;", "", "", "title", "description", "<init>", "(ILjava/lang/Integer;)V", "a", "I", "b", "()I", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LowLevelSettingsCatalog2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Integer description;

    public LowLevelSettingsCatalog2(@StringRes int i10, @StringRes Integer num) {
        this.title = i10;
        this.description = num;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getTitle() {
        return this.title;
    }
}
