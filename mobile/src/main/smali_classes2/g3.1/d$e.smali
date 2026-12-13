.class public final Lg3/d$e;
.super Landroidx/activity/OnBackPressedCallback;
.source "BaseYoutubeActivity.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg3/d;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "g3/d$e",
        "Landroidx/activity/OnBackPressedCallback;",
        "Le7/E;",
        "handleOnBackPressed",
        "()V",
        "adguard_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic a:Lg3/d;


# direct methods
.method public constructor <init>(Lg3/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg3/d$e;->a:Lg3/d;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Landroidx/activity/OnBackPressedCallback;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public handleOnBackPressed()V
    .locals 1

    .line 1
    iget-object v0, p0, Lg3/d$e;->a:Lg3/d;

    .line 2
    .line 3
    invoke-static {v0}, Lg3/d;->D(Lg3/d;)Lu6/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Lu6/e;->d()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
