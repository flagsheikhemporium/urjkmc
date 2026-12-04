// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package ca.feedline.dto;

import java.time.Instant;

public record ClusterMemberDto(
        Long itemId,
        String sourceName,
        String title,
        String link,
        Instant publishedAt,
        Instant fetchedAt
) {
}
