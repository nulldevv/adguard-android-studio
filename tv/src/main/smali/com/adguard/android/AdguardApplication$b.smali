.class public final Lcom/adguard/android/AdguardApplication$b;
.super Lkotlin/jvm/internal/r;
.source "AdguardApplication.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/AdguardApplication;->onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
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
.field public final synthetic e:Lcom/adguard/android/AdguardApplication;


# direct methods
.method public constructor <init>(Lcom/adguard/android/AdguardApplication;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/AdguardApplication$b;->e:Lcom/adguard/android/AdguardApplication;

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
    invoke-virtual {p0}, Lcom/adguard/android/AdguardApplication$b;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    :try_start_0
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 3
    const-class v1, LM2/s;

    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Ly2/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LM2/s;

    .line 4
    new-instance v1, LM2/b;

    .line 5
    sget-object v2, Lx/d;->SentToBackground:Lx/d;

    invoke-virtual {v2}, Lx/d;->getTitle()Ljava/lang/String;

    move-result-object v2

    .line 6
    iget-object v3, p0, Lcom/adguard/android/AdguardApplication$b;->e:Lcom/adguard/android/AdguardApplication;

    invoke-static {v3}, Lcom/adguard/android/AdguardApplication;->access$getTelemetryAssistant$p(Lcom/adguard/android/AdguardApplication;)Lcom/adguard/mobile/multikit/common/telemetry/a;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adguard/mobile/multikit/common/telemetry/a;->c()Ljava/lang/String;

    move-result-object v3

    .line 7
    invoke-direct {v1, v2, v3}, LM2/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v1}, LM2/s;->b(LM2/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 8
    invoke-static {}, Lcom/adguard/android/AdguardApplication;->access$getLOG$cp()LF2/a;

    move-result-object v1

    const-string v2, "Failed to process page view event for background state"

    invoke-virtual {v1, v2, v0}, LF2/a;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
