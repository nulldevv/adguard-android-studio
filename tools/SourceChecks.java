import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.RequestStatus;
import com.adguard.corelibs.proxy.FilteringConfig;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import com.adguard.dnslibs.proxy.FilterParams;
import com.adguard.dnslibs.proxy.UpstreamSettings;
import java.util.*;

public class SourceChecks {
    private static int checks;
    private static void require(boolean condition, String name) {
        if (!condition) throw new AssertionError(name);
        checks++;
    }

    public static void main(String[] args) {
        for (var value : Protocol.values()) {
            require(Protocol.getByCode(value.getCode()) == value, value.name());
        }
        try {
            Protocol.getByCode(-1);
            throw new AssertionError("Unknown protocol accepted");
        } catch (IllegalArgumentException expected) {
            checks++;
        }

        require(RequestStatus.exactStatus(8) == RequestStatus.BLOCKED, "Exact status");
        require(RequestStatus.exactStatus(3) == RequestStatus.NONE, "Combined flags");
        require(RequestStatus.toEnumSet(3).equals(EnumSet.of(
                RequestStatus.MODIFIED_META, RequestStatus.MODIFIED_CONTENT)), "Status mask");
        require(RequestStatus.toEnumSet(0).isEmpty(), "Empty mask");

        var settings = new DnsProxySettings();
        for (var mode : DnsProxySettings.BlockingMode.values()) {
            require(DnsProxySettings.BlockingMode.fromCode(mode.getCode()) == mode, mode.name());
        }
        settings.setBlockIpv6(true);
        require(settings.isBlockIpv6(), "IPv6 state");
        var source = new ArrayList<>(List.of("192.0.2.1"));
        var upstream = new UpstreamSettings("dns.example", source, null, 42);
        source.clear();
        require(upstream.getBootstrap().size() == 1, "Copy bootstrap list");
        upstream.setBootstrap(null);
        require(upstream.getBootstrap().isEmpty(), "Reset bootstrap list");
        settings.setUpstreams(List.of(upstream));
        require(settings.getUpstreams().get(0).getId() == 42, "Preserve server ID");
        settings.setFilterParams(Map.of(17, "example.test"), true);
        require(settings.getFilterParams().equals(List.of(new FilterParams(17, "example.test", true))), "Filter conversion");
        var filter = new FilteringConfig.FilterConfig();
        filter.setListId(4);
        filter.setName("test");
        filter.setContent("example.test");
        require(filter.getListId() == 4 && "test".equals(filter.getName())
                && "example.test".equals(filter.getContent()), "Filter configuration");
        System.out.println(checks + " source checks passed");
    }
}
