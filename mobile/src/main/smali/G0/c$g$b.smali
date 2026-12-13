.class public final LG0/c$g$b;
.super Lkotlin/jvm/internal/r;
.source "NotificationManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG0/c$g;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:I

.field public final synthetic i:Z

.field public final synthetic j:Landroid/content/Context;


# direct methods
.method public constructor <init>(IZLandroid/content/Context;)V
    .locals 0

    .line 1
    iput p1, p0, LG0/c$g$b;->e:I

    .line 2
    .line 3
    iput-boolean p2, p0, LG0/c$g$b;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, LG0/c$g$b;->j:Landroid/content/Context;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG0/c$g$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    invoke-static {}, LG0/c;->C()LC3/a;

    move-result-object v0

    iget v1, p0, LG0/c$g$b;->e:I

    iget-boolean v2, p0, LG0/c$g$b;->i:Z

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Request \'show a toast\' received, the string ID: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", long length: "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 3
    iget v0, p0, LG0/c$g$b;->e:I

    if-eqz v0, :cond_0

    .line 4
    iget-object v1, p0, LG0/c$g$b;->j:Landroid/content/Context;

    iget-boolean v2, p0, LG0/c$g$b;->i:Z

    invoke-static {v1, v0, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {}, LG0/c;->C()LC3/a;

    move-result-object v0

    const-string v1, "Can\'t show a toast, the string ID equals to unknown"

    invoke-virtual {v0, v1}, LC3/a;->warn(Ljava/lang/String;)V

    :goto_0
    return-void
.end method
