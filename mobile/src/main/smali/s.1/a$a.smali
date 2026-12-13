.class public final Ls/a$a;
.super Ls/a;
.source "ConflictCases.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000c\u001a\u0004\u0008\u0008\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Ls/a$a;",
        "Ls/a;",
        "Ls/f;",
        "suspiciousApp",
        "Lcom/adguard/android/storage/RoutingMode;",
        "routingMode",
        "<init>",
        "(Ls/f;Lcom/adguard/android/storage/RoutingMode;)V",
        "c",
        "Ls/f;",
        "d",
        "()Ls/f;",
        "Lcom/adguard/android/storage/RoutingMode;",
        "()Lcom/adguard/android/storage/RoutingMode;",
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
.field public final c:Ls/f;

.field public final d:Lcom/adguard/android/storage/RoutingMode;


# direct methods
.method public constructor <init>(Ls/f;Lcom/adguard/android/storage/RoutingMode;)V
    .locals 6

    .line 1
    const-string v0, "suspiciousApp"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ls/d;->ConflictApplications:Ls/d;

    .line 7
    .line 8
    invoke-virtual {p1}, Ls/f;->a()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "]"

    .line 13
    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    new-instance v3, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v4, "; routing mode=["

    .line 22
    .line 23
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    if-nez v3, :cond_1

    .line 37
    .line 38
    :cond_0
    const-string v3, ""

    .line 39
    .line 40
    :cond_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v5, "Conflict for application package name=["

    .line 46
    .line 47
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const/4 v2, 0x0

    .line 64
    invoke-direct {p0, v0, v1, v2}, Ls/a;-><init>(Ls/d;Ljava/lang/String;Lkotlin/jvm/internal/h;)V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, Ls/a$a;->c:Ls/f;

    .line 68
    .line 69
    iput-object p2, p0, Ls/a$a;->d:Lcom/adguard/android/storage/RoutingMode;

    .line 70
    .line 71
    return-void
.end method


# virtual methods
.method public final c()Lcom/adguard/android/storage/RoutingMode;
    .locals 1

    .line 1
    iget-object v0, p0, Ls/a$a;->d:Lcom/adguard/android/storage/RoutingMode;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Ls/f;
    .locals 1

    .line 1
    iget-object v0, p0, Ls/a$a;->c:Ls/f;

    .line 2
    .line 3
    return-object v0
.end method
