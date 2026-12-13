package p512P3;

import androidx.annotation.StringRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P3.d, reason: use source file name */
/* JADX INFO: compiled from: Group.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\r\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"LP3/d;", "", "", "group", "", "groupTitle", "groupMessage", "groupSubText", "<init>", "(Ljava/lang/String;IILjava/lang/Integer;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "I", DateTokenConverter.CONVERTER_KEY, "()I", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Group2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String group;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int groupTitle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int groupMessage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Integer groupSubText;

    public Group2(String group, @StringRes int i9, @StringRes int i10, @StringRes Integer num) {
        Intrinsics.m19859f(group, "group");
        this.group = group;
        this.groupTitle = i9;
        this.groupMessage = i10;
        this.groupSubText = num;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getGroupMessage() {
        return this.groupMessage;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getGroupSubText() {
        return this.groupSubText;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getGroupTitle() {
        return this.groupTitle;
    }

    public /* synthetic */ Group2(String str, int i9, int i10, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i9, (i11 & 4) != 0 ? i9 : i10, (i11 & 8) != 0 ? null : num);
    }
}
