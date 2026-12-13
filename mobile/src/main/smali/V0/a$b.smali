.class public final LV0/a$b;
.super Lkotlin/jvm/internal/r;
.source "DnsProxyCreator.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV0/a;->c(Landroid/content/Context;IILy/c$e;LI0/c;ZLG/n;Lc1/n;Lcom/adguard/android/storage/RoutingMode;)Lcom/adguard/dnslibs/proxy/DnsProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LU3/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LU3/e;",
        "Le7/E;",
        "a",
        "(LU3/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Z


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LV0/a$b;->e:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, LV0/a$b;->i:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, LV0/a$b;->j:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, LV0/a$b;->k:Ljava/util/List;

    .line 8
    .line 9
    iput-boolean p5, p0, LV0/a$b;->l:Z

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LU3/e;)V
    .locals 2

    .line 1
    const-string v0, "$this$tablePrinter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "DNSProxy configuration"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LU3/d;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LV0/a$b$a;

    .line 12
    .line 13
    iget-object v1, p0, LV0/a$b;->e:Ljava/util/List;

    .line 14
    .line 15
    invoke-direct {v0, v1}, LV0/a$b$a;-><init>(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, LV0/a$b$b;

    .line 22
    .line 23
    iget-object v1, p0, LV0/a$b;->i:Ljava/util/List;

    .line 24
    .line 25
    invoke-direct {v0, v1}, LV0/a$b$b;-><init>(Ljava/util/List;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 29
    .line 30
    .line 31
    new-instance v0, LV0/a$b$c;

    .line 32
    .line 33
    iget-object v1, p0, LV0/a$b;->j:Ljava/util/List;

    .line 34
    .line 35
    invoke-direct {v0, v1}, LV0/a$b$c;-><init>(Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, LV0/a$b$d;

    .line 42
    .line 43
    iget-object v1, p0, LV0/a$b;->k:Ljava/util/List;

    .line 44
    .line 45
    invoke-direct {v0, v1}, LV0/a$b$d;-><init>(Ljava/util/List;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 49
    .line 50
    .line 51
    new-instance v0, LV0/a$b$e;

    .line 52
    .line 53
    iget-boolean v1, p0, LV0/a$b;->l:Z

    .line 54
    .line 55
    invoke-direct {v0, v1}, LV0/a$b$e;-><init>(Z)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LU3/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LV0/a$b;->a(LU3/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
