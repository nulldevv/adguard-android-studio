package p398l5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: l5.e, reason: use source file name */
/* JADX INFO: compiled from: SwitchAnimationStrategy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\tB)\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\f\u0082\u0001\u0001\u000f¨\u0006\u0010"}, m34209d2 = {"Ll5/e;", "", "", "start", "rippleStart", "rippleEnd", "end", "<init>", "(FFFF)V", "a", "F", DateTokenConverter.CONVERTER_KEY, "()F", "b", "c", "Ll5/e$a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class SwitchAnimationStrategy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final float start;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final float rippleStart;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final float rippleEnd;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final float end;

    /* JADX INFO: renamed from: l5.e$a */
    /* JADX INFO: compiled from: SwitchAnimationStrategy.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ll5/e$a;", "Ll5/e;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends SwitchAnimationStrategy {

        /* JADX INFO: renamed from: e */
        public static final a f36974e = new a();

        public a() {
            super(0.0f, 1.0f, 4.0f, 5.0f, null);
        }
    }

    public /* synthetic */ SwitchAnimationStrategy(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getRippleEnd() {
        return this.rippleEnd;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getRippleStart() {
        return this.rippleStart;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getStart() {
        return this.start;
    }

    public SwitchAnimationStrategy(float f10, float f11, float f12, float f13) {
        this.start = f10;
        this.rippleStart = f11;
        this.rippleEnd = f12;
        this.end = f13;
    }
}
