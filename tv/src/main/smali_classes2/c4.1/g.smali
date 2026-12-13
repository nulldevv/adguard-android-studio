.class public final Lc4/g;
.super Ljava/lang/Object;
.source "QRCodeGenerator.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JA\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0008\u0008\u0001\u0010\n\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u000b\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\r\u0010\u000eJ9\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0008\u0008\u0001\u0010\n\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u000b\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lc4/g;",
        "",
        "<init>",
        "()V",
        "",
        "url",
        "",
        "height",
        "width",
        "margin",
        "backgroundColor",
        "qrColor",
        "Landroid/graphics/Bitmap;",
        "a",
        "(Ljava/lang/String;IIIII)Landroid/graphics/Bitmap;",
        "Landroid/widget/ImageView;",
        "imageView",
        "Lm6/E;",
        "c",
        "(Landroid/widget/ImageView;Ljava/lang/String;III)V",
        "b",
        "(Landroid/widget/ImageView;Ljava/lang/String;I)V",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:Lc4/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lc4/g;

    .line 2
    .line 3
    invoke-direct {v0}, Lc4/g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lc4/g;->a:Lc4/g;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lc4/g;Landroid/widget/ImageView;Ljava/lang/String;IILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x1

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lc4/g;->b(Landroid/widget/ImageView;Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;IIIII)Landroid/graphics/Bitmap;
    .locals 8
    .param p5    # I
        .annotation build Landroidx/annotation/ColorInt;
        .end annotation
    .end param
    .param p6    # I
        .annotation build Landroidx/annotation/ColorInt;
        .end annotation
    .end param

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v6, Ljava/util/EnumMap;

    .line 7
    .line 8
    const-class v0, Lo5/c;

    .line 9
    .line 10
    invoke-direct {v6, v0}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p4

    .line 17
    sget-object v0, Lo5/c;->MARGIN:Lo5/c;

    .line 18
    .line 19
    invoke-interface {v6, v0, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    new-instance v1, Lo5/e;

    .line 23
    .line 24
    invoke-direct {v1}, Lo5/e;-><init>()V

    .line 25
    .line 26
    .line 27
    sget-object v3, Lo5/a;->QR_CODE:Lo5/a;

    .line 28
    .line 29
    move-object v2, p1

    .line 30
    move v4, p3

    .line 31
    move v5, p2

    .line 32
    invoke-virtual/range {v1 .. v6}, Lo5/e;->a(Ljava/lang/String;Lo5/a;IILjava/util/Map;)Lr5/b;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Lr5/b;->f()I

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    invoke-virtual {p1}, Lr5/b;->e()I

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    mul-int p2, v6, v7

    .line 45
    .line 46
    new-array v1, p2, [I

    .line 47
    .line 48
    const/4 p2, 0x0

    .line 49
    move p3, p2

    .line 50
    :goto_0
    if-ge p3, v7, :cond_2

    .line 51
    .line 52
    mul-int p4, p3, v6

    .line 53
    .line 54
    move v0, p2

    .line 55
    :goto_1
    if-ge v0, v6, :cond_1

    .line 56
    .line 57
    add-int v2, p4, v0

    .line 58
    .line 59
    invoke-virtual {p1, v0, p3}, Lr5/b;->d(II)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_0

    .line 64
    .line 65
    move v3, p6

    .line 66
    goto :goto_2

    .line 67
    :cond_0
    move v3, p5

    .line 68
    :goto_2
    aput v3, v1, v2

    .line 69
    .line 70
    add-int/lit8 v0, v0, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    add-int/lit8 p3, p3, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    sget-object p1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 77
    .line 78
    invoke-static {v6, v7, p1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    const-string p2, "createBitmap(...)"

    .line 83
    .line 84
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    const/4 v4, 0x0

    .line 88
    const/4 v5, 0x0

    .line 89
    const/4 v2, 0x0

    .line 90
    move-object v0, p1

    .line 91
    move v3, v6

    .line 92
    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    .line 93
    .line 94
    .line 95
    return-object p1
.end method

.method public final b(Landroid/widget/ImageView;Ljava/lang/String;I)V
    .locals 9

    .line 1
    const-string v0, "imageView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "url"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "getContext(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget v2, Ll2/b;->N:I

    .line 21
    .line 22
    invoke-static {v0, v2}, LB2/c;->a(Landroid/content/Context;I)I

    .line 23
    .line 24
    .line 25
    move-result v7

    .line 26
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget v1, Ll2/b;->O:I

    .line 34
    .line 35
    invoke-static {v0, v1}, LB2/c;->a(Landroid/content/Context;I)I

    .line 36
    .line 37
    .line 38
    move-result v8

    .line 39
    move-object v3, p0

    .line 40
    move-object v4, p1

    .line 41
    move-object v5, p2

    .line 42
    move v6, p3

    .line 43
    invoke-virtual/range {v3 .. v8}, Lc4/g;->c(Landroid/widget/ImageView;Ljava/lang/String;III)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final c(Landroid/widget/ImageView;Ljava/lang/String;III)V
    .locals 8
    .param p4    # I
        .annotation build Landroidx/annotation/ColorInt;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Landroidx/annotation/ColorInt;
        .end annotation
    .end param

    .line 1
    const-string v0, "imageView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "url"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    move-object v1, p0

    .line 33
    move-object v2, p2

    .line 34
    move v5, p3

    .line 35
    move v6, p4

    .line 36
    move v7, p5

    .line 37
    invoke-virtual/range {v1 .. v7}, Lc4/g;->a(Ljava/lang/String;IIIII)Landroid/graphics/Bitmap;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    :goto_0
    new-instance v6, Lc4/g$a;

    .line 46
    .line 47
    move-object v0, v6

    .line 48
    move-object v1, p2

    .line 49
    move-object v2, p1

    .line 50
    move v3, p3

    .line 51
    move v4, p4

    .line 52
    move v5, p5

    .line 53
    invoke-direct/range {v0 .. v5}, Lc4/g$a;-><init>(Ljava/lang/String;Landroid/widget/ImageView;III)V

    .line 54
    .line 55
    .line 56
    invoke-static {p1, v6}, LT3/e;->b(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V

    .line 57
    .line 58
    .line 59
    :goto_1
    return-void
.end method
