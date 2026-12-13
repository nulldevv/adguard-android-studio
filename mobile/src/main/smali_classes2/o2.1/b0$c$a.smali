.class public final Lo2/b0$c$a;
.super Lkotlin/jvm/internal/r;
.source "NetworkSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/b0$c;->a(ZLo2/z0;)Lo2/N0;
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
.field public final synthetic e:Lo2/b0;

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(Lo2/b0;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/b0$c$a;->e:Lo2/b0;

    .line 2
    .line 3
    iput-boolean p2, p0, Lo2/b0$c$a;->i:Z

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()Lo2/N0;
    .locals 2

    .line 1
    iget-object v0, p0, Lo2/b0$c$a;->e:Lo2/b0;

    .line 2
    .line 3
    invoke-static {v0}, Lo2/b0;->c(Lo2/b0;)LJ/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-boolean v1, p0, Lo2/b0$c$a;->i:Z

    .line 8
    .line 9
    invoke-interface {v0, v1}, LJ/i;->R7(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lo2/b0$c$a;->e:Lo2/b0;

    .line 13
    .line 14
    invoke-static {v0}, Lo2/b0;->c(Lo2/b0;)LJ/i;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, LJ/i;->B4()LJ/l;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, LJ/l;->d()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    new-instance v0, Lo2/N0$b;

    .line 29
    .line 30
    sget-object v1, Lo2/w0$d;->a:Lo2/w0$d;

    .line 31
    .line 32
    invoke-direct {v0, v1}, Lo2/N0$b;-><init>(Lo2/w0;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    sget-object v0, Lo2/N0$a;->a:Lo2/N0$a;

    .line 37
    .line 38
    :goto_0
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/b0$c$a;->a()Lo2/N0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
