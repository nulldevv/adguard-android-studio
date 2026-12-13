.class public final Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b;
.super LN4/A;
.source "RoutingModeFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/A<",
        "Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000c\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b;",
        "LN4/A;",
        "Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;",
        "",
        "enabled",
        "",
        "value",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;ZI)V",
        "g",
        "Z",
        "i",
        "()Z",
        "h",
        "I",
        "j",
        "()I",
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

.field public final h:I

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;ZI)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZI)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b;->i:Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;

    .line 2
    .line 3
    sget v1, Le/g;->R3:I

    .line 4
    .line 5
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b$a;

    .line 6
    .line 7
    invoke-direct {v2, p3, p2, p1}, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b$a;-><init>(IZLcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;)V

    .line 8
    .line 9
    .line 10
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b$b;

    .line 11
    .line 12
    invoke-direct {v4, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b$b;-><init>(ZI)V

    .line 13
    .line 14
    .line 15
    const/16 v7, 0x34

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
    move-object v0, p0

    .line 22
    invoke-direct/range {v0 .. v8}, LN4/A;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 23
    .line 24
    .line 25
    iput-boolean p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b;->g:Z

    .line 26
    .line 27
    iput p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b;->h:I

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b;->g:Z

    .line 2
    .line 3
    return v0
.end method

.method public final j()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b;->h:I

    .line 2
    .line 3
    return v0
.end method
