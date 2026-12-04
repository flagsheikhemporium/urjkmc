// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package ca.feedline.repository;

/**
 * Projection for the per-source publish-to-first-seen lag aggregate produced by
 * {@link ItemRepository#findSourceLagStats(java.time.Instant)}.
 *
 * <p>The quoted column aliases in the native query must match these property
 * names exactly. Lag values are seconds; they are null when the source has no
 * item with a non-negative lag in the window.
 */
public interface SourceLagAggregate {

    String getSourceName();

    long getItemCount();

    Long getMedianLagSeconds();

    Long getP90LagSeconds();

    Long getMaxLagSeconds();

    long getNullPublishedCount();

    long getNegativeLagCount();
}
