package reportes;

public class ReportHTML implements Report{
	@Override
    public String generateContent() {
        return "Reporte en HTML";
    }

}
