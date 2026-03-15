import java.util.ArrayList;

public class QualityDimension {
    private String name;
    private String isoCode;
    private double weight;
    private ArrayList<Criterion> criteria;

    public QualityDimension(String name, String isoCode, double weight) {
        this.weight = weight;
        this.name = name;
        this.isoCode = isoCode;
        this.criteria = new ArrayList<>();
    }

    public void addCriterion(Criterion criterion) {
        criteria.add(criterion);
    }

    public String getIsoCode() {
        return isoCode;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public ArrayList<Criterion> getCriteria() {
        return criteria;
    }

    public double calculateDimensionScore() {
        double score = 0;
        double totalWeight = 0;
        for (Criterion criterion : criteria) {
            score += criterion.calculateScore() * criterion.getWeight();
            totalWeight += criterion.getWeight();
        }
        return score / totalWeight;
    }

    public String getQualityLabel() {
        double score = calculateDimensionScore();
        if (score >= 4.5) {
            return "Excellent Quality";
        } else if (score >= 3.5) {
            return "Good Quality";
        } else if (score >= 2.5) {
            return "Needs Improvement";
        }
        else {
            return "Poor Quality";
        }
    }

    public double getQualityGaps() {
        double score = calculateDimensionScore();
        return 5 - score;
    }
}
