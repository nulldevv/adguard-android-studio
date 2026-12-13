package p551z6;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.Px;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p510v7.MathJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z6.j, reason: use source file name */
/* JADX INFO: compiled from: IconForm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR$\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u001a\u0010 \u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0013\u0010\u001a¨\u0006!"}, m34209d2 = {"Lz6/j;", "", "Lz6/j$a;", "builder", "<init>", "(Lz6/j$a;)V", "Landroid/graphics/drawable/Drawable;", "a", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "drawable", "", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "setDrawableRes", "(Ljava/lang/Integer;)V", "drawableRes", "Lz6/k;", "c", "Lz6/k;", DateTokenConverter.CONVERTER_KEY, "()Lz6/k;", "iconGravity", "I", "g", "()I", "iconWidth", "e", "iconHeight", "f", "iconSpace", "iconColor", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
public final class IconForm {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Drawable drawable;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @DrawableRes
    public Integer drawableRes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final IconGravity2 iconGravity;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Px
    public final int iconWidth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Px
    public final int iconHeight;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Px
    public final int iconSpace;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @ColorInt
    public final int iconColor;

    /* JADX INFO: renamed from: z6.j$a */
    /* JADX INFO: compiled from: IconForm.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u000fJ\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\"\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\r8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u001e\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u001e\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u001e\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u001e\u0010 \u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u001e\u0010!\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m34209d2 = {"Lz6/j$a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/drawable/Drawable;", "value", "b", "(Landroid/graphics/drawable/Drawable;)Lz6/j$a;", "Lz6/k;", "c", "(Lz6/k;)Lz6/j$a;", "", "g", "(I)Lz6/j$a;", "e", "f", DateTokenConverter.CONVERTER_KEY, "Lz6/j;", "a", "()Lz6/j;", "<set-?>", "Landroid/graphics/drawable/Drawable;", "drawable", "Ljava/lang/Integer;", "drawableRes", "Lz6/k;", "iconGravity", "I", "iconWidth", "iconHeight", "iconSpace", "iconColor", "h", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public Drawable drawable;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @DrawableRes
        public Integer drawableRes;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public IconGravity2 iconGravity;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Px
        public int iconWidth;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Px
        public int iconHeight;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Px
        public int iconSpace;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @ColorInt
        public int iconColor;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Context context;

        public a(Context context) {
            Intrinsics3.m34267g(context, "context");
            this.context = context;
            this.iconGravity = IconGravity2.START;
            float f10 = 28;
            Resources system = Resources.getSystem();
            Intrinsics3.m34266f(system, "Resources.getSystem()");
            this.iconWidth = MathJVM.m39427d(TypedValue.applyDimension(1, f10, system.getDisplayMetrics()));
            Resources system2 = Resources.getSystem();
            Intrinsics3.m34266f(system2, "Resources.getSystem()");
            this.iconHeight = MathJVM.m39427d(TypedValue.applyDimension(1, f10, system2.getDisplayMetrics()));
            Resources system3 = Resources.getSystem();
            Intrinsics3.m34266f(system3, "Resources.getSystem()");
            this.iconSpace = MathJVM.m39427d(TypedValue.applyDimension(1, 8, system3.getDisplayMetrics()));
            this.iconColor = -1;
        }

        /* JADX INFO: renamed from: a */
        public final IconForm m40749a() {
            return new IconForm(this);
        }

        /* JADX INFO: renamed from: b */
        public final a m40750b(Drawable value) {
            this.drawable = value;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m40751c(IconGravity2 value) {
            Intrinsics3.m34267g(value, "value");
            this.iconGravity = value;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m40752d(@ColorInt int value) {
            this.iconColor = value;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final a m40753e(@Px int value) {
            this.iconHeight = value;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final a m40754f(@Px int value) {
            this.iconSpace = value;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final a m40755g(@Px int value) {
            this.iconWidth = value;
            return this;
        }
    }

    public IconForm(a builder) {
        Intrinsics3.m34267g(builder, "builder");
        this.drawable = builder.drawable;
        this.drawableRes = builder.drawableRes;
        this.iconGravity = builder.iconGravity;
        this.iconWidth = builder.iconWidth;
        this.iconHeight = builder.iconHeight;
        this.iconSpace = builder.iconSpace;
        this.iconColor = builder.iconColor;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Drawable getDrawable() {
        return this.drawable;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getDrawableRes() {
        return this.drawableRes;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getIconColor() {
        return this.iconColor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final IconGravity2 getIconGravity() {
        return this.iconGravity;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getIconHeight() {
        return this.iconHeight;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getIconSpace() {
        return this.iconSpace;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getIconWidth() {
        return this.iconWidth;
    }
}
