.class public final Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;
.super LN4/S;
.source "TrackingProtectionHttpRequestSplitFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001BI\u0012\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u0003\u0012\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u0017\u0010\r\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;",
        "",
        "title",
        "summary",
        "mainSwitchTitle",
        "",
        "switchState",
        "Lkotlin/Function1;",
        "Le7/E;",
        "onCheckChanged",
        "LX4/a;",
        "colorStrategy",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;IIIZLkotlin/jvm/functions/Function1;LX4/a;)V",
        "g",
        "Z",
        "j",
        "()Z",
        "h",
        "LX4/a;",
        "i",
        "()LX4/a;",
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

.field public final h:LX4/a;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;IIIZLkotlin/jvm/functions/Function1;LX4/a;)V
    .locals 14
    .param p1    # Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIIZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;",
            "LX4/a;",
            ")V"
        }
    .end annotation

    .line 1
    move-object v9, p0

    .line 2
    move/from16 v10, p5

    .line 3
    .line 4
    move-object/from16 v11, p7

    .line 5
    .line 6
    const-string v0, "onCheckChanged"

    .line 7
    .line 8
    move-object/from16 v5, p6

    .line 9
    .line 10
    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "colorStrategy"

    .line 14
    .line 15
    invoke-static {v11, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    move-object v7, p1

    .line 19
    iput-object v7, v9, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;->i:Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;

    .line 20
    .line 21
    sget v8, Le/g;->J4:I

    .line 22
    .line 23
    new-instance v12, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a$a;

    .line 24
    .line 25
    move-object v0, v12

    .line 26
    move/from16 v1, p2

    .line 27
    .line 28
    move/from16 v2, p3

    .line 29
    .line 30
    move/from16 v3, p4

    .line 31
    .line 32
    move/from16 v4, p5

    .line 33
    .line 34
    move-object/from16 v6, p7

    .line 35
    .line 36
    invoke-direct/range {v0 .. v7}, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a$a;-><init>(IIIZLkotlin/jvm/functions/Function1;LX4/a;Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;)V

    .line 37
    .line 38
    .line 39
    sget-object v4, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a$b;->e:Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a$b;

    .line 40
    .line 41
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a$c;

    .line 42
    .line 43
    invoke-direct {v5, v10, v11}, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a$c;-><init>(ZLX4/a;)V

    .line 44
    .line 45
    .line 46
    const/16 v7, 0x24

    .line 47
    .line 48
    const/4 v13, 0x0

    .line 49
    const/4 v3, 0x0

    .line 50
    const/4 v6, 0x0

    .line 51
    move-object v0, p0

    .line 52
    move v1, v8

    .line 53
    move-object v2, v12

    .line 54
    move-object v8, v13

    .line 55
    invoke-direct/range {v0 .. v8}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 56
    .line 57
    .line 58
    iput-boolean v10, v9, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;->g:Z

    .line 59
    .line 60
    iput-object v11, v9, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;->h:LX4/a;

    .line 61
    .line 62
    return-void
.end method


# virtual methods
.method public final i()LX4/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;->h:LX4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;->g:Z

    .line 2
    .line 3
    return v0
.end method
