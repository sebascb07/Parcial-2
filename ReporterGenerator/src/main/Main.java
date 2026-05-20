package main;

import java.util.Scanner;

import decorators.FooterDateDecorator;
import decorators.HeaderDecorator;
import decorators.WatermarkDecorator;
import factory.FactoryReport;
import reportes.Report;
import singleton.SystemConfiguration;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SystemConfiguration config = SystemConfiguration.getInstance();
        
        System.out.println("Ingrese el tipo de reporte:");
        String tipo = sc.nextLine();

        Report reporte = FactoryReport.createReport(tipo);
        if (reporte == null) {
            System.out.println("Tipo de reporte no valido");
            sc.close();
            return;
        }

        reporte = new HeaderDecorator(reporte);
        reporte = new WatermarkDecorator(reporte);
        if (config.isShowWatermark()) {
        		reporte = new FooterDateDecorator(reporte);
        }
        

        System.out.println(reporte.generateContent());


        System.out.println("Guardado en: " + config.getOutputDirectory());

        
        sc.close();
    }
}