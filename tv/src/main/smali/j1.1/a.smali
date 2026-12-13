.class public final Lj1/a;
.super Ljava/lang/Object;
.source "FilterLocalizationsJson.kt"

# interfaces
.implements La3/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj1/a$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0008\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0018\u0000 \u00182\u00020\u0001:\u0001\u0014BS\u0012$\u0008\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u0002\u0012$\u0008\u0002\u0010\u0008\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R3\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R3\u0010\u0008\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0013\u001a\u0004\u0008\u0017\u0010\u0015\u00a8\u0006\u0019"
    }
    d2 = {
        "Lj1/a;",
        "La3/b;",
        "",
        "",
        "",
        "Li1/a;",
        "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;",
        "filters",
        "tags",
        "<init>",
        "(Ljava/util/Map;Ljava/util/Map;)V",
        "Lf3/b;",
        "view",
        "Lm6/E;",
        "serialize",
        "(Lf3/b;)V",
        "toString",
        "()Ljava/lang/String;",
        "e",
        "Ljava/util/Map;",
        "c",
        "()Ljava/util/Map;",
        "i",
        "d",
        "j",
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
.field public static final j:Lj1/a$c;

.field public static final k:La3/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La3/a<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Li1/a;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final l:La3/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La3/a<",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Li1/a;",
            ">;>;>;"
        }
    .end annotation
.end field


# instance fields
.field public final e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Li1/a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final i:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Li1/a;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lj1/a$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lj1/a$c;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lj1/a;->j:Lj1/a$c;

    .line 8
    .line 9
    new-instance v0, Le3/b;

    .line 10
    .line 11
    sget-object v1, Lj1/a$b;->e:Lj1/a$b;

    .line 12
    .line 13
    invoke-direct {v0, v1}, Le3/b;-><init>(LB6/a;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lj1/a;->k:La3/a;

    .line 17
    .line 18
    new-instance v0, Le3/a;

    .line 19
    .line 20
    sget-object v1, Lj1/a$a;->e:Lj1/a$a;

    .line 21
    .line 22
    invoke-direct {v0, v1}, Le3/a;-><init>(LB6/a;)V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lj1/a;->l:La3/a;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    .line 1
    invoke-direct {p0, v0, v0, v1, v0}, Lj1/a;-><init>(Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Li1/a;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Li1/a;",
            ">;>;)V"
        }
    .end annotation

    const-string v0, "filters"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "tags"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lj1/a;->e:Ljava/util/Map;

    .line 4
    iput-object p2, p0, Lj1/a;->i:Ljava/util/Map;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    .line 5
    invoke-static {}, Ln6/L;->h()Ljava/util/Map;

    move-result-object p1

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    .line 6
    invoke-static {}, Ln6/L;->h()Ljava/util/Map;

    move-result-object p2

    .line 7
    :cond_1
    invoke-direct {p0, p1, p2}, Lj1/a;-><init>(Ljava/util/Map;Ljava/util/Map;)V

    return-void
.end method

.method public static final synthetic a()La3/a;
    .locals 1

    .line 1
    sget-object v0, Lj1/a;->l:La3/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic b()La3/a;
    .locals 1

    .line 1
    sget-object v0, Lj1/a;->k:La3/a;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final c()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Li1/a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lj1/a;->e:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Li1/a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lj1/a;->i:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public serialize(Lf3/b;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lj1/a$d;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lj1/a$d;-><init>(Lj1/a;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "filters"

    .line 13
    .line 14
    invoke-interface {p1, v1, v0}, Lf3/b;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lj1/a$e;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lj1/a$e;-><init>(Lj1/a;)V

    .line 20
    .line 21
    .line 22
    const-string/jumbo v1, "tags"

    .line 23
    .line 24
    .line 25
    invoke-interface {p1, v1, v0}, Lf3/b;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lj1/a;->e:Ljava/util/Map;

    .line 2
    .line 3
    iget-object v1, p0, Lj1/a;->i:Ljava/util/Map;

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v3, "FilterLocalizationsJson(filters="

    .line 11
    .line 12
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v0, ", tags="

    .line 19
    .line 20
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v0, ")"

    .line 27
    .line 28
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method
