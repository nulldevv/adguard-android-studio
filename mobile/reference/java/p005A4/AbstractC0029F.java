package p005A4;

import androidx.annotation.Px;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A4.F */
/* JADX INFO: compiled from: ViewInfos.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001:\u0001\u000bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LA4/F;", "", "LA4/F$a;", "type", "", "topMargin", "<init>", "(LA4/F$a;I)V", "", "toString", "()Ljava/lang/String;", "a", "LA4/F$a;", "b", "()LA4/F$a;", "I", "()I", "c", "(I)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractC0029F {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final a type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int topMargin;

    /* JADX INFO: renamed from: A4.F$a */
    /* JADX INFO: compiled from: ViewInfos.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m34209d2 = {"LA4/F$a;", "", "<init>", "(Ljava/lang/String;I)V", "Preview", "Title", "Message", "CustomView", "Button", "Divider", "Recycler", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        Preview,
        Title,
        Message,
        CustomView,
        Button,
        Divider,
        Recycler;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    public AbstractC0029F(a type, @Px int i10) {
        Intrinsics3.m34267g(type, "type");
        this.type = type;
        this.topMargin = i10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getTopMargin() {
        return this.topMargin;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final a getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: c */
    public final void m152c(int i10) {
        this.topMargin = i10;
    }

    public String toString() {
        return "ViewInfo[type=" + this.type + ", topMargin=" + this.topMargin + "]";
    }

    public /* synthetic */ AbstractC0029F(a aVar, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i11 & 2) != 0 ? 0 : i10);
    }
}
