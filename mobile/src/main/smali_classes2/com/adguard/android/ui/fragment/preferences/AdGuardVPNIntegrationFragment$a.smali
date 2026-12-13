.class public final Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a;
.super LN4/x;
.source "AdGuardVPNIntegrationFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/x<",
        "Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a;",
        "LN4/x;",
        "Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;",
        "LI2/e$b;",
        "configuration",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;LI2/e$b;)V",
        "g",
        "LI2/e$b;",
        "getConfiguration",
        "()LI2/e$b;",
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
.field public final g:LI2/e$b;

.field public final synthetic h:Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;LI2/e$b;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/e$b;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a;->h:Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;

    .line 7
    .line 8
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a;

    .line 9
    .line 10
    invoke-direct {v2, p2, p1}, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$a;-><init>(LI2/e$b;Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)V

    .line 11
    .line 12
    .line 13
    sget-object v4, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$b;->e:Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a$b;

    .line 14
    .line 15
    const/16 v7, 0x1a

    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    move-object v1, p0

    .line 22
    invoke-direct/range {v1 .. v8}, LN4/x;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 23
    .line 24
    .line 25
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a;->g:LI2/e$b;

    .line 26
    .line 27
    return-void
.end method
