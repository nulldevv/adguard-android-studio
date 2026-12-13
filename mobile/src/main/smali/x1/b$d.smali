.class public final Lx1/b$d;
.super Lkotlin/jvm/internal/r;
.source "AdguardTileCoordinator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lx1/b;->n()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lx1/b;


# direct methods
.method public constructor <init>(Lx1/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx1/b$d;->e:Lx1/b;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lx1/b$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lx1/b$d;->e:Lx1/b;

    invoke-static {v0}, Lx1/b;->e(Lx1/b;)La1/a;

    move-result-object v0

    invoke-interface {v0}, La1/a;->r7()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, Lx1/b$d;->e:Lx1/b;

    invoke-static {v0}, Lx1/b;->f(Lx1/b;)V

    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lx1/b$d;->e:Lx1/b;

    invoke-static {v0}, Lx1/b;->d(Lx1/b;)LT0/g;

    move-result-object v0

    invoke-virtual {v0}, LT0/g;->z0()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Lx1/b$d;->e:Lx1/b;

    invoke-static {v0}, Lx1/b;->m(Lx1/b;)V

    goto :goto_0

    .line 6
    :cond_1
    invoke-static {}, Lx1/b;->a()LC3/n;

    move-result-object v0

    const-string v1, "User stopping protection via tile"

    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lx1/b$d;->e:Lx1/b;

    invoke-static {v0}, Lx1/b;->d(Lx1/b;)LT0/g;

    move-result-object v0

    invoke-virtual {v0}, LT0/g;->d1()V

    :goto_0
    return-void
.end method
