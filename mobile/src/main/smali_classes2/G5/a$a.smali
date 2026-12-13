.class public final LG5/a$a;
.super Ljava/lang/Object;
.source "CommonDomainValidator.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG5/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static a(LG5/a;LG5/c;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "$receiver"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "^(?:\\*\\.|[\\p{L}\\p{N}](?:[\\p{L}\\p{N}-]{0,61}[\\p{L}\\p{N}])?\\.)*(?:xn--[\\p{L}\\p{N}-]{0,58}[\\p{L}\\p{N}]|[\\p{L}]{2,})$"

    .line 7
    .line 8
    return-object p0
.end method
