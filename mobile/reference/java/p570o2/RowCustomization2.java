package p570o2;

import androidx.annotation.DrawableRes;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: o2.q0, reason: use source file name */
/* JADX INFO: compiled from: RowCustomization.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"Lo2/q0;", "", "a", "b", "Lo2/q0$a;", "Lo2/q0$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface RowCustomization2 {

    /* JADX INFO: renamed from: o2.q0$a, reason: from toString */
    /* JADX INFO: compiled from: RowCustomization.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, m34209d2 = {"Lo2/q0$a;", "Lo2/q0;", "", "resId", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Icon implements RowCustomization2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int resId;

        public Icon(@DrawableRes int i10) {
            this.resId = i10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getResId() {
            return this.resId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Icon) && this.resId == ((Icon) other).resId;
        }

        public int hashCode() {
            return Integer.hashCode(this.resId);
        }

        public String toString() {
            return "Icon(resId=" + this.resId + ")";
        }
    }

    /* JADX INFO: renamed from: o2.q0$b */
    /* JADX INFO: compiled from: RowCustomization.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lo2/q0$b;", "Lo2/q0;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class b implements RowCustomization2 {

        /* JADX INFO: renamed from: a */
        public static final b f38467a = new b();

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -1175776583;
        }

        public String toString() {
            return "None";
        }
    }
}
