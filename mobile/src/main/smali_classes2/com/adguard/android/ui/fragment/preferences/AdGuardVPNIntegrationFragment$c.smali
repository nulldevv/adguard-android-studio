.class public final Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$c;
.super LN4/S;
.source "AdGuardVPNIntegrationFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$c;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;",
        "",
        "enableIcon",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;Z)V",
        "g",
        "Z",
        "getEnableIcon",
        "()Z",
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
.field public final g:Z

.field public final synthetic h:Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;Z)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$c;->h:Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;

    .line 2
    .line 3
    sget v1, Le/g;->x2:I

    .line 4
    .line 5
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$c$a;

    .line 6
    .line 7
    invoke-direct {v2, p2, p1}, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$c$a;-><init>(ZLcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;)V

    .line 8
    .line 9
    .line 10
    sget-object v4, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$c$b;->e:Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$c$b;

    .line 11
    .line 12
    const/16 v7, 0x34

    .line 13
    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    move-object v0, p0

    .line 19
    invoke-direct/range {v0 .. v8}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 20
    .line 21
    .line 22
    iput-boolean p2, p0, Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$c;->g:Z

    .line 23
    .line 24
    return-void
.end method
