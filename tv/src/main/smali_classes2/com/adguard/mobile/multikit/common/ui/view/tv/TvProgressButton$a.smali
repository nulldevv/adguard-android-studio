.class public final Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton$a;
.super Lkotlin/jvm/internal/r;
.source "TvProgressButton.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;->i(Landroid/util/AttributeSet;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/content/res/TypedArray;",
        "Landroid/widget/ProgressBar;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroid/content/res/TypedArray;",
        "Landroid/widget/ProgressBar;",
        "a",
        "(Landroid/content/res/TypedArray;)Landroid/widget/ProgressBar;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/res/TypedArray;)Landroid/widget/ProgressBar;
    .locals 5

    .line 1
    const-string v0, "$this$useStyledAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;->d(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)Landroid/widget/FrameLayout;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget v1, Ll2/i;->S6:I

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->setMinimumWidth(I)V

    .line 20
    .line 21
    .line 22
    sget v0, Ll2/i;->P6:I

    .line 23
    .line 24
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;

    .line 31
    .line 32
    invoke-static {v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;->f(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)Landroid/widget/TextView;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-static {v1, v0}, Landroidx/core/widget/TextViewCompat;->setTextAppearance(Landroid/widget/TextView;I)V

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;->f(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)Landroid/widget/TextView;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sget v1, Ll2/i;->R6:I

    .line 46
    .line 47
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;

    .line 55
    .line 56
    sget v1, Ll2/i;->Q6:I

    .line 57
    .line 58
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;->g(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;Landroid/content/res/ColorStateList;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;

    .line 66
    .line 67
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;->f(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)Landroid/widget/TextView;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;

    .line 72
    .line 73
    invoke-static {v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;->e(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)Landroid/content/res/ColorStateList;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 78
    .line 79
    .line 80
    sget v0, Ll2/i;->U6:I

    .line 81
    .line 82
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    sget v1, Ll2/i;->T6:I

    .line 87
    .line 88
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;

    .line 93
    .line 94
    invoke-static {v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;->c(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)Landroid/widget/ProgressBar;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;

    .line 99
    .line 100
    invoke-virtual {v1, v0}, Landroid/widget/ProgressBar;->setIndeterminateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, Landroid/widget/ProgressBar;->getIndeterminateDrawable()Landroid/graphics/drawable/Drawable;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    new-instance v3, Landroid/graphics/PorterDuffColorFilter;

    .line 108
    .line 109
    sget-object v4, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 110
    .line 111
    invoke-direct {v3, p1, v4}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v3}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 115
    .line 116
    .line 117
    invoke-static {v2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;->c(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;)Landroid/widget/ProgressBar;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    const/4 v0, 0x0

    .line 122
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 123
    .line 124
    .line 125
    const/16 p1, 0x8

    .line 126
    .line 127
    invoke-virtual {v1, p1}, Landroid/view/View;->setVisibility(I)V

    .line 128
    .line 129
    .line 130
    return-object v1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/content/res/TypedArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton$a;->a(Landroid/content/res/TypedArray;)Landroid/widget/ProgressBar;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
