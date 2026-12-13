.class public final Lg2/b$d$b$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToPrivateBrowserDialogsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg2/b$d$b;->a(LD4/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LD4/e;",
        "Le7/E;",
        "b",
        "(LD4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Z

.field public final synthetic i:Landroid/webkit/JsResult;

.field public final synthetic j:Lkotlin/jvm/internal/D;

.field public final synthetic k:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLandroid/webkit/JsResult;Lkotlin/jvm/internal/D;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroid/webkit/JsResult;",
            "Lkotlin/jvm/internal/D;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lg2/b$d$b$a;->e:Z

    .line 2
    .line 3
    iput-object p2, p0, Lg2/b$d$b$a;->i:Landroid/webkit/JsResult;

    .line 4
    .line 5
    iput-object p3, p0, Lg2/b$d$b$a;->j:Lkotlin/jvm/internal/D;

    .line 6
    .line 7
    iput-object p4, p0, Lg2/b$d$b$a;->k:Lt7/a;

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

.method public static synthetic a(Landroid/webkit/JsResult;Lkotlin/jvm/internal/D;Lt7/a;Ly4/b;LD4/j;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lg2/b$d$b$a;->c(Landroid/webkit/JsResult;Lkotlin/jvm/internal/D;Lt7/a;Ly4/b;LD4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Landroid/webkit/JsResult;Lkotlin/jvm/internal/D;Lt7/a;Ly4/b;LD4/j;)V
    .locals 1

    .line 1
    const-string v0, "$resultUsed"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$customAction"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "dialog"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "<anonymous parameter 1>"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/webkit/JsResult;->confirm()V

    .line 24
    .line 25
    .line 26
    :cond_0
    const/4 p0, 0x1

    .line 27
    iput-boolean p0, p1, Lkotlin/jvm/internal/D;->e:Z

    .line 28
    .line 29
    invoke-interface {p2}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    invoke-interface {p3}, Ly4/d;->dismiss()V

    .line 33
    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final b(LD4/e;)V
    .locals 4

    .line 1
    const-string v0, "$this$negative"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LD4/e;->d()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-boolean v1, p0, Lg2/b$d$b$a;->e:Z

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    sget v1, Le/l;->Ps:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget v1, Le/l;->Os:I

    .line 18
    .line 19
    :goto_0
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lg2/b$d$b$a;->i:Landroid/webkit/JsResult;

    .line 23
    .line 24
    iget-object v1, p0, Lg2/b$d$b$a;->j:Lkotlin/jvm/internal/D;

    .line 25
    .line 26
    iget-object v2, p0, Lg2/b$d$b$a;->k:Lt7/a;

    .line 27
    .line 28
    new-instance v3, Lg2/i;

    .line 29
    .line 30
    invoke-direct {v3, v0, v1, v2}, Lg2/i;-><init>(Landroid/webkit/JsResult;Lkotlin/jvm/internal/D;Lt7/a;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v3}, LD4/e;->e(Ly4/d$b;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lg2/b$d$b$a;->b(LD4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
