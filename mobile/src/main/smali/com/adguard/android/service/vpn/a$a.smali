.class public final Lcom/adguard/android/service/vpn/a$a;
.super Ljava/lang/Object;
.source "NativeStackRun.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/service/vpn/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adguard/android/service/vpn/a$a;",
        "",
        "<init>",
        "()V",
        "Lm3/L;",
        "serial",
        "Lkotlin/Function0;",
        "Le7/E;",
        "block",
        "Lcom/adguard/android/service/vpn/a;",
        "a",
        "(Lm3/L;Lt7/a;)Lcom/adguard/android/service/vpn/a;",
        "LC3/n;",
        "LOG",
        "LC3/n;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/adguard/android/service/vpn/a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lm3/L;Lt7/a;)Lcom/adguard/android/service/vpn/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm3/L;",
            "Lt7/a<",
            "Le7/E;",
            ">;)",
            "Lcom/adguard/android/service/vpn/a;"
        }
    .end annotation

    .line 1
    const-string v0, "serial"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/adguard/android/service/vpn/a;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, p1, v1}, Lcom/adguard/android/service/vpn/a;-><init>(Lm3/L;Lkotlin/jvm/internal/h;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, p2}, Lcom/adguard/android/service/vpn/a;->b(Lcom/adguard/android/service/vpn/a;Lt7/a;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method
