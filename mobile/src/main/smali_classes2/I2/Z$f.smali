.class public final LI2/Z$f;
.super Lkotlin/jvm/internal/r;
.source "TrackingProtectionClientHelloViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/Z;->j(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V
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
.field public final synthetic e:LI2/Z;

.field public final synthetic i:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;


# direct methods
.method public constructor <init>(LI2/Z;Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/Z$f;->e:LI2/Z;

    .line 2
    .line 3
    iput-object p2, p0, LI2/Z$f;->i:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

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
    invoke-virtual {p0}, LI2/Z$f;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, LI2/Z$f;->e:LI2/Z;

    invoke-static {v0}, LI2/Z;->a(LI2/Z;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->m1()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    move-result-object v0

    iget-object v1, p0, LI2/Z$f;->i:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    if-ne v0, v1, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, LI2/Z$f;->e:LI2/Z;

    invoke-static {v0}, LI2/Z;->a(LI2/Z;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v1, p0, LI2/Z$f;->i:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->Da(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V

    .line 4
    iget-object v0, p0, LI2/Z$f;->e:LI2/Z;

    invoke-static {v0}, LI2/Z;->c(LI2/Z;)V

    return-void
.end method
