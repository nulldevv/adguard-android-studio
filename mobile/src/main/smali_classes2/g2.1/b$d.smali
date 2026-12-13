.class public final Lg2/b$d;
.super Lkotlin/jvm/internal/r;
.source "RelatedToPrivateBrowserDialogsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg2/b;->f(Lg2/a;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;Lt7/a;)V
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
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Landroid/webkit/JsResult;

.field public final synthetic l:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Landroid/webkit/JsResult;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lg2/b$d;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lg2/b$d;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lg2/b$d;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lg2/b$d;->k:Landroid/webkit/JsResult;

    .line 8
    .line 9
    iput-object p5, p0, Lg2/b$d;->l:Lt7/a;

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
    invoke-static {p0, p1, p2}, Lg2/b$d;->c(Lkotlin/jvm/internal/D;Landroid/webkit/JsResult;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lkotlin/jvm/internal/D;Landroid/webkit/JsResult;Ly4/b;)V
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
    iget-object v0, p0, Lg2/b$d;->e:Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lg2/b$d;->i:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    new-instance v1, Lkotlin/jvm/internal/D;

    .line 22
    .line 23
    invoke-direct {v1}, Lkotlin/jvm/internal/D;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    sget v3, Le/l;->Ms:I

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    sget v3, Le/l;->Ls:I

    .line 36
    .line 37
    :goto_1
    invoke-virtual {v2, v3}, Li5/d;->h(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    new-instance v3, Lg2/b$d$a;

    .line 45
    .line 46
    iget-object v4, p0, Lg2/b$d;->j:Ljava/lang/String;

    .line 47
    .line 48
    invoke-direct {v3, v4}, Lg2/b$d$a;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v3}, LC4/f;->i(Lkotlin/jvm/functions/Function1;)V

    .line 52
    .line 53
    .line 54
    new-instance v2, Lg2/b$d$b;

    .line 55
    .line 56
    iget-object v3, p0, Lg2/b$d;->k:Landroid/webkit/JsResult;

    .line 57
    .line 58
    iget-object v4, p0, Lg2/b$d;->l:Lt7/a;

    .line 59
    .line 60
    invoke-direct {v2, v0, v3, v1, v4}, Lg2/b$d$b;-><init>(ZLandroid/webkit/JsResult;Lkotlin/jvm/internal/D;Lt7/a;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v2}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lg2/b$d;->k:Landroid/webkit/JsResult;

    .line 67
    .line 68
    new-instance v2, Lg2/h;

    .line 69
    .line 70
    invoke-direct {v2, v1, v0}, Lg2/h;-><init>(Lkotlin/jvm/internal/D;Landroid/webkit/JsResult;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v2}, LC4/a;->w(Ly4/d$c;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lg2/b$d;->b(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
