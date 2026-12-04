// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package ca.feedline.repository;

import ca.feedline.domain.StoryCluster;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface StoryClusterRepository extends JpaRepository<StoryCluster, Long> {

    List<StoryCluster> findByLastSeenAtGreaterThanEqual(Instant cutoff);
}
