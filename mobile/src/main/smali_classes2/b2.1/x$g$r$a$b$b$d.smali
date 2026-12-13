.class public final Lb2/x$g$r$a$b$b$d;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x$g$r$a$b$b;->invoke(Ljava/util/List;)V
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
        "checked",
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
.field public final synthetic e:LN2/b;

.field public final synthetic i:LO2/a;


# direct methods
.method public constructor <init>(LN2/b;LO2/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/x$g$r$a$b$b$d;->e:LN2/b;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$g$r$a$b$b$d;->i:LO2/a;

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
.method public final a(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lb2/x$g$r$a$b$b$d;->e:LN2/b;

    .line 2
    .line 3
    new-instance v1, LO2/i$v;

    .line 4
    .line 5
    iget-object v2, p0, Lb2/x$g$r$a$b$b$d;->i:LO2/a;

    .line 6
    .line 7
    invoke-virtual {v2}, LO2/a;->c()LL/a;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v1, v2, p1}, LO2/i$v;-><init>(LL/a;Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, LN2/b;->k0(LO2/i;)V

    .line 15
    .line 16
    .line 17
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
    invoke-virtual {p0, p1}, Lb2/x$g$r$a$b$b$d;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
