.class public abstract Lo4/f;
.super Ljava/lang/Object;
.source "CompoundButtonWrapper.kt"

# interfaces
.implements Landroid/widget/Checkable;
.implements Lj4/e;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ClickableViewAccessibility"
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroid/widget/CompoundButton;",
        ":",
        "Lj4/e;",
        ">",
        "Ljava/lang/Object;",
        "Landroid/widget/Checkable;",
        "Lj4/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008/\u0008\'\u0018\u0000*\u000c\u0008\u0000\u0010\u0003*\u00020\u0001*\u00020\u00022\u00020\u00042\u00020\u0004B\u00a7\u0001\u0012\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0001\u0010\t\u001a\u00020\u0005\u0012\u0008\u0008\u0001\u0010\n\u001a\u00020\u0005\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u0008\u0008\u0001\u0010\r\u001a\u00020\u0005\u0012\u0008\u0008\u0001\u0010\u000e\u001a\u00020\u0005\u0012\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u0005\u0012\u0008\u0008\u0001\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0008\u0008\u0001\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016\u0012\u000c\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ%\u0010\u001e\u001a\u00020\u001d2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ%\u0010 \u001a\u00020\u001d2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016H\u0002\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u0013\u0010!\u001a\u00020\u001d*\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u0013\u0010#\u001a\u00020\u001d*\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008#\u0010\"J#\u0010\'\u001a\u00020\u001d*\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010&\u001a\u00020%H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\u0011\u0010)\u001a\u00020\u001d*\u00028\u0000\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010,\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008,\u0010-J+\u0010/\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u00072\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001d0\u0016H\u0016\u00a2\u0006\u0004\u0008/\u00100J\u0019\u00103\u001a\u00020\u001d2\u0008\u00102\u001a\u0004\u0018\u000101H\u0016\u00a2\u0006\u0004\u00083\u00104J\u001d\u00105\u001a\u00020\u001d2\u000c\u00102\u001a\u0008\u0012\u0004\u0012\u00020\u001d0\u0019H\u0016\u00a2\u0006\u0004\u00085\u00106J\u0019\u00108\u001a\u00020\u001d2\u0008\u00102\u001a\u0004\u0018\u000107H\u0015\u00a2\u0006\u0004\u00088\u00109J\u0017\u0010:\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008:\u0010-J\u000f\u0010;\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008;\u0010<J\u000f\u0010=\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008=\u0010>J\u0017\u0010@\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008@\u0010-J\u0019\u0010A\u001a\u00020\u001d2\u0008\u0010?\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008A\u0010BJ\u0019\u0010D\u001a\u00020\u001d2\u0008\u0010C\u001a\u0004\u0018\u00010\u000bH\u0016\u00a2\u0006\u0004\u0008D\u0010EJ\u0017\u0010G\u001a\u00020\u001d2\u0006\u0010F\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008G\u0010HJ\u0019\u0010K\u001a\u00020\u001d2\u0008\u0010J\u001a\u0004\u0018\u00010IH\u0016\u00a2\u0006\u0004\u0008K\u0010LJ\u001d\u0010O\u001a\u00020\u001d2\u0006\u0010M\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u0007\u00a2\u0006\u0004\u0008O\u0010PR\u001a\u0010\u0006\u001a\u00020\u00058\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008Q\u0010R\u001a\u0004\u0008S\u0010TR\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010RR\u0014\u0010\n\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010RR\u0016\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\"\u0010\r\u001a\u00020\u00058\u0004@\u0005X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010R\u001a\u0004\u0008Y\u0010T\"\u0004\u0008Z\u0010HR\"\u0010\u000e\u001a\u00020\u00058\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008,\u0010R\u001a\u0004\u0008[\u0010T\"\u0004\u0008\\\u0010HR\"\u0010\u000f\u001a\u00020\u00058\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u00088\u0010R\u001a\u0004\u0008]\u0010T\"\u0004\u0008^\u0010HR\"\u0010\u0010\u001a\u00020\u00058\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008A\u0010R\u001a\u0004\u0008_\u0010T\"\u0004\u0008`\u0010HR\"\u0010\u0011\u001a\u00020\u00058\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008K\u0010R\u001a\u0004\u0008a\u0010T\"\u0004\u0008b\u0010HR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008G\u0010c\u001a\u0004\u0008d\u0010e\"\u0004\u0008f\u0010gR\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010RR\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010RR\u001a\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u0010hR$\u0010l\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008)\u0010i\u001a\u0004\u0008U\u0010j\"\u0004\u0008k\u0010*R\u0018\u0010o\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008m\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u0010pR.\u0010w\u001a\u0004\u0018\u0001012\u0008\u0010r\u001a\u0004\u0018\u0001018\u0004@EX\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008/\u0010s\u001a\u0004\u0008t\u0010u\"\u0004\u0008v\u00104\u00a8\u0006x"
    }
    d2 = {
        "Lo4/f;",
        "Landroid/widget/CompoundButton;",
        "Lj4/e;",
        "T",
        "",
        "",
        "drawableIdRes",
        "",
        "interceptClickEvents",
        "compoundButtonId",
        "extendedAreaId",
        "",
        "buttonTalkback",
        "compoundButtonMarginStart",
        "compoundButtonMarginTop",
        "compoundButtonMarginEnd",
        "compoundButtonMarginBottom",
        "compoundButtonVerticalGravity",
        "Landroid/graphics/drawable/Drawable;",
        "compoundButtonDrawable",
        "compoundButtonTintListId",
        "rippleDiameterPx",
        "Lkotlin/Function1;",
        "Landroid/view/View;",
        "findViewById",
        "Lkotlin/Function0;",
        "getParentEnabled",
        "<init>",
        "(IZIILjava/lang/String;IIIIILandroid/graphics/drawable/Drawable;IILkotlin/jvm/functions/Function1;LB6/a;)V",
        "Lm6/E;",
        "j",
        "(Lkotlin/jvm/functions/Function1;)V",
        "k",
        "m",
        "(Landroid/view/View;)V",
        "x",
        "anchorView",
        "Lg4/b;",
        "rippleBackground",
        "A",
        "(Landroid/view/View;Landroid/view/View;Lg4/b;)V",
        "v",
        "(Landroid/widget/CompoundButton;)V",
        "checked",
        "n",
        "(Z)V",
        "onCheckChanged",
        "y",
        "(ZLkotlin/jvm/functions/Function1;)V",
        "Landroid/widget/CompoundButton$OnCheckedChangeListener;",
        "listener",
        "u",
        "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V",
        "setOnToggleListener",
        "(LB6/a;)V",
        "Landroid/view/View$OnClickListener;",
        "o",
        "(Landroid/view/View$OnClickListener;)V",
        "setChecked",
        "isChecked",
        "()Z",
        "toggle",
        "()V",
        "enabled",
        "t",
        "p",
        "(Ljava/lang/Boolean;)V",
        "text",
        "s",
        "(Ljava/lang/String;)V",
        "resId",
        "r",
        "(I)V",
        "Landroid/graphics/ColorFilter;",
        "colorFilter",
        "q",
        "(Landroid/graphics/ColorFilter;)V",
        "gainFocus",
        "isParentEnabled",
        "h",
        "(ZZ)V",
        "e",
        "I",
        "getDrawableIdRes",
        "()I",
        "i",
        "Z",
        "l",
        "Ljava/lang/String;",
        "getCompoundButtonMarginStart",
        "setCheckedValue",
        "getCompoundButtonMarginTop",
        "setCompoundButtonMarginTop",
        "getCompoundButtonMarginEnd",
        "setCompoundButtonMarginEnd",
        "getCompoundButtonMarginBottom",
        "setCompoundButtonMarginBottom",
        "getCompoundButtonVerticalGravity",
        "setCompoundButtonVerticalGravity",
        "Landroid/graphics/drawable/Drawable;",
        "getCompoundButtonDrawable",
        "()Landroid/graphics/drawable/Drawable;",
        "setCompoundButtonDrawable",
        "(Landroid/graphics/drawable/Drawable;)V",
        "LB6/a;",
        "Landroid/widget/CompoundButton;",
        "()Landroid/widget/CompoundButton;",
        "setCompoundButtonView",
        "compoundButtonView",
        "w",
        "Ljava/lang/Boolean;",
        "compoundButtonCustomEnabled",
        "Landroid/view/View;",
        "extendedArea",
        "<set-?>",
        "Landroid/widget/CompoundButton$OnCheckedChangeListener;",
        "getOnCheckedChangeListener",
        "()Landroid/widget/CompoundButton$OnCheckedChangeListener;",
        "setOnCheckedChangeListenerValue",
        "onCheckedChangeListener",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final e:I

.field public final i:Z

.field public final j:I

.field public final k:I

.field public final l:Ljava/lang/String;

.field public m:I

.field public n:I

.field public o:I

.field public p:I

.field public q:I

.field public r:Landroid/graphics/drawable/Drawable;

.field public final s:I

.field public final t:I

.field public final u:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public v:Landroid/widget/CompoundButton;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public w:Ljava/lang/Boolean;

.field public x:Landroid/view/View;

.field public y:Landroid/widget/CompoundButton$OnCheckedChangeListener;


# direct methods
.method public constructor <init>(IZIILjava/lang/String;IIIIILandroid/graphics/drawable/Drawable;IILkotlin/jvm/functions/Function1;LB6/a;)V
    .locals 4
    .param p1    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/IdRes;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/IdRes;
        .end annotation
    .end param
    .param p6    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param
    .param p7    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param
    .param p8    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param
    .param p9    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param
    .param p12    # I
        .annotation build Landroidx/annotation/ColorRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZII",
            "Ljava/lang/String;",
            "IIIII",
            "Landroid/graphics/drawable/Drawable;",
            "II",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Landroid/view/View;",
            ">;",
            "LB6/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p14

    .line 3
    .line 4
    move-object/from16 v2, p15

    .line 5
    .line 6
    const-string v3, "findViewById"

    .line 7
    .line 8
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v3, "getParentEnabled"

    .line 12
    .line 13
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    move v3, p1

    .line 20
    iput v3, v0, Lo4/f;->e:I

    .line 21
    .line 22
    move v3, p2

    .line 23
    iput-boolean v3, v0, Lo4/f;->i:Z

    .line 24
    .line 25
    move v3, p3

    .line 26
    iput v3, v0, Lo4/f;->j:I

    .line 27
    .line 28
    move v3, p4

    .line 29
    iput v3, v0, Lo4/f;->k:I

    .line 30
    .line 31
    move-object v3, p5

    .line 32
    iput-object v3, v0, Lo4/f;->l:Ljava/lang/String;

    .line 33
    .line 34
    move v3, p6

    .line 35
    iput v3, v0, Lo4/f;->m:I

    .line 36
    .line 37
    move v3, p7

    .line 38
    iput v3, v0, Lo4/f;->n:I

    .line 39
    .line 40
    move v3, p8

    .line 41
    iput v3, v0, Lo4/f;->o:I

    .line 42
    .line 43
    move v3, p9

    .line 44
    iput v3, v0, Lo4/f;->p:I

    .line 45
    .line 46
    move v3, p10

    .line 47
    iput v3, v0, Lo4/f;->q:I

    .line 48
    .line 49
    move-object v3, p11

    .line 50
    iput-object v3, v0, Lo4/f;->r:Landroid/graphics/drawable/Drawable;

    .line 51
    .line 52
    move/from16 v3, p12

    .line 53
    .line 54
    iput v3, v0, Lo4/f;->s:I

    .line 55
    .line 56
    move/from16 v3, p13

    .line 57
    .line 58
    iput v3, v0, Lo4/f;->t:I

    .line 59
    .line 60
    iput-object v2, v0, Lo4/f;->u:LB6/a;

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Lo4/f;->j(Lkotlin/jvm/functions/Function1;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v1}, Lo4/f;->k(Lkotlin/jvm/functions/Function1;)V

    .line 66
    .line 67
    .line 68
    iget-object v1, v0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 69
    .line 70
    if-eqz v1, :cond_0

    .line 71
    .line 72
    new-instance v2, Lo4/b;

    .line 73
    .line 74
    invoke-direct {v2, p0}, Lo4/b;-><init>(Lo4/f;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 78
    .line 79
    .line 80
    :cond_0
    return-void
.end method

.method public static synthetic a(Lo4/f;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lo4/f;->l(Lo4/f;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lo4/f;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lo4/f;->e(Lo4/f;Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic c(Lkotlin/jvm/functions/Function1;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lo4/f;->z(Lkotlin/jvm/functions/Function1;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lo4/f;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lo4/f;->w(Lo4/f;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final e(Lo4/f;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 p2, 0x0

    .line 11
    const/4 v0, 0x1

    .line 12
    if-eqz p1, :cond_2

    .line 13
    .line 14
    if-eq p1, v0, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    if-eq p1, v1, :cond_2

    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    if-eq p1, v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p0, p0, Lo4/f;->x:Landroid/view/View;

    .line 24
    .line 25
    if-nez p0, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {p0, p2}, Landroid/view/View;->setPressed(Z)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    iget-object p0, p0, Lo4/f;->x:Landroid/view/View;

    .line 33
    .line 34
    if-nez p0, :cond_3

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    invoke-virtual {p0, v0}, Landroid/view/View;->setPressed(Z)V

    .line 38
    .line 39
    .line 40
    :goto_0
    return p2
.end method

.method public static final synthetic f(Lo4/f;)I
    .locals 0

    .line 1
    iget p0, p0, Lo4/f;->s:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic g(Lo4/f;Landroid/view/View;Landroid/view/View;Lg4/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lo4/f;->A(Landroid/view/View;Landroid/view/View;Lg4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final l(Lo4/f;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->performClick()Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public static final w(Lo4/f;Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "buttonView"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lo4/f;->y:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0, p1, p2}, Landroid/widget/CompoundButton$OnCheckedChangeListener;->onCheckedChanged(Landroid/widget/CompoundButton;Z)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public static final z(Lkotlin/jvm/functions/Function1;Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "$onCheckChanged"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "<anonymous parameter 0>"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final A(Landroid/view/View;Landroid/view/View;Lg4/b;)V
    .locals 5

    .line 1
    iget v0, p0, Lo4/f;->t:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-lez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_3

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-lez v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-lez v1, :cond_2

    .line 32
    .line 33
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-lez v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-gtz v1, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    sub-int/2addr v1, v2

    .line 55
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    div-int/lit8 v2, v2, 0x2

    .line 60
    .line 61
    add-int/2addr v1, v2

    .line 62
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    sub-int/2addr v2, v3

    .line 71
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    div-int/lit8 p2, p2, 0x2

    .line 76
    .line 77
    add-int/2addr v2, p2

    .line 78
    div-int/lit8 v0, v0, 0x2

    .line 79
    .line 80
    sub-int p2, v1, v0

    .line 81
    .line 82
    sub-int v3, v2, v0

    .line 83
    .line 84
    add-int v4, v1, v0

    .line 85
    .line 86
    add-int/2addr v0, v2

    .line 87
    invoke-virtual {p3, p2, v3, v4, v0}, Lg4/b;->a(IIII)V

    .line 88
    .line 89
    .line 90
    int-to-float p2, v1

    .line 91
    int-to-float p3, v2

    .line 92
    invoke-virtual {p1, p2, p3}, Landroid/view/View;->drawableHotspotChanged(FF)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_2
    :goto_1
    new-instance v0, Lo4/f$c;

    .line 97
    .line 98
    invoke-direct {v0, p0, p1, p2, p3}, Lo4/f$c;-><init>(Lo4/f;Landroid/view/View;Landroid/view/View;Lg4/b;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p2, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 102
    .line 103
    .line 104
    :cond_3
    return-void
.end method

.method public final h(ZZ)V
    .locals 12

    .line 1
    iget-object v0, p0, Lo4/f;->w:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    :cond_0
    const v0, -0x101009e

    .line 10
    .line 11
    .line 12
    const v1, 0x101009e

    .line 13
    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    move v2, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    move v2, v0

    .line 20
    :goto_0
    const v3, 0x101009c

    .line 21
    .line 22
    .line 23
    const v4, 0x10100a0

    .line 24
    .line 25
    .line 26
    filled-new-array {v3, v4, v2}, [I

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    if-eqz p2, :cond_2

    .line 31
    .line 32
    move v0, v1

    .line 33
    :cond_2
    const p2, -0x10100a0

    .line 34
    .line 35
    .line 36
    filled-new-array {v3, p2, v0}, [I

    .line 37
    .line 38
    .line 39
    move-result-object v11

    .line 40
    iget-object p2, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 41
    .line 42
    if-eqz p2, :cond_3

    .line 43
    .line 44
    iget v0, p0, Lo4/f;->s:I

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    new-instance v0, Lo4/f$a;

    .line 49
    .line 50
    move-object v5, v0

    .line 51
    move-object v6, p2

    .line 52
    move-object v7, p2

    .line 53
    move-object v8, p0

    .line 54
    move v9, p1

    .line 55
    invoke-direct/range {v5 .. v11}, Lo4/f$a;-><init>(Landroid/view/View;Landroid/widget/CompoundButton;Lo4/f;Z[I[I)V

    .line 56
    .line 57
    .line 58
    invoke-static {p2, v0}, Landroidx/core/view/OneShotPreDrawListener;->add(Landroid/view/View;Ljava/lang/Runnable;)Landroidx/core/view/OneShotPreDrawListener;

    .line 59
    .line 60
    .line 61
    :cond_3
    return-void
.end method

.method public final i()Landroid/widget/CompoundButton;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 2
    .line 3
    return-object v0
.end method

.method public isChecked()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public final j(Lkotlin/jvm/functions/Function1;)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lo4/f;->j:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    instance-of v0, p1, Landroid/widget/CompoundButton;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    check-cast p1, Landroid/widget/CompoundButton;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p1, v1

    .line 20
    :goto_0
    if-eqz p1, :cond_1

    .line 21
    .line 22
    iget v3, p0, Lo4/f;->q:I

    .line 23
    .line 24
    iget v4, p0, Lo4/f;->m:I

    .line 25
    .line 26
    iget v6, p0, Lo4/f;->n:I

    .line 27
    .line 28
    iget v5, p0, Lo4/f;->o:I

    .line 29
    .line 30
    iget v7, p0, Lo4/f;->p:I

    .line 31
    .line 32
    const/16 v12, 0x1e0

    .line 33
    .line 34
    const/4 v13, 0x0

    .line 35
    const/4 v8, 0x0

    .line 36
    const/4 v9, 0x0

    .line 37
    const/4 v10, 0x0

    .line 38
    const/4 v11, 0x0

    .line 39
    move-object v2, p1

    .line 40
    invoke-static/range {v2 .. v13}, Lm4/c;->b(Landroid/view/View;IIIIIIIIIILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lo4/f;->v(Landroid/widget/CompoundButton;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lo4/f;->l:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    move-object v1, p1

    .line 52
    :cond_1
    iput-object v1, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 53
    .line 54
    return-void
.end method

.method public final k(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lo4/f;->k:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroid/view/View;

    .line 12
    .line 13
    iput-object p1, p0, Lo4/f;->x:Landroid/view/View;

    .line 14
    .line 15
    iget-boolean v0, p0, Lo4/f;->i:Z

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    if-eqz p1, :cond_1

    .line 21
    .line 22
    new-instance v0, Lo4/e;

    .line 23
    .line 24
    invoke-direct {v0, p0}, Lo4/e;-><init>(Lo4/f;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object p1, p0, Lo4/f;->x:Landroid/view/View;

    .line 31
    .line 32
    if-nez p1, :cond_2

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 v0, 0x1

    .line 36
    invoke-virtual {p1, v0}, Landroid/view/View;->setClickable(Z)V

    .line 37
    .line 38
    .line 39
    :goto_0
    iget-object p1, p0, Lo4/f;->x:Landroid/view/View;

    .line 40
    .line 41
    if-eqz p1, :cond_3

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lo4/f;->x(Landroid/view/View;)V

    .line 44
    .line 45
    .line 46
    :cond_3
    iget-object p1, p0, Lo4/f;->x:Landroid/view/View;

    .line 47
    .line 48
    if-nez p1, :cond_4

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_4
    iget-object v0, p0, Lo4/f;->l:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    :goto_1
    iget-object p1, p0, Lo4/f;->x:Landroid/view/View;

    .line 57
    .line 58
    if-eqz p1, :cond_5

    .line 59
    .line 60
    invoke-virtual {p0, p1}, Lo4/f;->m(Landroid/view/View;)V

    .line 61
    .line 62
    .line 63
    :cond_5
    return-void
.end method

.method public final m(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance v0, Lo4/f$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lo4/f$b;-><init>(Lo4/f;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public n(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lo4/f;->v(Landroid/widget/CompoundButton;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lo4/f;->r:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Landroid/widget/CompoundButton;->setButtonDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public o(Landroid/view/View$OnClickListener;)V
    .locals 1
    .annotation build Landroidx/annotation/CallSuper;
    .end annotation

    .line 1
    iget-object v0, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p1, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 9
    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->setClickable(Z)V

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method

.method public p(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lo4/f;->w:Ljava/lang/Boolean;

    .line 2
    .line 3
    iget-object v0, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    iget-object v1, p0, Lo4/f;->u:LB6/a;

    .line 16
    .line 17
    invoke-interface {v1}, LB6/a;->invoke()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 28
    .line 29
    .line 30
    :goto_1
    iget-object v0, p0, Lo4/f;->x:Landroid/view/View;

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    goto :goto_4

    .line 35
    :cond_2
    if-eqz p1, :cond_3

    .line 36
    .line 37
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    goto :goto_3

    .line 42
    :cond_3
    iget-object p1, p0, Lo4/f;->u:LB6/a;

    .line 43
    .line 44
    invoke-interface {p1}, LB6/a;->invoke()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Ljava/lang/Boolean;

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :goto_3
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 52
    .line 53
    .line 54
    :goto_4
    return-void
.end method

.method public q(Landroid/graphics/ColorFilter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->getButtonDrawable()Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-nez v0, :cond_1

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_1
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 15
    .line 16
    .line 17
    :goto_1
    return-void
.end method

.method public r(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lo4/f;->x:Landroid/view/View;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public s(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    :goto_0
    iget-object v0, p0, Lo4/f;->x:Landroid/view/View;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_1
    invoke-virtual {v0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    :goto_1
    return-void
.end method

.method public setChecked(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 7
    .line 8
    .line 9
    :goto_0
    return-void
.end method

.method public setOnToggleListener(LB6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast v0, Lj4/e;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Lj4/e;->setOnToggleListener(LB6/a;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public t(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo4/f;->w:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 11
    .line 12
    .line 13
    :goto_0
    iget-object v0, p0, Lo4/f;->x:Landroid/view/View;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 19
    .line 20
    .line 21
    :cond_2
    :goto_1
    return-void
.end method

.method public toggle()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->toggle()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public u(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo4/f;->y:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    .line 2
    .line 3
    return-void
.end method

.method public final v(Landroid/widget/CompoundButton;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lo4/c;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lo4/c;-><init>(Lo4/f;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final x(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lo4/f;->v:Landroid/widget/CompoundButton;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    instance-of v2, v1, Lg4/b;

    .line 11
    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    check-cast v1, Lg4/b;

    .line 15
    .line 16
    goto :goto_3

    .line 17
    :cond_1
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_4

    .line 19
    .line 20
    instance-of v3, v1, Landroid/graphics/drawable/ColorDrawable;

    .line 21
    .line 22
    if-eqz v3, :cond_2

    .line 23
    .line 24
    check-cast v1, Landroid/graphics/drawable/ColorDrawable;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    move-object v1, v2

    .line 28
    :goto_0
    if-eqz v1, :cond_3

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/graphics/drawable/ColorDrawable;->getAlpha()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_3

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_3
    return-void

    .line 38
    :cond_4
    :goto_1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sget v3, Ll2/d;->g:I

    .line 43
    .line 44
    invoke-static {v1, v3}, Landroidx/core/content/ContextCompat;->getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eqz v1, :cond_5

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    goto :goto_2

    .line 55
    :cond_5
    move-object v1, v2

    .line 56
    :goto_2
    instance-of v3, v1, Landroid/graphics/drawable/RippleDrawable;

    .line 57
    .line 58
    if-eqz v3, :cond_6

    .line 59
    .line 60
    move-object v2, v1

    .line 61
    check-cast v2, Landroid/graphics/drawable/RippleDrawable;

    .line 62
    .line 63
    :cond_6
    if-nez v2, :cond_7

    .line 64
    .line 65
    return-void

    .line 66
    :cond_7
    new-instance v1, Lg4/b;

    .line 67
    .line 68
    invoke-direct {v1, v2}, Lg4/b;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 72
    .line 73
    .line 74
    :goto_3
    invoke-virtual {p0, p1, v0, v1}, Lo4/f;->A(Landroid/view/View;Landroid/view/View;Lg4/b;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public y(ZLkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "onCheckChanged"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lo4/f;->n(Z)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lo4/d;

    .line 10
    .line 11
    invoke-direct {p1, p2}, Lo4/d;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lo4/f;->u(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
