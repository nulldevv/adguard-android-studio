.class public final Lo2/r$a;
.super Lkotlin/jvm/internal/r;
.source "ExtensionsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/r;->a()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lo2/F0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lo2/F0;",
        "a",
        "()Lo2/F0;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:I

.field public final synthetic i:LC/a;

.field public final synthetic j:Lo2/r;


# direct methods
.method public constructor <init>(ILC/a;Lo2/r;)V
    .locals 0

    .line 1
    iput p1, p0, Lo2/r$a;->e:I

    .line 2
    .line 3
    iput-object p2, p0, Lo2/r$a;->i:LC/a;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/r$a;->j:Lo2/r;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lo2/F0;
    .locals 7

    .line 1
    new-instance v0, Lo2/F0$c;

    .line 2
    .line 3
    new-instance v1, Lo2/F0$g;

    .line 4
    .line 5
    iget v2, p0, Lo2/r$a;->e:I

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x2

    .line 9
    invoke-direct {v1, v2, v3, v4, v3}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 10
    .line 11
    .line 12
    new-instance v2, Lo2/F0$f;

    .line 13
    .line 14
    iget-object v5, p0, Lo2/r$a;->i:LC/a;

    .line 15
    .line 16
    invoke-virtual {v5}, LC/a;->d()LC/c;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    iget-object v6, p0, Lo2/r$a;->j:Lo2/r;

    .line 21
    .line 22
    invoke-static {v6}, Lo2/r;->d(Lo2/r;)LF5/f;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    invoke-virtual {v5, v6}, LC/c;->f(LF5/f;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    if-nez v5, :cond_0

    .line 31
    .line 32
    const-string v5, ""

    .line 33
    .line 34
    :cond_0
    invoke-direct {v2, v5, v3}, Lo2/F0$f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    new-array v5, v4, [Lo2/F0;

    .line 38
    .line 39
    const/4 v6, 0x0

    .line 40
    aput-object v1, v5, v6

    .line 41
    .line 42
    const/4 v1, 0x1

    .line 43
    aput-object v2, v5, v1

    .line 44
    .line 45
    invoke-static {v5}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-direct {v0, v1, v3, v4, v3}, Lo2/F0$c;-><init>(Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    .line 50
    .line 51
    .line 52
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/r$a;->a()Lo2/F0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
