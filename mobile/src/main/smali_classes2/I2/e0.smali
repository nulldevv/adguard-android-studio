.class public final LI2/e0;
.super Landroidx/lifecycle/ViewModel;
.source "XiaomiBackgroundPermissionViewModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007R$\u0010\r\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u00088F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\n\u0010\u000b\"\u0004\u0008\u0006\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "LI2/e0;",
        "Landroidx/lifecycle/ViewModel;",
        "Lj1/c;",
        "uiSettingsManager",
        "<init>",
        "(Lj1/c;)V",
        "a",
        "Lj1/c;",
        "",
        "value",
        "getBackgroundActivityCardShouldBeShown",
        "()Z",
        "(Z)V",
        "backgroundActivityCardShouldBeShown",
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
.field public final a:Lj1/c;


# direct methods
.method public constructor <init>(Lj1/c;)V
    .locals 1

    .line 1
    const-string v0, "uiSettingsManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LI2/e0;->a:Lj1/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LI2/e0;->a:Lj1/c;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lj1/c;->K6(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
