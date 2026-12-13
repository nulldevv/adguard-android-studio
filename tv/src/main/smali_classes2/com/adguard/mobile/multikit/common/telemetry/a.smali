.class public final Lcom/adguard/mobile/multikit/common/telemetry/a;
.super Ljava/lang/Object;
.source "TelemetryAssistant.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/telemetry/a$a;,
        Lcom/adguard/mobile/multikit/common/telemetry/a$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001:\u0002\u000e\u0010B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0014R$\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\u0008\u0012\u0004\u0012\u00020\u0017`\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001b\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/telemetry/a;",
        "",
        "<init>",
        "()V",
        "Lm6/E;",
        "d",
        "",
        "c",
        "()Ljava/lang/String;",
        "Lcom/adguard/mobile/multikit/common/telemetry/a$b;",
        "event",
        "e",
        "(Lcom/adguard/mobile/multikit/common/telemetry/a$b;)V",
        "Lp2/e;",
        "a",
        "Lm6/g;",
        "b",
        "()Lp2/e;",
        "bus",
        "LM2/j;",
        "LM2/j;",
        "currentRefererPage",
        "Ljava/util/ArrayList;",
        "Ls2/a;",
        "Lkotlin/collections/ArrayList;",
        "Ljava/util/ArrayList;",
        "subscriptions",
        "Ljava/lang/Object;",
        "sync",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lm6/g;

.field public b:LM2/j;

.field public final c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ls2/a;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/mobile/multikit/common/telemetry/a$d;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/telemetry/a$d;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/telemetry/a;->a:Lm6/g;

    .line 17
    .line 18
    sget-object v0, Lcom/adguard/mobile/multikit/common/telemetry/a$a;->e:Lcom/adguard/mobile/multikit/common/telemetry/a$a;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/telemetry/a;->b:LM2/j;

    .line 21
    .line 22
    new-instance v0, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/telemetry/a;->c:Ljava/util/ArrayList;

    .line 28
    .line 29
    new-instance v0, Ljava/lang/Object;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/telemetry/a;->d:Ljava/lang/Object;

    .line 35
    .line 36
    return-void
.end method

.method public static final synthetic a(Lcom/adguard/mobile/multikit/common/telemetry/a;Lcom/adguard/mobile/multikit/common/telemetry/a$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/telemetry/a;->e(Lcom/adguard/mobile/multikit/common/telemetry/a$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final b()Lp2/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/telemetry/a;->a:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lp2/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/telemetry/a;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/telemetry/a;->b:LM2/j;

    .line 5
    .line 6
    invoke-interface {v1}, LM2/j;->getTitle()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit v0

    .line 11
    return-object v1

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0

    .line 14
    throw v1
.end method

.method public final d()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/telemetry/a;->c:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/telemetry/a;->b()Lp2/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v6, Lcom/adguard/mobile/multikit/common/telemetry/a$c;

    .line 8
    .line 9
    invoke-direct {v6, p0}, Lcom/adguard/mobile/multikit/common/telemetry/a$c;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    const-class v2, Lcom/adguard/mobile/multikit/common/telemetry/a$b;

    .line 13
    .line 14
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v5, 0x1

    .line 21
    invoke-interface/range {v1 .. v6}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final e(Lcom/adguard/mobile/multikit/common/telemetry/a$b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/telemetry/a;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/telemetry/a$b;->a()LM2/j;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/telemetry/a;->b:LM2/j;

    .line 9
    .line 10
    sget-object p1, Lm6/E;->a:Lm6/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit v0

    .line 16
    throw p1
.end method
