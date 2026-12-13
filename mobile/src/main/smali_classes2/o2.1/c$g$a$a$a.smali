.class public final Lo2/c$g$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "AdvancedSettingsCatalog.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/c$g$a$a;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/android/storage/LogLevel;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lcom/adguard/android/storage/LogLevel;",
        "logLevel",
        "Le7/E;",
        "a",
        "(Lcom/adguard/android/storage/LogLevel;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/z0;

.field public final synthetic i:Lo2/c;


# direct methods
.method public constructor <init>(Lo2/z0;Lo2/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/c$g$a$a$a;->e:Lo2/z0;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/c$g$a$a$a;->i:Lo2/c;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lcom/adguard/android/storage/LogLevel;)V
    .locals 2

    .line 1
    const-string v0, "logLevel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lo2/c$g$a$a$a$a;

    .line 7
    .line 8
    iget-object v1, p0, Lo2/c$g$a$a$a;->i:Lo2/c;

    .line 9
    .line 10
    invoke-direct {v0, v1, p1}, Lo2/c$g$a$a$a$a;-><init>(Lo2/c;Lcom/adguard/android/storage/LogLevel;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lo2/c0;->d(Lt7/a;)Lo2/N0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, Lo2/A0$d;

    .line 18
    .line 19
    sget-object v1, Lo2/K0;->AdvancedLoggingLevel:Lo2/K0;

    .line 20
    .line 21
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lo2/c$g$a$a$a;->e:Lo2/z0;

    .line 25
    .line 26
    invoke-static {p1, v0, v1}, Lo2/c0;->a(Lo2/N0;Lo2/A0;Lo2/z0;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/android/storage/LogLevel;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo2/c$g$a$a$a;->a(Lcom/adguard/android/storage/LogLevel;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
