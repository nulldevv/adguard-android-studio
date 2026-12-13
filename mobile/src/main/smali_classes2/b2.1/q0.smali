.class public final Lb2/q0;
.super LN4/v;
.source "RelatedToImportExportSettingsExtensions.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lb2/q0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lb2/q0;",
        "LN4/v;",
        "LO2/n;",
        "type",
        "<init>",
        "(LO2/n;)V",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>(LO2/n;)V
    .locals 9

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v2, Lb2/q0$a;

    .line 7
    .line 8
    invoke-direct {v2, p1}, Lb2/q0$a;-><init>(LO2/n;)V

    .line 9
    .line 10
    .line 11
    sget-object v4, Lb2/q0$b;->e:Lb2/q0$b;

    .line 12
    .line 13
    sget-object v5, Lb2/q0$c;->e:Lb2/q0$c;

    .line 14
    .line 15
    const/16 v7, 0x12

    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    move-object v1, p0

    .line 21
    invoke-direct/range {v1 .. v8}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
