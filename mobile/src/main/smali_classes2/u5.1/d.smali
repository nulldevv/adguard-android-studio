.class public abstract Lu5/d;
.super Ljava/lang/Object;
.source "AnimationImageWrapper.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008A\u0008&\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0008\u0008\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0008\u0001\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0008\u0008\u0001\u0010\u000b\u001a\u00020\u0002\u0012\u0008\u0008\u0001\u0010\u000c\u001a\u00020\u0002\u0012\u0008\u0008\u0001\u0010\r\u001a\u00020\u0002\u0012\u0008\u0008\u0001\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011\u0012\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00192\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\u0019*\u00020\u00122\u0008\u0008\u0001\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ%\u0010!\u001a\u00020\u0019*\u00020\u00122\u0008\u0010 \u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u001b\u0010&\u001a\u00020\u0019*\u00020#2\u0006\u0010%\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u001b\u0010(\u001a\u00020\u0006*\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0003\u00a2\u0006\u0004\u0008(\u0010)J\u001b\u0010+\u001a\u00020\u0006*\u00020*2\u0006\u0010%\u001a\u00020$H\u0003\u00a2\u0006\u0004\u0008+\u0010,J\u001b\u0010-\u001a\u00020\u0019*\u00020#2\u0006\u0010%\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008-\u0010\'J\u001d\u00100\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000f\u00a2\u0006\u0004\u00080\u00101J\u0017\u00103\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u00083\u00104J\u0019\u00105\u001a\u00020\u00192\u0008\u00102\u001a\u0004\u0018\u00010\u000fH\u0004\u00a2\u0006\u0004\u00085\u00106J\u0017\u00109\u001a\u00020\u00192\u0006\u00108\u001a\u000207H\u0004\u00a2\u0006\u0004\u00089\u0010:J!\u0010;\u001a\u00020\u00192\u0008\u0008\u0001\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u000fH\u0004\u00a2\u0006\u0004\u0008;\u0010<J!\u0010=\u001a\u00020\u00192\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\u000fH\u0004\u00a2\u0006\u0004\u0008=\u0010>J\u0017\u0010@\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u0002H\u0004\u00a2\u0006\u0004\u0008@\u0010AJ\u0019\u0010C\u001a\u00020\u00192\u0008\u0008\u0001\u0010B\u001a\u00020\u0002H\u0004\u00a2\u0006\u0004\u0008C\u0010AJ\u0019\u0010D\u001a\u00020\u00192\u0008\u0008\u0001\u0010\u001c\u001a\u00020\u0002H\u0004\u00a2\u0006\u0004\u0008D\u0010AJ\u0019\u0010F\u001a\u00020\u00192\u0008\u0010E\u001a\u0004\u0018\u00010\u0006H\u0004\u00a2\u0006\u0004\u0008F\u0010GJ\u001d\u0010I\u001a\u00020\u00192\u000c\u0010H\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u0014H\u0004\u00a2\u0006\u0004\u0008I\u0010JJ\u0019\u0010L\u001a\u00020\u00192\u0008\u0010K\u001a\u0004\u0018\u00010\u0004H\u0004\u00a2\u0006\u0004\u0008L\u0010MJ\u0017\u0010O\u001a\u00020\u00192\u0006\u0010N\u001a\u00020\u0002H\u0004\u00a2\u0006\u0004\u0008O\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010LR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010T\u001a\u0004\u0008U\u0010V\"\u0004\u0008W\u0010GR$\u0010\u0008\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00080\u0010T\u001a\u0004\u0008X\u0010V\"\u0004\u0008Y\u0010GR\"\u0010\t\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008(\u0010L\u001a\u0004\u0008Z\u0010[\"\u0004\u0008\\\u0010AR\"\u0010\n\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008]\u0010L\u001a\u0004\u0008^\u0010[\"\u0004\u0008_\u0010AR\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008U\u0010L\u001a\u0004\u0008`\u0010[\"\u0004\u0008a\u0010AR\"\u0010\u000c\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010L\u001a\u0004\u0008b\u0010[\"\u0004\u0008c\u0010AR\"\u0010\r\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008`\u0010L\u001a\u0004\u0008d\u0010[\"\u0004\u0008e\u0010AR\"\u0010\u000e\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008f\u0010L\u001a\u0004\u0008g\u0010[\"\u0004\u0008h\u0010AR\"\u0010\u0010\u001a\u00020\u000f8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008+\u0010i\u001a\u0004\u0008j\u0010k\"\u0004\u0008l\u00104R\u001a\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010mR$\u0010r\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008D\u0010n\u001a\u0004\u0008f\u0010o\"\u0004\u0008p\u0010qR\u0018\u0010t\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010sR\u0014\u0010v\u001a\u00020$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010uR\u0014\u0010w\u001a\u00020$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u0010u\u00a8\u0006x"
    }
    d2 = {
        "Lu5/d;",
        "",
        "",
        "imageViewId",
        "",
        "imageTalkback",
        "Landroid/graphics/drawable/Drawable;",
        "icon",
        "iconBackground",
        "iconSize",
        "iconVerticalGravity",
        "iconMarginStart",
        "iconMarginEnd",
        "iconMarginTop",
        "iconMarginBottom",
        "",
        "animationStartInfinitely",
        "Lkotlin/Function1;",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "findAnimationImageViewById",
        "Lkotlin/Function0;",
        "getParentEnabled",
        "<init>",
        "(ILjava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;IIIIIIZLkotlin/jvm/functions/Function1;Lt7/a;)V",
        "findImageViewById",
        "Le7/E;",
        "s",
        "(Lkotlin/jvm/functions/Function1;)V",
        "drawableId",
        "startAnimation",
        "z",
        "(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;IZ)V",
        "drawable",
        "A",
        "(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/graphics/drawable/Drawable;Z)V",
        "Landroid/widget/ImageView;",
        "",
        "intArray",
        "E",
        "(Landroid/widget/ImageView;[I)V",
        "l",
        "(Landroid/graphics/drawable/Drawable;[I)Landroid/graphics/drawable/Drawable;",
        "Landroid/graphics/drawable/LayerDrawable;",
        "r",
        "(Landroid/graphics/drawable/LayerDrawable;[I)Landroid/graphics/drawable/Drawable;",
        "v",
        "gainFocus",
        "isParentEnabled",
        "k",
        "(ZZ)V",
        "enabled",
        "w",
        "(Z)V",
        "D",
        "(Ljava/lang/Boolean;)V",
        "LX4/a;",
        "colorStrategy",
        "F",
        "(LX4/a;)V",
        "x",
        "(IZ)V",
        "y",
        "(Landroid/graphics/drawable/Drawable;Z)V",
        "visibility",
        "G",
        "(I)V",
        "size",
        "J",
        "t",
        "background",
        "u",
        "(Landroid/graphics/drawable/Drawable;)V",
        "listener",
        "B",
        "(Lt7/a;)V",
        "text",
        "I",
        "(Ljava/lang/String;)V",
        "resId",
        "H",
        "e",
        "i",
        "Ljava/lang/String;",
        "j",
        "Landroid/graphics/drawable/Drawable;",
        "n",
        "()Landroid/graphics/drawable/Drawable;",
        "setIcon",
        "getIconBackground",
        "setIconBackground",
        "getIconSize",
        "()I",
        "setIconSize",
        "m",
        "getIconVerticalGravity",
        "setIconVerticalGravity",
        "p",
        "setIconMarginStart",
        "o",
        "setIconMarginEnd",
        "getIconMarginTop",
        "setIconMarginTop",
        "q",
        "getIconMarginBottom",
        "setIconMarginBottom",
        "Z",
        "getAnimationStartInfinitely",
        "()Z",
        "setAnimationStartInfinitely",
        "Lt7/a;",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "()Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "setIconView",
        "(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V",
        "iconView",
        "Ljava/lang/Boolean;",
        "iconViewCustomEnabled",
        "[I",
        "stateFocusedAndEnabledArray",
        "stateFocusedAndDisabledArray",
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

.field public final i:Ljava/lang/String;

.field public j:Landroid/graphics/drawable/Drawable;

.field public k:Landroid/graphics/drawable/Drawable;

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public p:I

.field public q:I

.field public r:Z

.field public final s:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public u:Ljava/lang/Boolean;

.field public final v:[I

.field public final w:[I


# direct methods
.method public constructor <init>(ILjava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;IIIIIIZLkotlin/jvm/functions/Function1;Lt7/a;)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/IdRes;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Landroidx/annotation/Px;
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
    .param p10    # I
        .annotation build Landroidx/annotation/DimenRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Landroid/graphics/drawable/Drawable;",
            "Landroid/graphics/drawable/Drawable;",
            "IIIIIIZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
            ">;",
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "findAnimationImageViewById"

    .line 2
    .line 3
    invoke-static {p12, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "getParentEnabled"

    .line 7
    .line 8
    invoke-static {p13, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput p1, p0, Lu5/d;->e:I

    .line 15
    .line 16
    iput-object p2, p0, Lu5/d;->i:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p3, p0, Lu5/d;->j:Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    iput-object p4, p0, Lu5/d;->k:Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    iput p5, p0, Lu5/d;->l:I

    .line 23
    .line 24
    iput p6, p0, Lu5/d;->m:I

    .line 25
    .line 26
    iput p7, p0, Lu5/d;->n:I

    .line 27
    .line 28
    iput p8, p0, Lu5/d;->o:I

    .line 29
    .line 30
    iput p9, p0, Lu5/d;->p:I

    .line 31
    .line 32
    iput p10, p0, Lu5/d;->q:I

    .line 33
    .line 34
    iput-boolean p11, p0, Lu5/d;->r:Z

    .line 35
    .line 36
    iput-object p13, p0, Lu5/d;->s:Lt7/a;

    .line 37
    .line 38
    const p1, 0x101009c

    .line 39
    .line 40
    .line 41
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const p2, 0x101009e

    .line 46
    .line 47
    .line 48
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    filled-new-array {p1, p2}, [Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-static {p2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-static {p2}, Lf7/q;->Y0(Ljava/util/Collection;)[I

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    iput-object p2, p0, Lu5/d;->v:[I

    .line 65
    .line 66
    const p2, -0x101009e

    .line 67
    .line 68
    .line 69
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    filled-new-array {p1, p2}, [Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-static {p1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {p1}, Lf7/q;->Y0(Ljava/util/Collection;)[I

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iput-object p1, p0, Lu5/d;->w:[I

    .line 86
    .line 87
    invoke-virtual {p0, p12}, Lu5/d;->s(Lkotlin/jvm/functions/Function1;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public static final C(Lt7/a;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "$listener"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic d(Lt7/a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lu5/d;->C(Lt7/a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/graphics/drawable/Drawable;Z)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const/16 p2, 0x8

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;->e()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroidx/appcompat/widget/AppCompatImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 13
    .line 14
    .line 15
    iput-object p2, p0, Lu5/d;->j:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-nez p2, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 p2, 0x0

    .line 25
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    :goto_0
    if-eqz p3, :cond_2

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;->d()V

    .line 31
    .line 32
    .line 33
    :cond_2
    :goto_1
    return-void
.end method

.method public final B(Lt7/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v1, Lu5/c;

    .line 11
    .line 12
    invoke-direct {v1, p1}, Lu5/c;-><init>(Lt7/a;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final D(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lu5/d;->u:Ljava/lang/Boolean;

    .line 2
    .line 3
    iget-object v0, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    iget-object p1, p0, Lu5/d;->s:Lt7/a;

    .line 16
    .line 17
    invoke-interface {p1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/lang/Boolean;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :goto_1
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 25
    .line 26
    .line 27
    :goto_2
    return-void
.end method

.method public final E(Landroid/widget/ImageView;[I)V
    .locals 2

    .line 1
    sget-object v0, Lk3/a;->a:Lk3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk3/a;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    instance-of v1, v0, Landroid/graphics/drawable/LayerDrawable;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    check-cast v0, Landroid/graphics/drawable/LayerDrawable;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    :goto_0
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0, v0, p2}, Lu5/d;->r(Landroid/graphics/drawable/LayerDrawable;[I)Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-nez v0, :cond_3

    .line 29
    .line 30
    :cond_2
    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_4

    .line 35
    .line 36
    invoke-virtual {p0, v0, p2}, Lu5/d;->l(Landroid/graphics/drawable/Drawable;[I)Landroid/graphics/drawable/Drawable;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    :cond_3
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 41
    .line 42
    .line 43
    :cond_4
    return-void
.end method

.method public final F(LX4/a;)V
    .locals 1

    .line 1
    const-string v0, "colorStrategy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v0, p1}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final G(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    :goto_0
    return-void
.end method

.method public final H(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final I(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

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
    return-void
.end method

.method public final J(I)V
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/Px;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iput p1, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final k(ZZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lu5/d;->u:Ljava/lang/Boolean;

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
    iget-object v0, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    return-void

    .line 14
    :cond_1
    if-eqz p1, :cond_2

    .line 15
    .line 16
    if-eqz p2, :cond_2

    .line 17
    .line 18
    iget-object p1, p0, Lu5/d;->v:[I

    .line 19
    .line 20
    invoke-virtual {p0, v0, p1}, Lu5/d;->E(Landroid/widget/ImageView;[I)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lu5/d;->v:[I

    .line 24
    .line 25
    invoke-virtual {p0, v0, p1}, Lu5/d;->v(Landroid/widget/ImageView;[I)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    if-eqz p1, :cond_3

    .line 30
    .line 31
    if-nez p2, :cond_3

    .line 32
    .line 33
    iget-object p1, p0, Lu5/d;->w:[I

    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Lu5/d;->E(Landroid/widget/ImageView;[I)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lu5/d;->w:[I

    .line 39
    .line 40
    invoke-virtual {p0, v0, p1}, Lu5/d;->v(Landroid/widget/ImageView;[I)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    iget-object p1, p0, Lu5/d;->j:Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    const/4 p2, 0x0

    .line 47
    invoke-virtual {p0, v0, p1, p2}, Lu5/d;->A(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/graphics/drawable/Drawable;Z)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lu5/d;->k:Landroid/graphics/drawable/Drawable;

    .line 51
    .line 52
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    return-void
.end method

.method public final l(Landroid/graphics/drawable/Drawable;[I)Landroid/graphics/drawable/Drawable;
    .locals 4
    .annotation build Landroidx/annotation/RequiresApi;
        value = 0x1d
    .end annotation

    .line 1
    instance-of v0, p1, Landroid/graphics/drawable/StateListDrawable;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Landroid/graphics/drawable/StateListDrawable;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v0, v1

    .line 11
    :goto_0
    if-nez v0, :cond_1

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_1
    invoke-static {v0, p2}, Lu5/a;->a(Landroid/graphics/drawable/StateListDrawable;[I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, -0x1

    .line 27
    if-eq v2, v3, :cond_2

    .line 28
    .line 29
    move-object v1, p2

    .line 30
    :cond_2
    if-eqz v1, :cond_4

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    invoke-static {v0, p2}, Lu5/b;->a(Landroid/graphics/drawable/StateListDrawable;I)Landroid/graphics/drawable/Drawable;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    if-nez p2, :cond_3

    .line 41
    .line 42
    return-object p1

    .line 43
    :cond_3
    return-object p2

    .line 44
    :cond_4
    return-object p1
.end method

.method public final n()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lu5/d;->j:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o()I
    .locals 1

    .line 1
    iget v0, p0, Lu5/d;->o:I

    .line 2
    .line 3
    return v0
.end method

.method public final p()I
    .locals 1

    .line 1
    iget v0, p0, Lu5/d;->n:I

    .line 2
    .line 3
    return v0
.end method

.method public final q()Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;
    .locals 1

    .line 1
    iget-object v0, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    return-object v0
.end method

.method public final r(Landroid/graphics/drawable/LayerDrawable;[I)Landroid/graphics/drawable/Drawable;
    .locals 10
    .annotation build Landroidx/annotation/RequiresApi;
        value = 0x1d
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :goto_0
    if-ge v3, v1, :cond_5

    .line 13
    .line 14
    invoke-virtual {p1, v3}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    instance-of v5, v4, Landroid/graphics/drawable/StateListDrawable;

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    if-eqz v5, :cond_0

    .line 22
    .line 23
    move-object v5, v4

    .line 24
    check-cast v5, Landroid/graphics/drawable/StateListDrawable;

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    move-object v5, v6

    .line 28
    :goto_1
    if-eqz v5, :cond_4

    .line 29
    .line 30
    invoke-static {v5, p2}, Lu5/a;->a(Landroid/graphics/drawable/StateListDrawable;[I)I

    .line 31
    .line 32
    .line 33
    move-result v7

    .line 34
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 39
    .line 40
    .line 41
    move-result v8

    .line 42
    const/4 v9, -0x1

    .line 43
    if-eq v8, v9, :cond_1

    .line 44
    .line 45
    move-object v6, v7

    .line 46
    :cond_1
    if-eqz v6, :cond_3

    .line 47
    .line 48
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    invoke-static {v5, v6}, Lu5/b;->a(Landroid/graphics/drawable/StateListDrawable;I)Landroid/graphics/drawable/Drawable;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    if-nez v5, :cond_2

    .line 57
    .line 58
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    invoke-static {v5}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_5
    new-instance p1, Landroid/graphics/drawable/LayerDrawable;

    .line 80
    .line 81
    new-array p2, v2, [Landroid/graphics/drawable/Drawable;

    .line 82
    .line 83
    invoke-interface {v0, p2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    check-cast p2, [Landroid/graphics/drawable/Drawable;

    .line 88
    .line 89
    invoke-direct {p1, p2}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 90
    .line 91
    .line 92
    return-object p1
.end method

.method public final s(Lkotlin/jvm/functions/Function1;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lu5/d;->e:I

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
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget v0, p0, Lu5/d;->l:I

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget v1, p0, Lu5/d;->l:I

    .line 24
    .line 25
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget v1, p0, Lu5/d;->l:I

    .line 32
    .line 33
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 34
    .line 35
    :cond_0
    iget v1, p0, Lu5/d;->m:I

    .line 36
    .line 37
    iget v2, p0, Lu5/d;->n:I

    .line 38
    .line 39
    iget v3, p0, Lu5/d;->o:I

    .line 40
    .line 41
    iget v4, p0, Lu5/d;->p:I

    .line 42
    .line 43
    iget v5, p0, Lu5/d;->q:I

    .line 44
    .line 45
    const/16 v10, 0x1e0

    .line 46
    .line 47
    const/4 v11, 0x0

    .line 48
    const/4 v6, 0x0

    .line 49
    const/4 v7, 0x0

    .line 50
    const/4 v8, 0x0

    .line 51
    const/4 v9, 0x0

    .line 52
    move-object v0, p1

    .line 53
    invoke-static/range {v0 .. v11}, Lr5/a;->b(Landroid/view/View;IIIIIIIIIILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lu5/d;->j:Landroid/graphics/drawable/Drawable;

    .line 57
    .line 58
    iget-boolean v1, p0, Lu5/d;->r:Z

    .line 59
    .line 60
    invoke-virtual {p0, p1, v0, v1}, Lu5/d;->A(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/graphics/drawable/Drawable;Z)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lu5/d;->k:Landroid/graphics/drawable/Drawable;

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lu5/d;->i:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {p1, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    const/4 p1, 0x0

    .line 75
    :goto_0
    iput-object p1, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 76
    .line 77
    return-void
.end method

.method public final t(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/AppCompatImageView;->setBackgroundResource(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lu5/d;->k:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    return-void
.end method

.method public final u(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lu5/d;->k:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    return-void
.end method

.method public final v(Landroid/widget/ImageView;[I)V
    .locals 4

    .line 1
    sget-object v0, Lk3/a;->a:Lk3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk3/a;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    instance-of v1, v0, Landroid/graphics/drawable/StateListDrawable;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    check-cast v0, Landroid/graphics/drawable/StateListDrawable;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move-object v0, v2

    .line 23
    :goto_0
    if-nez v0, :cond_2

    .line 24
    .line 25
    return-void

    .line 26
    :cond_2
    invoke-static {v0, p2}, Lu5/a;->a(Landroid/graphics/drawable/StateListDrawable;[I)I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    const/4 v3, -0x1

    .line 39
    if-eq v1, v3, :cond_3

    .line 40
    .line 41
    move-object v2, p2

    .line 42
    :cond_3
    if-eqz v2, :cond_5

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    invoke-static {v0, p2}, Lu5/b;->a(Landroid/graphics/drawable/StateListDrawable;I)Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    if-nez p2, :cond_4

    .line 53
    .line 54
    return-void

    .line 55
    :cond_4
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 56
    .line 57
    .line 58
    :cond_5
    return-void
.end method

.method public w(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lu5/d;->u:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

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
    :cond_1
    :goto_0
    return-void
.end method

.method public final x(IZ)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1, p2}, Lu5/d;->z(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;IZ)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final y(Landroid/graphics/drawable/Drawable;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lu5/d;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1, p2}, Lu5/d;->A(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/graphics/drawable/Drawable;Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final z(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;IZ)V
    .locals 0
    .param p2    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;->e()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Landroidx/appcompat/widget/AppCompatImageView;->setImageResource(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iput-object p2, p0, Lu5/d;->j:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p2, 0x0

    .line 23
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    :goto_0
    const/4 p2, 0x1

    .line 27
    if-ne p3, p2, :cond_2

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;->d()V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/16 p2, 0x8

    .line 34
    .line 35
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 36
    .line 37
    .line 38
    :cond_2
    :goto_1
    return-void
.end method
