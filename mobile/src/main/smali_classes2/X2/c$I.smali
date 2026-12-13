.class public final LX2/c$I;
.super Lkotlin/jvm/internal/r;
.source "UserRulesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX2/c;->e0(Ljava/lang/String;Z)V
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
.field public final synthetic e:Z

.field public final synthetic i:LX2/c;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(ZLX2/c;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LX2/c$I;->e:Z

    .line 2
    .line 3
    iput-object p2, p0, LX2/c$I;->i:LX2/c;

    .line 4
    .line 5
    iput-object p3, p0, LX2/c$I;->j:Ljava/lang/String;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LX2/c$I;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-boolean v0, p0, LX2/c$I;->e:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LX2/c$I;->i:LX2/c;

    invoke-static {v0}, LX2/c;->g(LX2/c;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v1, p0, LX2/c$I;->j:Ljava/lang/String;

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->E1(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, LX2/c$I;->i:LX2/c;

    invoke-static {v0}, LX2/c;->g(LX2/c;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v1, p0, LX2/c$I;->j:Ljava/lang/String;

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->j1(Ljava/lang/String;)V

    .line 3
    :goto_0
    iget-object v0, p0, LX2/c$I;->i:LX2/c;

    invoke-static {v0}, LX2/c;->o(LX2/c;)V

    return-void
.end method
