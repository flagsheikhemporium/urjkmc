// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package ca.feedline.health;

public record ScorecardDeduction(
        ScorecardDeductionRule rule,
        int points,
        String detail
) {
}
