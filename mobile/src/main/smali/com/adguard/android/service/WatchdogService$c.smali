.class public final enum Lcom/adguard/android/service/WatchdogService$c;
.super Ljava/lang/Enum;
.source "WatchdogService.kt"


# annotations
.annotation build Landroidx/annotation/VisibleForTesting;
    otherwise = 0x2
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/service/WatchdogService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/service/WatchdogService$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0081\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\u0008\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0008\u001a\u0004\u0008\t\u0010\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adguard/android/service/WatchdogService$c;",
        "",
        "Lkotlin/Function1;",
        "LC3/n;",
        "Le7/E;",
        "loggerAction",
        "<init>",
        "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V",
        "Lkotlin/jvm/functions/Function1;",
        "getLoggerAction",
        "()Lkotlin/jvm/functions/Function1;",
        "ResetAlarm",
        "StopWatch",
        "RestoreProtection",
        "DoNotRestore",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lm7/a;

.field private static final synthetic $VALUES:[Lcom/adguard/android/service/WatchdogService$c;

.field public static final enum DoNotRestore:Lcom/adguard/android/service/WatchdogService$c;

.field public static final enum ResetAlarm:Lcom/adguard/android/service/WatchdogService$c;

.field public static final enum RestoreProtection:Lcom/adguard/android/service/WatchdogService$c;

.field public static final enum StopWatch:Lcom/adguard/android/service/WatchdogService$c;


# instance fields
.field private final loggerAction:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "LC3/n;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/service/WatchdogService$c;
    .locals 4

    .line 1
    sget-object v0, Lcom/adguard/android/service/WatchdogService$c;->ResetAlarm:Lcom/adguard/android/service/WatchdogService$c;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/service/WatchdogService$c;->StopWatch:Lcom/adguard/android/service/WatchdogService$c;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/service/WatchdogService$c;->RestoreProtection:Lcom/adguard/android/service/WatchdogService$c;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/android/service/WatchdogService$c;->DoNotRestore:Lcom/adguard/android/service/WatchdogService$c;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/adguard/android/service/WatchdogService$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/android/service/WatchdogService$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget-object v2, Lcom/adguard/android/service/WatchdogService$c$a;->e:Lcom/adguard/android/service/WatchdogService$c$a;

    .line 5
    .line 6
    const-string v3, "ResetAlarm"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/android/service/WatchdogService$c;-><init>(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/adguard/android/service/WatchdogService$c;->ResetAlarm:Lcom/adguard/android/service/WatchdogService$c;

    .line 12
    .line 13
    new-instance v0, Lcom/adguard/android/service/WatchdogService$c;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    sget-object v2, Lcom/adguard/android/service/WatchdogService$c$b;->e:Lcom/adguard/android/service/WatchdogService$c$b;

    .line 17
    .line 18
    const-string v3, "StopWatch"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/android/service/WatchdogService$c;-><init>(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/adguard/android/service/WatchdogService$c;->StopWatch:Lcom/adguard/android/service/WatchdogService$c;

    .line 24
    .line 25
    new-instance v0, Lcom/adguard/android/service/WatchdogService$c;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    sget-object v2, Lcom/adguard/android/service/WatchdogService$c$c;->e:Lcom/adguard/android/service/WatchdogService$c$c;

    .line 29
    .line 30
    const-string v3, "RestoreProtection"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/android/service/WatchdogService$c;-><init>(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/adguard/android/service/WatchdogService$c;->RestoreProtection:Lcom/adguard/android/service/WatchdogService$c;

    .line 36
    .line 37
    new-instance v0, Lcom/adguard/android/service/WatchdogService$c;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    sget-object v2, Lcom/adguard/android/service/WatchdogService$c$d;->e:Lcom/adguard/android/service/WatchdogService$c$d;

    .line 41
    .line 42
    const-string v3, "DoNotRestore"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/android/service/WatchdogService$c;-><init>(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/adguard/android/service/WatchdogService$c;->DoNotRestore:Lcom/adguard/android/service/WatchdogService$c;

    .line 48
    .line 49
    invoke-static {}, Lcom/adguard/android/service/WatchdogService$c;->$values()[Lcom/adguard/android/service/WatchdogService$c;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Lcom/adguard/android/service/WatchdogService$c;->$VALUES:[Lcom/adguard/android/service/WatchdogService$c;

    .line 54
    .line 55
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lcom/adguard/android/service/WatchdogService$c;->$ENTRIES:Lm7/a;

    .line 60
    .line 61
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LC3/n;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/adguard/android/service/WatchdogService$c;->loggerAction:Lkotlin/jvm/functions/Function1;

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Lcom/adguard/android/service/WatchdogService$c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/service/WatchdogService$c;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/service/WatchdogService$c;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/service/WatchdogService$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/service/WatchdogService$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/service/WatchdogService$c;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/service/WatchdogService$c;->$VALUES:[Lcom/adguard/android/service/WatchdogService$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/service/WatchdogService$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getLoggerAction()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "LC3/n;",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/WatchdogService$c;->loggerAction:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method
