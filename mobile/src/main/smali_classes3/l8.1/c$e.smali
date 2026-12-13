.class public final Ll8/c$e;
.super Lkotlin/jvm/internal/r;
.source "DescriptorRenderer.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll8/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ll8/f;",
        "Le7/E;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:Ll8/c$e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ll8/c$e;

    .line 2
    .line 3
    invoke-direct {v0}, Ll8/c$e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ll8/c$e;->e:Ll8/c$e;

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
.method public final a(Ll8/f;)V
    .locals 1

    .line 1
    const-string v0, "$this$withOptions"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-interface {p1, v0}, Ll8/f;->h(Z)V

    .line 8
    .line 9
    .line 10
    sget-object v0, Ll8/b$a;->a:Ll8/b$a;

    .line 11
    .line 12
    invoke-interface {p1, v0}, Ll8/f;->l(Ll8/b;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, Ll8/e;->ALL:Ljava/util/Set;

    .line 16
    .line 17
    invoke-interface {p1, v0}, Ll8/f;->d(Ljava/util/Set;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ll8/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ll8/c$e;->a(Ll8/f;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
