.class public final Lcom/adguard/android/service/protectionstate/a;
.super Ljava/lang/Object;
.source "PausedTimerEventTracker.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u0003R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adguard/android/service/protectionstate/a;",
        "",
        "<init>",
        "()V",
        "Lcom/adguard/android/service/protectionstate/c;",
        "state",
        "",
        "a",
        "(Lcom/adguard/android/service/protectionstate/c;)Z",
        "Lm6/E;",
        "b",
        "Lcom/adguard/android/management/protection/PauseDuration;",
        "Lcom/adguard/android/management/protection/PauseDuration;",
        "lastReportedDuration",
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
.field public a:Lcom/adguard/android/management/protection/PauseDuration;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Lcom/adguard/android/service/protectionstate/c;)Z
    .locals 3

    .line 1
    const-string/jumbo v0, "state"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    instance-of v0, p1, Lcom/adguard/android/service/protectionstate/c$e;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput-object p1, p0, Lcom/adguard/android/service/protectionstate/a;->a:Lcom/adguard/android/management/protection/PauseDuration;

    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/a;->a:Lcom/adguard/android/management/protection/PauseDuration;

    .line 17
    .line 18
    check-cast p1, Lcom/adguard/android/service/protectionstate/c$e;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/adguard/android/service/protectionstate/c$e;->a()Lcom/adguard/android/management/protection/PauseDuration;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    if-ne v0, v2, :cond_1

    .line 25
    .line 26
    return v1

    .line 27
    :cond_1
    invoke-virtual {p1}, Lcom/adguard/android/service/protectionstate/c$e;->a()Lcom/adguard/android/management/protection/PauseDuration;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lcom/adguard/android/service/protectionstate/a;->a:Lcom/adguard/android/management/protection/PauseDuration;

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1
.end method

.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/adguard/android/service/protectionstate/a;->a:Lcom/adguard/android/management/protection/PauseDuration;

    .line 3
    .line 4
    return-void
.end method
