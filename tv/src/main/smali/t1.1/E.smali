.class public final Lt1/E;
.super Ljava/lang/Object;
.source "IntegrationSettingsStorageImpl.kt"

# interfaces
.implements Lt1/D;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0010\t\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007R.\u0010\u000e\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\n\u0010\u000c\"\u0004\u0008\u0006\u0010\rR.\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\u0008\u0010\t\u001a\u0004\u0018\u00010\u000f8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0010\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "Lt1/E;",
        "Lt1/D;",
        "Lr3/b;",
        "prefsAdapter",
        "<init>",
        "(Lr3/b;)V",
        "a",
        "Lr3/b;",
        "",
        "value",
        "b",
        "Ljava/lang/Boolean;",
        "()Ljava/lang/Boolean;",
        "(Ljava/lang/Boolean;)V",
        "integrationEnabled",
        "",
        "c",
        "Ljava/lang/Long;",
        "()Ljava/lang/Long;",
        "d",
        "(Ljava/lang/Long;)V",
        "synchronizationLastTime",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lr3/b;

.field public b:Ljava/lang/Boolean;

.field public c:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Lr3/b;)V
    .locals 1

    .line 1
    const-string v0, "prefsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lt1/E;->a:Lr3/b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lt1/E;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->IntegrationEnabled:Lo1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lr3/b;->q(Lh3/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public b()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/E;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->IntegrationEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/E;->b:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public c()Ljava/lang/Long;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/E;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->SynchronizationLastTime:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/E;->c:Ljava/lang/Long;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->e(Lh3/c;Ljava/lang/Long;)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public d(Ljava/lang/Long;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lt1/E;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->SynchronizationLastTime:Lo1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lr3/b;->g(Lh3/c;Ljava/lang/Long;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
