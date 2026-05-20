package reportes;

public class ReportExcel implements Report{
	@Override
    public String generateContent() {
        return "Reporte en excel";
    }

}
