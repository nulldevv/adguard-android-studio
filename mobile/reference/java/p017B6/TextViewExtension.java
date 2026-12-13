package p017B6;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Spanned;
import android.text.method.MovementMethod;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.skydoves.balloon.vectortext.VectorTextView;
import p037D6.VectorTextViewParams;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p551z6.IconForm;
import p551z6.TextForm;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B6.d, reason: use source file name */
/* JADX INFO: compiled from: TextViewExtension.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000e\u001a\u00020\u0003*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Landroid/widget/TextView;", "Lz6/u;", "textForm", "Le7/E;", "c", "(Landroid/widget/TextView;Lz6/u;)V", "", "text", "Landroid/text/Spanned;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Landroid/text/Spanned;", "Lcom/skydoves/balloon/vectortext/VectorTextView;", "Lz6/j;", "iconForm", "b", "(Lcom/skydoves/balloon/vectortext/VectorTextView;Lz6/j;)V", "LD6/a;", "vectorTextViewParams", "a", "(Landroid/widget/TextView;LD6/a;)V", "balloon_release"}, m34210k = 2, m34211mv = {1, 4, 2})
public final class TextViewExtension {
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:51:0x0104  */
    /* JADX WARN: Code duplicated, block: B:63:0x0138  */
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m754a(TextView applyDrawable, VectorTextViewParams vectorTextViewParams) {
        Drawable drawableM753e;
        Drawable drawableM753e2;
        Drawable drawableM753e3;
        Intrinsics3.m34267g(applyDrawable, "$this$applyDrawable");
        Intrinsics3.m34267g(vectorTextViewParams, "vectorTextViewParams");
        Integer iconHeight = vectorTextViewParams.getIconHeight();
        Drawable drawableM753e4 = null;
        if (iconHeight == null) {
            Integer heightRes = vectorTextViewParams.getHeightRes();
            if (heightRes != null) {
                int iIntValue = heightRes.intValue();
                Context context = applyDrawable.getContext();
                Intrinsics3.m34266f(context, "context");
                iconHeight = Integer.valueOf(context.getResources().getDimensionPixelSize(iIntValue));
            } else {
                iconHeight = null;
            }
        }
        if (iconHeight == null) {
            Integer squareSizeRes = vectorTextViewParams.getSquareSizeRes();
            if (squareSizeRes != null) {
                int iIntValue2 = squareSizeRes.intValue();
                Context context2 = applyDrawable.getContext();
                Intrinsics3.m34266f(context2, "context");
                iconHeight = Integer.valueOf(context2.getResources().getDimensionPixelSize(iIntValue2));
            } else {
                iconHeight = null;
            }
        }
        Integer iconWidth = vectorTextViewParams.getIconWidth();
        if (iconWidth == null) {
            Integer widthRes = vectorTextViewParams.getWidthRes();
            if (widthRes != null) {
                int iIntValue3 = widthRes.intValue();
                Context context3 = applyDrawable.getContext();
                Intrinsics3.m34266f(context3, "context");
                iconWidth = Integer.valueOf(context3.getResources().getDimensionPixelSize(iIntValue3));
            } else {
                iconWidth = null;
            }
        }
        if (iconWidth == null) {
            Integer squareSizeRes2 = vectorTextViewParams.getSquareSizeRes();
            if (squareSizeRes2 != null) {
                int iIntValue4 = squareSizeRes2.intValue();
                Context context4 = applyDrawable.getContext();
                Intrinsics3.m34266f(context4, "context");
                iconWidth = Integer.valueOf(context4.getResources().getDimensionPixelSize(iIntValue4));
            } else {
                iconWidth = null;
            }
        }
        Drawable drawableStart = vectorTextViewParams.getDrawableStart();
        if (drawableStart == null) {
            Integer drawableStartRes = vectorTextViewParams.getDrawableStartRes();
            if (drawableStartRes != null) {
                drawableStart = AppCompatResources.getDrawable(applyDrawable.getContext(), drawableStartRes.intValue());
            } else {
                drawableStart = null;
            }
        }
        if (drawableStart != null) {
            Context context5 = applyDrawable.getContext();
            Intrinsics3.m34266f(context5, "context");
            Drawable drawableM752d = DrawableExtension.m752d(drawableStart, context5, iconWidth, iconHeight);
            if (drawableM752d != null) {
                drawableM753e = DrawableExtension.m753e(drawableM752d, vectorTextViewParams.getTintColor());
            } else {
                drawableM753e = null;
            }
        } else {
            drawableM753e = null;
        }
        Drawable drawableEnd = vectorTextViewParams.getDrawableEnd();
        if (drawableEnd == null) {
            Integer drawableEndRes = vectorTextViewParams.getDrawableEndRes();
            if (drawableEndRes != null) {
                drawableEnd = AppCompatResources.getDrawable(applyDrawable.getContext(), drawableEndRes.intValue());
            } else {
                drawableEnd = null;
            }
        }
        if (drawableEnd != null) {
            Context context6 = applyDrawable.getContext();
            Intrinsics3.m34266f(context6, "context");
            Drawable drawableM752d2 = DrawableExtension.m752d(drawableEnd, context6, iconWidth, iconHeight);
            if (drawableM752d2 != null) {
                drawableM753e2 = DrawableExtension.m753e(drawableM752d2, vectorTextViewParams.getTintColor());
            } else {
                drawableM753e2 = null;
            }
        } else {
            drawableM753e2 = null;
        }
        Drawable drawableBottom = vectorTextViewParams.getDrawableBottom();
        if (drawableBottom == null) {
            Integer drawableBottomRes = vectorTextViewParams.getDrawableBottomRes();
            if (drawableBottomRes != null) {
                drawableBottom = AppCompatResources.getDrawable(applyDrawable.getContext(), drawableBottomRes.intValue());
            } else {
                drawableBottom = null;
            }
        }
        if (drawableBottom != null) {
            Context context7 = applyDrawable.getContext();
            Intrinsics3.m34266f(context7, "context");
            Drawable drawableM752d3 = DrawableExtension.m752d(drawableBottom, context7, iconWidth, iconHeight);
            if (drawableM752d3 != null) {
                drawableM753e3 = DrawableExtension.m753e(drawableM752d3, vectorTextViewParams.getTintColor());
            } else {
                drawableM753e3 = null;
            }
        } else {
            drawableM753e3 = null;
        }
        Drawable drawableTop = vectorTextViewParams.getDrawableTop();
        if (drawableTop == null) {
            Integer drawableTopRes = vectorTextViewParams.getDrawableTopRes();
            if (drawableTopRes != null) {
                drawableTop = AppCompatResources.getDrawable(applyDrawable.getContext(), drawableTopRes.intValue());
            } else {
                drawableTop = null;
            }
        }
        if (drawableTop != null) {
            Context context8 = applyDrawable.getContext();
            Intrinsics3.m34266f(context8, "context");
            Drawable drawableM752d4 = DrawableExtension.m752d(drawableTop, context8, iconWidth, iconHeight);
            if (drawableM752d4 != null) {
                drawableM753e4 = DrawableExtension.m753e(drawableM752d4, vectorTextViewParams.getTintColor());
            }
        }
        if (vectorTextViewParams.getIsRtlLayout()) {
            applyDrawable.setCompoundDrawablesWithIntrinsicBounds(drawableM753e2, drawableM753e4, drawableM753e, drawableM753e3);
        } else {
            applyDrawable.setCompoundDrawablesWithIntrinsicBounds(drawableM753e, drawableM753e4, drawableM753e2, drawableM753e3);
        }
        Integer compoundDrawablePadding = vectorTextViewParams.getCompoundDrawablePadding();
        if (compoundDrawablePadding != null) {
            applyDrawable.setCompoundDrawablePadding(compoundDrawablePadding.intValue());
            return;
        }
        Integer compoundDrawablePaddingRes = vectorTextViewParams.getCompoundDrawablePaddingRes();
        if (compoundDrawablePaddingRes != null) {
            int iIntValue5 = compoundDrawablePaddingRes.intValue();
            Context context9 = applyDrawable.getContext();
            Intrinsics3.m34266f(context9, "context");
            applyDrawable.setCompoundDrawablePadding(context9.getResources().getDimensionPixelSize(iIntValue5));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ void m755b(VectorTextView applyIconForm, IconForm iconForm) {
        Intrinsics3.m34267g(applyIconForm, "$this$applyIconForm");
        Intrinsics3.m34267g(iconForm, "iconForm");
        if (iconForm.getDrawable() != null) {
            Integer numValueOf = Integer.valueOf(iconForm.getIconWidth());
            Integer numValueOf2 = Integer.valueOf(iconForm.getIconHeight());
            Integer numValueOf3 = Integer.valueOf(iconForm.getIconSpace());
            Integer numValueOf4 = Integer.valueOf(iconForm.getIconColor());
            if (numValueOf4.intValue() == Integer.MIN_VALUE) {
                numValueOf4 = null;
            }
            VectorTextViewParams vectorTextViewParams = new VectorTextViewParams(null, null, null, null, null, null, null, null, false, numValueOf3, numValueOf, numValueOf2, null, numValueOf4, null, null, null, 119295, null);
            switch (C0191c.f554a[iconForm.getIconGravity().ordinal()]) {
                case 1:
                case 2:
                    vectorTextViewParams.m1834v(iconForm.getDrawable());
                    vectorTextViewParams.m1835w(iconForm.getDrawableRes());
                    break;
                case 3:
                    vectorTextViewParams.m1836x(iconForm.getDrawable());
                    vectorTextViewParams.m1837y(iconForm.getDrawableRes());
                    break;
                case 4:
                    vectorTextViewParams.m1830r(iconForm.getDrawable());
                    vectorTextViewParams.m1831s(iconForm.getDrawableRes());
                    break;
                case 5:
                case 6:
                    vectorTextViewParams.m1832t(iconForm.getDrawable());
                    vectorTextViewParams.m1833u(iconForm.getDrawableRes());
                    break;
            }
            Unit unit = Unit.f31232a;
            applyIconForm.setDrawableTextViewParams(vectorTextViewParams);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ void m756c(TextView applyTextForm, TextForm textForm) {
        CharSequence text;
        Intrinsics3.m34267g(applyTextForm, "$this$applyTextForm");
        Intrinsics3.m34267g(textForm, "textForm");
        boolean textIsHtml = textForm.getTextIsHtml();
        if (textIsHtml) {
            text = m757d(textForm.getText().toString());
        } else {
            if (textIsHtml) {
                throw new NoWhenBranchMatchedException();
            }
            text = textForm.getText();
        }
        applyTextForm.setText(text);
        applyTextForm.setTextSize(textForm.getTextSize());
        applyTextForm.setGravity(textForm.getTextGravity());
        applyTextForm.setTextColor(textForm.getTextColor());
        Typeface textTypeface = textForm.getTextTypeface();
        if (textTypeface != null) {
            applyTextForm.setTypeface(textTypeface);
        } else {
            applyTextForm.setTypeface(applyTextForm.getTypeface(), textForm.getTextStyle());
        }
        MovementMethod movementMethod = textForm.getMovementMethod();
        if (movementMethod != null) {
            applyTextForm.setMovementMethod(movementMethod);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Spanned m757d(String str) {
        return Html.fromHtml(str, 0);
    }
}
