.class public final Lg2/b$e;
.super Lkotlin/jvm/internal/r;
.source "RelatedToPrivateBrowserDialogsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg2/b;->h(Landroid/app/Activity;Landroid/graphics/drawable/Drawable;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)V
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

.field public final synthetic l:Landroid/webkit/JsResult;


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable;Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Landroid/webkit/JsResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg2/b$e;->e:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    iput-object p2, p0, Lg2/b$e;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lg2/b$e;->j:Landroid/webkit/WebView;

    .line 6
    .line 7
    iput-object p4, p0, Lg2/b$e;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lg2/b$e;->l:Landroid/webkit/JsResult;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/internal/D;Landroid/webkit/JsResult;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lg2/b$e;->c(Lkotlin/jvm/internal/D;Landroid/webkit/JsResult;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final c(Lkotlin/jvm/internal/D;Landroid/webkit/JsResult;Ly4/b;)V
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
    .locals 5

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
    sget v1, Le/g;->u2:I

    .line 12
    .line 13
    new-instance v2, Lg2/b$e$a;

    .line 14
    .line 15
    iget-object v3, p0, Lg2/b$e;->e:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    invoke-direct {v2, v3}, Lg2/b$e$a;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v1, v2}, LC4/b;->D(ILkotlin/jvm/functions/Function1;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    new-instance v2, Lg2/b$e$b;

    .line 28
    .line 29
    iget-object v3, p0, Lg2/b$e;->i:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v4, p0, Lg2/b$e;->j:Landroid/webkit/WebView;

    .line 32
    .line 33
    invoke-direct {v2, v3, v4}, Lg2/b$e$b;-><init>(Ljava/lang/String;Landroid/webkit/WebView;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2}, Li5/d;->j(Lkotlin/jvm/functions/Function1;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    new-instance v2, Lg2/b$e$c;

    .line 44
    .line 45
    iget-object v3, p0, Lg2/b$e;->k:Ljava/lang/String;

    .line 46
    .line 47
    invoke-direct {v2, v3}, Lg2/b$e$c;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v2}, LC4/f;->i(Lkotlin/jvm/functions/Function1;)V

    .line 51
    .line 52
    .line 53
    new-instance v1, Lg2/b$e$d;

    .line 54
    .line 55
    iget-object v2, p0, Lg2/b$e;->l:Landroid/webkit/JsResult;

    .line 56
    .line 57
    invoke-direct {v1, v2, v0}, Lg2/b$e$d;-><init>(Landroid/webkit/JsResult;Lkotlin/jvm/internal/D;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v1}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 61
    .line 62
    .line 63
    iget-object v1, p0, Lg2/b$e;->l:Landroid/webkit/JsResult;

    .line 64
    .line 65
    new-instance v2, Lg2/k;

    .line 66
    .line 67
    invoke-direct {v2, v0, v1}, Lg2/k;-><init>(Lkotlin/jvm/internal/D;Landroid/webkit/JsResult;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v2}, LC4/a;->w(Ly4/d$c;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lg2/b$e;->b(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
