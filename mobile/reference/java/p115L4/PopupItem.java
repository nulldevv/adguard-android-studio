package p115L4;

import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.IdRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L4.c, reason: use source file name */
/* JADX INFO: compiled from: PopupItem.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u000f\u0010 \"\u0004\b!\u0010\"R\"\u0010)\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010%\u001a\u0004\b\u001e\u0010&\"\u0004\b'\u0010(R*\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010*\u001a\u0004\b\u0016\u0010+\"\u0004\b,\u0010\n¨\u0006."}, m34209d2 = {"LL4/c;", "", "", "id", "<init>", "(I)V", "Lkotlin/Function0;", "Le7/E;", "block", "f", "(Lt7/a;)V", "a", "I", "getId", "()I", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "g", "(Ljava/lang/Integer;)V", TypedValues.Custom.S_COLOR, "", "c", "Ljava/lang/CharSequence;", "e", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "title", "Landroid/graphics/drawable/Drawable;", DateTokenConverter.CONVERTER_KEY, "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "icon", "", "Z", "()Z", "h", "(Z)V", "show", "Lt7/a;", "()Lt7/a;", "setOnClickListener$common_release", "onClickListener", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PopupItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @ColorInt
    public Integer color;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public CharSequence title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Drawable icon;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean show = true;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> onClickListener;

    public PopupItem(@IdRes int i10) {
        this.id = i10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC10177a<Unit> m7699c() {
        return this.onClickListener;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getShow() {
        return this.show;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: f */
    public final void m7702f(InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(block, "block");
        this.onClickListener = block;
    }

    /* JADX INFO: renamed from: g */
    public final void m7703g(Integer num) {
        this.color = num;
    }

    /* JADX INFO: renamed from: h */
    public final void m7704h(boolean z9) {
        this.show = z9;
    }
}
