.class public final Lv3/c;
.super Landroidx/lifecycle/ViewModel;
.source "VpnPrepareViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv3/c$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0003R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0008R\u0011\u0010\u000c\u001a\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0007\u0010\u000b\u00a8\u0006\r"
    }
    d2 = {
        "Lv3/c;",
        "Landroidx/lifecycle/ViewModel;",
        "<init>",
        "()V",
        "Lm6/E;",
        "b",
        "Lv3/c$a;",
        "a",
        "Lv3/c$a;",
        "dialogState",
        "",
        "()Z",
        "isDialogShown",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public a:Lv3/c$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/c$a;->NotShown:Lv3/c$a;

    .line 5
    .line 6
    iput-object v0, p0, Lv3/c;->a:Lv3/c$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lv3/c;->a:Lv3/c$a;

    .line 2
    .line 3
    sget-object v1, Lv3/c$a;->Shown:Lv3/c$a;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public final b()V
    .locals 1

    .line 1
    sget-object v0, Lv3/c$a;->Shown:Lv3/c$a;

    .line 2
    .line 3
    iput-object v0, p0, Lv3/c;->a:Lv3/c$a;

    .line 4
    .line 5
    return-void
.end method
