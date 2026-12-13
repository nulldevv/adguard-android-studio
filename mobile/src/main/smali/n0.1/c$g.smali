.class public final Ln0/c$g;
.super Lkotlin/jvm/internal/r;
.source "IntegrationManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln0/c;->Nb(Le3/f;)V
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
.field public final synthetic e:Ln0/c;


# direct methods
.method public constructor <init>(Ln0/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln0/c$g;->e:Ln0/c;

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
    invoke-virtual {p0}, Ln0/c$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    sget-object v0, Le3/b;->l:Le3/b$b;

    invoke-static {}, Ln0/c;->Ab()LC3/n;

    move-result-object v0

    const-string v1, "Request \'react to Megazord disconnected\' is starting to process..."

    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Ln0/c$g;->e:Ln0/c;

    invoke-static {v0}, Ln0/c;->Gb(Ln0/c;)Ln0/d;

    move-result-object v0

    if-nez v0, :cond_1

    .line 4
    iget-object v0, p0, Ln0/c$g;->e:Ln0/c;

    invoke-static {v0}, Ln0/c;->zb(Ln0/c;)Lt7/a;

    move-result-object v0

    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LT0/g;

    .line 5
    invoke-virtual {v0}, LT0/g;->r0()Ln0/d;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 6
    invoke-virtual {v0}, Ln0/d;->e()Lcom/adguard/kit/integration/WorkState;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 7
    sget-object v1, Lcom/adguard/kit/integration/WorkState;->CollectiveWork:Lcom/adguard/kit/integration/WorkState;

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    .line 8
    iget-object v0, p0, Ln0/c$g;->e:Ln0/c;

    .line 9
    invoke-static {}, Ln0/c;->Ab()LC3/n;

    move-result-object v1

    const-string v3, "Failed to synchronize functionality state, restarting the protection"

    invoke-interface {v1, v3}, LC3/n;->info(Ljava/lang/String;)V

    .line 10
    invoke-static {v0}, Ln0/c;->zb(Ln0/c;)Lt7/a;

    move-result-object v0

    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LT0/g;

    const/4 v1, 0x0

    const/4 v3, 0x1

    invoke-static {v0, v1, v3, v2}, LT0/g;->T0(LT0/g;ZILjava/lang/Object;)V

    :cond_1
    return-void
.end method
