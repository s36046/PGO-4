import java.util.ArrayList;

public class InsuranceOffice {
    private String name;
    private ArrayList<Policy> policies;

    public InsuranceOffice(String name) {
        this.name = name;
        this.policies = new ArrayList<>();
    }

    public void addPolicy(Policy policy) {
        policies.add(policy);
    }

    public void printReport() {
        System.out.println("=== Insurance Office Report: " + name + " ===");
        for (Policy p : policies) {
            System.out.println(p.toString());
        }
        System.out.println("=============================================");
    }

    public double calculateTotalPremium() {
        double total = 0.0;
        for (Policy p : policies) {
            total += p.calculateFinalPremium();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public double calculateTotalRenewalForecast() {
        double total = 0.0;
        for (Policy p : policies) {
            total += p.calculateRenewalPremium();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public int countHighRiskPolicies() {
        int count = 0;
        for (Policy p : policies) {
            if (p.getRiskLevel() >= 4) {
                count++;
            }
        }
        return count;
    }

    public Policy findByNumber(String policyNumber) {

        Policy dummyForSearch = new Policy(policyNumber, "", 0.0, 0, 0.0, false, false);

        for (Policy p : policies) {
            if (p.equals(dummyForSearch)) {
                return p;
            }
        }
        return null;
    }

    public void printCheaperThan(double threshold) {
        System.out.println("--- Policies cheaper than " + threshold + " ---");
        for (Policy p : policies) {
            if (p.calculateFinalPremium() < threshold) {
                System.out.println(p.toString());
            }
        }
    }
}