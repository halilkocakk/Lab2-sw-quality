import java.util.ArrayList;

public class SWSystem {
    private String name;
    private String category;
    private String version;
    private ArrayList<QualityDimension> qualityDimensions;

    public SWSystem(String name, String category, String version, ArrayList<QualityDimension> qualityDimensions) {
        this.name = name;
        this.category = category;
        this.version = version;
        this.qualityDimensions = new ArrayList<>();
    }

    public void addQualityDimension(QualityDimension qualityDimension) {
        qualityDimensions.add(qualityDimension);
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getVersion() {
        return version;
    }

    public ArrayList<QualityDimension> getQualityDimensions() {
        return qualityDimensions;
    }

    public double calculateOverallScore() {
        double total = 0;
        double totalWeight = 0;
        for (QualityDimension qualityDimension : qualityDimensions) {
            total += qualityDimension.calculateDimensionScore() * qualityDimension.getWeight();
            totalWeight += qualityDimension.getWeight();
        }
        return total / totalWeight;
    }

    public QualityDimension findWeakestDimension() {
        QualityDimension weakest = null;
        double minScore = Double.MAX_VALUE;
        for (QualityDimension qualityDimension : qualityDimensions) {
            double score = qualityDimension.calculateDimensionScore();
            if (score < minScore) {
                minScore = score;
                weakest = qualityDimension;
            }
        }
        return weakest;
    }

    public void printReport() {
        System.out.println("========================================");
        System.out.println("SOFTWARE QUALITY EVALUATION REPORT (ISO/IEC 25010)");
        System.out.printf("System: %s v%s (%s)%n", name, version, category);
        System.out.println("========================================");
        for (QualityDimension qd : qualityDimensions) {
            System.out.printf("--- %s [%s] (Weight: %.0f) ---%n", qd.getName(), qd.getIsoCode(), qd.getWeight());
            for (Criterion c : qd.getCriteria()) {
                System.out.printf("%s: %.1f %s -> Score: %.1f (%s is better)%n",
                        c.getName(), c.getMeasuredValue(), c.getUnit(), c.calculateScore(),
                        c.getDirection().substring(0, 1).toUpperCase() + c.getDirection().substring(1));
            }
            System.out.printf(">> Dimension Score: %.1f/5 [%s]%n%n", qd.calculateDimensionScore(), qd.getQualityLabel());
        }

        System.out.println("========================================");
        System.out.printf("OVERALL QUALITY SCORE: %.1f/5 [Good Quality]%n", calculateOverallScore());
        System.out.println("========================================");

        QualityDimension weakest = findWeakestDimension();
        System.out.println("\nGAP ANALYSIS (ISO/IEC 25010)");
        System.out.println("========================================");
        System.out.printf("Weakest Characteristic : %s [%s]%n", weakest.getName(), weakest.getIsoCode());
        System.out.printf("Score: %.1f/5  |  Gap: %.1f%n", weakest.calculateDimensionScore(), weakest.getQualityGaps());
        System.out.println("Level: " + weakest.getQualityLabel());
        System.out.println(">> This characteristic requires the most improvement.");
        System.out.println("========================================");
    }

}
