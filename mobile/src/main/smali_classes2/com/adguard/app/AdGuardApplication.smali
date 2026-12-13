.class public final Lcom/adguard/app/AdGuardApplication;
.super Lcom/adguard/android/AdguardApplication;
.source "AdGuardApplication.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adguard/app/AdGuardApplication;",
        "Lcom/adguard/android/AdguardApplication;",
        "<init>",
        "()V",
        "Lb3/c;",
        "respawnConfigurator",
        "Lb3/c;",
        "getRespawnConfigurator",
        "()Lb3/c;",
        "app_productionProdBackendMobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field private final respawnConfigurator:Lb3/c;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/AdguardApplication;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lb3/c;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/android/AdguardApplication;->getThreading()Lm3/N;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, p0, v1}, Lb3/c;-><init>(Landroid/content/Context;Lm3/N;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/adguard/app/AdGuardApplication;->respawnConfigurator:Lb3/c;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic getRespawnConfigurator()LW3/e;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/app/AdGuardApplication;->getRespawnConfigurator()Lb3/c;

    move-result-object v0

    return-object v0
.end method

.method public getRespawnConfigurator()Lb3/c;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/app/AdGuardApplication;->respawnConfigurator:Lb3/c;

    return-object v0
.end method
