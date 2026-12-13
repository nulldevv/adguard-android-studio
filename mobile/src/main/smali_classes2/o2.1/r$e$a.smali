.class public final Lo2/r$e$a;
.super Lkotlin/jvm/internal/r;
.source "ExtensionsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/r$e;->a(ZLo2/z0;)Lo2/N0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lo2/N0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lo2/N0;",
        "a",
        "()Lo2/N0;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/r;

.field public final synthetic i:Z

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lo2/r;ZLjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/r$e$a;->e:Lo2/r;

    .line 2
    .line 3
    iput-boolean p2, p0, Lo2/r$e$a;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lo2/r$e$a;->j:Ljava/lang/String;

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
.method public final a()Lo2/N0;
    .locals 4

    .line 1
    iget-object v0, p0, Lo2/r$e$a;->e:Lo2/r;

    .line 2
    .line 3
    invoke-static {v0}, Lo2/r;->c(Lo2/r;)LC/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LC/d;->U8()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lo2/r$e$a;->j:Ljava/lang/String;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    move-object v3, v2

    .line 28
    check-cast v3, LC/a;

    .line 29
    .line 30
    invoke-virtual {v3}, LC/a;->d()LC/c;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3}, LC/c;->j()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-static {v3, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 v2, 0x0

    .line 46
    :goto_0
    check-cast v2, LC/a;

    .line 47
    .line 48
    if-nez v2, :cond_2

    .line 49
    .line 50
    sget-object v0, Lo2/N0$a;->a:Lo2/N0$a;

    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_2
    iget-object v0, p0, Lo2/r$e$a;->e:Lo2/r;

    .line 54
    .line 55
    invoke-static {v0}, Lo2/r;->c(Lo2/r;)LC/d;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-boolean v1, p0, Lo2/r$e$a;->i:Z

    .line 60
    .line 61
    invoke-interface {v0, v2, v1}, LC/d;->M0(LC/a;Z)V

    .line 62
    .line 63
    .line 64
    iget-boolean v0, p0, Lo2/r$e$a;->i:Z

    .line 65
    .line 66
    invoke-virtual {v2, v0}, LC/a;->h(Z)V

    .line 67
    .line 68
    .line 69
    sget-object v0, Lo2/N0$a;->a:Lo2/N0$a;

    .line 70
    .line 71
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/r$e$a;->a()Lo2/N0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
