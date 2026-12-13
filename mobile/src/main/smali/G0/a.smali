.class public abstract enum LG0/a;
.super Ljava/lang/Enum;
.source "ChannelInfo.kt"

# interfaces
.implements LS4/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG0/a$a;,
        LG0/a$b;,
        LG0/a$c;,
        LG0/a$d;,
        LG0/a$e;,
        LG0/a$f;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LG0/a;",
        ">;",
        "LS4/c;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0015\u0008\u0002\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "LG0/a;",
        "",
        "LS4/c;",
        "LS4/d;",
        "group",
        "<init>",
        "(Ljava/lang/String;ILS4/d;)V",
        "LS4/d;",
        "getGroup",
        "()LS4/d;",
        "Protection",
        "ApplicationUpdate",
        "Firewall",
        "AppConflict",
        "Media",
        "License",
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
.field private static final synthetic $ENTRIES:Lm7/a;

.field private static final synthetic $VALUES:[LG0/a;

.field public static final enum AppConflict:LG0/a;

.field public static final enum ApplicationUpdate:LG0/a;

.field public static final enum Firewall:LG0/a;

.field public static final enum License:LG0/a;

.field public static final enum Media:LG0/a;

.field public static final enum Protection:LG0/a;


# instance fields
.field private final group:LS4/d;


# direct methods
.method private static final synthetic $values()[LG0/a;
    .locals 6

    .line 1
    sget-object v0, LG0/a;->Protection:LG0/a;

    .line 2
    .line 3
    sget-object v1, LG0/a;->ApplicationUpdate:LG0/a;

    .line 4
    .line 5
    sget-object v2, LG0/a;->Firewall:LG0/a;

    .line 6
    .line 7
    sget-object v3, LG0/a;->AppConflict:LG0/a;

    .line 8
    .line 9
    sget-object v4, LG0/a;->Media:LG0/a;

    .line 10
    .line 11
    sget-object v5, LG0/a;->License:LG0/a;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [LG0/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LG0/a$f;

    .line 2
    .line 3
    const-string v1, "Protection"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LG0/a$f;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LG0/a;->Protection:LG0/a;

    .line 10
    .line 11
    new-instance v0, LG0/a$b;

    .line 12
    .line 13
    const-string v1, "ApplicationUpdate"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, LG0/a$b;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LG0/a;->ApplicationUpdate:LG0/a;

    .line 20
    .line 21
    new-instance v0, LG0/a$c;

    .line 22
    .line 23
    const-string v1, "Firewall"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, LG0/a$c;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LG0/a;->Firewall:LG0/a;

    .line 30
    .line 31
    new-instance v0, LG0/a$a;

    .line 32
    .line 33
    const-string v1, "AppConflict"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, LG0/a$a;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LG0/a;->AppConflict:LG0/a;

    .line 40
    .line 41
    new-instance v0, LG0/a$e;

    .line 42
    .line 43
    const-string v1, "Media"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, LG0/a$e;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, LG0/a;->Media:LG0/a;

    .line 50
    .line 51
    new-instance v0, LG0/a$d;

    .line 52
    .line 53
    const-string v1, "License"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, LG0/a$d;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LG0/a;->License:LG0/a;

    .line 60
    .line 61
    invoke-static {}, LG0/a;->$values()[LG0/a;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, LG0/a;->$VALUES:[LG0/a;

    .line 66
    .line 67
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, LG0/a;->$ENTRIES:Lm7/a;

    .line 72
    .line 73
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILS4/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS4/d;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LG0/a;->group:LS4/d;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ILS4/d;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p4, p4, 0x1

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 3
    :cond_0
    invoke-direct {p0, p1, p2, p3}, LG0/a;-><init>(Ljava/lang/String;ILS4/d;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ILS4/d;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LG0/a;-><init>(Ljava/lang/String;ILS4/d;)V

    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "LG0/a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LG0/a;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LG0/a;
    .locals 1

    .line 1
    const-class v0, LG0/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LG0/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LG0/a;
    .locals 1

    .line 1
    sget-object v0, LG0/a;->$VALUES:[LG0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LG0/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public abstract synthetic getDescriptionId()I
.end method

.method public getGroup()LS4/d;
    .locals 1

    .line 1
    iget-object v0, p0, LG0/a;->group:LS4/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract synthetic getId()Ljava/lang/String;
.end method

.method public abstract synthetic getImportance()I
.end method

.method public abstract synthetic getNameId()I
.end method

.method public getShowBadge()Z
    .locals 1

    .line 1
    invoke-static {p0}, LS4/c$a;->a(LS4/c;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method
