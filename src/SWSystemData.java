import java.util.ArrayList;
import java.util.HashMap;

public class SWSystemData {
    public static HashMap<String, ArrayList<SWSystem>> getAllSystems() {
        HashMap<String, ArrayList<SWSystem>> map = new HashMap<>();

        ArrayList<SWSystem> webList = new ArrayList<>();
        webList.add(createEcommercePlatform());
        webList.add(createBankingPortal());
        map.put("Web", webList);

        ArrayList<SWSystem> mobileList = new ArrayList<>();
        mobileList.add(createHealthApp());
        mobileList.add(createMusicApp());
        map.put("Mobile", mobileList);

        return map;
    }

    private static SWSystem createEcommercePlatform() {
        SWSystem system = new SWSystem("ShopSphere", "Web", "3.1.1", new ArrayList<>());

        QualityDimension function = new QualityDimension("Functional Suitability", "QC.FS", 25);
        function.addCriterion(new Criterion("Functional Completeness Ratio ", 50, "higher", 0, 100, "%", 0));
        function.addCriterion(new Criterion("Functional Correctness Ratio", 50, "higher", 0, 100, "%", 0));
        system.addQualityDimension(function);

        QualityDimension reliability = new QualityDimension("Reliability", "QC.RE", 25);
        reliability.addCriterion(new Criterion("Availability Ratio", 50, "higher", 95, 100, "%", 0));
        reliability.addCriterion(new Criterion("Defect Density", 50, "lower", 0, 15, "\"defect/KLOC", 0));
        system.addQualityDimension(reliability);

        QualityDimension PerformanceEfficiency = new QualityDimension("Performance Efficiency", "QC.PE", 25);
        PerformanceEfficiency.addCriterion(new Criterion("Response Time", 50, "lower", 150, 250, "ms", 0));
        PerformanceEfficiency.addCriterion(new Criterion("CPU Utilisation Ratio ", 50, "lower", 0, 150, "sec", 0));
        system.addQualityDimension(PerformanceEfficiency);

        QualityDimension maintainability = new QualityDimension("Maintainability", "QC.MA", 25);
        maintainability.addCriterion(new Criterion("Test Coverage Ratio", 50, "higher", 0, 100, "%", 0));
        maintainability.addCriterion(new Criterion("Cyclomatic Complexity (avg)", 50, "lower", 1, 15, "score", 0));
        system.addQualityDimension(maintainability);
        return system;
    }

    private static SWSystem createBankingPortal() {
        SWSystem system = new SWSystem("BankEurope", "Web", "2.7.1", new ArrayList<>());

        QualityDimension function = new QualityDimension("Functional Suitability", "QC.FS", 25);
        function.addCriterion(new Criterion("Functional Completeness Ratio ", 50, "higher", 0, 100, "%", 0));
        function.addCriterion(new Criterion("Functional Correctness Ratio", 50, "higher", 0, 100, "%", 0));
        system.addQualityDimension(function);

        QualityDimension reliability = new QualityDimension("Reliability", "QC.RE", 25);
        reliability.addCriterion(new Criterion("Availability Ratio", 50, "higher", 95, 100, "%", 0));
        reliability.addCriterion(new Criterion("Defect Density", 50, "lower", 0, 15, "\"defect/KLOC", 0));
        system.addQualityDimension(reliability);

        QualityDimension PerformanceEfficiency = new QualityDimension("Performance Efficiency", "QC.PE", 25);
        PerformanceEfficiency.addCriterion(new Criterion("Response Time", 50, "lower", 150, 250, "ms", 0));
        PerformanceEfficiency.addCriterion(new Criterion("CPU Utilisation Ratio ", 50, "lower", 0, 150, "sec", 0));
        system.addQualityDimension(PerformanceEfficiency);

        QualityDimension maintainability = new QualityDimension("Maintainability", "QC.MA", 25);
        maintainability.addCriterion(new Criterion("Test Coverage Ratio", 50, "higher", 0, 100, "%", 0));
        maintainability.addCriterion(new Criterion("Cyclomatic Complexity (avg)", 50, "lower", 1, 15, "score", 0));
        system.addQualityDimension(maintainability);
        return system;
    }

    private static SWSystem createHealthApp() {
        SWSystem system = new SWSystem("HealthApp", "Mobile", "8.7.4", new ArrayList<>());

        QualityDimension function = new QualityDimension("Functional Suitability", "QC.FS", 25);
        function.addCriterion(new Criterion("Functional Completeness Ratio ", 50, "higher", 0, 100, "%", 0));
        function.addCriterion(new Criterion("Functional Correctness Ratio", 50, "higher", 0, 100, "%", 0));
        system.addQualityDimension(function);

        QualityDimension reliability = new QualityDimension("Reliability", "QC.RE", 25);
        reliability.addCriterion(new Criterion("Availability Ratio", 50, "higher", 95, 100, "%", 0));
        reliability.addCriterion(new Criterion("Defect Density", 50, "lower", 0, 15, "\"defect/KLOC", 0));
        reliability.addCriterion(new Criterion("MTBF", 50, "higher", 0, 5000, "hours", 0));
        system.addQualityDimension(reliability);

        QualityDimension PerformanceEfficiency = new QualityDimension("Performance Efficiency", "QC.PE", 25);
        PerformanceEfficiency.addCriterion(new Criterion("Response Time", 50, "lower", 150, 250, "ms", 0));
        PerformanceEfficiency.addCriterion(new Criterion("Throughput", 50, "higher", 0, 1000, "req/sec", 0));
        PerformanceEfficiency.addCriterion(new Criterion("CPU Utilisation Ratio ", 50, "lower", 0, 150, "sec", 0));
        system.addQualityDimension(PerformanceEfficiency);

        QualityDimension maintainability = new QualityDimension("Maintainability", "QC.MA", 25);
        maintainability.addCriterion(new Criterion("Test Coverage Ratio", 50, "higher", 0, 100, "%", 0));
        maintainability.addCriterion(new Criterion("Cyclomatic Complexity (avg)", 50, "lower", 1, 15, "score", 0));
        system.addQualityDimension(maintainability);
        return system;
    }

    private static SWSystem createMusicApp() {
        SWSystem system = new SWSystem("MusicApp", "Mobile", "1.0.1", new ArrayList<>());

        QualityDimension function = new QualityDimension("Functional Suitability", "QC.FS", 25);
        function.addCriterion(new Criterion("Functional Completeness Ratio ", 50, "higher", 0, 100, "%", 0));
        function.addCriterion(new Criterion("Functional Correctness Ratio", 50, "higher", 0, 100, "%", 0));
        system.addQualityDimension(function);

        QualityDimension reliability = new QualityDimension("Reliability", "QC.RE", 25);
        reliability.addCriterion(new Criterion("Availability Ratio", 50, "higher", 95, 100, "%", 0));
        reliability.addCriterion(new Criterion("Defect Density", 50, "lower", 0, 15, "\"defect/KLOC", 0));
        reliability.addCriterion(new Criterion("MTBF", 50, "higher", 0, 5000, "hours", 0));
        system.addQualityDimension(reliability);

        QualityDimension PerformanceEfficiency = new QualityDimension("Performance Efficiency", "QC.PE", 25);
        PerformanceEfficiency.addCriterion(new Criterion("Response Time", 50, "lower", 150, 250, "ms", 0));
        PerformanceEfficiency.addCriterion(new Criterion("Throughput", 50, "higher", 0, 1000, "req/sec", 0));
        PerformanceEfficiency.addCriterion(new Criterion("CPU Utilisation Ratio ", 50, "lower", 0, 150, "sec", 0));
        system.addQualityDimension(PerformanceEfficiency);

        QualityDimension maintainability = new QualityDimension("Maintainability", "QC.MA", 25);
        maintainability.addCriterion(new Criterion("Test Coverage Ratio", 50, "higher", 0, 100, "%", 0));
        maintainability.addCriterion(new Criterion("Cyclomatic Complexity (avg)", 50, "lower", 1, 15, "score", 0));
        system.addQualityDimension(maintainability);
        return system;
    }
}
