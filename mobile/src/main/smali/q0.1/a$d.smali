.class public final Lq0/a$d;
.super Ljava/lang/Object;
.source "LogDataManager.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u0017\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\n\u0010\u0008J\u0017\u0010\u000c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000c\u0010\rJ!\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R#\u0010\u0018\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u0014\u0010!\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u001aR\u0014\u0010\"\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\"\u0010\u001aR\u0014\u0010#\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008#\u0010\u001aR\u0014\u0010$\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008$\u0010\u001aR\u0014\u0010%\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008%\u0010\u001aR\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008&\u0010\u001aR\u0014\u0010\'\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\'\u0010\u001aR\u0014\u0010(\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008(\u0010\u001aR\u001a\u0010*\u001a\u00020)8\u0002X\u0082T\u00a2\u0006\u000c\n\u0004\u0008*\u0010+\u0012\u0004\u0008,\u0010\u0003R\u0014\u0010-\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008-\u0010\u001aR\u001a\u00100\u001a\u0008\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101\u00a8\u00062"
    }
    d2 = {
        "Lq0/a$d;",
        "",
        "<init>",
        "()V",
        "Ll4/c;",
        "fsAdapter",
        "Ll4/e;",
        "e",
        "(Ll4/c;)Ll4/e;",
        "b",
        "c",
        "Lq4/a;",
        "g",
        "(Lq4/a;)Ll4/e;",
        "",
        "dirName",
        "d",
        "(Ll4/c;Ljava/lang/String;)Ll4/e;",
        "Ljava/util/regex/Pattern;",
        "kotlin.jvm.PlatformType",
        "SANITIZING_PATTERN$delegate",
        "Le7/g;",
        "f",
        "()Ljava/util/regex/Pattern;",
        "SANITIZING_PATTERN",
        "APPS_NAME",
        "Ljava/lang/String;",
        "DUMP_DIR",
        "EXPORTED_SHARED_PREFS_DIR",
        "HAR_DIR",
        "LC3/n;",
        "LOG",
        "LC3/n;",
        "LOGS_DIR",
        "LOG_FILE_NAME",
        "PCAP_DIR",
        "SETTINGS_FILE_NAME",
        "SHARED_PREFS_DIR",
        "STATE_NAME",
        "TEMP_SANITIZED_DIR",
        "THREAD_DUMP_NAME",
        "",
        "ZIP_LEVEL",
        "I",
        "getZIP_LEVEL$annotations",
        "ZIP_SUFFIX",
        "",
        "Lq0/a$h;",
        "defaultExportConfig",
        "Ljava/util/Set;",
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
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lq0/a$d;-><init>()V

    return-void
.end method

.method public static final synthetic a(Lq0/a$d;)Ljava/util/regex/Pattern;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lq0/a$d;->f()Ljava/util/regex/Pattern;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final b(Ll4/c;)Ll4/e;
    .locals 1

    .line 1
    const-string v0, "fsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dump"

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lq0/a$d;->d(Ll4/c;Ljava/lang/String;)Ll4/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final c(Ll4/c;)Ll4/e;
    .locals 1

    .line 1
    const-string v0, "fsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "har"

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lq0/a$d;->d(Ll4/c;Ljava/lang/String;)Ll4/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final d(Ll4/c;Ljava/lang/String;)Ll4/e;
    .locals 2

    .line 1
    invoke-interface {p1}, Ll4/c;->d()Ll4/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-interface {v0, p2}, Ll4/e;->b(Ljava/lang/String;)Ll4/e;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-interface {p1, p2}, Ll4/c;->o(Ll4/e;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-interface {p1, p2}, Ll4/c;->f(Ll4/e;)Ll4/e;

    .line 22
    .line 23
    .line 24
    :cond_1
    invoke-interface {p1, p2}, Ll4/c;->o(Ll4/e;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    move-object v1, p2

    .line 31
    :cond_2
    :goto_0
    return-object v1
.end method

.method public final e(Ll4/c;)Ll4/e;
    .locals 1

    .line 1
    const-string v0, "fsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "pcap"

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lq0/a$d;->d(Ll4/c;Ljava/lang/String;)Ll4/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final f()Ljava/util/regex/Pattern;
    .locals 1

    .line 1
    invoke-static {}, Lq0/a;->f()Le7/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/regex/Pattern;

    .line 10
    .line 11
    return-object v0
.end method

.method public final g(Lq4/a;)Ll4/e;
    .locals 2

    .line 1
    const-string v0, "fsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ll4/c;->s()Ll4/e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "shared_prefs"

    .line 11
    .line 12
    invoke-interface {v0, v1}, Ll4/e;->b(Ljava/lang/String;)Ll4/e;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {p1, v0}, Ll4/c;->o(Ll4/e;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    return-object v0
.end method
