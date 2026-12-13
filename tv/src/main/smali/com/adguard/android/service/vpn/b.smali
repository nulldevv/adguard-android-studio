.class public final Lcom/adguard/android/service/vpn/b;
.super Ljava/lang/Object;
.source "SupportClasses.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/service/vpn/b$a;,
        Lcom/adguard/android/service/vpn/b$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\t\u0018\u00002\u00020\u0001:\u0002\u000b\rB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000f\u001a\u0004\u0008\u000b\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/adguard/android/service/vpn/b;",
        "",
        "Lcom/adguard/android/service/vpn/b$b;",
        "state",
        "Lcom/adguard/android/service/vpn/b$a;",
        "cause",
        "<init>",
        "(Lcom/adguard/android/service/vpn/b$b;Lcom/adguard/android/service/vpn/b$a;)V",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "Lcom/adguard/android/service/vpn/b$b;",
        "b",
        "()Lcom/adguard/android/service/vpn/b$b;",
        "Lcom/adguard/android/service/vpn/b$a;",
        "()Lcom/adguard/android/service/vpn/b$a;",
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
.field public final a:Lcom/adguard/android/service/vpn/b$b;

.field public final b:Lcom/adguard/android/service/vpn/b$a;


# direct methods
.method public constructor <init>(Lcom/adguard/android/service/vpn/b$b;Lcom/adguard/android/service/vpn/b$a;)V
    .locals 1

    const-string/jumbo v0, "state"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cause"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adguard/android/service/vpn/b;->a:Lcom/adguard/android/service/vpn/b$b;

    iput-object p2, p0, Lcom/adguard/android/service/vpn/b;->b:Lcom/adguard/android/service/vpn/b$a;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adguard/android/service/vpn/b$b;Lcom/adguard/android/service/vpn/b$a;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 2
    sget-object p2, Lcom/adguard/android/service/vpn/b$a;->Unknown:Lcom/adguard/android/service/vpn/b$a;

    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/service/vpn/b;-><init>(Lcom/adguard/android/service/vpn/b$b;Lcom/adguard/android/service/vpn/b$a;)V

    return-void
.end method


# virtual methods
.method public final a()Lcom/adguard/android/service/vpn/b$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/b;->b:Lcom/adguard/android/service/vpn/b$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lcom/adguard/android/service/vpn/b$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/b;->a:Lcom/adguard/android/service/vpn/b$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/b;->a:Lcom/adguard/android/service/vpn/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/android/service/vpn/b;->b:Lcom/adguard/android/service/vpn/b$a;

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v3, "[state="

    .line 11
    .line 12
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v0, " cause="

    .line 19
    .line 20
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v0, "]"

    .line 27
    .line 28
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method
