.class public final Lg2/b$f;
.super Lkotlin/jvm/internal/r;
.source "RelatedToPrivateBrowserDialogsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg2/b;->i(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsPromptResult;)V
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

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Landroid/webkit/WebView;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Landroid/webkit/JsPromptResult;


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable;Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsPromptResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg2/b$f;->e:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    iput-object p2, p0, Lg2/b$f;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lg2/b$f;->j:Landroid/webkit/WebView;

    .line 6
    .line 7
    iput-object p4, p0, Lg2/b$f;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lg2/b$f;->l:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lg2/b$f;->m:Landroid/webkit/JsPromptResult;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/internal/D;Landroid/webkit/JsPromptResult;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lg2/b$f;->c(Lkotlin/jvm/internal/D;Landroid/webkit/JsPromptResult;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lkotlin/jvm/internal/D;Landroid/webkit/JsPromptResult;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "$resultUsed"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "it"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-boolean p0, p0, Lkotlin/jvm/internal/D;->e:Z

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/webkit/JsResult;->cancel()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method


# virtual methods
.method public final b(LC4/b;)V
    .locals 6

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/jvm/internal/G;

    .line 7
    .line 8
    invoke-direct {v0}, Lkotlin/jvm/internal/G;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v1, ""

    .line 12
    .line 13
    iput-object v1, v0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 14
    .line 15
    new-instance v1, Lkotlin/jvm/internal/D;

    .line 16
    .line 17
    invoke-direct {v1}, Lkotlin/jvm/internal/D;-><init>()V

    .line 18
    .line 19
    .line 20
    sget v2, Le/g;->u2:I

    .line 21
    .line 22
    new-instance v3, Lg2/b$f$a;

    .line 23
    .line 24
    iget-object v4, p0, Lg2/b$f;->e:Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    invoke-direct {v3, v4}, Lg2/b$f$a;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v2, v3}, LC4/b;->D(ILkotlin/jvm/functions/Function1;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    new-instance v3, Lg2/b$f$b;

    .line 37
    .line 38
    iget-object v4, p0, Lg2/b$f;->i:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v5, p0, Lg2/b$f;->j:Landroid/webkit/WebView;

    .line 41
    .line 42
    invoke-direct {v3, v4, v5}, Lg2/b$f$b;-><init>(Ljava/lang/String;Landroid/webkit/WebView;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2, v3}, Li5/d;->j(Lkotlin/jvm/functions/Function1;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    new-instance v3, Lg2/b$f$c;

    .line 53
    .line 54
    iget-object v4, p0, Lg2/b$f;->k:Ljava/lang/String;

    .line 55
    .line 56
    invoke-direct {v3, v4}, Lg2/b$f$c;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, v3}, LC4/f;->i(Lkotlin/jvm/functions/Function1;)V

    .line 60
    .line 61
    .line 62
    sget v2, Le/g;->D:I

    .line 63
    .line 64
    new-instance v3, Lg2/b$f$d;

    .line 65
    .line 66
    iget-object v4, p0, Lg2/b$f;->l:Ljava/lang/String;

    .line 67
    .line 68
    invoke-direct {v3, v4, v0}, Lg2/b$f$d;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/G;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v2, v3}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 72
    .line 73
    .line 74
    new-instance v2, Lg2/b$f$e;

    .line 75
    .line 76
    iget-object v3, p0, Lg2/b$f;->m:Landroid/webkit/JsPromptResult;

    .line 77
    .line 78
    invoke-direct {v2, v3, v0, v1}, Lg2/b$f$e;-><init>(Landroid/webkit/JsPromptResult;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/D;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v2}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lg2/b$f;->m:Landroid/webkit/JsPromptResult;

    .line 85
    .line 86
    new-instance v2, Lg2/o;

    .line 87
    .line 88
    invoke-direct {v2, v1, v0}, Lg2/o;-><init>(Lkotlin/jvm/internal/D;Landroid/webkit/JsPromptResult;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v2}, LC4/a;->w(Ly4/d$c;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lg2/b$f;->b(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
