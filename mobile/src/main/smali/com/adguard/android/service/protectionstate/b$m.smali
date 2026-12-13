.class public final Lcom/adguard/android/service/protectionstate/b$m;
.super Lkotlin/jvm/internal/r;
.source "ProtectionStateServiceSupporter.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/service/protectionstate/b;->r(Le4/b;)V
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
.field public final synthetic e:Le4/b;

.field public final synthetic i:Lcom/adguard/android/service/protectionstate/b;


# direct methods
.method public constructor <init>(Le4/b;Lcom/adguard/android/service/protectionstate/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/service/protectionstate/b$m;->e:Le4/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/service/protectionstate/b$m;->i:Lcom/adguard/android/service/protectionstate/b;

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
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/b$m;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b$m;->e:Le4/b;

    invoke-virtual {v0}, Le4/b;->a()Le4/c;

    move-result-object v0

    sget-object v1, Lz1/p;->OutboundProxyEnabled:Lz1/p;

    if-eq v0, v1, :cond_0

    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b$m;->e:Le4/b;

    invoke-virtual {v0}, Le4/b;->a()Le4/c;

    move-result-object v0

    sget-object v1, Lz1/p;->SelectedProxyId:Lz1/p;

    if-eq v0, v1, :cond_0

    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b$m;->e:Le4/b;

    invoke-virtual {v0}, Le4/b;->a()Le4/c;

    move-result-object v0

    sget-object v1, Lz1/p;->IntegrationEnabled:Lz1/p;

    if-ne v0, v1, :cond_1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b$m;->i:Lcom/adguard/android/service/protectionstate/b;

    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/b;->a(Lcom/adguard/android/service/protectionstate/b;)V

    :cond_1
    return-void
.end method
