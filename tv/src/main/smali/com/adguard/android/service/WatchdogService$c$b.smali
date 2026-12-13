.class public final Lcom/adguard/android/service/WatchdogService$c$b;
.super Lkotlin/jvm/internal/r;
.source "WatchdogService.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/service/WatchdogService$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LF2/n;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LF2/n;",
        "Lm6/E;",
        "a",
        "(LF2/n;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:Lcom/adguard/android/service/WatchdogService$c$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/android/service/WatchdogService$c$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/adguard/android/service/WatchdogService$c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/adguard/android/service/WatchdogService$c$b;->e:Lcom/adguard/android/service/WatchdogService$c$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(LF2/n;)V
    .locals 1

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "App is alive, but watchdog is not needed, stop it"

    .line 7
    .line 8
    invoke-interface {p1, v0}, LF2/n;->info(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF2/n;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/WatchdogService$c$b;->a(LF2/n;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
