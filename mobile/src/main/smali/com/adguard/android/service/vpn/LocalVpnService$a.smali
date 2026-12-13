.class public final Lcom/adguard/android/service/vpn/LocalVpnService$a;
.super Ld4/a;
.source "LocalVpnService.kt"

# interfaces
.implements LS3/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/service/vpn/LocalVpnService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ld4/a<",
        "Lcom/adguard/android/service/vpn/LocalVpnService;",
        ">;",
        "LS3/b;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\u0008\u0086\u0003\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00030\u0002B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0000X\u0081T\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u0012\u0004\u0008\u0011\u0010\u0005R\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\r\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adguard/android/service/vpn/LocalVpnService$a;",
        "LS3/b;",
        "Ld4/a;",
        "Lcom/adguard/android/service/vpn/LocalVpnService;",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Le7/E;",
        "k",
        "(Landroid/content/Context;)V",
        "",
        "BETWEEN_PROTECT_SOCKET_TRIES_WAIT_TIME",
        "J",
        "",
        "PROTECT_SOCKET_TRIES_COUNT",
        "I",
        "getPROTECT_SOCKET_TRIES_COUNT$base_mobileRelease$annotations",
        "STACK_STOP_WAIT_TIMEOUT",
        "UNKNOWN_CONNECTION_ID",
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
    .locals 1

    .line 2
    const-class v0, Lcom/adguard/android/service/vpn/LocalVpnService;

    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    invoke-direct {p0, v0}, Ld4/a;-><init>(Lkotlin/reflect/KClass;)V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/service/vpn/LocalVpnService$a;-><init>()V

    return-void
.end method

.method public static final synthetic l(Lcom/adguard/android/service/vpn/LocalVpnService$a;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ld4/a;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic m(Lcom/adguard/android/service/vpn/LocalVpnService$a;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ld4/a;->b()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LC3/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ld4/a;->d()LC3/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public k(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ld4/a;->b()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, p1, v0}, Ld4/a;->g(Landroid/content/Context;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public o(Landroid/content/Context;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, LS3/b$a;->a(LS3/b;Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
