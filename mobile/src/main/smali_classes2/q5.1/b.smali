.class public final Lq5/b;
.super Ljava/lang/Object;
.source "HideableEndImageWrapperAndEditWrapperConfigurator.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ!\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lq5/b;",
        "",
        "<init>",
        "()V",
        "Lu5/m;",
        "wrapper",
        "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;",
        "editText",
        "Le7/E;",
        "a",
        "(Lu5/m;Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V",
        "Landroid/widget/EditText;",
        "",
        "paddingEnd",
        "c",
        "(Landroid/widget/EditText;I)V",
        "Lq5/a;",
        "b",
        "(Lu5/m;Landroid/widget/EditText;)Lq5/a;",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Lu5/m;Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V
    .locals 4

    .line 1
    const-string v0, "editText"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/16 v0, 0x8

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lu5/g;->setEndIconVisibility(I)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lq5/b$a;

    .line 15
    .line 16
    invoke-direct {v0, p2}, Lq5/b$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lu5/g;->N(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1, p2}, Lq5/b;->b(Lu5/m;Landroid/widget/EditText;)Lq5/a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;->a(Landroid/text/TextWatcher;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p1}, Lu5/m;->V()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    invoke-virtual {p1}, Lu5/d;->n()Landroid/graphics/drawable/Drawable;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Lu5/d;->o()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    const/4 v3, 0x0

    .line 59
    invoke-static {v1, v2, v3}, Ly3/f;->c(Landroid/content/Context;II)I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    add-int/2addr v2, v0

    .line 68
    invoke-virtual {p1}, Lu5/d;->p()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    invoke-static {v1, p1, v3}, Ly3/f;->c(Landroid/content/Context;II)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    add-int/2addr v2, p1

    .line 77
    invoke-virtual {p0, p2, v2}, Lq5/b;->c(Landroid/widget/EditText;I)V

    .line 78
    .line 79
    .line 80
    :cond_3
    return-void
.end method

.method public final b(Lu5/m;Landroid/widget/EditText;)Lq5/a;
    .locals 3

    .line 1
    invoke-virtual {p1}, Lu5/d;->n()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Lu5/d;->q()Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_1
    invoke-virtual {p1}, Lu5/m;->V()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    new-instance v1, Lq5/a;

    .line 21
    .line 22
    invoke-direct {v1, v0, v2, p1, p2}, Lq5/a;-><init>(Landroid/graphics/drawable/Drawable;Landroid/widget/ImageView;ILandroid/widget/EditText;)V

    .line 23
    .line 24
    .line 25
    return-object v1
.end method

.method public final c(Landroid/widget/EditText;I)V
    .locals 3
    .param p2    # I
        .annotation build Landroidx/annotation/Px;
        .end annotation
    .end param

    .line 1
    const-string v0, "editText"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-virtual {p1, v0, v1, p2, v2}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
