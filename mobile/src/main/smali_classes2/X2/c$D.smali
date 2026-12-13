.class public final LX2/c$D;
.super Lkotlin/jvm/internal/r;
.source "UserRulesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX2/c;->Y(ILjava/lang/String;Z)V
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
.field public final synthetic e:LX2/c;

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(LX2/c;ILjava/lang/String;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LX2/c$D;->e:LX2/c;

    .line 2
    .line 3
    iput p2, p0, LX2/c$D;->i:I

    .line 4
    .line 5
    iput-object p3, p0, LX2/c$D;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-boolean p4, p0, LX2/c$D;->k:Z

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LX2/c$D;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    iget-object v0, p0, LX2/c$D;->e:LX2/c;

    .line 3
    iget v1, p0, LX2/c$D;->i:I

    .line 4
    iget-object v2, p0, LX2/c$D;->j:Ljava/lang/String;

    .line 5
    iget-boolean v3, p0, LX2/c$D;->k:Z

    .line 6
    invoke-static {v0}, LX2/c;->g(LX2/c;)Lcom/adguard/android/management/filtering/a;

    move-result-object v4

    invoke-interface {v4}, Lcom/adguard/android/management/filtering/a;->a()Ljava/util/List;

    move-result-object v4

    .line 7
    iget-object v5, p0, LX2/c$D;->e:LX2/c;

    invoke-static {v5}, LX2/c;->g(LX2/c;)Lcom/adguard/android/management/filtering/a;

    move-result-object v5

    invoke-interface {v5}, Lcom/adguard/android/management/filtering/a;->c()Ljava/util/List;

    move-result-object v5

    .line 8
    new-instance v6, LX2/c$D$a;

    iget-object v7, p0, LX2/c$D;->e:LX2/c;

    invoke-static {v7}, LX2/c;->g(LX2/c;)Lcom/adguard/android/management/filtering/a;

    move-result-object v7

    invoke-direct {v6, v7}, LX2/c$D$a;-><init>(Ljava/lang/Object;)V

    .line 9
    invoke-static/range {v0 .. v6}, LX2/c;->q(LX2/c;ILjava/lang/String;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V

    .line 10
    iget-object v0, p0, LX2/c$D;->e:LX2/c;

    invoke-static {v0}, LX2/c;->o(LX2/c;)V

    return-void
.end method
