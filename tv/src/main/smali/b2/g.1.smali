.class public final Lb2/g;
.super Landroidx/lifecycle/ViewModel;
.source "TvDialogAdGuardVpnQrViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/g$a;,
        Lb2/g$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u00122\u00020\u0001:\u0002\u000b\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000cR\u001d\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u000f\u001a\u0004\u0008\u000b\u0010\u0010\u00a8\u0006\u0013"
    }
    d2 = {
        "Lb2/g;",
        "Landroidx/lifecycle/ViewModel;",
        "Ls1/h;",
        "links",
        "<init>",
        "(Ls1/h;)V",
        "",
        "downloadUrl",
        "Lm6/E;",
        "b",
        "(Ljava/lang/String;)V",
        "a",
        "Ls1/h;",
        "Lc4/h;",
        "Lb2/g$b;",
        "Lc4/h;",
        "()Lc4/h;",
        "uiEffectLiveData",
        "c",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final c:Lb2/g$a;


# instance fields
.field public final a:Ls1/h;

.field public final b:Lc4/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc4/h<",
            "Lb2/g$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb2/g$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lb2/g$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lb2/g;->c:Lb2/g$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ls1/h;)V
    .locals 1

    .line 1
    const-string v0, "links"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lb2/g;->a:Ls1/h;

    .line 10
    .line 11
    new-instance p1, Lc4/h;

    .line 12
    .line 13
    invoke-direct {p1}, Lc4/h;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lb2/g;->b:Lc4/h;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()Lc4/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc4/h<",
            "Lb2/g$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb2/g;->b:Lc4/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b(Ljava/lang/String;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lb2/g;->a:Ls1/h;

    .line 4
    .line 5
    const-string/jumbo v0, "tv_dialog_adguard_vpn_qr_view_model"

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Ls1/h;->w(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :cond_0
    iget-object v0, p0, Lb2/g;->b:Lc4/h;

    .line 13
    .line 14
    new-instance v1, Lb2/g$b$a;

    .line 15
    .line 16
    invoke-direct {v1, p1}, Lb2/g$b$a;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
