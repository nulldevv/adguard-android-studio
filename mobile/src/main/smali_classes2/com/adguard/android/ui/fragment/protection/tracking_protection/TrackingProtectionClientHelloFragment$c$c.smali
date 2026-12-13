.class public final Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c$c;
.super Lkotlin/jvm/internal/r;
.source "TrackingProtectionClientHelloFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;-><init>(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;ZLX4/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;",
        "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;",
        "it",
        "",
        "a",
        "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;)Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Z

.field public final synthetic i:LX4/a;


# direct methods
.method public constructor <init>(ZLX4/a;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c$c;->e:Z

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c$c;->i:LX4/a;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;)Ljava/lang/Boolean;
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c$c;->e:Z

    .line 7
    .line 8
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;->j(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c$c;->i:LX4/a;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;->i(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;)LX4/a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-ne v0, p1, :cond_0

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c$c;->a(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
