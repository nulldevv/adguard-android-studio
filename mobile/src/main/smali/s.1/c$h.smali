.class public final Ls/c$h;
.super Lkotlin/jvm/internal/r;
.source "ConflictCaseManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls/c;->Jb(LG/o;)V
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
.field public final synthetic e:Ls/c;

.field public final synthetic i:LG/o;


# direct methods
.method public constructor <init>(Ls/c;LG/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls/c$h;->e:Ls/c;

    .line 2
    .line 3
    iput-object p2, p0, Ls/c$h;->i:LG/o;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls/c$h;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Ls/c$h;->e:Ls/c;

    invoke-static {v0}, Ls/c;->O2(Ls/c;)Ls/e;

    move-result-object v0

    sget-object v1, Ls/e;->Standby:Ls/e;

    if-ne v0, v1, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Ls/c$h;->e:Ls/c;

    iget-object v1, p0, Ls/c$h;->i:LG/o;

    invoke-virtual {v1}, LG/o;->a()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Ls/c$h;->e:Ls/c;

    invoke-static {v2}, Ls/c;->K1(Ls/c;)LY0/c;

    move-result-object v2

    invoke-interface {v2}, LY0/c;->w3()Lcom/adguard/android/storage/RoutingMode;

    move-result-object v2

    invoke-static {v0, v1, v2}, Ls/c;->N6(Ls/c;Ljava/lang/String;Lcom/adguard/android/storage/RoutingMode;)Ls/a;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 4
    iget-object v1, p0, Ls/c$h;->e:Ls/c;

    filled-new-array {v0}, [Ls/a;

    move-result-object v0

    invoke-static {v1, v0}, Ls/c;->C7(Ls/c;[Ls/a;)V

    :cond_1
    return-void
.end method
