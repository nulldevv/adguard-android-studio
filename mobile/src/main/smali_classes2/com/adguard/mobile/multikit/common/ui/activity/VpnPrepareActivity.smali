.class public final Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;
.super Landroidx/activity/ComponentActivity;
.source "VpnPrepareActivity.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$a;,
        Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$b;,
        Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u0000 \u001b2\u00020\u0001:\u0003\u001c\u001d\u001eB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J\u0017\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u000c\u001a\u0004\u0008\u0012\u0010\u0013R\"\u0010\u001a\u001a\u0010\u0012\u000c\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;",
        "Landroidx/activity/ComponentActivity;",
        "<init>",
        "()V",
        "Le7/E;",
        "onStart",
        "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;",
        "result",
        "p",
        "(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;)V",
        "Ls4/c;",
        "e",
        "Le7/g;",
        "r",
        "()Ls4/c;",
        "vm",
        "Lm3/e;",
        "i",
        "q",
        "()Lm3/e;",
        "bus",
        "Landroidx/activity/result/ActivityResultLauncher;",
        "Landroid/content/Intent;",
        "kotlin.jvm.PlatformType",
        "j",
        "Landroidx/activity/result/ActivityResultLauncher;",
        "activityLauncher",
        "k",
        "a",
        "b",
        "c",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final k:Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$a;

.field public static final l:LC3/a;


# instance fields
.field public final e:Le7/g;

.field public final i:Le7/g;

.field public final j:Landroidx/activity/result/ActivityResultLauncher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/ActivityResultLauncher<",
            "Landroid/content/Intent;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->k:Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$a;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->l:LC3/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, Landroidx/activity/ComponentActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lv3/c;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lv3/c;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Landroidx/lifecycle/ViewModelLazy;

    .line 11
    .line 12
    const-class v3, Ls4/c;

    .line 13
    .line 14
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    new-instance v4, Lv3/a;

    .line 19
    .line 20
    invoke-direct {v4, p0}, Lv3/a;-><init>(Landroidx/activity/ComponentActivity;)V

    .line 21
    .line 22
    .line 23
    new-instance v5, Lv3/b;

    .line 24
    .line 25
    invoke-direct {v5, v1, p0}, Lv3/b;-><init>(Lt7/a;Landroidx/activity/ComponentActivity;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {v2, v3, v4, v0, v5}, Landroidx/lifecycle/ViewModelLazy;-><init>(Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)V

    .line 29
    .line 30
    .line 31
    iput-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->e:Le7/g;

    .line 32
    .line 33
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 34
    .line 35
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$d;

    .line 36
    .line 37
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$d;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->i:Le7/g;

    .line 45
    .line 46
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$b;

    .line 47
    .line 48
    invoke-direct {v0}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$b;-><init>()V

    .line 49
    .line 50
    .line 51
    new-instance v1, Ls4/b;

    .line 52
    .line 53
    invoke-direct {v1, p0}, Ls4/b;-><init>(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v0, v1}, Landroidx/activity/ComponentActivity;->registerForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const-string v1, "registerForActivityResult(...)"

    .line 61
    .line 62
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->j:Landroidx/activity/result/ActivityResultLauncher;

    .line 66
    .line 67
    return-void
.end method

.method public static synthetic m(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->o(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic n()LC3/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->l:LC3/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final o(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;

    .line 7
    .line 8
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;-><init>(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->p(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private final q()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->i:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/e;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public onStart()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->r()Ls4/c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ls4/c;->a()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    :try_start_0
    invoke-static {p0}, Landroid/net/VpnService;->prepare(Landroid/content/Context;)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;

    .line 22
    .line 23
    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$b;->a:Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$b;

    .line 24
    .line 25
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;-><init>(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->p(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :catch_0
    move-exception v0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->l:LC3/a;

    .line 35
    .line 36
    const-string v2, "Showing the VPN preparation dialog"

    .line 37
    .line 38
    invoke-virtual {v1, v2}, LC3/a;->info(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->j:Landroidx/activity/result/ActivityResultLauncher;

    .line 42
    .line 43
    invoke-virtual {v1, v0}, Landroidx/activity/result/ActivityResultLauncher;->launch(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->r()Ls4/c;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Ls4/c;->b()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :goto_0
    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->l:LC3/a;

    .line 55
    .line 56
    const-string v2, "Error while preparing the VpnService"

    .line 57
    .line 58
    invoke-virtual {v1, v2, v0}, LC3/a;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    new-instance v1, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;

    .line 62
    .line 63
    new-instance v2, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$a;

    .line 64
    .line 65
    invoke-direct {v2, v0}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$a;-><init>(Ljava/lang/Exception;)V

    .line 66
    .line 67
    .line 68
    invoke-direct {v1, v2}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;-><init>(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v1}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->p(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;)V

    .line 72
    .line 73
    .line 74
    :goto_1
    return-void
.end method

.method public final p(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->q()Lm3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;

    .line 6
    .line 7
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v0, v1, p1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/app/Activity;->isTaskRoot()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/app/Activity;->finishAndRemoveTask()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method public final r()Ls4/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;->e:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ls4/c;

    .line 8
    .line 9
    return-object v0
.end method
