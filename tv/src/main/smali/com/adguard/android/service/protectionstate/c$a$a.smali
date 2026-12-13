.class public final Lcom/adguard/android/service/protectionstate/c$a$a;
.super Lkotlin/jvm/internal/r;
.source "State.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/service/protectionstate/c$a;->b(Lf3/a;)Lcom/adguard/android/service/protectionstate/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lf3/a;",
        "Lcom/adguard/android/service/protectionstate/c$e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lf3/a;",
        "o",
        "Lcom/adguard/android/service/protectionstate/c$e;",
        "a",
        "(Lf3/a;)Lcom/adguard/android/service/protectionstate/c$e;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:Lcom/adguard/android/service/protectionstate/c$a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/android/service/protectionstate/c$a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/adguard/android/service/protectionstate/c$a$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/adguard/android/service/protectionstate/c$a$a;->e:Lcom/adguard/android/service/protectionstate/c$a$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(Lf3/a;)Lcom/adguard/android/service/protectionstate/c$e;
    .locals 3

    .line 1
    const-string v0, "o"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/protection/PauseDuration;->Companion:Lcom/adguard/android/management/protection/PauseDuration$Companion;

    .line 7
    .line 8
    const-string v1, "duration"

    .line 9
    .line 10
    invoke-interface {p1, v1}, Lf3/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    const/4 v1, 0x2

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-static {v0, p1, v2, v1, v2}, Lt4/e$a;->ofOrNull$default(Lt4/e$a;ILjava/lang/String;ILjava/lang/Object;)Lt4/e;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/adguard/android/management/protection/PauseDuration;

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    new-instance v2, Lcom/adguard/android/service/protectionstate/c$e;

    .line 33
    .line 34
    invoke-direct {v2, p1}, Lcom/adguard/android/service/protectionstate/c$e;-><init>(Lcom/adguard/android/management/protection/PauseDuration;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-object v2
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lf3/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/c$a$a;->a(Lf3/a;)Lcom/adguard/android/service/protectionstate/c$e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
