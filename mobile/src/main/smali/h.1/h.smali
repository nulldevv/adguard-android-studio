.class public final Lh/h;
.super Ljava/lang/Object;
.source "LogLevelManagerImpl.kt"

# interfaces
.implements Lh/g;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lh/h;",
        "Lh/g;",
        "Lh/k;",
        "loggerConfigurator",
        "La1/a;",
        "settingsManager",
        "<init>",
        "(Lh/k;La1/a;)V",
        "Lcom/adguard/android/storage/LogLevel;",
        "logLevel",
        "Le7/E;",
        "a",
        "(Lcom/adguard/android/storage/LogLevel;)V",
        "Lh/k;",
        "b",
        "La1/a;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lh/k;

.field public final b:La1/a;


# direct methods
.method public constructor <init>(Lh/k;La1/a;)V
    .locals 1

    .line 1
    const-string v0, "loggerConfigurator"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "settingsManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lh/h;->a:Lh/k;

    .line 15
    .line 16
    iput-object p2, p0, Lh/h;->b:La1/a;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a(Lcom/adguard/android/storage/LogLevel;)V
    .locals 1

    .line 1
    const-string v0, "logLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh/h;->a:Lh/k;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lh/k;->f(Lcom/adguard/android/storage/LogLevel;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lh/h;->b:La1/a;

    .line 12
    .line 13
    invoke-interface {v0, p1}, La1/a;->C3(Lcom/adguard/android/storage/LogLevel;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
