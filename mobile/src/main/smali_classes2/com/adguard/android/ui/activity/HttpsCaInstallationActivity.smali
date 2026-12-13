.class public final Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "HttpsCaInstallationActivity.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0003\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00062\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u0016\u001a\u0004\u0008\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008 \u0010\u0016\u001a\u0004\u0008!\u0010\"R\u0016\u0010\'\u001a\u00020$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008%\u0010&\u00a8\u0006*"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;",
        "Landroidx/appcompat/app/AppCompatActivity;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Le7/E;",
        "onCreate",
        "(Landroid/os/Bundle;)V",
        "",
        "requestCode",
        "resultCode",
        "Landroid/content/Intent;",
        "data",
        "onActivityResult",
        "(IILandroid/content/Intent;)V",
        "",
        "throwable",
        "t",
        "(Ljava/lang/Throwable;)V",
        "LJ/i;",
        "e",
        "Le7/g;",
        "r",
        "()LJ/i;",
        "httpsFilteringManager",
        "LG0/c;",
        "i",
        "s",
        "()LG0/c;",
        "notificationManager",
        "Lm3/e;",
        "j",
        "q",
        "()Lm3/e;",
        "bus",
        "LJ/q;",
        "k",
        "LJ/q;",
        "securityCaType",
        "l",
        "a",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final l:Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity$a;

.field public static final m:LC3/a;


# instance fields
.field public final e:Le7/g;

.field public final i:Le7/g;

.field public final j:Le7/g;

.field public k:LJ/q;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->l:Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity$a;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;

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
    sput-object v0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->m:LC3/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity$b;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity$b;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->e:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity$c;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity$c;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->i:Le7/g;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity$d;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity$d;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->j:Le7/g;

    .line 39
    .line 40
    sget-object v0, LJ/q;->Personal:LJ/q;

    .line 41
    .line 42
    iput-object v0, p0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->k:LJ/q;

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/FragmentActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/16 p3, 0x7b

    .line 5
    .line 6
    if-ne p1, p3, :cond_0

    .line 7
    .line 8
    const/4 p1, -0x1

    .line 9
    if-ne p2, p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->q()Lm3/e;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    sget-object p3, LJ/d;->a:LJ/d;

    .line 16
    .line 17
    const-class v0, LJ/d;

    .line 18
    .line 19
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {p2, v0, p3}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->r()LJ/i;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const/4 p3, 0x1

    .line 31
    invoke-interface {p2, p3}, LJ/i;->R7(Z)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setResult(I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const-string v0, "cert_type"

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_2

    .line 15
    .line 16
    instance-of v0, p1, LJ/q;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    check-cast p1, LJ/q;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    if-nez p1, :cond_1

    .line 25
    .line 26
    sget-object p1, LJ/q;->Personal:LJ/q;

    .line 27
    .line 28
    :cond_1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->k:LJ/q;

    .line 29
    .line 30
    :cond_2
    :try_start_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->r()LJ/i;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object v0, p0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->k:LJ/q;

    .line 35
    .line 36
    invoke-interface {p1, v0}, LJ/i;->V7(LJ/q;)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-nez p1, :cond_3

    .line 41
    .line 42
    new-instance p1, Ljava/lang/Throwable;

    .line 43
    .line 44
    const-string v0, "Intent must not be null"

    .line 45
    .line 46
    invoke-direct {p1, v0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->t(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const/16 v0, 0x7b

    .line 56
    .line 57
    invoke-virtual {p0, p1, v0}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :goto_1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->t(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    :goto_2
    return-void
.end method

.method public final q()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->j:Le7/g;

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

.method public final r()LJ/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->e:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LJ/i;

    .line 8
    .line 9
    return-object v0
.end method

.method public final s()LG0/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->i:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG0/c;

    .line 8
    .line 9
    return-object v0
.end method

.method public final t(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->m:LC3/a;

    .line 2
    .line 3
    const-string v1, "Failed to install HTTPS CA"

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, LC3/a;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;->s()LG0/c;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    sget v0, Le/l;->Td:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-static {p1, v0, v3, v1, v2}, LG0/c;->P(LG0/c;IZILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 21
    .line 22
    .line 23
    return-void
.end method
