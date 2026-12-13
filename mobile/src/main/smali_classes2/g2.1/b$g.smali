.class public final Lg2/b$g;
.super Lkotlin/jvm/internal/r;
.source "RelatedToPrivateBrowserDialogsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg2/b;->j(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/b;",
        "Le7/E;",
        "b",
        "(LC4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/graphics/drawable/Drawable;

.field public final synthetic i:Landroid/webkit/WebView;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lv2/p$g;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            "Landroid/webkit/WebView;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lv2/p$g;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lg2/b$g;->e:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    iput-object p2, p0, Lg2/b$g;->i:Landroid/webkit/WebView;

    .line 4
    .line 5
    iput-object p3, p0, Lg2/b$g;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lg2/b$g;->k:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/internal/D;Lkotlin/jvm/functions/Function1;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lg2/b$g;->c(Lkotlin/jvm/internal/D;Lkotlin/jvm/functions/Function1;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lkotlin/jvm/internal/D;Lkotlin/jvm/functions/Function1;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "$resultUsed"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$handler"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "it"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-boolean p0, p0, Lkotlin/jvm/internal/D;->e:Z

    .line 17
    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    sget-object p0, Lv2/p$g;->c:Lv2/p$g$a;

    .line 21
    .line 22
    invoke-virtual {p0}, Lv2/p$g$a;->a()Lv2/p$g;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method


# virtual methods
.method public final b(LC4/b;)V
    .locals 7

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/jvm/internal/D;

    .line 7
    .line 8
    invoke-direct {v0}, Lkotlin/jvm/internal/D;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lkotlin/jvm/internal/G;

    .line 12
    .line 13
    invoke-direct {v1}, Lkotlin/jvm/internal/G;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lkotlin/jvm/internal/G;

    .line 17
    .line 18
    invoke-direct {v2}, Lkotlin/jvm/internal/G;-><init>()V

    .line 19
    .line 20
    .line 21
    sget v3, Le/g;->u2:I

    .line 22
    .line 23
    new-instance v4, Lg2/b$g$a;

    .line 24
    .line 25
    iget-object v5, p0, Lg2/b$g;->e:Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    invoke-direct {v4, v5}, Lg2/b$g$a;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v3, v4}, LC4/b;->D(ILkotlin/jvm/functions/Function1;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    sget v4, Le/l;->Us:I

    .line 38
    .line 39
    invoke-virtual {v3, v4}, Li5/d;->h(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    new-instance v4, Lg2/b$g$b;

    .line 47
    .line 48
    iget-object v5, p0, Lg2/b$g;->i:Landroid/webkit/WebView;

    .line 49
    .line 50
    iget-object v6, p0, Lg2/b$g;->j:Ljava/lang/String;

    .line 51
    .line 52
    invoke-direct {v4, v5, v6}, Lg2/b$g$b;-><init>(Landroid/webkit/WebView;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v3, v4}, LC4/f;->i(Lkotlin/jvm/functions/Function1;)V

    .line 56
    .line 57
    .line 58
    sget v3, Le/g;->G:I

    .line 59
    .line 60
    new-instance v4, Lg2/b$g$c;

    .line 61
    .line 62
    invoke-direct {v4, v1, v2}, Lg2/b$g$c;-><init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v3, v4}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 66
    .line 67
    .line 68
    new-instance v3, Lg2/b$g$d;

    .line 69
    .line 70
    iget-object v4, p0, Lg2/b$g;->k:Lkotlin/jvm/functions/Function1;

    .line 71
    .line 72
    invoke-direct {v3, v4, v1, v2, v0}, Lg2/b$g$d;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/D;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v3}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lg2/b$g;->k:Lkotlin/jvm/functions/Function1;

    .line 79
    .line 80
    new-instance v2, Lg2/t;

    .line 81
    .line 82
    invoke-direct {v2, v0, v1}, Lg2/t;-><init>(Lkotlin/jvm/internal/D;Lkotlin/jvm/functions/Function1;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, v2}, LC4/a;->w(Ly4/d$c;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lg2/b$g;->b(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
