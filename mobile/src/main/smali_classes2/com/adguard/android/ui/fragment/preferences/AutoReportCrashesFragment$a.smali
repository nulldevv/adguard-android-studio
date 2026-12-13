.class public final Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment$a;
.super Lkotlin/jvm/internal/r;
.source "AutoReportCrashesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Boolean;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "Le7/E;",
        "a",
        "(Z)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;

.field public final synthetic i:Landroid/widget/ImageView;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment$a;->e:Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment$a;->i:Landroid/widget/ImageView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment$a;->j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment$a;->e:Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;->B(Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;)La1/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, La1/a;->h7(Z)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment$a;->e:Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment$a;->i:Landroid/widget/ImageView;

    .line 13
    .line 14
    const-string v2, "$iconImageView"

    .line 15
    .line 16
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;->D(Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;Landroid/widget/ImageView;Z)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment$a;->e:Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment$a;->j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 25
    .line 26
    const-string v2, "$mainSwitch"

    .line 27
    .line 28
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;->C(Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Z)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AutoReportCrashesFragment$a;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
