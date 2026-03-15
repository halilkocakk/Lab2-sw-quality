import java.util.HashMap;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        HashMap<String, ArrayList<SWSystem>> systems = SWSystemData.getAllSystems();
        ArrayList<SWSystem> webSystems = systems.get("Web");
        ArrayList<SWSystem> mobileSystems = systems.get("Mobile");

        SWSystem shopSphere = webSystems.get(0);
        for(QualityDimension qualityDimension : shopSphere.getQualityDimensions()){
            for(Criterion criterion : qualityDimension.getCriteria()){
                String name = criterion.getName().trim();

                if(name.equals("Functional Completeness Ratio")){
                    criterion.setMeasuredValue(94);
                }
                if(name.equals("Functional Correctness Ratio")){
                    criterion.setMeasuredValue(91);
                }
                if(name.equals("Availability Ratio")){
                    criterion.setMeasuredValue(99.2);
                }
                if(name.equals("Defect Density")){
                    criterion.setMeasuredValue(2.1);
                }
                if (name.equals("Response Time")){
                    criterion.setMeasuredValue(220);
                }
                if (name.equals("CPU Utilisation Ratio")){
                    criterion.setMeasuredValue(38);
                }
                if (name.equals("Test Coverage Ratio")){
                    criterion.setMeasuredValue(72);
                }
                if (name.equals("Cyclomatic Complexity (avg)")){
                    criterion.setMeasuredValue(8.5);
                }
            }
        }
        shopSphere.printReport();
    }
}